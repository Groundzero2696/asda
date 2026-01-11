
(function(){
  const toast = (msg, ok=true)=>{
    const el = document.getElementById("toast");
    if(!el) return;
    el.textContent = msg;
    el.style.borderColor = ok ? "rgba(73,212,157,.4)" : "rgba(255,107,107,.4)";
    el.classList.add("show");
    clearTimeout(window.__toastT);
    window.__toastT = setTimeout(()=> el.classList.remove("show"), 2400);
  };

  const postForm = async (url, data) => {
    const body = new URLSearchParams(data);
    const res = await fetch(url, { method:"POST", headers: {"Content-Type":"application/x-www-form-urlencoded"}, body });
    return res;
  };

  const refreshCartCount = async ()=>{
    const el = document.getElementById("cartCount");
    if(!el) return;
    try{
      const res = await fetch(window.__CTX + "/api/cart-count");
      const js = await res.json();
      el.textContent = js.count;
    }catch(e){}
  };

  // Add-to-cart buttons
  document.addEventListener("click", async (e)=>{
    const btn = e.target.closest("[data-add-to-cart]");
    if(!btn) return;
    e.preventDefault();
    const pid = btn.getAttribute("data-add-to-cart");
    const res = await postForm(window.__CTX + "/cart", { action:"add", productId: pid, qty:"1" });
    if(res.ok){
      toast("Added to cart");
      refreshCartCount();
    }else{
      toast("Unable to add to cart", false);
    }
  });

  // Cart quantity update
  document.addEventListener("change", async (e)=>{
    const inp = e.target.closest("[data-cart-qty]");
    if(!inp) return;
    const pid = inp.getAttribute("data-cart-qty");
    const qty = inp.value;
    const res = await postForm(window.__CTX + "/cart", { action:"update", productId: pid, qty: qty });
    if(res.ok){
      toast("Cart updated");
      refreshCartCount();
      window.location.reload();
    }else{
      toast("Unable to update cart", false);
    }
  });

  // Remove from cart
  document.addEventListener("click", async (e)=>{
    const btn = e.target.closest("[data-cart-remove]");
    if(!btn) return;
    e.preventDefault();
    const pid = btn.getAttribute("data-cart-remove");
    const res = await postForm(window.__CTX + "/cart", { action:"remove", productId: pid });
    if(res.ok){
      toast("Removed");
      refreshCartCount();
      window.location.reload();
    }else{
      toast("Unable to remove", false);
    }
  });

  // Live product search (optional)
  document.addEventListener("input", async (e)=>{
    const inp = e.target.closest("[data-live-search]");
    if(!inp) return;
    const q = inp.value.trim();
    const box = document.getElementById("searchResults");
    if(!box) return;
    if(q.length < 2){ box.innerHTML = ""; return; }
    try{
      const res = await fetch(window.__CTX + "/api/product-search?q=" + encodeURIComponent(q));
      const items = await res.json();
      box.innerHTML = items.slice(0,6).map(p =>
        `<a class="pill" href="${window.__CTX}/product?id=${p.id}">${escapeHtml(p.name)} <span class="badge">RM ${p.price.toFixed(2)}</span></a>`
      ).join(" ");
    }catch(err){ box.innerHTML = ""; }
  });

  function escapeHtml(s){
    return (s||"").replace(/[&<>"']/g, (c)=>({ "&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#039;" }[c]));
  }

  window.ThriftUI = { toast, refreshCartCount };
  document.addEventListener("DOMContentLoaded", refreshCartCount);
})();

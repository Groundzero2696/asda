package com.thriftstore.util;

import javax.servlet.ServletContext;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public final class Db {
    private Db() {}

    public static String getDbPath(ServletContext ctx) {
        String dataDir = ctx.getRealPath("/WEB-INF/data");
        if (dataDir == null) {
            // Fallback: when running exploded in IDE
            dataDir = System.getProperty("java.io.tmpdir") + File.separator + "thriftstore-data";
        }
        File dir = new File(dataDir);
        if (!dir.exists()) dir.mkdirs();
        return new File(dir, "thriftstore.db").getAbsolutePath();
    }

    public static Connection connect(String dbPath) {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection("jdbc:sqlite:" + dbPath);
        } catch (Exception e) {
            throw new RuntimeException("Cannot connect to SQLite at " + dbPath, e);
        }
    }

    public static void initIfMissing(ServletContext ctx) {
        String dbPath = getDbPath(ctx);
        File f = new File(dbPath);
        if (f.exists() && f.length() > 0) return;

        try (Connection c = connect(dbPath)) {
            runSqlResource(ctx, c, "/WEB-INF/classes/db/schema.sql");
            runSqlResource(ctx, c, "/WEB-INF/classes/db/seed.sql");
        } catch (Exception e) {
            throw new RuntimeException("DB initialization failed", e);
        }
    }

    private static void runSqlResource(ServletContext ctx, Connection c, String resourcePath) throws Exception {
        try (InputStream in = ctx.getResourceAsStream(resourcePath)) {
            if (in == null) throw new FileNotFoundException("Missing resource: " + resourcePath);
            String sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            // naive split; OK for this schema
            String[] stmts = sql.split(";\s*\n");
            for (String s : stmts) {
                String trimmed = s.trim();
                if (trimmed.isEmpty()) continue;
                try (Statement st = c.createStatement()) {
                    st.execute(trimmed);
                }
            }
        }
    }
}

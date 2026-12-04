-- 2026-12-04: mark reports from fork builds (additive: old rows stay NULL / 0 = not marked). Run once, before `wrangler deploy`:
--   npx wrangler d1 execute tvr-census --remote --file=migrations.sql
ALTER TABLE tvs ADD COLUMN fork INTEGER;
ALTER TABLE crashes ADD COLUMN forks INTEGER NOT NULL DEFAULT 0;
ALTER TABLE support ADD COLUMN cert TEXT;
ALTER TABLE support ADD COLUMN fork INTEGER;

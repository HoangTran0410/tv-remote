-- 2026-12-04: mark reports from fork builds (additive: old rows stay NULL / 0 = not marked). Run once, before `wrangler deploy`:
--   npx wrangler d1 execute tvr-census --remote --file=migrations.sql
ALTER TABLE tvs ADD COLUMN fork INTEGER;
ALTER TABLE crashes ADD COLUMN forks INTEGER NOT NULL DEFAULT 0;
ALTER TABLE support ADD COLUMN cert TEXT;
ALTER TABLE support ADD COLUMN fork INTEGER;

-- 2026-12-11: home swap reports (same table as in schema.sql; additive). Run once, before `wrangler deploy`.
CREATE TABLE IF NOT EXISTS swaps (
  h TEXT NOT NULL, at INTEGER NOT NULL,
  step TEXT NOT NULL, why TEXT, way TEXT, users INTEGER,
  brand TEXT, model TEXT, device TEXT, sdk INTEGER, v TEXT, pkg TEXT, off TEXT,
  PRIMARY KEY (h, at)
) WITHOUT ROWID;
CREATE INDEX IF NOT EXISTS swaps_at ON swaps (at);

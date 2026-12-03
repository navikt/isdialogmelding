REVOKE ALL ON ALL TABLES IN SCHEMA public FROM cloudsqliamuser;
GRANT SELECT ON ALL TABLES IN SCHEMA public TO "isyfo-analyse";
GRANT ALL ON ALL TABLES IN SCHEMA public TO cloudsqliamuser;
-- GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO cloudsqliamuser;
INSERT INTO behandler_kontor(partner_id, her_id, dialogmelding_enabled, created_at, updated_at, mottatt)
VALUES ('1111111111', '8142326', now(), now(), now(), now());

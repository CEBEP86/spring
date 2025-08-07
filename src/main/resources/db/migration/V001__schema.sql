CREATE TABLE IF NOT EXISTS RUNNER_RESOURCE
(
  id             INT          NOT NULL PRIMARY KEY,
  location_id    VARCHAR(255) NOT NULL UNIQUE,
  name           VARCHAR(150) NULL,
  location       VARCHAR(255) NULL,

  priority       INT          NULL,
  max_user_count INT          NULL,
  for_free       BOOLEAN      NULL,
  host           VARCHAR(255) NULL,
  port           INT          NULL
);

CREATE SEQUENCE SEQ_RUNNER_RESOURCE
  MINVALUE 1
  MAXVALUE 9223372036854775807
  START WITH 300
  INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS TARIFF_PLAN
(
  id          INT          NOT NULL PRIMARY KEY,
  type        VARCHAR(100) NOT NULL,
  user_count  INT          NULL,
  duration    INT          NULL,
  max_results INT          NULL,
  rampup      INT          NULL,
  geo         VARCHAR(120) NULL,
  load_type   VARCHAR(120) NULL
);


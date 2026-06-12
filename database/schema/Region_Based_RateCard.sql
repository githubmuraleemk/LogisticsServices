SELECT * FROM logistics_services_db.rate_card;

ALTER TABLE rate_card
ADD COLUMN from_regional_id BIGINT;

ALTER TABLE rate_card
ADD COLUMN to_regional_id BIGINT;

ALTER TABLE rate_card
DROP COLUMN from_zone_id,
DROP COLUMN to_zone_id;

SELECT *
FROM rate_card
WHERE from_regional_id IS NULL
   OR to_regional_id IS NULL;
   
update rate_card 
set from_regional_id = 1, to_regional_id=5 
where from_zone_id=2 and to_zone_id=2 and article_id = 1;

update rate_card 
set from_regional_id = 1, to_regional_id=4 
where from_zone_id=2 and to_zone_id=3 and article_id = 1;

update rate_card 
set from_regional_id = 1, to_regional_id=3 
where from_zone_id=1 and to_zone_id=1 and article_id = 1;

update rate_card 
set from_regional_id = 1, to_regional_id=2 
where from_regional_id is NULL and to_regional_id is NULL;
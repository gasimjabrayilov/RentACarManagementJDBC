--Cars
create table car (
	car_id 			bigserial primary key,
	brand			varchar(50) not null,
	model_version 	varchar(50),
	license_plate	varchar(50) unique not null,
	model_year 		int check (model_year between 1950 and extract(year from current_date) + 1),
	status			varchar(20) not null default 'ACTIVE' -- ACTIVE | MAINTENANCE | RETIRED
);



create table customer (
	customer_id		bigserial primary key,
	first_name 		varchar(50) not null,
	last_name 		varchar(50) not null,
	age 			int check (age between 16 and 120),
	phone_number 	varchar(30),
	driving_license_number  varchar(50) unique not null,
	is_active		boolean not null default true, -- soft delete flag
	created_at		timestamp not null default now()
);

create table rental (
	rental_id 		bigserial primary key,
	car_id			bigint not null references car(car_id),
	customer_id		bigint not null references customer(customer_id),
	start_date		date not null,
	due_date 		date not null,
	return_date		date,
	created_at		timestamp not null default now(),
	constraint chk_dates check (start_date <= due_date),
	constraint one_active_rental_per_car unique (car_id) deferrable initially immediate
	-- works when return_date is null;
);

-- In Postgres, do this instead of the UNIQUE above for "one active rental":
-- Only allow one row with return_date IS NULL per car
CREATE UNIQUE INDEX uq_one_active_rental_per_car
  ON rental(car_id)
  WHERE return_date IS NULL;


-- Helpful indexes:
CREATE INDEX idx_rental_due_date ON rental(due_date) WHERE return_date IS NULL;
CREATE INDEX idx_rental_return_date ON rental(return_date);
CREATE INDEX idx_car_status ON car(status);
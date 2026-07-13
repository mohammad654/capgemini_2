-- Flyway migration V4: create profiles table
-- Note: this SQL is written to be broadly portable across databases.
CREATE TABLE profiles (
    id BIGINT PRIMARY KEY,
    bio TEXT,
    phone_number VARCHAR(15),
    date_of_birth DATE,
    loyalty_points INT UNSIGNED DEFAULT 0,
    CONSTRAINT fk_profiles_users FOREIGN KEY (id) REFERENCES users(id)
);

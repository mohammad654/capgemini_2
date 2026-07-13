-- Insert 10 users with comprehensive data

-- Insert Users
INSERT INTO users (name, email, password) VALUES
('Mohammad Ali', 'mohammad.ali@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Sam burger', 'sam.burger@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Marcel', 'marcel@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('manch', 'manch@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('lana', 'lana@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('mo', 'mo@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('juren', 'juren@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('runu', 'runu@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Benjamin Taylor', 'benjamin.taylor@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Isabella Anderson', 'isabella.anderson@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- Insert Addresses for each user
INSERT INTO addresses (street, city, zipcode, state, user_id) VALUES
('123 Main St', 'New York', '10001', 'NY', 1),
('456 Oak Ave', 'Los Angeles', '90001', 'CA', 2),
('789 Pine Rd', 'Chicago', '60601', 'IL', 3),
('321 Elm St', 'Houston', '77001', 'TX', 4),
('654 Maple Dr', 'Phoenix', '85001', 'AZ', 5),
('987 Cedar Ln', 'Philadelphia', '19101', 'PA', 6),
('147 Birch Blvd', 'San Antonio', '78201', 'TX', 7),
('258 Willow Way', 'San Diego', '92101', 'CA', 8),
('369 Spruce St', 'Dallas', '75201', 'TX', 9),
('741 Ash Ave', 'San Jose', '95101', 'CA', 10);

-- Insert additional addresses (some users have multiple addresses)
INSERT INTO addresses (street, city, zipcode, state, user_id) VALUES
('555 Second Home St', 'Miami', '33101', 'FL', 1),
('777 Vacation Ln', 'Orlando', '32801', 'FL', 3),
('888 Business Ave', 'Atlanta', '30301', 'GA', 5);

-- Insert Profiles for each user
INSERT INTO profiles (id, bio, phone_number, date_of_birth, loyalty_points) VALUES
(1, 'Passionate software developer and tech enthusiast. Love coding and building innovative solutions.', '555-0101', '1990-05-15', 1250),
(2, 'Marketing professional with a keen eye for design. Shopping addict and fashion lover.', '555-0102', '1988-08-22', 890),
(3, 'Financial analyst by day, gamer by night. Always looking for the best deals.', '555-0103', '1992-03-10', 2100),
(4, 'Freelance graphic designer. Art lover and creative soul.', '555-0104', '1995-11-30', 650),
(5, 'Project manager and organizational guru. Efficiency is my middle name.', '555-0105', '1987-07-18', 1800),
(6, 'Food blogger and culinary explorer. Always hunting for unique kitchen gadgets.', '555-0106', '1991-02-28', 950),
(7, 'Fitness trainer and health enthusiast. Living an active lifestyle.', '555-0107', '1993-09-12', 1400),
(8, 'Travel blogger documenting adventures around the world.', '555-0108', '1989-04-25', 3200),
(9, 'Data scientist with a passion for AI and machine learning.', '555-0109', '1994-12-05', 720),
(10, 'Teacher and lifelong learner. Books are my best friends.', '555-0110', '1986-06-14', 1100);

-- Insert Tags (if not already present)
INSERT INTO tags (name) VALUES
('Premium Member'),
('Early Adopter'),
('Frequent Buyer'),
('Newsletter Subscriber'),
('VIP Customer'),
('Seasonal Shopper'),
('Bulk Buyer'),
('Tech Enthusiast'),
('Fashion Forward'),
('Home Decor Lover')
ON DUPLICATE KEY UPDATE name = VALUES(name);

-- Insert User-Tag relationships
INSERT INTO user_tags (user_id, tag_id) VALUES
-- User 1: Premium, Tech Enthusiast, Frequent Buyer
(1, 1), (1, 8), (1, 3),
-- User 2: Fashion Forward, Newsletter Subscriber
(2, 9), (2, 4),
-- User 3: VIP, Tech Enthusiast, Early Adopter
(3, 5), (3, 8), (3, 2),
-- User 4: Fashion Forward, Newsletter Subscriber
(4, 9), (4, 4),
-- User 5: Premium, Frequent Buyer, VIP
(5, 1), (5, 3), (5, 5),
-- User 6: Home Decor Lover, Newsletter Subscriber
(6, 10), (6, 4),
-- User 7: Tech Enthusiast, Newsletter Subscriber
(7, 8), (7, 4),
-- User 8: Premium, VIP, Frequent Buyer
(8, 1), (8, 5), (8, 3),
-- User 9: Tech Enthusiast, Early Adopter
(9, 8), (9, 2),
-- User 10: Newsletter Subscriber, Seasonal Shopper
(10, 4), (10, 6);

-- Insert categories first (required for products foreign key)
INSERT INTO categories (name) VALUES
('Electronics'),
('Audio'),
('Kitchen'),
('Furniture');

-- add demo products for testing
INSERT INTO products (name, description, price, category_id) VALUES
('Laptop', 'High performance laptop', 1200.00, 1),
('Smartphone', 'Latest model smartphone', 800.00, 1),
('Headphones', 'Noise-cancelling headphones', 150.00, 2),
('Coffee Maker', 'Automatic coffee maker', 100.00, 3),
('Office Chair', 'Ergonomic office chair', 200.00, 4);
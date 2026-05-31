-- 1. Categories
INSERT INTO categories (name, description) VALUES
('Electronics', 'Gadgets, Laptops, Phones and more'),
('Fine Art', 'Paintings, Sculptures and Digital Art'),
('Collectibles', 'Vintage toys, Comic books and stamps'),
('Luxury', 'High-end watches and jewelry');

-- 2. Users
INSERT INTO users (username, email, password, role, created_at) VALUES
('alice_seller', 'alice@example.com', 'hash_pw_1', 'ROLE_USER', CURRENT_TIMESTAMP),
('bob_seller', 'bob@example.com', 'hash_pw_2', 'ROLE_USER', CURRENT_TIMESTAMP),
('charlie_buyer', 'charlie@example.com', 'hash_pw_3', 'ROLE_USER', CURRENT_TIMESTAMP),
('dave_buyer', 'dave@example.com', 'hash_pw_4', 'ROLE_USER', CURRENT_TIMESTAMP),
('eve_buyer', 'eve@example.com', 'hash_pw_5', 'ROLE_USER', CURRENT_TIMESTAMP),
('admin_user', 'admin@auction.com', 'admin_hash', 'ROLE_ADMIN', CURRENT_TIMESTAMP);

-- 3. Items
INSERT INTO items (title, description, starting_price, reserve_price, category_id, seller_id, image_url, created_at) VALUES
('MacBook Pro M2', 'Brand new MacBook Pro with 16GB RAM', 1000.00, 1200.00, 1, 1, 'http://img.com/mac.jpg', CURRENT_TIMESTAMP),
('Vintage Sunset Oil Painting', '19th century landscape painting', 500.00, 600.00, 2, 2, 'http://img.com/art.jpg', CURRENT_TIMESTAMP),
('Action Comics #1', 'Extremely rare first appearance of Superman', 5000.00, 7000.00, 3, 1, 'http://img.com/comic.jpg', CURRENT_TIMESTAMP);

-- 4. Auctions
-- Note: Using DATEADD for H2 instead of interval
INSERT INTO auctions (item_id, start_time, end_time, current_bid, status,version) VALUES
(1, CURRENT_TIMESTAMP, DATEADD('DAY', 7, CURRENT_TIMESTAMP), 1000.00, 'ACTIVE',0),
(2, DATEADD('DAY', -10, CURRENT_TIMESTAMP), DATEADD('DAY', -1, CURRENT_TIMESTAMP), 850.00, 'CLOSED',0),
(3, DATEADD('DAY', 1, CURRENT_TIMESTAMP), DATEADD('DAY', 8, CURRENT_TIMESTAMP), 5000.00, 'PENDING',0);

-- 5. Bids
INSERT INTO bids (auction_id, user_id, bid_amount, bid_time) VALUES
(1, 3, 1100.00, DATEADD('HOUR', -2, CURRENT_TIMESTAMP)),
(1, 4, 1200.00, DATEADD('HOUR', -1, CURRENT_TIMESTAMP)),
(1, 5, 1300.00, DATEADD('MINUTE', -30, CURRENT_TIMESTAMP));

-- 6. Transactions
INSERT INTO transactions (auction_id, buyer_id, amount, payment_status, created_at) VALUES
(2, 4, 850.00, 'COMPLETED', CURRENT_TIMESTAMP);

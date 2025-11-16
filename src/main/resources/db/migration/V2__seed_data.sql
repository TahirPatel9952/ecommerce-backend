-- Seed data for initial setup

-- Insert categories
INSERT INTO categories (name, slug, description, is_active) VALUES
('Bags', 'bags', 'Various types of bags including shopping bags, tote bags, and more', true),
('Cleaning Mops', 'cleaning-mops', 'Professional cleaning mops and accessories', true),
('Accessories', 'accessories', 'Related accessories and supplies', true);

-- Insert sample products
INSERT INTO products (name, slug, description, category_id, base_price, is_active) VALUES
('Premium Cotton Tote Bag', 'premium-cotton-tote-bag', 'Eco-friendly premium cotton tote bag, perfect for shopping and daily use', 
 (SELECT id FROM categories WHERE slug = 'bags'), 15.99, true),
('Heavy Duty Cleaning Mop', 'heavy-duty-cleaning-mop', 'Professional grade cleaning mop with replaceable head', 
 (SELECT id FROM categories WHERE slug = 'cleaning-mops'), 29.99, true),
('Microfiber Mop Head', 'microfiber-mop-head', 'High-quality microfiber mop head replacement', 
 (SELECT id FROM categories WHERE slug = 'cleaning-mops'), 8.99, true);

-- Insert product variants
INSERT INTO product_variants (product_id, sku, attributes, retail_price, wholesale_price, stock_quantity, min_order_qty, is_active) VALUES
-- Tote bag variants
((SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'), 
 'BAG-001-BLUE', '{"size": "Large", "color": "Blue", "material": "Cotton"}', 
 15.99, 12.00, 100, NULL, true),
((SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'), 
 'BAG-001-RED', '{"size": "Large", "color": "Red", "material": "Cotton"}', 
 15.99, 12.00, 85, NULL, true),
((SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'), 
 'BAG-001-GREEN', '{"size": "Large", "color": "Green", "material": "Cotton"}', 
 15.99, 12.00, 120, NULL, true),
-- Mop variants
((SELECT id FROM products WHERE slug = 'heavy-duty-cleaning-mop'), 
 'MOP-001-STD', '{"size": "Standard", "type": "Heavy Duty"}', 
 29.99, 22.00, 50, 10, true),
((SELECT id FROM products WHERE slug = 'microfiber-mop-head'), 
 'MOP-HEAD-001', '{"size": "Standard", "material": "Microfiber"}', 
 8.99, 6.00, 200, 20, true);

-- Insert price tiers for wholesale pricing
INSERT INTO price_tiers (product_variant_id, tier_name, min_qty, max_qty, unit_price, is_active) VALUES
-- Bulk pricing for tote bags
((SELECT id FROM product_variants WHERE sku = 'BAG-001-BLUE'), 'Bulk 10-49', 10, 49, 11.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-001-BLUE'), 'Bulk 50+', 50, NULL, 9.50, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-001-RED'), 'Bulk 10-49', 10, 49, 11.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-001-RED'), 'Bulk 50+', 50, NULL, 9.50, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-001-GREEN'), 'Bulk 10-49', 10, 49, 11.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-001-GREEN'), 'Bulk 50+', 50, NULL, 9.50, true),
-- Bulk pricing for mops
((SELECT id FROM product_variants WHERE sku = 'MOP-001-STD'), 'Bulk 10-24', 10, 24, 20.00, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-001-STD'), 'Bulk 25+', 25, NULL, 18.00, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-HEAD-001'), 'Bulk 20-49', 20, 49, 5.50, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-HEAD-001'), 'Bulk 50+', 50, NULL, 5.00, true);

-- Insert sample product images (placeholder URLs)
INSERT INTO product_images (product_id, url, thumbnail_url, display_order, is_primary) VALUES
((SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'), 
 'https://example.com/images/bag-blue-1.jpg', 
 'https://example.com/images/bag-blue-1-thumb.jpg', 1, true),
((SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'), 
 'https://example.com/images/bag-blue-2.jpg', 
 'https://example.com/images/bag-blue-2-thumb.jpg', 2, false),
((SELECT id FROM products WHERE slug = 'heavy-duty-cleaning-mop'), 
 'https://example.com/images/mop-1.jpg', 
 'https://example.com/images/mop-1-thumb.jpg', 1, true),
((SELECT id FROM products WHERE slug = 'microfiber-mop-head'), 
 'https://example.com/images/mop-head-1.jpg', 
 'https://example.com/images/mop-head-1-thumb.jpg', 1, true);

-- Create users (password for all: password123 - CHANGE IN PRODUCTION!)
-- Password hash for 'password123' using BCrypt: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
-- Using same hash for simplicity - in production, each should have unique hash

-- Admin user
INSERT INTO users (email, password_hash, name, role, approved, suspended, phone) VALUES
('admin@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'Admin User', 'ADMIN', true, false, '+1234567890');

-- Seller/Manufacturer user
INSERT INTO users (email, password_hash, name, role, approved, suspended, phone) VALUES
('seller@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'Seller User', 'SELLER', true, false, '+1234567891');

-- Buyer/Retail customers
INSERT INTO users (email, password_hash, name, role, approved, suspended, phone) VALUES
('buyer1@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'John Buyer', 'BUYER', true, false, '+1234567892'),
('buyer2@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'Jane Customer', 'BUYER', true, false, '+1234567893');

-- Wholesaler users (one approved, one pending)
INSERT INTO users (email, password_hash, name, role, approved, suspended, phone, business_info) VALUES
('wholesaler1@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'ABC Wholesale Co', 'WHOLESALER', true, false, '+1234567894',
 '{"businessName": "ABC Wholesale Co", "gstNumber": "29ABCDE1234F1Z5", "taxId": "TAX123456", "address": {"street": "123 Business St", "city": "New York", "state": "NY", "zipCode": "10001", "country": "USA"}, "contactPerson": "John Manager", "phone": "+1234567894"}'),
('wholesaler2@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
 'XYZ Distributors', 'WHOLESALER', false, false, '+1234567895',
 '{"businessName": "XYZ Distributors", "gstNumber": "30FGHIJ5678K2M6", "taxId": "TAX789012", "address": {"street": "456 Trade Ave", "city": "Los Angeles", "state": "CA", "zipCode": "90001", "country": "USA"}, "contactPerson": "Jane Director", "phone": "+1234567895"}');

-- Add more products
INSERT INTO products (name, slug, description, category_id, base_price, is_active) VALUES
('Canvas Shopping Bag', 'canvas-shopping-bag', 'Durable canvas shopping bag with reinforced handles', 
 (SELECT id FROM categories WHERE slug = 'bags'), 12.99, true),
('Jute Eco Bag', 'jute-eco-bag', 'Environmentally friendly jute bag, perfect for groceries', 
 (SELECT id FROM categories WHERE slug = 'bags'), 9.99, true),
('Spin Mop System', 'spin-mop-system', 'Complete spin mop system with bucket and wringer', 
 (SELECT id FROM categories WHERE slug = 'cleaning-mops'), 39.99, true),
('Flat Mop with Handle', 'flat-mop-handle', 'Professional flat mop with telescopic handle', 
 (SELECT id FROM categories WHERE slug = 'cleaning-mops'), 24.99, true),
('Mop Refill Pads', 'mop-refill-pads', 'Pack of 5 microfiber mop refill pads', 
 (SELECT id FROM categories WHERE slug = 'cleaning-mops'), 15.99, true),
('Bag Organizer Set', 'bag-organizer-set', 'Set of 3 bag organizers for better storage', 
 (SELECT id FROM categories WHERE slug = 'accessories'), 19.99, true),
('Mop Bucket with Wringer', 'mop-bucket-wringer', 'Heavy-duty mop bucket with built-in wringer', 
 (SELECT id FROM categories WHERE slug = 'accessories'), 28.99, true);

-- Add more product variants
INSERT INTO product_variants (product_id, sku, attributes, retail_price, wholesale_price, stock_quantity, min_order_qty, is_active) VALUES
-- Canvas Shopping Bag variants
((SELECT id FROM products WHERE slug = 'canvas-shopping-bag'), 
 'BAG-002-BLACK', '{"size": "Medium", "color": "Black", "material": "Canvas"}', 
 12.99, 10.00, 150, NULL, true),
((SELECT id FROM products WHERE slug = 'canvas-shopping-bag'), 
 'BAG-002-BEIGE', '{"size": "Medium", "color": "Beige", "material": "Canvas"}', 
 12.99, 10.00, 120, NULL, true),
-- Jute Eco Bag variants
((SELECT id FROM products WHERE slug = 'jute-eco-bag'), 
 'BAG-003-NATURAL', '{"size": "Large", "color": "Natural", "material": "Jute"}', 
 9.99, 7.50, 200, NULL, true),
((SELECT id FROM products WHERE slug = 'jute-eco-bag'), 
 'BAG-003-BROWN', '{"size": "Large", "color": "Brown", "material": "Jute"}', 
 9.99, 7.50, 180, NULL, true),
-- Spin Mop System
((SELECT id FROM products WHERE slug = 'spin-mop-system'), 
 'MOP-002-COMPLETE', '{"size": "Standard", "type": "Spin Mop", "includes": "Bucket + Mop"}', 
 39.99, 30.00, 75, 5, true),
-- Flat Mop
((SELECT id FROM products WHERE slug = 'flat-mop-handle'), 
 'MOP-003-FLAT', '{"size": "Standard", "type": "Flat Mop", "handle": "Telescopic"}', 
 24.99, 18.00, 90, 10, true),
-- Mop Refill Pads
((SELECT id FROM products WHERE slug = 'mop-refill-pads'), 
 'MOP-PAD-001', '{"quantity": "5 pads", "material": "Microfiber", "compatibility": "Universal"}', 
 15.99, 12.00, 300, 20, true),
-- Bag Organizer Set
((SELECT id FROM products WHERE slug = 'bag-organizer-set'), 
 'ACC-001-SET', '{"quantity": "3 pieces", "material": "Polyester", "colors": "Assorted"}', 
 19.99, 15.00, 100, NULL, true),
-- Mop Bucket
((SELECT id FROM products WHERE slug = 'mop-bucket-wringer'), 
 'ACC-002-BUCKET', '{"size": "Large", "capacity": "20L", "features": "Built-in wringer"}', 
 28.99, 22.00, 60, 5, true);

-- Add price tiers for new variants
INSERT INTO price_tiers (product_variant_id, tier_name, min_qty, max_qty, unit_price, is_active) VALUES
-- Canvas bag bulk pricing
((SELECT id FROM product_variants WHERE sku = 'BAG-002-BLACK'), 'Bulk 10-49', 10, 49, 9.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-002-BLACK'), 'Bulk 50+', 50, NULL, 8.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-002-BEIGE'), 'Bulk 10-49', 10, 49, 9.00, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-002-BEIGE'), 'Bulk 50+', 50, NULL, 8.00, true),
-- Jute bag bulk pricing
((SELECT id FROM product_variants WHERE sku = 'BAG-003-NATURAL'), 'Bulk 20-99', 20, 99, 6.50, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-003-NATURAL'), 'Bulk 100+', 100, NULL, 5.50, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-003-BROWN'), 'Bulk 20-99', 20, 99, 6.50, true),
((SELECT id FROM product_variants WHERE sku = 'BAG-003-BROWN'), 'Bulk 100+', 100, NULL, 5.50, true),
-- Spin mop bulk pricing
((SELECT id FROM product_variants WHERE sku = 'MOP-002-COMPLETE'), 'Bulk 5-9', 5, 9, 27.00, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-002-COMPLETE'), 'Bulk 10+', 10, NULL, 25.00, true),
-- Flat mop bulk pricing
((SELECT id FROM product_variants WHERE sku = 'MOP-003-FLAT'), 'Bulk 10-24', 10, 24, 16.00, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-003-FLAT'), 'Bulk 25+', 25, NULL, 14.00, true),
-- Mop pads bulk pricing
((SELECT id FROM product_variants WHERE sku = 'MOP-PAD-001'), 'Bulk 20-49', 20, 49, 10.00, true),
((SELECT id FROM product_variants WHERE sku = 'MOP-PAD-001'), 'Bulk 50+', 50, NULL, 9.00, true);

-- Add more product images
INSERT INTO product_images (product_id, url, thumbnail_url, display_order, is_primary) VALUES
-- Canvas Shopping Bag images
((SELECT id FROM products WHERE slug = 'canvas-shopping-bag'), 
 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=800', 
 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=200', 1, true),
((SELECT id FROM products WHERE slug = 'canvas-shopping-bag'), 
 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=800', 
 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=200', 2, false),
-- Jute Eco Bag images
((SELECT id FROM products WHERE slug = 'jute-eco-bag'), 
 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800', 
 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=200', 1, true),
-- Spin Mop images
((SELECT id FROM products WHERE slug = 'spin-mop-system'), 
 'https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=800', 
 'https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=200', 1, true),
((SELECT id FROM products WHERE slug = 'spin-mop-system'), 
 'https://images.unsplash.com/photo-1628177142898-93e36e4e3a50?w=800', 
 'https://images.unsplash.com/photo-1628177142898-93e36e4e3a50?w=200', 2, false),
-- Flat Mop images
((SELECT id FROM products WHERE slug = 'flat-mop-handle'), 
 'https://images.unsplash.com/photo-1606811971618-4486c44f21e1?w=800', 
 'https://images.unsplash.com/photo-1606811971618-4486c44f21e1?w=200', 1, true);

-- Create sample carts for buyers
INSERT INTO carts (user_id, coupon_code, discount_amount) VALUES
((SELECT id FROM users WHERE email = 'buyer1@example.com'), NULL, NULL),
((SELECT id FROM users WHERE email = 'buyer2@example.com'), 'SAVE10', 5.00);

-- Add items to carts
INSERT INTO cart_items (cart_id, product_variant_id, qty, price) VALUES
-- Buyer1's cart
((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'buyer1@example.com')),
 (SELECT id FROM product_variants WHERE sku = 'BAG-001-BLUE'), 2, 15.99),
((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'buyer1@example.com')),
 (SELECT id FROM product_variants WHERE sku = 'MOP-001-STD'), 1, 29.99),
-- Buyer2's cart
((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'buyer2@example.com')),
 (SELECT id FROM product_variants WHERE sku = 'BAG-002-BLACK'), 3, 12.99),
((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'buyer2@example.com')),
 (SELECT id FROM product_variants WHERE sku = 'MOP-HEAD-001'), 5, 8.99);

-- Create sample orders
INSERT INTO orders (user_id, order_number, status, total_amount, subtotal, tax_amount, shipping_amount, discount_amount, shipping_address, payment_status, coupon_code, created_at) VALUES
-- Completed order from buyer1
((SELECT id FROM users WHERE email = 'buyer1@example.com'),
 'ORD-20240101-000001', 'DELIVERED', 67.97, 61.97, 6.20, 10.00, 0.00,
 '{"name": "John Buyer", "street": "123 Main St", "city": "New York", "state": "NY", "zipCode": "10001", "country": "USA", "phone": "+1234567892"}',
 'COMPLETED', NULL, CURRENT_TIMESTAMP - INTERVAL '5 days'),
-- Paid order from buyer2
((SELECT id FROM users WHERE email = 'buyer2@example.com'),
 'ORD-20240102-000002', 'PROCESSING', 78.87, 68.87, 6.89, 10.00, 5.00,
 '{"name": "Jane Customer", "street": "456 Oak Ave", "city": "Los Angeles", "state": "CA", "zipCode": "90001", "country": "USA", "phone": "+1234567893"}',
 'COMPLETED', 'SAVE10', CURRENT_TIMESTAMP - INTERVAL '2 days'),
-- Pending order from wholesaler1
((SELECT id FROM users WHERE email = 'wholesaler1@example.com'),
 'ORD-20240103-000003', 'PENDING', 783.75, 712.50, 71.25, 0.00, 0.00,
 '{"name": "ABC Wholesale Co", "street": "123 Business St", "city": "New York", "state": "NY", "zipCode": "10001", "country": "USA", "phone": "+1234567894"}',
 'PENDING', NULL, CURRENT_TIMESTAMP - INTERVAL '1 day');

-- Add order items
INSERT INTO order_items (order_id, product_variant_id, qty, unit_price, total_price) VALUES
-- Order 1 items
((SELECT id FROM orders WHERE order_number = 'ORD-20240101-000001'),
 (SELECT id FROM product_variants WHERE sku = 'BAG-001-BLUE'), 2, 15.99, 31.98),
((SELECT id FROM orders WHERE order_number = 'ORD-20240101-000001'),
 (SELECT id FROM product_variants WHERE sku = 'MOP-001-STD'), 1, 29.99, 29.99),
-- Order 2 items
((SELECT id FROM orders WHERE order_number = 'ORD-20240102-000002'),
 (SELECT id FROM product_variants WHERE sku = 'BAG-002-BLACK'), 3, 12.99, 38.97),
((SELECT id FROM orders WHERE order_number = 'ORD-20240102-000002'),
 (SELECT id FROM product_variants WHERE sku = 'MOP-HEAD-001'), 5, 8.99, 44.95),
-- Order 3 items (wholesale order - using bulk tier price $9.50 for 50+ units)
((SELECT id FROM orders WHERE order_number = 'ORD-20240103-000003'),
 (SELECT id FROM product_variants WHERE sku = 'BAG-001-BLUE'), 50, 9.50, 475.00),
((SELECT id FROM orders WHERE order_number = 'ORD-20240103-000003'),
 (SELECT id FROM product_variants WHERE sku = 'BAG-001-RED'), 25, 9.50, 237.50);

-- Create sample transactions
INSERT INTO transactions (order_id, provider, provider_tx_id, amount, status, raw_response, created_at) VALUES
-- Completed transaction for order 1
((SELECT id FROM orders WHERE order_number = 'ORD-20240101-000001'),
 'STRIPE', 'pi_1234567890abcdef', 67.97, 'SUCCESS',
 '{"id": "pi_1234567890abcdef", "status": "succeeded", "amount": 6797, "currency": "usd"}',
 CURRENT_TIMESTAMP - INTERVAL '5 days'),
-- Completed transaction for order 2
((SELECT id FROM orders WHERE order_number = 'ORD-20240102-000002'),
 'STRIPE', 'pi_abcdef1234567890', 78.87, 'SUCCESS',
 '{"id": "pi_abcdef1234567890", "status": "succeeded", "amount": 7887, "currency": "usd"}',
 CURRENT_TIMESTAMP - INTERVAL '2 days');

-- Create sample notifications
-- Note: Using hardcoded IDs in JSON payload for simplicity. In production, these would be generated dynamically.
INSERT INTO notifications (user_id, type, title, message, payload, read, created_at) VALUES
-- Admin notifications
((SELECT id FROM users WHERE email = 'admin@example.com'),
 'NEW_ORDER', 'New Order Received', 'Order ORD-20240103-000003 has been placed by ABC Wholesale Co',
 '{"orderNumber": "ORD-20240103-000003", "amount": 783.75}',
 false, CURRENT_TIMESTAMP - INTERVAL '1 day'),
((SELECT id FROM users WHERE email = 'admin@example.com'),
 'LOW_STOCK', 'Low Stock Alert', 'Product variant BAG-001-RED is running low (85 units remaining)',
 '{"sku": "BAG-001-RED", "currentStock": 85}',
 false, CURRENT_TIMESTAMP - INTERVAL '3 days'),
-- Buyer notifications
((SELECT id FROM users WHERE email = 'buyer1@example.com'),
 'ORDER_SHIPPED', 'Order Shipped', 'Your order ORD-20240101-000001 has been shipped',
 '{"orderNumber": "ORD-20240101-000001"}',
 true, CURRENT_TIMESTAMP - INTERVAL '4 days'),
((SELECT id FROM users WHERE email = 'buyer1@example.com'),
 'ORDER_DELIVERED', 'Order Delivered', 'Your order ORD-20240101-000001 has been delivered',
 '{"orderNumber": "ORD-20240101-000001"}',
 true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
((SELECT id FROM users WHERE email = 'buyer2@example.com'),
 'PAYMENT_RECEIVED', 'Payment Received', 'Payment for order ORD-20240102-000002 has been received',
 '{"orderNumber": "ORD-20240102-000002", "amount": 78.87}',
 true, CURRENT_TIMESTAMP - INTERVAL '2 days');

-- Create sample audit logs
INSERT INTO audit_logs (user_id, entity, entity_id, action, data, description, ip_address, created_at) VALUES
((SELECT id FROM users WHERE email = 'admin@example.com'),
 'Product', (SELECT id FROM products WHERE slug = 'premium-cotton-tote-bag'),
 'CREATE', '{"name": "Premium Cotton Tote Bag", "price": 15.99}',
 'Product created', '192.168.1.100', CURRENT_TIMESTAMP - INTERVAL '10 days'),
((SELECT id FROM users WHERE email = 'seller@example.com'),
 'Product', (SELECT id FROM products WHERE slug = 'canvas-shopping-bag'),
 'UPDATE', '{"price": {"old": 11.99, "new": 12.99}}',
 'Product price updated', '192.168.1.101', CURRENT_TIMESTAMP - INTERVAL '7 days'),
((SELECT id FROM users WHERE email = 'admin@example.com'),
 'User', (SELECT id FROM users WHERE email = 'wholesaler1@example.com'),
 'APPROVE', '{"role": "WHOLESALER", "businessName": "ABC Wholesale Co"}',
 'Wholesaler account approved', '192.168.1.100', CURRENT_TIMESTAMP - INTERVAL '8 days'),
((SELECT id FROM users WHERE email = 'buyer1@example.com'),
 'Order', (SELECT id FROM orders WHERE order_number = 'ORD-20240101-000001'),
 'CREATE', '{"orderNumber": "ORD-20240101-000001", "totalAmount": 67.97}',
 'Order placed', '192.168.1.102', CURRENT_TIMESTAMP - INTERVAL '5 days');


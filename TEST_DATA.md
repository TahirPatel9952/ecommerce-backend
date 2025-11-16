# Test Data Summary

This document provides a quick reference for all test data created by the seed script.

## Test Users

All users have the password: **`password123`**

### Admin
- **Email**: `admin@example.com`
- **Password**: `password123`
- **Role**: ADMIN
- **Status**: Approved, Active

### Seller/Manufacturer
- **Email**: `seller@example.com`
- **Password**: `password123`
- **Role**: SELLER
- **Status**: Approved, Active

### Buyers (Retail Customers)
1. **Email**: `buyer1@example.com`
   - **Name**: John Buyer
   - **Password**: `password123`
   - **Role**: BUYER
   - **Status**: Approved, Active
   - **Has Cart**: Yes (2 items)
   - **Has Orders**: Yes (1 completed order)

2. **Email**: `buyer2@example.com`
   - **Name**: Jane Customer
   - **Password**: `password123`
   - **Role**: BUYER
   - **Status**: Approved, Active
   - **Has Cart**: Yes (2 items with coupon)
   - **Has Orders**: Yes (1 processing order)

### Wholesalers (B2B)
1. **Email**: `wholesaler1@example.com`
   - **Name**: ABC Wholesale Co
   - **Password**: `password123`
   - **Role**: WHOLESALER
   - **Status**: Approved, Active
   - **Business Info**: Complete with GST, tax ID, address
   - **Has Orders**: Yes (1 pending bulk order)

2. **Email**: `wholesaler2@example.com`
   - **Name**: XYZ Distributors
   - **Password**: `password123`
   - **Role**: WHOLESALER
   - **Status**: Pending Approval (for testing approval workflow)
   - **Business Info**: Complete with GST, tax ID, address

## Products

### Categories
1. **Bags** (slug: `bags`)
2. **Cleaning Mops** (slug: `cleaning-mops`)
3. **Accessories** (slug: `accessories`)

### Product List

#### Bags Category
1. **Premium Cotton Tote Bag** (slug: `premium-cotton-tote-bag`)
   - Base Price: $15.99
   - Variants:
     - BAG-001-BLUE (Blue, Large, Cotton) - Stock: 100, Retail: $15.99, Wholesale: $12.00
     - BAG-001-RED (Red, Large, Cotton) - Stock: 85, Retail: $15.99, Wholesale: $12.00
     - BAG-001-GREEN (Green, Large, Cotton) - Stock: 120, Retail: $15.99, Wholesale: $12.00
   - Price Tiers: 10-49 units: $11.00, 50+ units: $9.50

2. **Canvas Shopping Bag** (slug: `canvas-shopping-bag`)
   - Base Price: $12.99
   - Variants:
     - BAG-002-BLACK (Black, Medium, Canvas) - Stock: 150, Retail: $12.99, Wholesale: $10.00
     - BAG-002-BEIGE (Beige, Medium, Canvas) - Stock: 120, Retail: $12.99, Wholesale: $10.00
   - Price Tiers: 10-49 units: $9.00, 50+ units: $8.00

3. **Jute Eco Bag** (slug: `jute-eco-bag`)
   - Base Price: $9.99
   - Variants:
     - BAG-003-NATURAL (Natural, Large, Jute) - Stock: 200, Retail: $9.99, Wholesale: $7.50
     - BAG-003-BROWN (Brown, Large, Jute) - Stock: 180, Retail: $9.99, Wholesale: $7.50
   - Price Tiers: 20-99 units: $6.50, 100+ units: $5.50

#### Cleaning Mops Category
1. **Heavy Duty Cleaning Mop** (slug: `heavy-duty-cleaning-mop`)
   - Base Price: $29.99
   - Variant: MOP-001-STD (Standard, Heavy Duty) - Stock: 50, Retail: $29.99, Wholesale: $22.00, Min Order: 10
   - Price Tiers: 10-24 units: $20.00, 25+ units: $18.00

2. **Microfiber Mop Head** (slug: `microfiber-mop-head`)
   - Base Price: $8.99
   - Variant: MOP-HEAD-001 (Standard, Microfiber) - Stock: 200, Retail: $8.99, Wholesale: $6.00, Min Order: 20
   - Price Tiers: 20-49 units: $5.50, 50+ units: $5.00

3. **Spin Mop System** (slug: `spin-mop-system`)
   - Base Price: $39.99
   - Variant: MOP-002-COMPLETE (Standard, includes Bucket + Mop) - Stock: 75, Retail: $39.99, Wholesale: $30.00, Min Order: 5
   - Price Tiers: 5-9 units: $27.00, 10+ units: $25.00

4. **Flat Mop with Handle** (slug: `flat-mop-handle`)
   - Base Price: $24.99
   - Variant: MOP-003-FLAT (Standard, Telescopic handle) - Stock: 90, Retail: $24.99, Wholesale: $18.00, Min Order: 10
   - Price Tiers: 10-24 units: $16.00, 25+ units: $14.00

5. **Mop Refill Pads** (slug: `mop-refill-pads`)
   - Base Price: $15.99
   - Variant: MOP-PAD-001 (5 pads, Microfiber, Universal) - Stock: 300, Retail: $15.99, Wholesale: $12.00, Min Order: 20
   - Price Tiers: 20-49 units: $10.00, 50+ units: $9.00

#### Accessories Category
1. **Bag Organizer Set** (slug: `bag-organizer-set`)
   - Base Price: $19.99
   - Variant: ACC-001-SET (3 pieces, Polyester, Assorted colors) - Stock: 100, Retail: $19.99, Wholesale: $15.00

2. **Mop Bucket with Wringer** (slug: `mop-bucket-wringer`)
   - Base Price: $28.99
   - Variant: ACC-002-BUCKET (Large, 20L, Built-in wringer) - Stock: 60, Retail: $28.99, Wholesale: $22.00, Min Order: 5

## Sample Carts

### Buyer1's Cart
- Items:
  - BAG-001-BLUE x 2 @ $15.99 each
  - MOP-001-STD x 1 @ $29.99
- Subtotal: $61.97
- No coupon

### Buyer2's Cart
- Items:
  - BAG-002-BLACK x 3 @ $12.99 each
  - MOP-HEAD-001 x 5 @ $8.99 each
- Subtotal: $83.87
- Coupon: SAVE10
- Discount: $5.00

## Sample Orders

### Order 1: ORD-20240101-000001
- **User**: buyer1@example.com
- **Status**: DELIVERED
- **Payment Status**: COMPLETED
- **Items**:
  - BAG-001-BLUE x 2 @ $15.99 = $31.98
  - MOP-001-STD x 1 @ $29.99 = $29.99
- **Subtotal**: $61.97
- **Tax**: $6.20 (10%)
- **Shipping**: $10.00
- **Total**: $67.97
- **Created**: 5 days ago

### Order 2: ORD-20240102-000002
- **User**: buyer2@example.com
- **Status**: PROCESSING
- **Payment Status**: COMPLETED
- **Items**:
  - BAG-002-BLACK x 3 @ $12.99 = $38.97
  - MOP-HEAD-001 x 5 @ $8.99 = $44.95
- **Subtotal**: $83.87
- **Tax**: $6.89 (10%)
- **Shipping**: $10.00
- **Discount**: $5.00 (SAVE10 coupon)
- **Total**: $78.87
- **Created**: 2 days ago

### Order 3: ORD-20240103-000003 (Wholesale)
- **User**: wholesaler1@example.com
- **Status**: PENDING
- **Payment Status**: PENDING
- **Items** (using wholesale bulk pricing):
  - BAG-001-BLUE x 50 @ $9.50 = $475.00
  - BAG-001-RED x 25 @ $9.50 = $237.50
- **Subtotal**: $712.50
- **Tax**: $71.25 (10%)
- **Shipping**: $0.00 (free shipping for bulk)
- **Total**: $783.75
- **Created**: 1 day ago

## Sample Transactions

1. **Transaction for Order 1**
   - Provider: STRIPE
   - Transaction ID: `pi_1234567890abcdef`
   - Amount: $67.97
   - Status: SUCCESS
   - Created: 5 days ago

2. **Transaction for Order 2**
   - Provider: STRIPE
   - Transaction ID: `pi_abcdef1234567890`
   - Amount: $78.87
   - Status: SUCCESS
   - Created: 2 days ago

## Sample Notifications

### Admin Notifications
1. **New Order** (Unread)
   - Order: ORD-20240103-000003
   - Amount: $783.75
   - Created: 1 day ago

2. **Low Stock Alert** (Unread)
   - Product: BAG-001-RED
   - Current Stock: 85 units
   - Created: 3 days ago

### Buyer Notifications
1. **Order Shipped** (Read) - buyer1@example.com
   - Order: ORD-20240101-000001
   - Created: 4 days ago

2. **Order Delivered** (Read) - buyer1@example.com
   - Order: ORD-20240101-000001
   - Created: 2 days ago

3. **Payment Received** (Read) - buyer2@example.com
   - Order: ORD-20240102-000002
   - Amount: $78.87
   - Created: 2 days ago

## Sample Audit Logs

1. **Product Created** - Admin
   - Product: Premium Cotton Tote Bag
   - Created: 10 days ago

2. **Product Updated** - Seller
   - Product: Canvas Shopping Bag
   - Price changed from $11.99 to $12.99
   - Created: 7 days ago

3. **User Approved** - Admin
   - User: ABC Wholesale Co (wholesaler1@example.com)
   - Created: 8 days ago

4. **Order Created** - Buyer1
   - Order: ORD-20240101-000001
   - Total: $67.97
   - Created: 5 days ago

## Testing Scenarios

### Test Login
- Use any of the test user emails with password `password123`
- Try different roles to test role-based access

### Test Wholesale Pricing
- Login as `wholesaler1@example.com`
- Add 50+ units of BAG-001-BLUE to cart
- Verify price shows $9.50 per unit (bulk tier pricing)

### Test Cart
- Login as `buyer1@example.com` or `buyer2@example.com`
- View cart - should have pre-populated items
- Test adding/removing items

### Test Orders
- View order history for buyers
- Test order details endpoint with order numbers
- Test admin order management

### Test Notifications
- Login as `admin@example.com` - should see 2 unread notifications
- Login as `buyer1@example.com` - should see 2 read notifications
- Test notification read/unread status

### Test Wholesaler Approval
- Login as `admin@example.com`
- View pending wholesaler: `wholesaler2@example.com`
- Test approval workflow

## Notes

- All prices are in USD
- Tax rate is set to 10% (can be configured)
- Shipping is $10.00 for retail orders, free for bulk wholesale orders
- Password hash is BCrypt for `password123`
- All timestamps use relative dates (INTERVAL) for testing
- Product images use Unsplash placeholder URLs


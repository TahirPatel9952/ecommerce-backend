# How to Disable Flyway

## ⚠️ Warning

**Not recommended** - Flyway is a best practice for database management. However, if you want to disable it for development, here's how:

## Option 1: Disable Flyway Completely

### Step 1: Update application.properties

```properties
# Disable Flyway
spring.flyway.enabled=false

# Use Hibernate to auto-create tables
spring.jpa.hibernate.ddl-auto=update
# OR for fresh start each time:
# spring.jpa.hibernate.ddl-auto=create-drop
```

### Step 2: Remove Flyway Dependencies (Optional)

From `pom.xml`, you can remove or comment out:
```xml
<!-- Flyway for migrations -->
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-core</artifactId>
</dependency>
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-database-postgresql</artifactId>
    <version>10.7.1</version>
</dependency>
```

### Step 3: What You Need to Do

1. **Manually create the database** (if not exists):
   ```sql
   CREATE DATABASE ecommerce_db;
   ```

2. **Hibernate will create tables automatically** based on your entities
   - Tables will be created from `@Entity` classes
   - No control over exact SQL structure
   - Changes to entities will auto-update tables

3. **Seed data** - You'll need to:
   - Create a `@PostConstruct` method in a service
   - Or use `data.sql` file in `src/main/resources/`
   - Or manually insert data

## Option 2: Keep Flyway but Disable Validation

If you want to keep Flyway but avoid checksum errors:

```properties
# Keep Flyway enabled
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
spring.flyway.baseline-on-migrate=true

# Disable validation (allows modified migrations)
spring.flyway.validate-on-migrate=false
```

**Warning**: This can lead to schema inconsistencies if migrations are modified.

## Comparison

| Feature | With Flyway | Without Flyway (Hibernate Auto-DDL) |
|---------|-------------|-------------------------------------|
| Version Control | ✅ Yes (SQL files) | ❌ No |
| Track Changes | ✅ Yes | ❌ No |
| Production Safe | ✅ Yes | ⚠️ Risky |
| Team Consistency | ✅ Yes | ❌ No |
| Rollback Support | ✅ Yes | ❌ No |
| Manual Control | ✅ Full SQL control | ❌ Hibernate decides |
| Seed Data | ✅ Separate file | ⚠️ Need data.sql or code |

## Recommendation

**Keep Flyway enabled** - It's worth the small learning curve. The checksum error you're seeing is actually protecting you from schema corruption.

For development, just drop and recreate the database when you modify migrations:
```sql
DROP DATABASE ecommerce_db;
CREATE DATABASE ecommerce_db;
```

This is the cleanest approach and ensures everything stays in sync.


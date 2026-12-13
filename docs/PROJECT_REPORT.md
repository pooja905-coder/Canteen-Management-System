# Canteen Management System: Project Report

## Abstract
A web application that replaces manual queues and paper tokens in a college canteen. Students browse the menu, fill a cart and place orders online. The administrator manages food and categories, processes orders and views statistics. It is built with Spring Boot, Thymeleaf and PostgreSQL.

## Objectives
- Reduce waiting time and billing mistakes.
- Keep the menu and availability up to date.
- Keep a permanent order history.
- Protect accounts with BCrypt and role-based access.

## Modules
1. **Authentication:** student registration; login for admin and students.
2. **Menu:** search by name and filter by category.
3. **Food and category management:** add, view, edit and delete.
4. **Cart:** add, change quantity, remove, total.
5. **Orders:** place, history, status (Placed, Preparing, Ready, Completed, Cancelled).
6. **Dashboard:** orders, active orders, items, students, completed sales.

Payment is collected at the counter.

## System architecture
    Browser (Thymeleaf, Bootstrap, JavaScript)
          | HTTPS
    Spring Security -> Controller -> Service -> Repository (JPA/Hibernate)
                                                   |
                                             Neon PostgreSQL

## Database design
| Table | Main columns |
|---|---|
| users | id PK, name, email unique, password, role |
| categories | id PK, name unique |
| foods | id PK, category_id FK, name, price, icon, description, available, deleted |
| cart_items | id PK, user_id FK, food_id FK, quantity; unique (user, food) |
| orders | id PK, user_id FK, created_at, status, total |
| order_items | id PK, order_id FK, food_id FK, food_name, price, quantity |

Relationships: category 1-N foods; user 1-N cart_items and orders; order 1-N order_items; food 1-N cart_items and order_items.
Deleted food is only hidden, and order lines copy name and price, so old bills stay correct.

## Testing (manual; record your own results)
| # | Test | Expected result | Result |
|---|---|---|---|
| 1 | Register a new student | Account created | |
| 2 | Register the same email | Error shown | |
| 3 | Wrong password | Login rejected | |
| 4 | Student opens `/admin` | Access denied (403) | |
| 5 | Admin adds, edits, deletes food | Menu updates | |
| 6 | Delete a category that has items | Blocked with message | |
| 7 | Search and filter | Matching items only | |
| 8 | Change cart quantity | Total recalculated | |
| 9 | Place order | Cart empties; order in history | |
| 10 | Admin sets Ready | Student sees Ready after refresh | |
| 11 | Complete an order | Completed sales increase | |

## Conclusion
The system covers the daily ordering cycle of a canteen using a simple layered design. Future work: online payment, live status updates, food images and sales reports.

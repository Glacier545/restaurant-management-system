# Restaurant Management System
**Purpose:** A Java Swing desktop app that lets a restaurant take orders, track their preparation status, and review daily sales reports. Built as a school project to demonstrate OOP, MVC-style separation, and Swing GUI development.

## Features
- Menu grid of 11 hardcoded dishes with photos (`models.MenuData`); click a card to add it to the draft order
- Draft order panel: adjust quantity, remove items, customer name (defaults to *Walk-in*), table picker, confirmation dialog, then **Send Order** (IDs `ORD-001`, `ORD-002`, ...)
- Active orders in a table; advance status via dropdown, with warnings on invalid transitions (a paid order leaves the list)
- Tables tab: add, update capacity, mark occupied/available, delete; refuses to delete a table with an active order, and re-derives statuses from active orders on every refresh
- Daily report: one row per date with orders, newest first — items sold, total orders, total sales, best seller + photo (cancelled orders excluded)
- Status flow: `PENDING -> PREPARING -> READY -> SERVED -> PAID` (`CANCELLED` only from `PENDING`/`PREPARING`; `PAID`/`CANCELLED` are terminal)

## Sample Workflow
1. **Dashboard** tab: add items, leave the customer as *Walk-in* or type a name, pick a table, click **Send Order**.
2. **Orders** tab: the new order appears as *Pending*.
3. Select it, choose *Paid*, click **Update** -> warning "Cannot change Pending to Paid".
4. Choose *Preparing* -> **Update**; repeat through *Ready*, *Served*, *Paid*. The order then disappears (no longer active).
5. **Tables** tab: that table frees up after a refresh (status is derived from active orders).
6. **Reports** tab: the date row shows items sold, orders, total sales, best seller and photo. Use **Refresh** to reload after new orders.

> Note: data is in memory only and resets when the app closes. Tables 1–8 are seeded at startup.

## Folder Structure
```
src/main/java/
├── gui/          Swing screens (MainFrame, Dashboard, OrdersPanel, SalesReportPanel, ManageTablePanel),
│                 table models, FoodCard/FoodGridPanel/OrderRow/ImageLoader; .form files = NetBeans GUI Builder
├── models/       Food, Order, OrderItem, OrderStatus, Table, TableStatus, summaries, MenuData
├── services/     RestaurantService, MenuManager, TableManager
├── exceptions/   Domain exceptions (all extend InvalidInputException)
└── tests/        SummaryTest, TableManagerTest (manual main() demos, under src/main)
src/main/resources/images/   Food photos
```

## Class Overview
| Class | Role |
|---|---|
| `gui.MainFrame` | App window; CardLayout with Dashboard / Orders / Reports / Tables nav buttons; owns the shared services and seeds tables 1–8 |
| `gui.Dashboard` | Menu grid + draft-order panel; sends orders through an `onOrderSent` listener |
| `gui.OrdersPanel`, `OrderTableModel` | Active orders table + status update |
| `gui.SalesReportPanel`, `ReportTableModel` | Per-date report table with Refresh |
| `gui.ManageTablePanel` | Table screen: add, update capacity, mark occupied/available, delete (wired in as the Tables tab) |
| `gui.FoodCard`, `FoodGridPanel`, `OrderRow`, `ImageLoader` | Menu/order UI building blocks |
| `models.Order`, `OrderItem`, `Food` | Order data |
| `models.OrderStatus` | Status enum and `canTransitionTo` transition rules |
| `models.Table`, `TableStatus` | Table number, capacity, availability; `occupy()` / `release()`; `AVAILABLE` / `OCCUPIED` |
| `models.DailySalesSummary`, `DailyOrderSummary` | Per-date totals and best seller |
| `models.MenuData` | Hardcoded menu — the GUI's only menu source |
| `services.RestaurantService` | In-memory order storage, status changes, reports; `createOrder()` uses UUIDs, but the GUI builds its own `ORD-nnn` orders |
| `services.MenuManager` | Menu CRUD/search — not used by the GUI yet |
| `services.TableManager` | Table registry: add/update/delete, set status, `syncStatusesFromOrders()`; refuses to delete a table with an active order |
| `exceptions.*` | `InvalidInputException` base plus `DuplicateOrderException`, `EntityInUseException`, `TableUnavailableException` |
| `tests.*` | `SummaryTest`, `TableManagerTest` — manual `main()` demos; no JUnit annotations, and they sit under `src/main` so surefire won't run them |

## Compile and Run
Requires JDK 17 and Maven (dependencies: FlatLaf 3.5.4; JUnit 5 declared for future tests).

```bash
mvn clean package
mvn compile exec:java -Dexec.mainClass=gui.MainFrame
```

In NetBeans: open the project, right-click `src/main/java/gui/MainFrame.java` -> **Run File** (`Shift+F6`). Or set **Project Properties -> Run -> Main Class** to `gui.MainFrame` and press `F6`. `ManageTablePanel` also has its own `main()` for a standalone preview.

The `pom.xml` has no `mainClass`/manifest config, so `java -jar` won't launch it — use the Maven exec command or the IDE.

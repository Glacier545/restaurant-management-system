# Restaurant Management System
**Purpose:** A Java Swing desktop app that lets a restaurant take orders, track their preparation status, and review daily sales reports. Built as a school project to demonstrate OOP, MVC-style separation, and Swing GUI development.

## Features
- Menu with photos; add/remove items and send orders to a table
- Active orders in a table; advance status via dropdown, with warnings on invalid transitions
- Daily report per date: items sold, total orders, total sales, best seller + photo
- Status flow: `PENDING -> PREPARING -> READY -> SERVED -> PAID` (`CANCELLED` only from `PENDING`/`PREPARING`)

## Folder Structure
```
src/main/java/
├── gui/          Swing screens, card panels, and table models
├── models/       Food, Order, OrderItem, OrderStatus, Table, TableStatus, summaries, MenuData
├── services/     RestaurantService, MenuManager, TableManager
├── exceptions/   Domain exceptions
└── tests/        SummaryTest, TableManagerTest (manual demo mains)
src/main/resources/images/   Food photos
```

## Class Overview
| Class | Role |
|---|---|
| `gui.MainFrame` | App window; CardLayout with Dashboard / Orders / Reports / Tables nav buttons (Tables is still a placeholder) |
| `gui.Dashboard` | Menu grid + current-order panel; sends orders |
| `gui.OrdersPanel`, `OrderTableModel` | Active orders table + status update |
| `gui.SalesReportPanel`, `ReportTableModel` | Daily report table |
| `gui.ManageTablePanel` | Table screen: add, update capacity, mark occupied/available, delete (standalone — not wired into `MainFrame` yet) |
| `gui.FoodCard`, `FoodGridPanel`, `OrderRow`, `ImageLoader` | Menu/order UI building blocks |
| `models.Order`, `OrderItem`, `Food` | Order data |
| `models.OrderStatus` | Status enum and transition rules |
| `models.Table` | Table number, capacity, availability; `occupy()` / `release()` |
| `models.TableStatus` | `AVAILABLE` / `OCCUPIED` enum |
| `models.DailySalesSummary`, `DailyOrderSummary` | Per-date totals and best seller |
| `models.MenuData` | Hardcoded menu |
| `services.RestaurantService` | In-memory order storage, status changes, reports |
| `services.MenuManager` | Menu CRUD/search |
| `services.TableManager` | Table registry: add/update/delete, set status; refuses to delete a table with an active order |
| `exceptions.*` | `InvalidInputException` base plus `DuplicateOrderException`, `EntityInUseException`, `TableUnavailableException` |
| `tests.*` | `SummaryTest`, `TableManagerTest` — manual `main()` demos |

## Compile and Run
Requires JDK 17 and Maven.

```bash
mvn clean package
```

In NetBeans: open the project, right-click `src/main/java/gui/MainFrame.java` -> **Run File** (`Shift+F6`). Or set **Project Properties -> Run -> Main Class** to `gui.MainFrame` and press `F6`.

## Sample Workflow
1. **Order** tab: add items, enter customer, pick a table, click **Send Order**.
2. **Orders** tab: the new order appears as *Pending*.
3. Select it, choose *Paid*, click **Update** -> warning "invalid transition".
4. Choose *Preparing* -> **Update**; repeat through *Ready*, *Served*, *Paid*.
5. **Reports** tab: the date row shows items sold, orders, total sales, best seller and photo.
6. Use **Refresh** to reload after new orders.

> Note: data is in memory only and resets when the app closes.

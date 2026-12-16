package services;

import models.Food;
import models.MenuData;
import models.Order;
import models.OrderStatus;

import java.time.LocalDate;
import java.util.List;

/** Demo orders so Orders/Reports look populated on startup. */
public final class SampleData {

    private SampleData() {}

    public static void seedOrders(RestaurantService service) {
        LocalDate today = LocalDate.now();

        // ---- 6 days ago ----
        seedOrder(service, 1, "Ana Reyes", 1, today.minusDays(6), OrderStatus.PAID, 0, 2, 8, 2);
        seedOrder(service, 2, "Ben Cruz", 4, today.minusDays(6), OrderStatus.PAID, 2, 1, 7, 1, 9, 1);
        seedOrder(service, 3, "Carla Diaz", 2, today.minusDays(6), OrderStatus.PAID, 3, 1, 4, 1, 10, 2);
        seedOrder(service, 4, "Dan Lim", 6, today.minusDays(6), OrderStatus.PAID, 1, 2, 5, 1, 8, 2);
        seedOrder(service, 5, "Eva Santos", 7, today.minusDays(6), OrderStatus.CANCELLED, 0, 1, 6, 1);
        seedOrder(service, 6, "Fran Uy", 8, today.minusDays(6), OrderStatus.PAID, 5, 1, 6, 2, 9, 2, 7, 1);

        // ---- 5 days ago ----
        seedOrder(service, 7, "Gina Tan", 3, today.minusDays(5), OrderStatus.PAID, 0, 1, 1, 1, 8, 2);
        seedOrder(service, 8, "Hugo Lim", 5, today.minusDays(5), OrderStatus.PAID, 2, 2, 9, 2);
        seedOrder(service, 9, "Ivy Chan", 1, today.minusDays(5), OrderStatus.PAID, 3, 2, 4, 1, 10, 1);
        seedOrder(service, 10, "Jon Sy", 4, today.minusDays(5), OrderStatus.PAID, 6, 2, 7, 1, 9, 2);
        seedOrder(service, 11, "Kim Go", 2, today.minusDays(5), OrderStatus.PAID, 5, 3, 9, 3);
        seedOrder(service, 12, "Leo Tan", 6, today.minusDays(5), OrderStatus.CANCELLED, 1, 1);
        seedOrder(service, 13, "Mia Uy", 8, today.minusDays(5), OrderStatus.PAID, 0, 3, 6, 1, 8, 3);

        // ---- 4 days ago ----
        seedOrder(service, 14, "Nena Cruz", 1, today.minusDays(4), OrderStatus.PAID, 2, 1, 4, 1, 9, 2);
        seedOrder(service, 15, "Omar Lim", 3, today.minusDays(4), OrderStatus.PAID, 1, 2, 7, 2, 10, 2);
        seedOrder(service, 16, "Paul Tan", 5, today.minusDays(4), OrderStatus.PAID, 3, 1, 0, 1, 8, 2);
        seedOrder(service, 17, "Queenie Lim", 7, today.minusDays(4), OrderStatus.PAID, 5, 2, 6, 1, 9, 1);
        seedOrder(service, 18, "Rico Go", 2, today.minusDays(4), OrderStatus.PAID, 0, 1, 7, 1, 8, 1);
        seedOrder(service, 19, "Sam Uy", 4, today.minusDays(4), OrderStatus.CANCELLED, 4, 2, 9, 2);
        seedOrder(service, 20, "Tina Cho", 6, today.minusDays(4), OrderStatus.PAID, 2, 2, 10, 2);

        // ---- 3 days ago ----
        seedOrder(service, 21, "Ugo Reyes", 4, today.minusDays(3), OrderStatus.PAID, 0, 1, 1, 1, 2, 1, 8, 3);
        seedOrder(service, 22, "Vera Lim", 2, today.minusDays(3), OrderStatus.PAID, 3, 1, 5, 1, 9, 2);
        seedOrder(service, 23, "Wil Tan", 1, today.minusDays(3), OrderStatus.PAID, 6, 3, 7, 2, 9, 3);
        seedOrder(service, 24, "Xy Go", 6, today.minusDays(3), OrderStatus.PAID, 4, 2, 10, 2);
        seedOrder(service, 25, "Yuri Tan", 8, today.minusDays(3), OrderStatus.PAID, 0, 2, 7, 2);
        seedOrder(service, 26, "Zia Lim", 5, today.minusDays(3), OrderStatus.CANCELLED, 1, 1, 8, 1);
        seedOrder(service, 27, "Aries Cruz", 3, today.minusDays(3), OrderStatus.PAID, 2, 1, 5, 2, 6, 1, 9, 2);

        // ---- 2 days ago ----
        seedOrder(service, 28, "Bea Lim", 7, today.minusDays(2), OrderStatus.PAID, 3, 2, 0, 1, 10, 3);
        seedOrder(service, 29, "Carl Uy", 1, today.minusDays(2), OrderStatus.PAID, 1, 1, 8, 2);
        seedOrder(service, 30, "Dina Go", 4, today.minusDays(2), OrderStatus.PAID, 5, 1, 7, 2, 9, 2);
        seedOrder(service, 31, "Eli Tan", 2, today.minusDays(2), OrderStatus.PAID, 2, 1, 4, 1, 6, 1);
        seedOrder(service, 32, "Faye Lim", 6, today.minusDays(2), OrderStatus.PAID, 0, 2, 9, 4);
        seedOrder(service, 33, "Glen Sy", 5, today.minusDays(2), OrderStatus.PAID, 3, 1, 10, 2);
        seedOrder(service, 34, "Hana Uy", 8, today.minusDays(2), OrderStatus.CANCELLED, 7, 1);

        // ---- yesterday ----
        seedOrder(service, 35, "Ian Lim", 1, today.minusDays(1), OrderStatus.PAID, 0, 1, 2, 1, 8, 2);
        seedOrder(service, 36, "Joy Tan", 3, today.minusDays(1), OrderStatus.PAID, 5, 2, 6, 1, 9, 3);
        seedOrder(service, 37, "Karl Go", 4, today.minusDays(1), OrderStatus.PAID, 1, 2, 4, 1, 3, 1, 10, 2);
        seedOrder(service, 38, "Liza Cruz", 2, today.minusDays(1), OrderStatus.PAID, 7, 2, 6, 2, 9, 2);
        seedOrder(service, 39, "Marc Uy", 6, today.minusDays(1), OrderStatus.PAID, 2, 1, 8, 1);
        seedOrder(service, 40, "Nina Lim", 7, today.minusDays(1), OrderStatus.PAID, 0, 3, 5, 1, 10, 3);
        seedOrder(service, 41, "Owen Tan", 5, today.minusDays(1), OrderStatus.CANCELLED, 6, 1, 9, 1);

        // ---- today: paid + cancelled history ----
        seedOrder(service, 42, "Pia Lim", 3, today, OrderStatus.PAID, 0, 1, 7, 1, 9, 1);
        seedOrder(service, 43, "Quin Tan", 8, today, OrderStatus.PAID, 1, 1, 8, 2);
        seedOrder(service, 44, "Ray Go", 7, today, OrderStatus.CANCELLED, 5, 1);
        seedOrder(service, 49, "Wes Lim", 2, today, OrderStatus.PAID, 4, 1, 8, 1);

        // ---- today: active orders (occupy their tables) ----
        seedOrder(service, 45, "Sofi Cruz", 1, today, OrderStatus.PENDING, 2, 1, 8, 1);
        seedOrder(service, 46, "Tom Lim", 4, today, OrderStatus.PREPARING, 0, 2, 7, 1, 9, 2);
        seedOrder(service, 47, "Uly Tan", 5, today, OrderStatus.READY, 3, 1, 10, 1);
        seedOrder(service, 48, "Viv Uy", 6, today, OrderStatus.SERVED, 5, 1, 6, 1, 9, 1);
    }

    // trailing ints are (menu index, qty) pairs
    private static void seedOrder(RestaurantService service, int n, String customer,
                                  int table, LocalDate date, OrderStatus target,
                                  int... items) {
        List<Food> menu = MenuData.getMenu();
        Order o = new Order(String.format("SEED-%03d", n), customer, table, date);

        for(int i = 0; i < items.length; i += 2) {
            o.addItem(menu.get(items[i]), items[i + 1]);
        }

        advanceTo(o, target);
        service.addOrder(o);
    }

    private static void advanceTo(Order o, OrderStatus target) {
        if(target == OrderStatus.PENDING) return;

        if(target == OrderStatus.CANCELLED) {
            o.setPreparationStatus(OrderStatus.CANCELLED); // valid from PENDING
            return;
        }

        // walk the real chain: PREPARING -> READY -> SERVED -> PAID
        for(OrderStatus next : OrderStatus.values()) {
            if(next == OrderStatus.PENDING || next == OrderStatus.CANCELLED) continue;
            if(!o.setPreparationStatus(next)) break;
            if(next == target) break;
        }
    }
}

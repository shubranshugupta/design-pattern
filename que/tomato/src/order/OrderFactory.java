package order;

import java.time.LocalDateTime;

import user.User;

public interface OrderFactory {
    Order createOrder(User user, LocalDateTime scheduleTime);
}

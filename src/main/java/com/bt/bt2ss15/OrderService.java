package com.bt.bt2ss15;
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public String cancelOrder(Long orderId) {
        if (orderId == null || orderId <= 0) {
            return "Order ID không hợp lệ!";
        }

        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            return "Đơn hàng không tồn tại!";
        }

        Order order = orderOpt.get();
        if ("DELIVERED".equals(order.getStatus())) {
            return "Không thể hủy đơn hàng đã giao!";
        }

        int updated = orderRepository.cancelFraudulentOrder(orderId);
        return updated > 0 ? "Hủy đơn thành công!" : "Hủy đơn thất bại!";
    }
}s
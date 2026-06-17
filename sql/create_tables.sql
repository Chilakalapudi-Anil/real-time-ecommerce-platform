
CREATE TABLE revenue_metrics (
                                 total_revenue DOUBLE PRECISION,
                                 total_orders BIGINT,
                                 average_order_value DOUBLE PRECISION
);
CREATE TABLE purchase_events (
                                 user_id INT,
                                 product_id INT,
                                 event_type VARCHAR(50),
                                 amount DOUBLE PRECISION,
                                 event_time TIMESTAMP
);

CREATE TABLE product_metrics (
                                 product_id INT,
                                 total_sales DOUBLE PRECISION,
                                 total_revenue DOUBLE PRECISION,
                                 average_price DOUBLE PRECISION
);

CREATE TABLE product_metrics_1h (
                                    window_start TIMESTAMP,
                                    window_end TIMESTAMP,
                                    product_id INT,
                                    total_sales DOUBLE PRECISION,
                                    total_revenue DOUBLE PRECISION,
                                    average_price DOUBLE PRECISION,
                                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
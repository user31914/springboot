package com.hhit.actuator;

import org.springframework.boot.actuate.health.AbstractHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.Status;
import org.springframework.stereotype.Component;

@Component
public class AppHealthContributor extends AbstractHealthIndicator {
    @Override
    protected void doHealthCheck(Health.Builder builder) throws Exception {
        boolean condition = true;
        if (condition) {
            builder.status(Status.UP);
            builder.withDetail("运行正常", "继续监控");
        } else {
            builder.status(Status.DOWN);
            builder.withDetail("运行出错","你完了");
        }
    }

}

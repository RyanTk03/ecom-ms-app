package tech.tokorayane.customerservice.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RefreshScope
public class ConfigTestRestController {
    @Value("${global.params.p1}")
    private String p1;

    @Value("${global.params.p2}")
    private String p2;

    private final CustomerConfigParams customerConfigParams;

    ConfigTestRestController(CustomerConfigParams customerConfigParams) {
        this.customerConfigParams = customerConfigParams;
    }

    @GetMapping("/test-config-1")
    public Map<String, String> testConfig1() {
        return Map.of("p1", this.p1, "p2", this.p2);
    }

    @GetMapping("/test-config-2")
    public CustomerConfigParams testConfig2() {
        return this.customerConfigParams;
    }
}

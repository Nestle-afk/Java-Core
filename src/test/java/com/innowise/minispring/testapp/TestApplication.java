package com.innowise.minispring.testapp;

import com.innowise.minispring.context.MiniApplicationContext;
import com.innowise.minispring.testapp.services.UserService;
import com.innowise.minispring.testapp.repositories.UserRepository;
import com.innowise.minispring.testapp.config.AppConfig;
import lombok.extern.java.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Log
public class TestApplication {

    private MiniApplicationContext context;

    @BeforeEach
    public void setUp() {
        log.info("Initializing MiniApplicationContext...");
        context = new MiniApplicationContext("com.innowise.minispring.testapp");
    }

    @Test
    public void testContextInitialization() {
        assertNotNull(context, "Context should not be null");
        log.info("✓ Context initialization test passed");
    }

    @Test
    public void testBeanRetrievalByType() {
        UserService userService = context.getBean(UserService.class);
        AppConfig appConfig = context.getBean(AppConfig.class);

        assertNotNull(userService, "UserService should not be null");
        assertNotNull(appConfig, "AppConfig should not be null");
        log.info("✓ Bean retrieval by type test passed");
    }

    @Test
    public void testDependencyInjection() {
        UserService userService = context.getBean(UserService.class);

        assertNotNull(userService.getUserRepository(),
                "UserRepository should be injected into UserService");

        String userInfo = userService.getUserInfo();
        assertNotNull(userInfo, "User info should not be null");
        assertTrue(userInfo.contains("John Doe"),
                "User info should contain expected data");

        log.info("✓ Dependency injection test passed");
        log.info("  Injected repository result: " + userInfo);
    }

    @Test
    public void testSingletonScope() {
        UserService service1 = context.getBean(UserService.class);
        UserService service2 = context.getBean(UserService.class);

        assertSame(service1, service2,
                "UserService instances should be the same (singleton)");

        assertSame(service1.getUserRepository(), service2.getUserRepository(),
                "Injected repositories should be the same for singleton services");

        log.info("✓ Singleton scope test passed");
    }

    @Test
    public void testPrototypeScope() {
        UserRepository repo1 = context.getBean(UserRepository.class);
        UserRepository repo2 = context.getBean(UserRepository.class);

        assertNotSame(repo1, repo2,
                "UserRepository instances should be different (prototype)");

        assertNotEquals(repo1.getInstanceId(), repo2.getInstanceId(),
                "Prototype instances should have different IDs");

        log.info("✓ Prototype scope test passed");
        log.info("  Instance 1 ID: " + repo1.getInstanceId());
        log.info("  Instance 2 ID: " + repo2.getInstanceId());
    }

    @Test
    public void testInitializingBeanCallback() {
        UserRepository userRepository = context.getBean(UserRepository.class);
        AppConfig appConfig = context.getBean(AppConfig.class);

        assertTrue(userRepository.isInitialized(),
                "UserRepository should be initialized via InitializingBean");
        assertTrue(appConfig.isConfigLoaded(),
                "AppConfig should be initialized via InitializingBean");

        log.info("✓ InitializingBean callback test passed");
    }

    @Test
    public void testBeanLifecycleIntegration() {
        UserService userService = context.getBean(UserService.class);

        assertNotNull(userService, "UserService should be created");

        assertNotNull(userService.getUserRepository(),
                "Dependencies should be injected");

        assertTrue(userService.getUserRepository().isInitialized(),
                "Injected repository should be initialized");

        String result = userService.getUserInfo();
        assertNotNull(result, "Business logic should work");
        assertTrue(result.contains("John Doe"),
                "Business logic should return expected result");

        log.info("✓ Full bean lifecycle integration test passed");
        log.info("  Final result: " + result);
    }

    @Test
    public void testMultipleBeanTypes() {
        UserService userService = context.getBean(UserService.class);
        UserRepository userRepository = context.getBean(UserRepository.class);
        AppConfig appConfig = context.getBean(AppConfig.class);

        assertNotNull(userService, "UserService should be available");
        assertNotNull(userRepository, "UserRepository should be available");
        assertNotNull(appConfig, "AppConfig should be available");

        assertNotNull(userService.getUserInfo(), "UserService should work");
        assertNotNull(userRepository.findUser(), "UserRepository should work");
        assertNotNull(appConfig.getAppName(), "AppConfig should work");

        log.info("✓ Multiple bean types test passed");
        log.info("  App name: " + appConfig.getAppName());
    }
}
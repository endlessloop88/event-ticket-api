package com.engineeryunus.event_ticket_api;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.mockito.Mockito;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

@Configuration
public class RedissonConfig {

    private final ReentrantLock localLock = new ReentrantLock();

    @Bean
    public RedissonClient redissonClient() {
        RedissonClient mockClient = Mockito.mock(RedissonClient.class);
        RLock mockLock = Mockito.mock(RLock.class);

        try {
            // tryLock çağrıldığında gerçek bir yerel kilit (ReentrantLock) kullansın
            Mockito.when(mockLock.tryLock(Mockito.anyLong(), Mockito.anyLong(), Mockito.any(TimeUnit.class)))
                    .thenAnswer(invocation -> {
                        long waitTime = invocation.getArgument(0);
                        TimeUnit unit = invocation.getArgument(2);
                        return localLock.tryLock(waitTime, unit);
                    });

            // unlock çağrıldığında yerel kilidi açsın
            Mockito.doAnswer(invocation -> {
                if (localLock.isHeldByCurrentThread()) {
                    localLock.unlock();
                }
                return null;
            }).when(mockLock).unlock();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Mockito.when(mockClient.getLock(Mockito.anyString())).thenReturn(mockLock);
        return mockClient;
    }
}
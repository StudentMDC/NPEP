package com.npep.registrationservice.client;


import com.npep.registrationservice.dto.EventDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "event-service",
        url = "${event.service.url}"
)
public interface EventClient {
    @GetMapping("/api/event/{id}")
    EventDto getEventById(@PathVariable("id") Integer id);
}

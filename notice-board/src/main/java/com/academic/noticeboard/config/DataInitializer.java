package com.academic.noticeboard.config;

import com.academic.noticeboard.model.Notice;
import com.academic.noticeboard.service.NoticeService;
import com.academic.noticeboard.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initialize(UserService userService, NoticeService noticeService) {
        return args -> {
            userService.seedAdmin();

            if (noticeService.total() == 0) {
                Notice n1 = new Notice();
                n1.setTitle("Internal Examination Schedule");
                n1.setCategory("Academic");
                n1.setPriority("HIGH");
                n1.setContent("The internal examination schedule has been published. Students are requested to check the examination dates and prepare accordingly.");
                n1.setAuthor("System Administrator");
                n1.setPublishedAt(LocalDateTime.now());
                n1.setPinned(true);
                n1.setPublished(true);
                noticeService.save(n1);

                Notice n2 = new Notice();
                n2.setTitle("Campus Placement Drive");
                n2.setCategory("Placement");
                n2.setPriority("MEDIUM");
                n2.setContent("A campus placement drive will be conducted next week. Eligible students should register with the placement cell.");
                n2.setAuthor("Placement Cell");
                n2.setPublishedAt(LocalDateTime.now().minusHours(2));
                n2.setPinned(false);
                n2.setPublished(true);
                noticeService.save(n2);

                Notice n3 = new Notice();
                n3.setTitle("Library Timing Update");
                n3.setCategory("General");
                n3.setPriority("LOW");
                n3.setContent("The central library will remain open until 8:00 PM from Monday to Friday.");
                n3.setAuthor("Library Department");
                n3.setPublishedAt(LocalDateTime.now().minusDays(1));
                n3.setPinned(false);
                n3.setPublished(true);
                noticeService.save(n3);
            }
        };
    }
}

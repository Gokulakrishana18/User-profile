package com.ticketBooking.userProfile.kafka.publisher;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ticketBooking.userProfile.Config.PasswordUtil;
import com.ticketBooking.userProfile.Dto.CreateOwnerRequest;
import com.ticketBooking.userProfile.Dto.CreateOwnerResponse;
import com.ticketBooking.userProfile.Event.OwnerDetailsPayload;
import com.ticketBooking.userProfile.Event.OwnerOnboardingRequestedEvent;
import com.ticketBooking.userProfile.Service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserConsumer {

    private final ObjectMapper objectMapper;

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    @KafkaListener( topics = "theater.onboarding.owner-requested.v1",
                     groupId = "theater-service-group")
    public void consumer(String message) throws JsonProcessingException {

      log.info("Message received for user service:{}",message);

        OwnerOnboardingRequestedEvent eventReq = objectMapper.readValue
                (message, OwnerOnboardingRequestedEvent.class);

        log.info("After Json conversation :{}", eventReq.toString());

        CreateOwnerRequest ownerRequest = buildOwnerRequest(eventReq);

        log.info("Building request done :{}", ownerRequest.toString());

        CreateOwnerResponse response = userService.createOwner(ownerRequest);
        log.info("owner creation successFully completed :{}",response);
    }

    private CreateOwnerRequest buildOwnerRequest(OwnerOnboardingRequestedEvent event){
        CreateOwnerRequest re = new CreateOwnerRequest();
        OwnerDetailsPayload ownerDetails = event.ownerDetails();
        re.setUserEmail(ownerDetails.userEmail());
        re.setName(ownerDetails.name());
        String rawPassword = PasswordUtil.generateRandomPassword();
        re.setPassWord(passwordEncoder.encode(rawPassword));
        return re;
    }

    @KafkaListener( topics = "theater.onboarding.theater-create-requested.v1",
                   groupId = "user-service-group")
    public void testingConsumer(String message) throws JsonProcessingException {
        log.info("message :{}", message);
    }
}

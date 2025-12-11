package com.indrive.services;

import com.indrive.Main;
import com.indrive.ValidationClass.Validations;
import com.indrive.datas.models.Driver;
import com.indrive.datas.models.Passenger;
import com.indrive.datas.repositories.AdminRepository;
import com.indrive.datas.repositories.DriverRepository;
import com.indrive.datas.repositories.PassengerRepository;
import com.indrive.dtos.requets.AdminRequests.DeleteDriverRequest;
import com.indrive.dtos.requets.AdminRequests.DeletePassengerRequest;
import com.indrive.dtos.requets.AdminRequests.RegisterAdminRequest;
import com.indrive.dtos.requets.AdminRequests.RegisterPassengerRequest;
import com.indrive.dtos.requets.FindDriverByIdRequest;
import com.indrive.dtos.requets.RegisterDriverRequest;
import com.indrive.dtos.responses.AdminResponses.FindDriverByIdResponse;
import com.indrive.dtos.responses.AdminResponses.RegisterPassengerResponse;
import com.indrive.dtos.responses.RegisterDriverResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Main.class)
class AdminServiceImplTest {
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private PassengerRepository passengerRepository;
    @Autowired
    private Validations validate;
    @Autowired
    private AdminServiceImpl adminService;
    @Autowired
    private RegisterService registerService;


    @BeforeEach
    void setUp() {
        adminRepository.deleteAll();
        driverRepository.deleteAll();
        passengerRepository.deleteAll();
    }







    @Test
    public void registerAdminOneAdminAndCountIsOne() {
        RegisterAdminRequest registerAdminRequest = getRegisterAdminRequest();
        adminService.registerAdmin(registerAdminRequest);
        assertEquals(1,adminRepository.count());
    }

    @Test
    void deleteDriver() {
        RegisterDriverRequest request = getRegisterDriverRequest();
        RegisterDriverResponse savedDriver = registerService.registerDriver(request);
        assertEquals(1,driverRepository.count());

        DeleteDriverRequest deleteDriverRequest = new DeleteDriverRequest();
        deleteDriverRequest.setId(savedDriver.getDriverId());
        adminService.deleteDriver(deleteDriverRequest);
        Driver deleted = driverRepository.findById(savedDriver.getDriverId()).orElseThrow();
        assertTrue(deleted.isDeleted());
    }

    @Test
    void deletePassenger() {
        RegisterPassengerRequest request = getRegisterPassengerRequest();
        RegisterPassengerResponse savedPassenger = registerService.registerPassenger(request);
        assertEquals(1,passengerRepository.count());

        DeletePassengerRequest deletePassenger = new DeletePassengerRequest();
        deletePassenger.setId(savedPassenger.getId());
        adminService.deletePassenger(deletePassenger);
        Passenger deleted = passengerRepository.findById(savedPassenger.getId()).orElseThrow();
        assertTrue(deleted.isDeleted());
    }

    @Test
    void getAllDrivers() {
        RegisterDriverRequest request1 = getRegisterDriverRequest();
        registerService.registerDriver(request1);

        RegisterDriverRequest request2 = getRegisterDriverRequest();
        request2.setEmail("anotherdriver@gmail.com");
        request2.setPlateNumber("JJJ 565 BB");
        registerService.registerDriver(request2);

        assertEquals(2, driverRepository.count());

        List<Driver> allDrivers = adminService.getAllDrivers();

        assertEquals(2, allDrivers.size());
        assertFalse(allDrivers.isEmpty());
    }

    @Test
    void getAllPassengers() {
        RegisterPassengerRequest request1 = getRegisterPassengerRequest();
        registerService.registerPassenger(request1);

        RegisterPassengerRequest request2 = getRegisterPassengerRequest();
        request2.setEmail("anotherpassenger@gmail.com");
        registerService.registerPassenger(request2);

        assertEquals(2, passengerRepository.count());

        List<Passenger> allPassengers = adminService.getAllPassengers();

        assertEquals(2, allPassengers.size());
        assertFalse(allPassengers.isEmpty());
    }

    @Test
    void findDriver() {
        RegisterDriverRequest request = getRegisterDriverRequest();
        RegisterDriverResponse saved = registerService.registerDriver(request);

        FindDriverByIdRequest findRequest = new FindDriverByIdRequest();
        findRequest.setId(saved.getDriverId());
        FindDriverByIdResponse response = adminService.findDriver(findRequest);

        assertNotNull(response);
        assertEquals(saved.getDriverId(), response.getDriverId());
    }




    private RegisterAdminRequest getRegisterAdminRequest() {
        RegisterAdminRequest registerRequest = new RegisterAdminRequest();
        registerRequest.setName("OLuwaloniAdmin");
        registerRequest.setEmail("OLuwaloniAdmin@gmail.com");
        registerRequest.setUsername("AdminNimi");
        registerRequest.setPassword("OLuwaloni@1");
        registerRequest.setPhoneNumber("07098887766");
        registerRequest.setAddress("Ibadan");

        return registerRequest;
    }

    private RegisterDriverRequest getRegisterDriverRequest() {
        RegisterDriverRequest registerDriverRequest = new RegisterDriverRequest();
        registerDriverRequest.setName("OmoOloko");
        registerDriverRequest.setAddress("Oke-Odo");
        registerDriverRequest.setEmail("OmoOloko@gmail.com");
        registerDriverRequest.setPassword("OmoOloko@1");
        registerDriverRequest.setPhone("09055443367");
        registerDriverRequest.setPlateNumber("kKU 102 XA");

        return registerDriverRequest;
    }

    private RegisterPassengerRequest getRegisterPassengerRequest() {
        RegisterPassengerRequest registerPassenger = new RegisterPassengerRequest();
        registerPassenger.setName("EroAwoko");
        registerPassenger.setPhone("09077886655");
        registerPassenger.setPassword("EroAwoko@1");
        registerPassenger.setEmail("EroAwoko@gmail.com");
        registerPassenger.setAddress("Ibadan");

        return registerPassenger;
    }
}
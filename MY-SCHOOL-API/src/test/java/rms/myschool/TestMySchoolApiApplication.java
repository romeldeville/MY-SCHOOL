package rms.myschool;

import org.springframework.boot.SpringApplication;

public class TestMySchoolApiApplication {

    public static void main(String[] args) {
        SpringApplication.from(MySchoolApiApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}

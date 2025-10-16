package com.example.boxmanagement.config;

import com.example.boxmanagement.enums.BoxState;
import com.example.boxmanagement.model.Box;
import com.example.boxmanagement.repository.BoxRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private final BoxRepository boxRepository;

    public DataLoader(BoxRepository boxRepository) {
        this.boxRepository = boxRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (boxRepository.count() == 0) {
            Box b1 = new Box();
            b1.setTxref("BOX_0001");
            b1.setWeightLimit(300);
            b1.setBatteryCapacity(80);
            b1.setState(BoxState.IDLE);

            Box b2 = new Box();
            b2.setTxref("BOX_0002");
            b2.setWeightLimit(200);
            b2.setBatteryCapacity(20);
            b2.setState(BoxState.IDLE);

            boxRepository.save(b1);
            boxRepository.save(b2);
        }
    }
}

package org.example;

import org.springframework.stereotype.Service;

import java.util.List;

//business layer, using service allows spring to instantiate it and making it usable for other classes
@Service
public class SoftwareEngineerService {

    private SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
     this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }


    public void insertSoftwareEngineeer(SoftwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }

    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("Engineer with id " + id + " not found.")
        );
    }

    public void deleteSoftwareEngineerById(Integer id) {
        softwareEngineerRepository.deleteById(id);
    }

    public void updateSoftwareEngineerById(Integer id,SoftwareEngineer softwareEngineerUpdated) {
        SoftwareEngineer softwareEngineer = softwareEngineerRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("Engineer with id"+id)
        );
        softwareEngineer.setName(softwareEngineerUpdated.getName());
        softwareEngineer.setTechStack(softwareEngineerUpdated.getTechStack());
        softwareEngineerRepository.save(softwareEngineer);
    }
}

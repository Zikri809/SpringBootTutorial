package org.example;

import org.springframework.stereotype.Service;

import java.util.List;

//business layer, using service allows spring to instantiate it and making it usable for other classes
@Service
public class SoftwareEngineerService {

    private SoftwareEngineerRepository softwareEngineerRepository;
    private final AiService aiService;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository, AiService aiService) {
     this.softwareEngineerRepository = softwareEngineerRepository;
     this.aiService=aiService;
    }

    public List<SoftwareEngineer> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }


    public void insertSoftwareEngineeer(SoftwareEngineer softwareEngineer) {
        String prompt = """
                Based on  the programming tech stack %s that %s has given provide the full learning path for this person
                """
                .formatted(softwareEngineer.getTechStack(), softwareEngineer.getName());
        String chatResponse = aiService.chat(prompt);
        softwareEngineer.setLearningPath(chatResponse);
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

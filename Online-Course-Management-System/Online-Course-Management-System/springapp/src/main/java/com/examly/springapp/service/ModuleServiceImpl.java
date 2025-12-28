package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Module;
import com.examly.springapp.repository.ModuleRepo;

@Service
public class ModuleServiceImpl implements ModuleService {

    private final ModuleRepo moduleRepo;

    public ModuleServiceImpl(ModuleRepo moduleRepo) {
        this.moduleRepo = moduleRepo;
    }

    @Override
    public Module saveModule(Module module) {
        return moduleRepo.save(module);
    }

    @Override
    public List<Module> getAllModules() {
        return moduleRepo.findAll();
    }

    @Override
    public Module getModuleById(Long id) {
        return moduleRepo.findById(id).orElse(null);
    }

    @Override
    public Module updateModule(Long id, Module module) {
        Module existing = moduleRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        module.setModuleId(id);
        return moduleRepo.save(module);
    }
}

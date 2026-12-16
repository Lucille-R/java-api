package service;

import model.Role;
import repository.RoleRepository;

import java.util.List;

public class RoleService {
    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public List<Role> findAll(){
        return repository.findAll();
    }

    public List<Role> findByName(String name){
        return null;
    }
}

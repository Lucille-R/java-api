package service;

import model.Role;
import repository.RoleRepository;

import java.util.List;

public class RoleService {
    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public List<Role> getRoles(){
        return repository.getRoles();
    }

    public List<Role> getByName(String name){
        return null;
    }
}

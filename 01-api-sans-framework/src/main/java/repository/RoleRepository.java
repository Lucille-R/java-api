package repository;

import model.Role;

import java.util.ArrayList;
import java.util.List;

public class RoleRepository {
    private final List<Role> roles = new ArrayList<>();

    public RoleRepository() {
        roles.add(new Role("warrior", "strong frontline melee fighter"));
        roles.add(new Role("mage", "powerful but fragile spellcaster"));
        roles.add(new Role("archer", "agile long-range marksman"));
        roles.add(new Role("priest", "heals and protects allies"));
    }

    public List<Role> getRoles() {
        return roles;
    }
}

package service;

import model.Hero;
import repository.HeroRepository;

import java.util.List;

public class HeroService {
    private final HeroRepository heroRepository;

    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public List<Hero> getHeroes(){
        return heroRepository.getHeroes();
    }

    public List<Hero> getByName(String name){
        return null;
    }
}

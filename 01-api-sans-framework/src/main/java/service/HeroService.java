package service;

import model.Hero;
import repository.HeroRepository;

import java.util.ArrayList;
import java.util.List;

public class HeroService {
    private final HeroRepository heroRepository;

    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public List<Hero> findAll() {
        return heroRepository.findAll();
    }

    public List<Hero> findByName(String text) {
        List<Hero> result = new ArrayList<>();
        for (Hero hero : heroRepository.findAll()) {
            if (hero.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(hero);
            }
        }
        return result;
    }
}

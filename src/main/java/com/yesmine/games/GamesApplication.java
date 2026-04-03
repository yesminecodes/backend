package com.yesmine.games;

import com.yesmine.games.model.Game;
import com.yesmine.games.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

@SpringBootApplication
public class GamesApplication implements CommandLineRunner {

  @Autowired
  GameService gameService;

  @Autowired
  private RepositoryRestConfiguration repositoryRestConfiguration;

  public static void main(String[] args) {
    SpringApplication.run(GamesApplication.class, args);
  }

  @Override
  public void run(String... args) throws Exception {
    repositoryRestConfiguration.exposeIdsFor(Game.class);
  }
}

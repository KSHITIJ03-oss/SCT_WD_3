package com.kshitij.TIC_TAC_TOE.Controller;

import com.kshitij.TIC_TAC_TOE.Model.Game;
import com.kshitij.TIC_TAC_TOE.Service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/start")
    public Game startgame(@RequestParam(defaultValue = "false")boolean vsComputer){
        return gameService.startNewGame(vsComputer);
    }

    @PostMapping("/move")
    public Game makemove(@RequestParam int row,@RequestParam int col){
        return gameService.makeMove(row,col);
    }

    @GetMapping("/state")
    public Game getGameState() {
        return gameService.getCurrentGame();
    }

    @DeleteMapping("/reset")
    public String resetgame(){
        gameService.resetGame();
        return "Game has been reset!";
    }
}

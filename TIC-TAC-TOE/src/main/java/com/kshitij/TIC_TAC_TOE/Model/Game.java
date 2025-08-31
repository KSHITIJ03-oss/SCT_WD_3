package com.kshitij.TIC_TAC_TOE.Model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Game {
    private char[][] board = new char[3][3];
    private char currentplayer = 'X';
    private boolean vsComputer;
    private String status = "ONGOING";

//  Constructor
    public Game(boolean vsComputer){
        this.board = new char[3][3];
        this.currentplayer = 'X';
        this.status = "ONGOING";
        this.vsComputer = vsComputer;
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                board [i][j] = ' ';
            }
        }
    }


}

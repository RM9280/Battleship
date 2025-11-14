import java.util.Scanner;

public class BattleShip2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Creating the board
		char[][] pboard = new char[6][6];
		char[][] cboard = new char[6][6];

		for (int a = 0; a < pboard.length; a++) {
			for (int b = 0; b < cboard.length; b++) {
				pboard[a][b] = '*';
				cboard[a][b] = '*';
			}
		}
		
		// placing players ships
		for (int i = 0; i < 3; i++) {
			int heading = (int) (Math.random() * 2);
			if (heading == 0) {// placing horizontal
				int row = (int) (Math.random() * 6);
				int col = (int) (Math.random() * 4);
				if (pboard[row][col] == 's' || pboard[row][col + 1] == 's' || pboard[row][col + 2] == 's') {
					i--;
					continue;
				}
				pboard[row][col] = 's';
				pboard[row][col + 1] = 's';
				pboard[row][col + 2] = 's';
			} else if (heading == 1) {
				int row2 = (int) (Math.random() * 4);
				int col2 = (int) (Math.random() * 6);
				if (pboard[row2][col2] == 's' || pboard[row2 + 1][col2] == 's' || pboard[row2 + 2][col2] == 's') {
					i--;
					continue;
				}
				pboard[row2][col2] = 's';
				pboard[row2 + 1][col2] = 's';
				pboard[row2 + 2][col2] = 's';
			}
		}
		
		// placing computers ships
		for (int l = 0; l < 3; l++) {
			int cheading = (int) (Math.random() * 2);
			if (cheading == 0) {// placing horizontal
				int row = (int) (Math.random() * 6);
				int col = (int) (Math.random() * 4);
				if (cboard[row][col] == 'h' || cboard[row][col + 1] == 'h' || cboard[row][col + 2] == 'h') {
					l--;
					continue;
				}
				cboard[row][col] = 'h';
				cboard[row][col + 1] = 'h';
				cboard[row][col + 2] = 'h';
			} else if (cheading == 1) {
				int row2 = (int) (Math.random() * 4);
				int col2 = (int) (Math.random() * 6);
				if (cboard[row2][col2] == 'h' || cboard[row2 + 1][col2] == 'h' || cboard[row2 + 2][col2] == 'h') {
					l--;
					continue;
				}
				cboard[row2][col2] = 'h';
				cboard[row2 + 1][col2] = 'h';
				cboard[row2 + 2][col2] = 'h';
			}
		}

		// player able to guess
		Scanner scan = new Scanner(System.in);

		int win = 0;
		int count1 = 0;
		int count2 = 0;
		
		boolean flag = false;
		int col3 = 0;
		int row3 = 0;

		// How to win
		while (win == 0) {

			// Board
			
			for (int i = 0; i < 6; i++) {
				for (int j = 0; j < 13; j++) {
					if (j < 6) {
						System.out.print(pboard[i][j] + " ");
					}else if (j == 6) {
						System.out.print("  ");
					}else{
						if (cboard[i][j-7]=='h') {
							System.out.print('*'+" ");
						}else {
						System.out.print(cboard[i][j - 7] + " ");
						}
					}
					
				}
				System.out.println();
			}

			// check if player input is in bounds
			System.out.println();
			System.out.println("Your move (row,col):");
			String move = scan.nextLine();// convert user move to row and col index
			String[] token = move.split(",");
			try {
			int playerRow = Integer.parseInt(token[0]);
			int playerCol = Integer.parseInt(token[1]);// check if player input is cool
			if (playerRow < 0 || playerRow > 5 || playerCol < 0 || playerCol > 5) {
				System.out.println("Your guess is out of bounds, please enter a new one.");
			}else if (cboard[playerRow][playerCol] == 'h') {
				cboard[playerRow][playerCol] = 'o';
				count1++;
				System.out.println("You hit");
				if (count1 >= 9) {
					win = 1;
					break;
				}
				if (count1 == 3) {
					System.out.println("You sunk your first ship!! Two ships left!");
				}
				if (count1 == 6) {
					System.out.println("You sunk your second ship!! One ship left!");
				}
			} else if (cboard[playerRow][playerCol] == '*'){
				cboard[playerRow][playerCol] = 'x';
				System.out.println("You missed");
			}else {
				System.out.println("you guessed that already");
			}
			
			int cpuRow = (int) (Math.random() * 6);
			int cpuCol = (int) (Math.random() * 6);
			if (flag) {
				cpuRow=row3;
				if(col3<5) {
					cpuCol=col3+1;
				}else{
					cpuCol=col3-1;
				}
			}
			System.out.println(cpuRow+ " "+cpuCol);
			/*
			 * while (pboard[cpuRow][cpuCol] != '*') { cpuRow = (int) (Math.random() * 6);
			 * cpuCol = (int) (Math.random() * 6); }
			 */
			if (pboard[cpuRow][cpuCol] == 's') {
				pboard[cpuRow][cpuCol] = 'o';
					flag = true;
					row3 = cpuRow;
					col3 = cpuCol;
				
				count2++;
				if (count2 >= 9)
					win = 2;
				System.out.println("Computer hit");
			} else {
				pboard [cpuRow][cpuCol] = 'x';
				flag=false;
				System.out.println("Computer missed");
			}
			}catch (NumberFormatException e){
				System.out.println("Error: Invalid number format.");
			} 

		} // check for win
			
		if (win == 1) {
			System.out.println("You sunk the last ship!! You win!");
		} else if (win == 2) {
			System.out.println("CPU win");
		}
		scan.close();

	}// main

}// class

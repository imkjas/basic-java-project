import java.util.Scanner;
import java.util.Random;
public class TableManager {
		private int row;
		private int column;
		private String action;
		private Scanner scanner = new Scanner(System.in);
		private String[][] table;

	public void run() {
			getRowAndColumn();
			while (!"x".equals(action)) {
				displayMenu();
				switch (action) {
				case "1" -> search();
				case "2" -> edit();
				case "3" -> printTable();
				case "4" -> getRowAndColumn();
				case "x" -> {
					System.out.println("Exiting...");
					System.exit(0);
				}
				default -> System.out.print("Invalid");
				}
			}
		
	}

	private void getRowAndColumn() {
		while (true) {
		    System.out.print("Input the table dimension: ");
		    String dimension = scanner.nextLine();

		    if (dimension.indexOf('x') == -1 || dimension.indexOf('x') != dimension.lastIndexOf('x')) {
		        System.out.println("Invalid format. Please enter dimension like '5x12'.");
		        continue;
		    }

		    try {
		        row = Integer.parseInt(dimension.substring(0, dimension.indexOf('x')));
		        column = Integer.parseInt(dimension.substring(dimension.indexOf('x') + 1));

		        if (row <= 0 || column <= 0) {
		            System.out.println("Rows and columns must be positive integers.");
		            continue;
		        }

		        break; 
		    } catch (NumberFormatException e) {
		        System.out.println("Invalid numbers. Please enter positive integers separated by 'x'.");
		    }
		}
		generateTable();

	}

	private void generateTable() {
		
		Random random = new Random();
		System.out.println("Generated Table: ");
		table = new String[row][column];
		for (int i = 0; i < row; i++) {
	        for (int j = 0; j < column; j++) {
	            StringBuilder randomValue = new StringBuilder(3);
	            for (int k = 0; k < 3; k++) {
	                int randomAsciiValue = minAscii + random.nextInt(range);
	                randomValue.append((char) randomAsciiValue);
	            }
	            table[i][j] = randomValue.toString();
	        }
    	}
		printTable();
	}

	private void displayMenu() {
		System.out.println();
		System.out.println("MENU");
		System.out.println("[1] - Search");
		System.out.println("[2] - Edit");
		System.out.println("[3] - Print");
		System.out.println("[4] - Reset");
		System.out.println("[x] - Exit");
		System.out.print("Action: ");
		action = scanner.nextLine();
	}

	private void search() {
	    boolean found = false;
	    System.out.print("Search: ");
	    String searchValue = scanner.nextLine();

	    if (searchValue.length() < 1 || searchValue.length() > 3) {
	        System.out.println("Search value must be 1 to 3 characters.");
	        return;
	    }

	    for (int i = 0; i < row; i++) {
	        for (int j = 0; j < column; j++) {
	            String cell = table[i][j];
	            int count = countOccurrences(cell, searchValue);
	            if (count > 0) {
	                System.out.println(count + " occurrence/s at [" + i + "," + j + "]");
	                found = true;
	            }
	        }
	    }

	    if (!found) {
	        System.out.println("No occurrences found.");
	    }
	}

	private int countOccurrences(String text, String pattern) {
	    int count = 0;
	    for (int i = 0; i <= text.length() - pattern.length(); i++) {
	        if (text.substring(i, i + pattern.length()).equals(pattern)) {
	            count++;
	        }
	    }
	    return count;
	}

	private void edit() {
		String editIndex;
		String editValue;
		int editRow;
		int editColumn;

		while(true) {
		    System.out.print("Edit (Index): ");
		    editIndex = scanner.nextLine();

		    if (editIndex.indexOf('x') == -1 || editIndex.indexOf('x') != editIndex.lastIndexOf('x')) {
		        System.out.println("Invalid format.");
		        continue;
		    }

		    try {
				editRow = Integer.parseInt(editIndex.substring(0, editIndex.indexOf("x")));
				editColumn = Integer.parseInt(editIndex.substring(editIndex.indexOf("x")+1));

		        if (editRow < 0 || editColumn < 0) {
		            System.out.println("Rows and columns must be positive integers.");
		            continue;
		        }

		        if (editRow >= row || editColumn >= column) {
		            System.out.println("Out of bounds.");
		            continue;
		        }


		        break;
		    } catch (NumberFormatException e) {
		        System.out.println("Invalid numbers. Please enter positive integers separated by 'x'.");
		    }
		}
	    
	    while (true) {
	        System.out.print("Value: ");
	        editValue = scanner.nextLine();
	        if (editValue.length() == 3) {
	            break;
	        } else {
	            System.out.println("Invalid input. The value must be exactly 3 characters long.");
	        }
	    }
		System.out.printf("%s -> %s\n", table[editRow][editColumn], editValue);
		
		table[editRow][editColumn] = editValue;

	}

	private void printTable() {

		for (String[] elements: table) {
			for (String element: elements) {
				System.out.printf("[%s]",element);
			}
			System.out.println();
		}
	}
}
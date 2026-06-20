package project1;
import java.util.*;

class Player{
    private String name;

    public Player(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
}

class GameRules{

    public void displayRules(String name){

        System.out.println("\n==================================");
        System.out.println("         ESCAPE ROOM GAME");
        System.out.println("==================================");

        System.out.println("\nHello " + name+"!");

        System.out.println("You are trapped inside a mysterious room.");

        System.out.println("\n YOUR MISSION:");
        System.out.println("* Find the physical key.");
        System.out.println("* Solve 4 random riddles.");
        System.out.println("* Correct answer → +10");
        System.out.println("* Wrong answer → -2");
    }
}

abstract class RiddleEngine extends GameRules{
    abstract void riddles();
}

class EscapeRoomGame extends RiddleEngine{

    static Scanner sc=new Scanner(System.in);

    Random rand=new Random();

    int score=0;
    int attempts=3;
    String pin="";
    int questionCount=0;

    String currentPlayer;

    static String playerNames[]=new String[50];
    static int playerScores[]=new int[50];
    static int playerCount=0;

     String questions[] = {

"What has keys but can't open locks?",
"What has hands but cannot clap?",
"What has a head and a tail but no body?",
"What runs but never walks?",
"What has one eye but cannot see?",
"What gets wetter the more it dries?",
"What has many teeth but cannot bite?",
"What has legs but doesn't walk?",
"What goes up but never comes down?",
"What has a neck but no head?",
"What has words but never speaks?",
"What has a thumb and four fingers but is not alive?",
"What runs around a house but doesn't move?",
"What has cities, rivers and mountains but no water?",
"What can travel around the world while staying in a corner?",
"What is always in front of you but can't be seen?",
"What has a heart that doesn't beat?",
"What can fill a room but takes no space?",
"What goes up and down but stays in one place?",
"What has an eye but cannot see?",
"What begins with T, ends with T and has tea in it?",
"What comes once in a minute, twice in a moment, but never in a thousand years?",
"What can you catch but not throw?",
"What gets bigger the more you take away?",
"What has a ring but no finger?",
"I am an odd number. Take away one letter and I become even. What number am I?",
"What three numbers give the same result when multiplied and added?",
"If two’s company and three’s a crowd, what are four and five?",
"A farmer has 17 sheep. All but 9 run away. How many are left?",
"If you multiply me by any number, the answer is always the same. What number am I?",
"What comes next: 2,4,8,16?",
"A number multiplied by itself equals 49. What number am I?",
"If you have 3 apples and take away 2, how many do you have?",
"If 5 machines make 5 items in 5 minutes, how long for 100 machines to make 100 items?",
"What is half of two plus two?",
"What number becomes smaller when you turn it upside down?",
"I am a number between 20 and 30. My digits add up to 5. What number am I?",
"What number comes next: 1,4,9,16?",
"What comes next: 5,10,20,40?",
"If you divide 30 by half and add 10, what do you get?",
"I am greater than 10 but less than 20 and divisible by both 3 and 5.",
"What is the only even prime number?",
"What number is 3 less than 20?",
"What number is double of 12?",
"What number when added to itself equals 20?",
"What is the square root of 81?",
"I am a number. If you add 5 to me you get 15. What am I?",
"If you subtract 7 from 20 what do you get?",
"What is 9 multiplied by 3?",
"What number is half of 50?"
    };

    String answers[] = {

"keyboard","clock","coin","river","needle","towel","comb","table","age","bottle",
"book","glove","fence","map","stamp","future","artichoke","light","stairs","needle",
"teapot","m","cold","hole","phone","seven","1 2 3","9","9","0","32","7","2",
"5 minutes","3","9","23","25","80","70","15","2","17","24","10","9","10","13","27","25"
    };


    boolean visited[]=new boolean[questions.length];
    
    public String getAnswerType(String ans){

        if(ans.matches("[0-9]+")){
            return "Numeric";
        }
        else if(ans.matches("[a-zA-Z]")){
            return "Character";
        }
        else if(ans.matches("[a-zA-Z0-9]+")){
            return "Alphanumeric";
        }
        else{
            return "Word";
        }
    }

    public void setPlayer(String name){
        currentPlayer=name;
    }

    public void displayMenu(){

        System.out.println("\n--------- GAME MENU ---------");
        System.out.println("1.Start Challenge");
        System.out.println("2.LeaderBoard");
        System.out.println("3.Quit");

        menu();
    }

    public void menu(){

        System.out.println("Enter Choice:");
        int n=sc.nextInt();
         sc.nextLine();
        if(n==1){
            startChallenge();
        }
        else if(n==2){
            LeaderBoard();
            postMenu();
        }
        else if(n==3){
        	EscapeGame1.display();
//            System.out.println("GAME OVER");
        }
        else{
            System.out.println("INVALID INPUT\nPlease Enter Valid Input");
            menu();
        }
    }
    
    public void LeaderBoard() {

        String cyan = "\u001B[36m";    // Heading
        String yellow = "\u001B[33m";  // Player names
        String green = "\u001B[32m";   // Scores
        String reset = "\u001B[0m";    // Reset

        System.out.println("\n" + cyan + "===== LEADERBOARD =====" + reset);

        // Sort leaderboard
        for(int i = 0; i < playerCount; i++){
            for(int j = i + 1; j < playerCount; j++){
                if(playerScores[j] > playerScores[i]) {
                    int temp = playerScores[i];
                    playerScores[i] = playerScores[j];
                    playerScores[j] = temp;

                    String t = playerNames[i];
                    playerNames[i] = playerNames[j];
                    playerNames[j] = t;
                }
            }
        }

        // Print header row
        System.out.println(cyan + "Rank   Player           Score" + reset);

        int limit = Math.min(3, playerCount);

        for(int i = 0; i < limit; i++){
            System.out.printf("%s%-5d%s  %s%-15s%s  %s%-5d%s\n",
                    cyan, i+1, reset,
                    yellow, playerNames[i], reset,
                    green, playerScores[i], reset);
        }

        System.out.println(cyan + "=========================" + reset);
    }


    public void startChallenge(){

        score=0;
//        pin=0;
        questionCount=0;

        for(int i=0;i<visited.length;i++){
            visited[i]=false;
        }

        System.out.println("\nYou wake up in a dim room");
        System.out.println("You see a table, window, shelf and bed");
        System.out.println("Door is locked");

        physicalKey();
    }

    public void physicalKey() {
        System.out.println("\nWhere do you search for the key?");
        System.out.println("1. Near the table");
        System.out.println("2. Near the Window");
        System.out.println("3. Check the shelf");
        System.out.println("4. Lock under the bed");
        System.out.println("5. Quit");

        int keyLocation = rand.nextInt(4) + 1;  // generate once

        while (true) {
            System.out.print("Enter your choice: ");
            int n;

            if(sc.hasNextInt()){
                n = sc.nextInt();
                sc.nextLine(); // consume leftover newline
            } else {
                sc.nextLine(); // consume invalid input
                System.out.println("INVALID INPUT\nPlease enter a number 1-5");
                continue;
            }

            if (n == 5) {
                postMenu();
                return;
            }

            if (n < 1 || n > 5) {
                System.out.println("INVALID INPUT\nPlease enter a number 1-5");
                continue;
            }

            if (n == keyLocation) {
                System.out.println("Key Found!");
                securityKey();
                return;  // exit loop after key is found
            } else {
                System.out.println("Nothing Found! Try another place...");
            }
        }
    }
    
    public void securityKey() {
        while(true) {
            System.out.println("Use key to unlock door? yes/no");

            String s = sc.nextLine().trim().replaceAll("\\s+", ""); // removes spaces

            if(s.equalsIgnoreCase("yes")) {
                System.out.println("Physical Lock OPEN");
                System.out.println("Security System Active");
                riddles();
                return;
            } 
            else if(s.equalsIgnoreCase("no")) {
                System.out.println("GAME OVER");
                saveScore();
                postMenu();
                return;
            } 
            else {
                System.out.println("INVALID INPUT\nPlease Enter Valid Input");
                // loop continues instead of recursion
            }
        }
    }

    public int getRandomQuestion(){

        int index;

        while(true){

            index=rand.nextInt(questions.length);

            if(!visited[index]){

                visited[index]=true;

                return index;
            }
        }
    }

    @Override
    public void riddles(){

        if(questionCount==4){

            verifyPin();
            return;
        }

        attempts=3;

        int qIndex=getRandomQuestion();

        while(attempts>0){
//        	animatedText("\n===== RIDDLE " + (questionCount+1) + " =====", "\u001B[36m");
        	System.out.println("\nRIDDLE "+(questionCount+1));
        	animatedText(questions[qIndex] + " (" + getAnswerType(answers[qIndex]) + ")", "\u001B[36m"); // cyan color for question
        	int choice;

        	while(true){
        	    System.out.println("\n1.Enter Answer");
        	    System.out.println("2.Exit Challenge");

        	    choice = sc.nextInt();
        	    sc.nextLine();
        	    if(choice == 1 || choice == 2){
        	        break;
        	    }
        	    else{
        	        System.out.println("INVALID INPUT\nPlease enter valid Input");
        	    }
        	}

        	if(choice == 2){
        	    System.out.println("You exited the challenge.");
        	    gameSummary();
        	    saveScore();
        	    postMenu();
        	    return;
        	}

        	
        	// After user enters answer
        	System.out.println("Enter your answer:");
//        	sc.nextLine();
        	String ans = sc.nextLine();

        	// ----------------- LOADING ANIMATION -----------------
        	System.out.print("\nChecking answer");
        	for(int i=0;i<3;i++){
        	    try {
        	        Thread.sleep(1000);  
        	        System.out.print(".");
        	    } catch(InterruptedException e){}
        	}
        	System.out.println();  

        	
        	if(ans.replaceAll("\\s+", "").equalsIgnoreCase(answers[qIndex].replaceAll("\\s+",""))){
        	    animatedText("Correct", "\u001B[32m");
        	    score += 10;

        	    int digit = rand.nextInt(9);
        	    pin += digit;
        	    animatedText("PIN Digit: " + digit, "\u001B[31m"); // red
        	    System.out.println("Score: " + score);

        	    questionCount++;
        	    riddles();  // go to next riddle
        	    return;
        	}
        	else{
        	    animatedText("Wrong Answer", "\u001B[31m"); // red
        	    score -= 2;

        	    System.out.println("Score: " + score);
        	    attempts--;

        	    if(attempts > 0){
        	        System.out.println("Attempts left:" + attempts);
        	    }
        	    else{
        	        animatedText("Correct Answer: " + answers[qIndex], "\u001B[32m"); // green
        	        animatedText("GAME OVER", "\u001B[31m"); // red
        	        gameSummary();
        	        saveScore();
        	        postMenu();
        	        return;
        	    }
        	}
        }
    }

    public void verifyPin(){

        int tries=3;

        while(tries>0){

            System.out.println("\nEnter 4 Digit PIN");
            
            String userPin = sc.nextLine();
            
            if(userPin.equals(String.valueOf(pin))){

                System.out.println("\nTHE DOOR OPENS...");
                System.out.println("Congratulations You Escaped");

                gameSummary();
                saveScore();
                postMenu();
                return;
            }

            else{

                tries--;

                if(tries>0){

                    System.out.println("Wrong PIN Attempts left:"+tries);
                }

                else{

                    System.out.println("GAME OVER");
                    gameSummary();
                    saveScore();
                    postMenu();
                }
            }
        }
    }

    public void saveScore(){

    for(int i=0;i<playerCount;i++){

        if(playerNames[i].equals(currentPlayer)){

            if(score > playerScores[i]){
                playerScores[i] = score;
            }

            return;
        }
    }

    playerNames[playerCount]=currentPlayer;
    playerScores[playerCount]=score;
    playerCount++;
    
    }
    public void gameSummary() {
        String cyan = "\u001B[36m";    // cyan for headings
        String yellow = "\u001B[33m";  // yellow for details
        String reset = "\u001B[0m";    // reset color

        System.out.println();
        System.out.println(cyan + "===== GAME SUMMARY =====" + reset);
        System.out.println(yellow + "Player Name       : " + currentPlayer + reset);
        System.out.println(yellow + "Final Score       : " + score + reset);
        System.out.println(yellow + "Riddles Solved    : " + questionCount + " / 4" + reset);
        System.out.println(cyan + "=========================" + reset);
    }
 

    public void animatedText(String text, String color){

        System.out.print(color);

        for(int i=0;i<text.length();i++){
            System.out.print(text.charAt(i));

            try{
                Thread.sleep(80);
            }
            catch(InterruptedException e){}
        }

        System.out.println("\u001B[0m");
    }
    
    
    
    public void postMenu(){

        System.out.println("\n1.Home");
        System.out.println("2.Log Out");

        int ch=sc.nextInt();

        if(ch==1){
        	displayMenu();
//            startChallenge();
        }
        else if(ch==2){
        	EscapeGame1.display();
//            displayMenu();
        }
        else{
            System.out.println("INVALID INPUTS\nPlease Enter Valid Input");
            postMenu();
        }
    }
  public static void startGame(String username){

        Player player=new Player(username);

        EscapeRoomGame game=new EscapeRoomGame();

        game.setPlayer(player.getName());

        game.displayRules(player.getName());

        game.displayMenu();
    }
}
class User {

    String username;
    String password;
    
    User(String u,String p){
        username = u;
        password = p;
    }

    
    String getUsername(){
        return username;
    }

    String getPassword(){
        return password;
    }
}
class EscapeGame1{
	static boolean titleShown=false;
    static int count=0;
    static Scanner sc=new Scanner(System.in);
    static User[] users=new User[100];
    static void display(){

    	if(!titleShown){

    	    String title = "SPK WORLD OF GAME";

    	    System.out.println("\n\u001B[36m╔══════════════════════════════╗\u001B[0m");

    	    System.out.print("\u001B[34m        ");

    	    for(int i = 0; i < title.length(); i++){
    	        System.out.print(title.charAt(i));

    	        try{
    	            Thread.sleep(150);
    	        }
    	        catch(InterruptedException e){}
    	    }

    	    System.out.println("\n\u001B[36m╚══════════════════════════════╝\u001B[0m");

    	    System.out.println("\u001B[32m        SMART • PLAY • KEY\u001B[0m");

    	    titleShown = true;
    	}

        System.out.println("1.LogIn");
        System.out.println("2.Signup");
        System.out.println("3.Exit");

        int choice = sc.nextInt();

        if(choice==1)
            signinmethod();
        else if(choice==2)
            signup();
        else if(choice==3){
            System.out.println("\n\u001B[33mThank you for visiting SPK World Of Games!\u001B[0m");
            System.out.println("\u001B[35mHope you enjoyed the game! Visit again..\u001B[0m");
        }
        else{
            System.out.println("Invalid Choice\nPlease Enter Valid Input");
            display();
        }
    }
    static void signinmethod() {

	    System.out.println("Enter UserName and password");
	    String username = sc.next(); 
	    String pass = sc.next();

	    boolean found = false;
//	    System.out.println(users[0].getUsername());
	    for(int i=0; i<count; i++) {

	        if(username.equals(users[i].getUsername())) {

	            found = true;

	            if(pass.equals(users[i].getPassword())) {
		            	System.out.println("Welcome " + username);
		            	EscapeRoomGame.startGame(username);
	                return;
	            }
	            else {
	                
	                System.out.println("Wrong password");
	                boolean b=true;
	                do{
	                    b=false;
	                System.out.println("1.Try again");
	                System.out.println("2.Forgot password");

	                int choice = sc.nextInt();
	                sc.nextLine();
	                if(choice == 1) {
	                    signinmethod();
	                    return;
	                }
	                else if(choice==2) {
                        String newpass="";

                        while(true){

                         System.out.println("Enter new password");
                         newpass = sc.next();

                        if(checkPassword(newpass)){

                            System.out.println("Confirm password");
                            String confirm = sc.next();

                            if(newpass.equals(confirm)){
                                 users[i].password = newpass;
                                 System.out.println("Password updated successfully");
                                 break;
                            }
                            else{
                                System.out.println("Passwords do not match");
                           }
                          }
                          else{
                               System.out.println("Password must contain:");
                               System.out.println("1 Uppercase");
                               System.out.println("1 Lowercase");
                               System.out.println("1 Digit");
                               System.out.println("1 Symbol");
                               System.out.println("Minimum 8 characters");
                           }
                        }
	                    display();
	                    }
	                    else{
	                        System.out.println("INVALID CHOICE\nPlease Enter Valid Input");
	                        b=true;
	                    }
	                 }while(b);
	                }
	            }
	                
	            }

	    if(!found) {
	        System.out.println("Username not found");
	        boolean b=true;
	        do{
	            b=false;
	        System.out.println("\n1.Try again\n2.Home");
	        int a=sc.nextInt();
	        if(a==1) {
	        		signinmethod();
	        }
	        else if(a==2){
	            display();
	        }
	        else{
	            System.out.println("\nINVALID CHOICE\nPlease enter Valid Input");
	            b=true;
	        }
	        }while(b);
	    }
	}
	static void signup() {

		String username = "";
	    String password = "";
	    sc.nextLine();
	    while(true){

	        System.out.println("Enter username");
	        username = sc.nextLine();
	        
	        if(userExists(username)){
	            System.out.println("Account already exists with this UserName");
	            boolean b=true;
	            do{
	                b=false;
	            System.out.println("1.Login");
	            System.out.println("2.Try another username");

	            int choice = sc.nextInt();
	            sc.nextLine();
	            if(choice == 1){
	                signinmethod();
	                return;
	            }
	            else if(choice==2){
	                continue;
	            }
	            else{
	                System.out.println("INVALID CHOICE\nPlease Enter Valid Input");
	                b=true;
	            }
	            }while(b);
	        }

	        break;
	    }
	    while(true) {

	        System.out.println("Enter password");
	        password = sc.nextLine();

	        if(checkPassword(password)){
	        		System.out.println("Confirm password");
	            String confirm = sc.next();

	            if(password.equals(confirm)) {
	                System.out.println("Password confirmed");
	                break;
	            }
	            else {
	                System.out.println("Passwords do not match. Try again.");
	            }

	        }
	        else{
	            System.out.println("Password must contain:");
	            System.out.println("1 Uppercase");
	            System.out.println("1 Lowercase");
	            System.out.println("1 Digit");
	            System.out.println("1 Symbol");
	            System.out.println("Minimum 8 characters");
	        }
	    }
	    users[count]=new User(username,password);
	    count++;

	    System.out.println("\nAccount Created Successfully");
	    display();
	}
	static boolean userExists(String username){

	    for(int i=0;i<count;i++){
	        if(users[i].getUsername().equals(username)){
	            return true;
	        }
	    }
	    
	    return false;
	}
	static boolean checkPassword(String p){

	    boolean hasUpper = false;
	    boolean hasLower = false;
	    boolean hasDigit = false;
	    boolean hasSymbol = false;

	    if(p.length() < 8){
	        return false;
	    }

	    for(int i=0;i<p.length();i++){

	        char c = p.charAt(i);

	        if(Character.isUpperCase(c)){
	            hasUpper = true;
	        }
	        else if(Character.isLowerCase(c)){
	            hasLower = true;
	        }
	        else if(Character.isDigit(c)){
	            hasDigit = true;
	        }
	        else{
	            hasSymbol = true;
	        }
	    }

	    return hasUpper && hasLower && hasDigit && hasSymbol;
	}
	    public static void main(String []args){
	    	
            users[0]= new User("Poojitha","Pooja@19");
      
            count=1;
            display();
	    }
}
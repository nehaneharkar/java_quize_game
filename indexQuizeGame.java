import java.util.Scanner;

public class QuizeGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);// take input from user
        // store the questions in array
        String[] questions={
            "1.JVM stand for?",
            "2.JRE stand for?",
            "3.JDK stand for?",
            "4.What is the extension of java code files?",
            "5.Who is the father of Java?",
            "6.Which company developed Java?",
            "7.Which symbol is used for single-line comments?",
            "8.Which symbol is used for multi-line comments?",
            "9.Which keyword is used to create object?",
            "10.Which package is automatically imported?"
        };
        // store the options in 2D array
        String[][] opt={{"A) Java Variable Machine", 
                        "B) Java Virtual Machine",
                        "C) Java Verified Machine", 
                        "D) Java Visual Machine"},
                        {"A) Java Runtime Execution",
                         "B) Java Runtime Environment",
                         "C) Java Run Engine",
                         "D) Java Real Environment"},
                         {"A) Java Development Kit",
                          "B) Java Deployment Kit",
                          "C) Java Design Kit",
                          "D) Java Debugging Kit"},
                        {"A) .java",
                         "B) .class",
                         "C) .exe",
                         "D) .txt"},
                        {"A) James Gosling",
                         "B) Dennis Ritchie",
                         "C) Bjarne Stroustrup",
                         "D) Elon Musk"},
                        {"A) Microsoft",
                          "B) Apple",
                          "C) Sun Microsystems",
                          "D) Google"},
                        {"A) //",
                         "B) /* */",
                         "C) #",
                         "D) $"},
                        {"A) //",
                         "B) /* */",
                         "C) #",
                         "D) $"},
                        {"A) new",
                         "B) create",
                         "C) object",
                         "D) class"},
                        {"A) java.lang",
                         "B) java.util",
                         "C) java.io",
                         "D) java.net"}
                    };
                char[] ans={'B','B','A','A','A','C','A','B','A','A'};
                int score=0;
                System.out.println("Welcone to quize");
                for(int i=0;i<questions.length;i++){
                    System.out.println(questions[i]);
                    for (String option  : opt[i]) {
                            System.out.println(option);
                        }
                    System.out.print("Enter answer: ");
                    char answer = sc.next().toUpperCase().charAt(0);
                    if(answer == ans[i]){
                        score++;
                    } 
                    else{
                        System.out.println("Wrong answer!");
                    }
                }
                System.out.println("Your score is: " + score+"/"+questions.length);
                sc.close();
            }
        }
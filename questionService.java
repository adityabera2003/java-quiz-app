import java.util.Scanner;
public class questionService {

    question[] questions= new question[5];
    String selection[]= new String[5];

    public questionService(){
        questions[0]=new question(1,"Which data structure uses FIFO (First In First Out)?","Stack","Queue","Tree","Graph","Queue");
        questions[1]=new question(2,"what is capital of india","delhi","mumbai","kolkata","chennai","delhi");
        questions[2]=new question(3,"what is capital of tamilnadu","chennai","madurai","coimbatore","trichy","chennai");
        questions[3]=new question(4,"what is capital of karnataka","bangalore","mysore","mangalore","hubli","bangalore");
        questions[4]=new question(5,"what is capital of kerala","thir   uvananthapuram","kochi","kollam","alappuzha","thiruvananthapuram");
    }
    public void playQuiz(){
        int i=0;
        for(question q : questions){
            System.out.println("Question No. : " + q.getId());
            System.out.println("Question : " + q.getQuestion());
            System.out.println("Options : ");
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());
            Scanner sc= new Scanner(System.in);
            selection[i++]=sc.nextLine();
        }
        for(String s: selection){
            System.out.println(s);
        }
    }
    public void printScore(){
        int score=0;
        for(int i=0;i<questions.length;i++){
            if(questions[i].getAnswer().equals(selection[i])){
                score++;
            }
        }
        System.out.println("Your Score is: " + score + " out of " + questions.length);
    }
}

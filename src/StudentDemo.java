import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedWriter;

public class StudentDemo {

    static Student[] students = new Student[10];

    public static void initialiseStudents() {
        // Hard-coded data for 10 student objects
        students[0] = new FullTimeStudent("F001", "Clare", 6, 12000.75);
        students[1] = new PartTimeStudent("P001", "Nkosi", 5, 3500.50);
        students[2] = new FullTimeStudent("F003", "Mandla", 4, 8000);
        students[3] = new PartTimeStudent("P004", "Sbu", 8, 1500.99);
        students[4] = new FullTimeStudent("F005", "Khaya", 4, 10000.10);
        students[5] = new PartTimeStudent("P006", "Mohamed", 12, 4200);
        students[6] = new FullTimeStudent("F007", "Jordan", 5, 6000.25);
        students[7] = new PartTimeStudent("P008", "Lisa", 7, 750.75);
        students[8] = new FullTimeStudent("F009", "Natalie", 3, 14500);
        students[9] = new PartTimeStudent("P010", "Siya", 10, 9500.5);
    }

    public void readFile(){

        int index = 0;

        try(Scanner input = new Scanner(new File("students.csv"))){
            while (input.hasNextLine()){
                String line = input.nextLine();
                String[] data = line.split(",");
                if (data[0].startsWith("F") && index < students.length){
                    students[index] = new FullTimeStudent(data[0],data[1],Integer.parseInt(data[2]),Double.parseDouble(data[3]));
                    index++;
                }else if (data[0].startsWith("P") && index < students.length){
                    students[index] = new PartTimeStudent(data[0],data[1],Integer.parseInt(data[2]),Double.parseDouble(data[3]));
                    index++;
                }else{
                    System.out.println("Not a data column");
                }
            }
        }catch (IOException e){
            System.out.println("An error has occurred");
        }


    }

    public void writeFile(){

        try(BufferedWriter fullTimeWrite = new BufferedWriter(new FileWriter("full_time.txt"));BufferedWriter partTimeWrite = new BufferedWriter(new FileWriter("part_time.txt"));){

            for (int i = 0; i < students.length;i++){

                if (students[i] instanceof FullTimeStudent){
                    fullTimeWrite.write(students[i].makeReport());
                    fullTimeWrite.newLine();
                } else if (students[i] instanceof PartTimeStudent) {
                    partTimeWrite.write(students[i].makeReport());
                    partTimeWrite.newLine();
                }

            }

        }catch (IOException e){
            System.out.println("Something went wrong"+ e.getMessage());
        }

    }

    public static void main (String [] args){

        StudentDemo studentDemo = new StudentDemo();

        studentDemo.readFile();
        studentDemo.writeFile();
    }

}

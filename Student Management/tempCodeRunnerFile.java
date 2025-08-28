import java.util.*;
public class StudentManagement {
    Map<Integer,Student> map=new HashMap<>();

    void add(int rollNo,Student std){
        map.put(rollNo, std);
    }
    void display(){
        System.out.println("============Student Table==========");
        for(Map.Entry<Integer,Student> std: map.entrySet()){
            Student value=std.getValue();
            
            System.out.printf("Roll : %d | Name : %s | Total Mark : %d",std.getKey(),value.name,value.totalMark);
            System.out.println();
            
        }
        System.out.println("===================================");
    }
    void getStd(int id){
        System.out.println("===============Student=============");
        Student res= map.get(id);
        System.out.printf("Roll : %d | Name : %s | Total Mark : %d",res.rollNo,res.name,res.totalMark);
        System.out.println("===================================");

    }
    public static void main(String[] args) {
        
        StudentManagement obj=new StudentManagement();
        
        boolean flag=true;
        Scanner input=new Scanner(System.in);
        while (flag) {
            System.out.print("1.Add Student details\n2.Display\n3.Search By Id\n4.Exit\nEnter your choice : ");
            int choice=input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the roll number : ");
                    int roll=input.nextInt();
                    System.out.print("Enter the name : ");
                    String name=input.next();
                    System.out.print("Enter total marks : ");
                    int mark=input.nextInt();
                    
                    obj.add(roll, new Student(roll, mark, name));
                    break;
                case 2:
                    obj.display();
                    break;
                case 3:
                    System.out.print("Enter the roll number : ");
                    int find=input.nextInt();
                    obj.getStd(find);
                    break;
                case 4:
                    flag=false;
                    break;
                    
                default:
                    System.out.println("Enter valid choice ");
                    break;
                
                
            }
            

        }
        input.close();
    }
}

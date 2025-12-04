public class EvenNumbers{
    public static void main(String[] args){
    int number = 100;
    int counter = 0;

    for(int count = 0; count <= number; count++){
        if(count % 2 == 0){
            System.out.println(count);
        }
    }
    }
}

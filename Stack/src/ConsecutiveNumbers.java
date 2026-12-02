public class ConsecutiveNumbers {

    public static int consecutive(int[] numbers){
        int count = 1;
        for(int index = 0; index < numbers.length; index++){
            for(int counter = index + 1; counter < numbers.length; counter++) {
                if (numbers[index] + 1 == numbers[counter] ) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args){
        int [] numbers = {1,2,3,5,7};

        System.out.println(consecutive(numbers));
    }
}

//isEmpty()
//enquue()
//dequeue()
//peek()
//find()
//get()

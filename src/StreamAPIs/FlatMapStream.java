package StreamAPIs;// Java program using map() function
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
class FlatMapStream {

    public static void Example1(){
        // making the arraylist object of List of Integer
        List<List<Integer> > number = new ArrayList<>();

        // adding the elements to number arraylist
        number.add(Arrays.asList(1, 2));
        number.add(Arrays.asList(3, 4));
        number.add(Arrays.asList(5, 6));
        number.add(Arrays.asList(7, 8));

        System.out.println("List of list-" + number);

        // using flatmap() to flatten this list
        List<Integer> flatList
                = number.stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());

        // printing the list
        System.out.println("List generate by flatMap-" + flatList);

        ArrayList<String> sentences = new ArrayList<>();
        sentences.add("Hello world");
        sentences.add("Java streams");
        System.out.println(sentences);

        List<String> allWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());
        System.out.println(allWords.toString());
    }

    public static void Example2(){
        List<String> numlist1 = new ArrayList<>(Arrays.asList("Kunal","Karna","Rishabh"));
        List<String> numlist2 = new ArrayList<>(Arrays.asList("Rangey","Pandey","Yogi"));
        List<String> numlist3 = new ArrayList<>(Arrays.asList("Bhaiya","Mkoso","hdjjd"));

        List<List<String>> finalNumList = new ArrayList<>(Arrays.asList(numlist1, numlist2, numlist3));
        System.out.println(finalNumList);

        List<String> resultList = finalNumList.stream()
                .flatMap(numlist -> numlist.stream())
                .collect(Collectors.toList());
        System.out.print(resultList);

    }

    public static void main(String[] args)
    {
        Example1();
        Example2();
    }
}
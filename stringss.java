public class stringss{
    public static void main(String[] args) {
        
        String f= "BRO CODE";
        int length= f.length();
        char letter= f.charAt(5);
        int index= f.indexOf(" ");
        //name to uppercase= name.toUpperCase()
        //name to lowercase= name.toLowerCase()
        // both are strings.
        // name=name.trim() is used for removing the spaces before and after the word.
        // name=name.replace("R", "O") For replacing the particular characters
        // name.isEmpty() is a conditional statement which checks whether the string is empty or not.
        // name.contains("char") checks if that particular char is present or not.
        // name.equals("") check whether the strings are same or not. every character, doesn't check case sensitivity
        // .substring(start, end)= a methodto extract a substring from a string.
        // 
        System.out.println(index);
System.out.println(letter);

        System.out.println(length);
    }
}
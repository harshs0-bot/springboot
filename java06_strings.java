// strings are immutable and cannot be changed 
public class java06_strings {
    public static void main(String[] args) {
        // String name=new String("harsh");
        String name ="HArsh";
        System.out.println(name);

        // methods of strings are :
        int value =name.length();
        System.out.println("the lenght of string is : "+ value);

        String lstring=name.toLowerCase();
        System.out.println("returning new string having all characters are lowercase : "+lstring);

        String ustring=name.toUpperCase();
        System.out.println("returning new string having all characters are uppercase : "+ustring);

        String nontrimstring= "         paneer         ";
        System.out.println("normal string : "+nontrimstring);
        String trimstring=nontrimstring.trim();
        System.out.println("after removing the extra spaces : "+trimstring);

        System.out.println("returns string from a specfic index : "+ name.substring(1));
        System.out.println("returns string from a specfic index and ending at a specific index where end is excluded : "+ name.substring(1,4));

        System.out.println("replace a char with another character : "+name.replace('h', 'b'));

        System.out.println("return ture if string starts with a specific char : "+name.startsWith("HA"));
        System.out.println("return ture if string ends with a specific char : "+name.endsWith("HA"));

        System.out.println("return char at specific index : "+name.charAt(0));

        System.out.println("returns the index of a specific char : "+name.indexOf('H'));
    }
    
}

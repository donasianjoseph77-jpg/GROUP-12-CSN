public class Q3 {
    public static void main(String[] args) {
        String name = "abstract for";
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.length());
        System.out.println(name.length() - name.replace("a", "").length()); //it minus the actual length of the string to the length of string after replacements(bstrct)
        System.out.println(name.replace(" ", "_"));
    }
}
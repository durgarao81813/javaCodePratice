public class StringPractice {
    public void reverseWithoutLength() {
        String sample="Durgarao";
        //System.out.println(sample.length());
        char[] charArray=sample.toCharArray();
        System.out.print(charArray.length);
        for(int i=0;i<charArray.length;i++){
            System.out.println(charArray[i]);
        }
    }

    public void reverseUsingReverse() {
        StringBuilder  sample=new StringBuilder("Durgarao");


        System.out.print(sample.reverse());
    }

    public void reverse() {
        String sample="Durgarao";
        char[] charArray=sample.toCharArray();
        String reverseString="";
        for(int i=charArray.length-1;i>=0;i--){
            reverseString= reverseString+charArray[i];
        }
        System.out.print(reverseString);
    }

    public void countCharacters() {
        String sample="Ramcharan";
        System.out.println(sample.length());

    }

    public void countvowelsAndConsonent() {
        String sample="durgAraouuiiooeeaa";
        char[] chars=sample.toLowerCase().toCharArray();
        int vowels=0;
        int consonants=0;
        for(int i=0;i<chars.length;i++){

            if(chars[i]=='a'||chars[i]=='e'||chars[i]=='i'||chars[i]=='0'||chars[i]=='u'){
                vowels+=1;
            }
            else{
                consonants+=1;
            }
        }
        System.out.println(vowels);
        System.out.println(consonants);

    }
}

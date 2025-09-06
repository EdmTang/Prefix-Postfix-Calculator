import java.util.Stack;
public class BalancedWord {

    private final String word;

    
    public BalancedWord(String word) {
        if (isBalanced(word)){
            this.word = word;
            //System.out.println("Balanced Word"+this.word);
        }
        else
            throw new IllegalArgumentException(String.format("%s is not a balanced word.", word));
            }

    private static boolean isBalanced(String word) { 
        Stack<Character> check= new Stack<>();

        for(int i=0; i<word.length(); i++){
            if(word.charAt(i) == ')'){
                if(check.empty())
                    return false;
                else    
                    check.pop();
            }
            else if(word.charAt(i) == '(')
                check.push(word.charAt(i));
            
        }
        if(!check.empty())
                return false;
            else    
                return true;
     }

    public String getWord() { return word; }

    
    }
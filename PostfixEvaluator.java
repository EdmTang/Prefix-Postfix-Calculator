import java.util.Stack;

public class PostfixEvaluator implements Evaluator {

    public double evaluate(String expressionString){//postfix string must contain spaces inbetween numbers nad operators for correct tokenizing

        Stack<Double> eval=new Stack<>();
        int start=0;
        String temp="";
        while(start<expressionString.length()){
            temp=nextToken(expressionString, start);
            start+=temp.length()+1;
            if(isOperand(temp))
                eval.push(Double.parseDouble(temp));
            else {
                double val1 = eval.pop();
                double val2 = eval.pop();
 
                switch (temp.charAt(0)) {
                case '+':
                    eval.push(val2 + val1);
                    break;
                case '-':
                    eval.push(val2 - val1);
                    break;
                case '/':
                    eval.push(val2 / val1);
                    break;
                case '*':
                    eval.push(val2 * val1);
                    break;
                }
            }
        }

        
        return eval.pop();
    }
    /**
    * Determines whether or not a string is a valid operand.
    *
    * @param s the given string
    * @return <code>true</code> if the string is a valid operand, <code>false</code> otherwise
    */
    private boolean isOperand(String s){
        try {  
            Double.parseDouble(s);  
            return true;
        } 
        catch(NumberFormatException e){  
            return false;
        }
    }
    public String nextToken(String s, int start){

        String construct="";
        for(int i=start;i<s.length();i++){
            if(s.substring(i,i+1).equals(" "))
                break;
            construct+=s.substring(i, i+1);
        }
        
        return construct;
    }
    public static void main(String ... args){//checking
        PostfixEvaluator o=new PostfixEvaluator();
        double ans=2+4/5.97*(5-3.17+4*8.2)-9.8+88-5.9;
        System.out.println("ANS: "+ ans);
        System.out.println(o.evaluate("2 4 5.97 / 5 3.17 - 4 8.2 * + * + 9.8 - 88 + 5.9 -"));
        System.out.println(o.evaluate("2 4 5.97 / 5 3.17 - 4 8.2 * + * + 9.8 - 88 + 5.9 -")==ans);
    }
}

import java.util.Stack;

public class ToPostfixConverter implements Converter {
    Operator add = Operator.ADDITION;
    Operator leftP=Operator.LEFT_PARENTHESIS;
    Operator rightP=Operator.RIGHT_PARENTHESIS;
    Operator subract=Operator.SUBTRACTION;
    Operator divide=Operator.DIVISION;
    Operator multiply=Operator.MULTIPLICATION;
    /**
    * The fundamental method of any class implementing this interface. It converts the given
    * arithmetic expression to another type, depending on the implementation.
    *
    * @param expression the given arithmetic expression
    */
    public String convert(ArithmeticExpression expression){
        String equation=expression.getExpression();
        String output="";
        String temp="";
        Stack<String> post=new Stack<>();
        int start=0;

        while(start<equation.length()){//goes through expression
            temp=nextToken(equation, start);
            if(Operator.isOperator(temp)){
                while(!post.empty() && post.peek().charAt(0)!=leftP.getSymbol() && Operator.of(temp).getRank()>Operator.of(post.peek()).getRank()){//will loop until input does not have lower precedence
                        output+=post.pop()+" ";
                    
                    
                }
                if(!post.empty() && Operator.of(temp).getRank()==Operator.of(post.peek()).getRank()){//check for equal precedence
                    output+=post.pop()+" ";
                    post.push(temp);
                }
                
                else if(!post.empty() && Operator.of(temp).getRank()<Operator.of(post.peek()).getRank())//if input variable has higher precedence
                    post.push(temp);
                else if(post.empty() || post.peek().charAt(0)==leftP.getSymbol())//when empty or when left parenthesis is detected, both are the same in the stack
                    post.push(temp);    
            }
            if(temp.charAt(0)==leftP.getSymbol()){
                post.push(temp);
            }
            if(temp.charAt(0)==rightP.getSymbol()){
                while(!post.empty() && post.peek().charAt(0)!=leftP.getSymbol()){
                  
                        output+=post.pop()+" ";
                        
                    
                }
                if(!post.empty())//pop the left parenthesis
                    post.pop();
            }
            start+=temp.length();
            if(isOperand(temp)){
                output+=temp+" ";
                
            }

        
        }
        if(!post.empty()){
            while(!post.empty()){
                if(post.peek().charAt(0)!=leftP.getSymbol())
                        output+=post.pop()+" ";
                else
                    post.pop();
            }
        }
        return output;
    }

    /**
    * Given a string and a specific index, returns the next token starting at that index.
    *
    * @param s the given string
    * @param start the given index
    * @return the next token starting at the given index in the given string
    */
    public String nextToken(String s, int start){

        TokenBuilder construct= new TokenBuilder();
        if(!isOperand(s.substring(start,start+1)))
            return (s.substring(start,start+1));
        for(int i=start;i<s.length();i++){
            if(!isOperand(s.substring(i,i+1)) && !s.substring(i,i+1).equals("."))
                break;
            construct.append(s.charAt(i));
        }
        
        return construct.build();
    }
    /**
    * Determines whether or not a string is a valid operand.
    *
    * @param s the given string
    * @return <code>true</code> if the string is a valid operand, <code>false</code> otherwise
    */
    public boolean isOperand(String s){
        try {  
            Double.parseDouble(s);  
            return true;
          } catch(NumberFormatException e){  
            return false;
    }
    /**
    * This class handles the parsing of tokens from a string. This is helpful in situations where
    * a single token may take up more than one character in the string.
    */
    }
}

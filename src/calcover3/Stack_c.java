
package calcover3;

public class Stack_c {
    
    private double res;
    private String[] st;
    private int top;

    public  Stack_c(){
        st = new String[3];
        top = -1;
    }

    boolean isEmpty(){
        return top == -1;
    }

    boolean isFull(){
        return top == 2;
    }

    void push(String element){
        if(!isFull()){
            st[++top] = element;
        }
        else calc();
    }

    String pop(){
        if(!isEmpty()){
            String element = st[top];
            st[top] = null;
            top--;
            return element;
        }
        else return "";
    }

    String peek(){
    return !isEmpty() ? st[top] : "";
    }

    void setOp2(String element){
        st[2] = element;
    }

    public double calc(){
        double op1, op2;
        double res = 0.0;

        if(top != 0) {
            op2 = Double.parseDouble(this.pop());
            char c = this.pop().charAt(0);
            op1 = Double.parseDouble(this.pop());

            switch (c) {
                case '+':
                    res = op1 + op2;
                    break;
                case '-':
                    res = op1 - op2;
                    break;
                case '/':
                    if (op2 == 0) {
                        clear();
                        return Double.NaN;
                    }
                    else{
                        res = op1 / op2;
                    }
                    break;
                case '*':
                    res = op1 * op2;
                    break;
                case '%':
                    res = op1 % op2;
                    break;
            }

            this.push(Double.toString(res));
            return res;
        }

        else {
            op1 = Double.parseDouble(st[0]);
            return op1;
        }

    }

    public void clear(){
        while(!isEmpty()) this.pop();
    }
    
    public void replaceTop(String op) {
    if (!isEmpty()) {
        pop();
        push(op);
    }
}
}
    


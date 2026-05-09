public class Calc {
    public static void main(String[] args) {
	int result;
        if (args.length != 3) { //Если количество аргументов не 3 - ошибка
          printToTerminal ("Usage: java Calc <num1> <num2> <operator>"); //
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        String op = args[2];//Значок операции

        if(op.equals("+")){ // Сравнение строк не == а строка1.equals(строка2)
			result = a + b;
		}
		else if(op.equals("-")){
			result = a - b;
        }
		else if(op.equals("*")){
			result = a * b;
        }
		else if(op.equals("/")){ 
			result = a / b;
        }
		else if(op.equals("%")){
			result = a % b;
        } 
		else {
			printToTerminal("AllowedOperators + - * / %");
			return;
		}
        ////И так дале if(){}..if(){}\
		
			System.out.println(result);
			
    }
	public static void printToTerminal (String str) {
				System.out.println(str);
	//
	}
	
}
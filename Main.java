import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // System.out.println("Hello world!");
        // int idade = 27;
        // float altura = 1.75f;
        // String nome = "Carlos"; 
        // char categoria = 'B';
        // boolean cadastroAtivo = true; 
        // --------------------------
        
        float pesoMaximo = 120; // Aceitável.
        float pesoLimite = 635; //Humanamente possível.
        
        Scanner sc = new Scanner(System.in);
        System.out.print("\nDigite o seu peso: ");
        float peso = sc.nextFloat();
        System.out.println("\nPeso:" +peso);
        sc.close();
        if(peso >= pesoMaximo && peso <= pesoLimite){
            System.out.println("\nNão é permitido usar o tobogão!");
        }else if (peso > 0 && peso < pesoMaximo){
            System.out.println("\nÉ permitido usar o tobogão!");
        }else{
            System.out.println("\nPeso inválido");
}                                                                                                           

        /*
            # Operadores aritméticos, lógicos, relacionais e etc do Java

            ## 🔢 1️⃣ Operadores Aritméticos

            a + b   (adição)  
            a - b   (subtração)  
            a * b   (multiplicação)  
            a / b   (divisão)  
            a % b   (resto da divisão / módulo)  

            ### ➕ Incremento e Decremento

            a++   (incrementa 1 depois)  
            a--   (decrementa 1 depois)  
            ++a   (incrementa 1 antes)  
            --a   (decrementa 1 antes)  

            ---

            ## 📊 2️⃣ Operadores Relacionais (Comparação)

            a == b   (igual)  
            a != b   (diferente)  
            a > b    (maior que)  
            a < b    (menor que)  
            a >= b   (maior ou igual)  
            a <= b   (menor ou igual)  

            Retornam: true ou false  

            ---

            ## 🧠 3️⃣ Operadores Lógicos

            &&   (AND / E)  
            ||   (OR / OU)  
            !    (NOT / negação)  

            Exemplo:  
            if (a > 10 && b < 5)

            ---

            ## 📝 4️⃣ Operadores de Atribuição

            =     (atribuição)  
            +=    (soma e atribui)  
            -=    (subtrai e atribui)  
            *=    (multiplica e atribui)  
            /=    (divide e atribui)  
            %=    (resto e atribui)  

            Exemplo:  
            a += 5;  (mesma coisa que a = a + 5;)

            ---

            ## ❓ 5️⃣ Operador Ternário

            condicao ? valorSeVerdadeiro : valorSeFalso;

            Exemplo:  
            int maior = (a > b) ? a : b;

            ---

            ## 🔎 6️⃣ Operador instanceof

            obj instanceof String
        */


    }
}

// Atalho de comentário ctrl K e cntrl C, depois cntrl K e contrl U.
// cntrl L apaga o terminal. 
// shift seta "para cima/baixo" para copiar linhas

// primeiro:
// git init
// git add . 
// git commit -m "Primeiro commit"  # cria o commit
// git remote add origin https://github.com/caua2255/estudos.git
// git push -u origin main
/ git diff
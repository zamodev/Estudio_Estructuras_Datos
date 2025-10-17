package arrays_strings_hashtables.IsUnique1;

/*
Dado un metodo que recibe un String, determinar si todos los caracteres son unicos o no.
isUnique("abcde") -> true
isUnique("aabcde") -> false

*/

/*
* Si bien es una solución valida no es la mas optima porque tiene 2 bucles for anidados
* y por ende tiene una complejidad de O(n^2)
*---
* Con una Tabla Hash podemos conseguir una mejor complejidad de este ejercicio de una sola pasada
* ya que validamos si un caracter ya está en la tabla y está entocnes no es unico pero si no está
* entonces lo metemos en la tabla
* Esto tendría una complejidad lineal O(N)
* ----
* Este algoritmo se puede escribir en complejidad constante
* O(1)
* */
public class IsUnique {
    public static boolean isUnique(String s) {
        for (int i = 0; i < s.length(); i++) {
            var letter = s.charAt(i);

            for (int j = i + 1; j < s.length(); j++) {
                if (letter == s.charAt(j)) {
                    System.out.println("El String no es único");
                    return false;
                }
            }
        }
        System.out.println("El String es único");
        return true;
    }
}



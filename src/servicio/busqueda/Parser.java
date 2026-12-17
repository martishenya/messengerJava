package servicio.busqueda;

import servicio.busqueda.condiciones.Condicion;
import servicio.busqueda.condiciones.CondicionAnd;

import java.util.ArrayList;

//El procesamiento aquí es bastante delicado, pero nos parece que gestionar todas las excepciones
//en este apartado es excesivo, ya que, si tenemos en cuenta todas las posibles excepciones de
//este tipo y las entradas incorrectas, nuestro código, que ya es bastante extenso, aumentaría considerablemente.

//Lo más importante es que, si el usuario sigue las instrucciones de entrada de datos,
//el programa funciona correctamente y demuestra el funcionamiento de todos
//los conceptos requeridos que hemos implementado


public class Parser {

    public static Condicion parser(String rawLine){

//        StringBuilder??? он типа инмьютабл и не создает новые строки пре изменении а добавляют в существующую типа в буфер как то
//
        ArrayList<String> tokenList = sacarTokens(rawLine);

        ArrayList<Condicion> condiciones = new ArrayList<>();

        for (String token : tokenList){

            for(TipoBusqueda tipo : TipoBusqueda.values()){

                if(token.startsWith(tipo.getPrefijo())){

                    String valor = token.substring(tipo.getPrefijo().length());

                    if(valor.startsWith("\"") && valor.endsWith("\"")){

                        valor = valor.substring(1,valor.length()-1);

                    }

                    condiciones.add(tipo.crearCond(valor));

                    break;
                }
            }
        }

        Condicion condSum = condiciones.getFirst();

        for (Condicion c : condiciones.subList(1, condiciones.size())){

            condSum = new CondicionAnd(condSum, c);

        }

        return condSum;

    }

    private static ArrayList<String> sacarTokens(String rawLine){

        ArrayList<String> tokens = new ArrayList<>();

        String s = "";
        boolean comillas = false;

        for(int i=0; i < rawLine.length(); i++){


            if(!comillas && rawLine.charAt(i) == ' '){



                if(!s.isEmpty()){

                    tokens.add(s);
                }


                s = "";
                continue;
            }

            s += rawLine.charAt(i);

            if(rawLine.charAt(i) == '"'){
                comillas = !comillas;
            }

        }

        if(!s.isEmpty()){
            tokens.add(s);
        }


        return tokens;

    }


    }



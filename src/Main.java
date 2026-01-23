import br.com.uchoasystems.persistence.FilePersistence;
import br.com.uchoasystems.persistence.IOFilePersistence;
import br.com.uchoasystems.persistence.NIOFilePersistence;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        //Jana NIO
        FilePersistence persistence = new NIOFilePersistence("user.csv");
        System.out.println(persistence.write("joao;jo@uol.com;22/09/1997"));
        System.out.println("===========================");
        System.out.println(persistence.write("marcos;marc@ig.com;28/11/1999"));
        System.out.println("===========================");
        System.out.println(persistence.write("ricardo;ric@gmail.com;01/01/2000"));
        System.out.println("===========================");
        System.out.println(persistence.findAll());
        System.out.println("===========================");

        /* //JAVA IO
        FilePersistence persistence = new IOFilePersistence("user.csv");
        System.out.println("=============");
        System.out.println(persistence.write("luucas;lucas@lucas;15/02/1991"));
        System.out.println("=============");
        System.out.println(persistence.write("maria;maria@lucas;15/01/1990"));
        System.out.println("=============");
        System.out.println(persistence.write("joao;joao@lucas;15/03/1990"));
        System.out.println("=============");
        System.out.println(persistence.findAll());
        System.out.println("=============");
        System.out.println(persistence.remove("15/01"));
        System.out.println("=============");
        System.out.println(persistence.remove("09/05"));
        System.out.println("=============");
        System.out.println(persistence.findBy(";joao"));
        System.out.println("=============");
        System.out.println(persistence.findBy(";maria@"));
        System.out.println("=============");
        System.out.println(persistence.replace("lucas", "Pato"));
        */
    }
}

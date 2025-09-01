package Ex3;
import Ex5.Corrida;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

import Ex1.Passageiro;
import Ex2.CentralDeInfo;
import com.thoughtworks.xstream.security.NoTypePermission;

public class Persistencia {

    private static final XStream xstream = new XStream(new DomDriver());

    static {
        // Configuração de segurança: libera somente as classes que queremos
        xstream.addPermission(NoTypePermission.NONE); // remove permissões globais
        xstream.allowTypes(new Class[] { CentralDeInfo.class, Passageiro.class, Corrida.class }); // libera CentralDeInfo e Passageiro
    }

    public static void salvarCentral(CentralDeInfo central, String nomeArquivo) {
        try {
            FileWriter writer = new FileWriter(nomeArquivo);
            xstream.toXML(central, writer);
            writer.close();
            System.out.println("Central salva com sucesso em " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar a central: " + e.getMessage());
        }
    }


    public static CentralDeInfo recuperarCentral(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        if (!arquivo.exists()) {
            System.out.println("Arquivo não encontrado. Arquivo será criado...");
            return new CentralDeInfo(); // se não existir, retorna nova
        }

        try {
            String xml = new String(Files.readAllBytes(arquivo.toPath()));
            return (CentralDeInfo) xstream.fromXML(xml);
        } catch (IOException e) {
            System.out.println("Erro ao recuperar a central: " + e.getMessage());
            return new CentralDeInfo();
        }
    }
}


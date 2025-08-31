package Classes;

import gen.BaseVisitor;
import gen.MyLexer;
import gen.MyParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.FileWriter;
import java.io.IOException;

import static org.antlr.v4.runtime.CharStreams.fromFileName;

public class main {
  static  public void exportJS(String jsCode, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(jsCode);
            System.out.println("JS file exported to: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
 static   public void exportHTML(String htmlCode, String htmlFileName, String jsFileName) {
        String fullHtml = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Generated App</title>\n" +
                "</head>\n" +
                "<body>\n" +
                htmlCode + "\n" +
                "    <script src=\"" + jsFileName + "\"></script>\n" +
                "</body>\n" +
                "</html>";

        try (FileWriter writer = new FileWriter(htmlFileName)) {
            writer.write(fullHtml);
            System.out.println("HTML file exported to: " + htmlFileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        String source = "C:/Users/USER/Desktop/Com-latest-version/Com-latest version/Samples/Sample_2.txt";
        CharStream cs = fromFileName(source);
        MyLexer lexer = new MyLexer(cs);
        CommonTokenStream token = new CommonTokenStream(lexer);
        MyParser parser = new MyParser(token);
        ParseTree tree = parser.project();
        BaseVisitor baseVisitor = new BaseVisitor();
        ASTNode doc = (ASTNode) baseVisitor.visit(tree);
        SemanticCheck checker = new SemanticCheck(baseVisitor.symbolTable.symbolTable);
        boolean errors = checker.checkErrors();
System.out.println(doc);
        String jsCode = doc.generateJS();
        exportJS(jsCode, "app.js");

        String htmlCode = doc.generateHTML();
        exportHTML(htmlCode, "index.html", "app.js");

//----------------------------------------/*   System.out.println("=== JS Codegen ===");
        System.out.println("=== JS Codegen ===");
        System.out.println(doc.generateJS());

        System.out.println("=== HTML Codegen ===");
        System.out.println(doc.generateHTML());

        System.out.println("=== CSS Codegen ===");
        System.out.println(doc.generateCSS());
        System.out.println("==============================");
        RuntimeDataStore.printRuntimeStore();
    }
}

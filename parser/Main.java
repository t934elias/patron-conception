package parser;
import java.io.*;

public class Main{

public static void main(String[] args) {
    PseudoParseurXML parseur = new PseudoParseurXML("tag");
    new ParseurGUI(parseur);  // Launch GUI

    try {
        // Replace with file reading if needed: new FileReader("yourfile.xml")
        String inputXML = "<start> < tag > content </tag> < drf < / tag > </start>";
        Reader reader = new StringReader(inputXML);  
        BufferedReader bufferedReader = new BufferedReader(reader);
        StreamTokenizer tokenizer = new StreamTokenizer(bufferedReader);

        // Configure tokenizer to recognize tags and text separately
        tokenizer.ordinaryChar('<');
        tokenizer.ordinaryChar('>');
        tokenizer.ordinaryChar('/');
        tokenizer.wordChars('_', '_'); // Allow underscores in tag names

        // Process each token
        while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
            String token;

            switch (tokenizer.ttype) {
                case StreamTokenizer.TT_WORD:  // Tag names or content
                    token = tokenizer.sval;
                    break;
                case '<':  // Opening tag
                case '>':  // Closing tag
                case '/':  // Slash in closing tags
                    token = String.valueOf((char) tokenizer.ttype);
                    break;
                default:
                    token = "";
            }

            // if (!token.isEmpty()) {
                System.out.println("Processing token: " + token);
                parseur.nextElement(token);

                try {
                    Thread.sleep(1000);  // Simulate real-time updates
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            // }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}
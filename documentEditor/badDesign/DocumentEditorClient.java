import java.io.FileWriter;
import java.util.List;
import java.util.ArrayList;


class DocumentEditor{
    private final List<String> element;
    private String renderedDocument;

    public DocumentEditor(){
        element = new ArrayList<>();
        renderedDocument = "";
    }

    public void addText(String text){
        element.add(text);
    }

    public void addImage(String path){
        element.add(path);
    }

     // Renders the document by checking the type of each element at runtime

     public String renderDocument(){
        if (renderedDocument.isEmpty()) {
            StringBuilder result = new StringBuilder();
            for (String e : element) {
                if (e.length() > 4 && 
                   (e.endsWith(".jpg") || e.endsWith(".png"))) {
                    result.append("[Image: ").append(e).append("]\n");
                } else {
                    result.append(e).append("\n");
                }
            }
            renderedDocument = result.toString();
        }
        return renderedDocument;
     }

     // save to file

     public void saveToFile(){
        try {
            FileWriter writer = new FileWriter("document.txt");
            writer.write(renderDocument());
            writer.close();
            System.out.println("Document saved to document.txt");
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: Unable to open the file for writing");
        }
     }
}


public class DocumentEditorClient{
    public static void main(String[] args){

        DocumentEditor editor = new DocumentEditor();
        editor.addText("Hello, world!");
        editor.addImage("picture.jpg");
        editor.addText("This is bad design");

        System.out.println(editor.renderDocument());
        editor.saveToFile();

    }
}
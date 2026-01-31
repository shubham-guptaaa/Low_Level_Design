package documentEditor.goodDesign;
import java.io.FileWriter;
import java.util.List;
import java.util.ArrayList;


interface DocumentElement{
    public abstract String render();
}

// Concrete implementation for text elements

class TextElement implements DocumentElement{
    private final String text;
    public TextElement(String text){
        this.text = text;
    }
    @Override
    public String render(){
        return text;
    }

}

// Concrete implementation for image elements

class ImageElement implements DocumentElement{
    private final String imagePath;

    public ImageElement(String imagePath){
        this.imagePath = imagePath;
    }

    @Override
    public String render(){
        return "[Image: " + imagePath+ "]";
    }
}

// NewLineElement represent a line break in the document

class NewLineElement implements DocumentElement{
    @Override
    public String render(){
        return "\n";
    }
}

class TabSpaceElement implements DocumentElement{
    @Override
    public String render(){
        return "\t";
    }
}

//Document class responsible for holding a collection of element

class Document{
    private List<DocumentElement> documentElements = new ArrayList<>();

    public void addElement(DocumentElement element){
        documentElements.add(element);
    }

    // render the document by concatenating the render output of all elements

    public String render(){
        StringBuilder result = new StringBuilder();
        for(DocumentElement element : documentElements){
            result.append(element.render());
        }
        return result.toString();
    }
}

// Persistance interface

interface Persistance{
    void save(String data);
}

//save to file

class FileStorage implements Persistance{
    @Override
    public void save(String data){
        try {
            FileWriter writer = new FileWriter("document.txt");
            writer.write(data);
            writer.close();
            System.out.println("Document save to document.txt");
        } catch (Exception e) {
            // TODO: handle exception

            System.out.println("Error: Failed to open the document.txt");
        }
    }
}

//save to database

class DataBaseStorage implements Persistance{
    @Override
    public void save(String data){
        System.out.println("Save to Database "+data);
    }
}

class DocumentEditor{
    private Document doc;
    private Persistance storage;
    private String renderedDocument = "";

    //Constructor
    public DocumentEditor(Document doc, Persistance storage){
        this.doc = doc;
        this.storage = storage;
    }

    public void addText(String text){
        doc.addElement(new TextElement(text));
    }

    public void addImage(String imagePath){
        doc.addElement(new ImageElement(imagePath));
    }

    //add new line

    public void addNewLine(){
        doc.addElement(new NewLineElement());
    }

    //add tab

    public void addTabSpace(){
        doc.addElement(new TabSpaceElement());
    }

    public String renderDocument(){
        if(renderedDocument.isEmpty()){
            renderedDocument = doc.render();
        }
        return renderedDocument;
    }

    public void saveDocument(){
        storage.save(renderDocument());
    }
}





public class DocumentEditorClient {
    public static void main(String[] args) {

        Document document = new Document();
        Persistance persistence = new FileStorage();

        DocumentEditor editor = new DocumentEditor(document, persistence);

        // Simulate a client using the editor with common text formatting features.
        editor.addText("Hello, world!");
        editor.addNewLine();
        editor.addText("This is a real-world document editor example.");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("Indented text after a tab space.");
        editor.addNewLine();
        editor.addImage("picture.jpg");

        // Render and display the final document.
        System.out.println(editor.renderDocument());

        editor.saveDocument();
        
    }
}

package xml;

import java.io.File;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class XmlExample {

    public static void main(String[] args) {

        try {
            //XML document
            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            Element root = doc.createElement("students");
            doc.appendChild(root);

           
            Element student = doc.createElement("student");
            root.appendChild(student);
            Element name = doc.createElement("name");
            name.setTextContent("Sakshi");
            student.appendChild(name);

            Element age = doc.createElement("age");
            age.setTextContent("21");
            student.appendChild(age);

            //XML into file
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();

            transformer.transform(
                    new DOMSource(doc),
                    new StreamResult(new File("./Java/xml/student.xml"))
            );

            System.out.println("XML file created!");

            // Read XML file
            Document readDoc = builder.parse("./Java/xml/student.xml");

            NodeList list = readDoc.getElementsByTagName("student");

            for (int i = 0; i < list.getLength(); i++) {
                Element s = (Element) list.item(i);

                System.out.println("Name: " +
                        s.getElementsByTagName("name").item(0).getTextContent());

                System.out.println("Age: " +
                        s.getElementsByTagName("age").item(0).getTextContent());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
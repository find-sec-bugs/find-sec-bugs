package testcode.xxe.transformerfactory;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;

/**
 * TransformerFactory.newDefaultInstance() was added in Java 9.
 */
public class TransformerFactoryDefaultInstance {

    public void parseXMLVulnerable(Source input) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newDefaultInstance();

        Transformer transformer = factory.newTransformer();
        StringWriter outWriter = new StringWriter();
        transformer.transform(input, new StreamResult(outWriter));
    }

    public void parseXMLSafeAttributes(Source input) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newDefaultInstance();
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "");

        Transformer transformer = factory.newTransformer();
        StringWriter outWriter = new StringWriter();
        transformer.transform(input, new StreamResult(outWriter));
    }

    public void parseXMLSafeSecureProcessing(Source input) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newDefaultInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);

        Transformer transformer = factory.newTransformer();
        StringWriter outWriter = new StringWriter();
        transformer.transform(input, new StreamResult(outWriter));
    }
}

package testcode.xxe.xpathexpression;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;

public class XPathInputSource {

    public void unsafe(XPath xpath, InputSource source) throws XPathExpressionException {
        xpath.evaluate("/xmlhell/text()", source);
        xpath.evaluate("/xmlhell/text()", source, XPathConstants.STRING);
        xpath.evaluateExpression("/xmlhell/text()", source);
        xpath.evaluateExpression("/xmlhell/text()", source, String.class);

        XPathExpression xPathExpr = xpath.compile("/xmlhell/text()");
        xPathExpr.evaluateExpression(source);
        xPathExpr.evaluateExpression(source, String.class);
    }

    public void safe(XPath xpath, Document document) throws XPathExpressionException {
        xpath.evaluate("/xmlhell/text()", document);
        xpath.evaluateExpression("/xmlhell/text()", document);

        XPathExpression xPathExpr = xpath.compile("/xmlhell/text()");
        xPathExpr.evaluate(document);
        xPathExpr.evaluateExpression(document);
    }
}

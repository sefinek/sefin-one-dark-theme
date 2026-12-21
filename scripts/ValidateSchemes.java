import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;

class ValidateSchemes {
    public static void main(String[] args) throws Exception {
        var resources = Path.of(args[0]);
        var factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        var parser = factory.newDocumentBuilder();
        var plugin = parser.parse(resources.resolve("META-INF/plugin.xml").toFile());
        var providers = plugin.getElementsByTagName("themeProvider");
        var paths = new HashSet<String>();
        var ids = new HashSet<String>();
        for (int i = 0; i < providers.getLength(); i++) {
            var provider = (Element) providers.item(i);
            addUnique(paths, provider.getAttribute("path"), "theme path");
            addUnique(ids, provider.getAttribute("id"), "theme ID");
        }

        var names = new HashSet<String>();
        for (int i = 1; i < args.length; i += 3) {
            if (!paths.remove("/" + args[i])) throw new IllegalStateException("Unregistered theme: " + args[i]);
            addUnique(names, args[i + 1], "theme name");
            var file = resources.resolve(args[i + 2]);
            var scheme = parser.parse(file.toFile()).getDocumentElement();
            if (!scheme.getTagName().equals("scheme") || !scheme.getAttribute("name").equals(args[i + 1])) {
                throw new IllegalStateException(file + " does not match " + args[i]);
            }
            checkOptions(scheme, file.getFileName().toString());
        }
        if (!paths.isEmpty()) throw new IllegalStateException("Missing theme files: " + paths);
    }

    private static void checkOptions(Element parent, String file) {
        var names = new HashSet<String>();
        for (var node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element child)) continue;
            if (child.getTagName().equals("option")) addUnique(names, child.getAttribute("name"), file + " option");
            checkOptions(child, file);
        }
    }

    private static void addUnique(Set<String> values, String value, String label) {
        if (value.isBlank() || !values.add(value)) throw new IllegalStateException("Missing or duplicate " + label + ": " + value);
    }
}

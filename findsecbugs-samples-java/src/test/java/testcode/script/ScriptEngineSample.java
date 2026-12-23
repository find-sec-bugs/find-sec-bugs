package testcode.script;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class ScriptEngineSample {



    public static void scripting(String userInput) throws ScriptException {

        ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
        ScriptEngine scriptEngine = scriptEngineManager.getEngineByExtension("js");

        Object result = scriptEngine.eval("test=1;" + userInput);

    }

    //The potential injection will require manual review of the code flow but some false positive can be avoid.
    public static void scriptingSafe() throws ScriptException {

        ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
        ScriptEngine scriptEngine = scriptEngineManager.getEngineByExtension("js");

        String code = "var test=3;test=test*2;";
        Object result = scriptEngine.eval(code);
    }

    public static void scriptingWithBindings(ScriptEngine scriptEngine, javax.script.Bindings bindings, String userInput) throws ScriptException {
        scriptEngine.eval("test=1;" + userInput, bindings);
    }

    public static void scriptingWithContext(ScriptEngine scriptEngine, javax.script.ScriptContext context, String userInput) throws ScriptException {
        scriptEngine.eval("test=1;" + userInput, context);
    }

    public static void scriptingCompiled(javax.script.Compilable compilable, String userInput) throws ScriptException {
        compilable.compile("test=1;" + userInput).eval();
    }

    public static void scriptingWithBindingsSafe(ScriptEngine scriptEngine, javax.script.Bindings bindings) throws ScriptException {
        scriptEngine.eval("var test=3;test=test*2;", bindings);
    }

    public static void scriptingWithContextSafe(ScriptEngine scriptEngine, javax.script.ScriptContext context) throws ScriptException {
        scriptEngine.eval("var test=3;test=test*2;", context);
    }

    public static void scriptingCompiledSafe(javax.script.Compilable compilable) throws ScriptException {
        compilable.compile("var test=3;test=test*2;").eval();
    }
}

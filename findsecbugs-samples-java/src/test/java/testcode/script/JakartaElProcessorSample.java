/**
 * Find Security Bugs
 * Copyright (c) Philippe Arteau, All rights reserved.
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3.0 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library.
 */
package testcode.script;

import jakarta.el.ELContext;
import jakarta.el.ELProcessor;
import jakarta.el.ExpressionFactory;

public class JakartaElProcessorSample {

    public void unsafeEval(ELProcessor processor, String expression) {
        processor.eval(expression);
    }

    public void unsafeGetValue(ELProcessor processor, String expression) {
        processor.getValue(expression, String.class);
    }

    public void unsafeSetValue(ELProcessor processor, String expression) {
        processor.setValue(expression, "value");
    }

    public void unsafeSetVariable(ELProcessor processor, String expression) {
        processor.setVariable("var", expression);
    }

    public void safeEval(ELProcessor processor) {
        processor.eval("1+1");
    }

    public void safeGetValue(ELProcessor processor) {
        processor.getValue("1+1", String.class);
    }

    public void safeSetValue(ELProcessor processor) {
        processor.setValue("bean.name", "value");
    }

    public void safeSetVariable(ELProcessor processor) {
        processor.setVariable("var", "1+1");
    }

    public void unsafeControlFactory(ELContext elContext, ExpressionFactory expressionFactory, String expression) {
        expressionFactory.createValueExpression(elContext, expression, String.class);
    }
}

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
package com.h3xstream.findsecbugs.taintanalysis;

import com.h3xstream.findbugs.test.BaseDetectorTest;
import com.h3xstream.findbugs.test.EasyBugReporter;
import org.testng.annotations.Test;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class TreeMapTaintPropagationTest extends BaseDetectorTest {

    @Test
    public void validateTreeMapTaintPropagation() throws Exception {
        String[] files = {
                getClassFilePath("testcode/taint/TreeMapTaintPropagation")
        };

        EasyBugReporter reporter = spy(new SecurityReporter());
        analyze(files, reporter);

        verify(reporter, times(4)).doReportBug(
                bugDefinition().bugType("COMMAND_INJECTION").build());
        verify(reporter, times(4)).doReportBug(
                bugDefinition().bugType("PATH_TRAVERSAL_IN").build());

        // Tainted Map and SortedMap copies -> High priority
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("COMMAND_INJECTION")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromTaintedMap")
                        .withPriority("High")
                        .build());
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("PATH_TRAVERSAL_IN")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromTaintedMap")
                        .withPriority("High")
                        .build());

        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("COMMAND_INJECTION")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromTaintedSortedMap")
                        .withPriority("High")
                        .build());
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("PATH_TRAVERSAL_IN")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromTaintedSortedMap")
                        .withPriority("High")
                        .build());

        // Unknown Map and SortedMap copies -> Medium priority
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("COMMAND_INJECTION")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromUnknownMap")
                        .withPriority("Medium")
                        .build());
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("PATH_TRAVERSAL_IN")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromUnknownMap")
                        .withPriority("Medium")
                        .build());

        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("COMMAND_INJECTION")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromUnknownSortedMap")
                        .withPriority("Medium")
                        .build());
        verify(reporter, times(1)).doReportBug(
                bugDefinition().bugType("PATH_TRAVERSAL_IN")
                        .inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromUnknownSortedMap")
                        .withPriority("Medium")
                        .build());

        // Safe copies and empty/comparator constructors -> no findings
        verify(reporter, never()).doReportBug(
                bugDefinition().inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromSafeMap").build());
        verify(reporter, never()).doReportBug(
                bugDefinition().inClass("TreeMapTaintPropagation").inMethod("treeMapCopyFromSafeSortedMap").build());
        verify(reporter, never()).doReportBug(
                bugDefinition().inClass("TreeMapTaintPropagation").inMethod("emptyTreeMapAndComparatorTreeMap").build());
    }
}

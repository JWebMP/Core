/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jwebmp.core.htmlbuilder.css.composer;

import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * @author GedMarc
 * @since 19 Jan 2016
 */
public class CSSBlockMaster {
    /**
     * A list of all the existing css blocks
     */
    private List<CSSBlock> allBlocks;

    /**
     * Creates a new block master
     */
    public CSSBlockMaster() {
        // Nothing Needed
    }

    /**
     * Restart a block building section
     */
    public void reset() {
        allBlocks.clear();
    }

    /**
     * Adds a block to the CSS Composer
     *
     * @param block
     * 		The block to add to the composer
     */
    public void addBlock(CSSBlock block) {
        CSSBlock dupLines;
        if (!getAllCSSBlocks().contains(block)) {

            if ((dupLines = checkBlocksForDuplicateLines(block)) != null) {
                dupLines.addLinkedBlock(block);
            } else {
                getAllCSSBlocks().add(block);
            }
        }
    }

    /**
     * Returns the list of top-level CSS blocks. The first call creates an empty list.
     *
     * @return the live list of CSS blocks
     */
    @NotNull
    public List<CSSBlock> getAllCSSBlocks() {
        if (allBlocks == null) {
            allBlocks = new ArrayList<>();
        }
        return allBlocks;
    }

    /**
     * Returns any duplicate blocks
     *
     * @param blockToCompare
     * 		The block to compare against
     *
     * @return The block with the same lines
     */
    protected CSSBlock checkBlocksForDuplicateLines(CSSBlock blockToCompare) {
        List<CSSBlock> bl = getAllCSSBlocks();
        for (CSSBlock cssBlock : bl) {
            if (blockToCompare.equals(cssBlock)) {
                return cssBlock;
            }
        }
        return null;
    }

    /**
     * Adds a block to the CSS Composer
     *
     * @param block
     *
     * @return
     */
    @SuppressWarnings("unused")
    public List<CSSBlock> addBlock(List<CSSBlock> block) {
        block.forEach(this::addBlock);
        return block;
    }

    /**
     * Checks if the ID of a block is loaded for this composer
     *
     * @param block
     * 		The block to check
     *
     * @return True if the ID is already complete
     */
    protected boolean idAlreadyLoaded(CSSBlock block) {
        return getAllCSSBlocks().stream()
                .anyMatch(cssBlock -> (block.getIdOfBlock().equalsIgnoreCase(cssBlock.getIdOfBlock())));
    }

    /**
     * Returns the generated CSS as small as possible
     *
     * @param ajax
     * 		Placeholder - will always render as in-line
     *
     * @return The generated CSS
     */
    public String toString(boolean ajax) {
        if (ajax) {
            StringBuilder cssBlocksSB = new StringBuilder();
            getAllCSSBlocks().forEach(cSSBlock -> {
                CSSBlockIdentifier oldIdent = cSSBlock.getBlockIdentifer();
                cSSBlock.setBlockIdentifer(CSSBlockIdentifier.Inline);
                if (!cSSBlock.toString().isEmpty()) {
                    cssBlocksSB
                            .append(cSSBlock)
                            .append(cSSBlock.getBlockIdentifer() == CSSBlockIdentifier.Inline ? "" : "\n");
                }
                cSSBlock.setBlockIdentifer(oldIdent);
            });
            return cssBlocksSB.toString();
        } else {
            return toString();
        }
    }

    /**
     * Returns the generated CSS as small as possible
     *
     * @return The generated CSS
     */
    @Override
    public String toString() {
        StringBuilder cssBlocksSB = new StringBuilder();
        getAllCSSBlocks().forEach(cSSBlock -> {
            if (!cSSBlock.toString().isEmpty()) {
                cssBlocksSB.append(cSSBlock);
            }
        });
        return cssBlocksSB.toString();
    }
}

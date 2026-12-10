package com.nemonotfound.nemos.inventory.sorting.helper;

import net.minecraft.client.gui.components.AbstractWidget;

public interface SortingWidgetGetter {

    void nemosInventorySorting$addSortingWidget(AbstractWidget sortingWidget);
    boolean nemosInventorySorting$shouldDisplayTooltip();
}

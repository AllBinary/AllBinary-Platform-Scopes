#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass CommandCurrentSelectionForm extends ScrollCurrentSelectionForm implements UpdateMyFontInterface
# jfield CommandCurrentSelectionForm selectedAnimationArray unSelectedAnimationArray
global CommandCurrentSelectionForm__sinit = 0:i64
# jsig CommandCurrentSelectionForm__clinit -> i64
fn CommandCurrentSelectionForm__clinit ()
    returning i64
    if ((deref CommandCurrentSelectionForm__sinit) != 0:i64)
        return 0:i64
    CommandCurrentSelectionForm__sinit = 1:i64
    (ScrollCurrentSelectionForm__clinit)
    return 0:i64
# jsig CommandCurrentSelectionForm__initFields i64 -> i64
fn CommandCurrentSelectionForm__initFields (this)
    returning i64
    let this = (jI this)
    (CommandCurrentSelectionForm__uset_selectedAnimationArray this (jr_newArray 16:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandCurrentSelectionForm__uset_unSelectedAnimationArray this (jr_newArray 16:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__init_6 (this p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_border = (jI p_border)
    let p_moveForSmallScreen = (jI p_moveForSmallScreen)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_border : i64 = p_border
    local l_moveForSmallScreen : i64 = p_moveForSmallScreen
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ScrollCurrentSelectionForm__init_8 this (deref l_title) (deref l_items) (ItemPaintableFactory__s_getInstance_0) (deref l_border) -3:i64 (deref l_moveForSmallScreen) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandCurrentSelectionForm__initFields this)
    (jm_initAnimations_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAll_1__hA__xABCustomItemA this (deref l_items))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__new_6 (p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_border = (jI p_border)
    let p_moveForSmallScreen = (jI p_moveForSmallScreen)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CommandCurrentSelectionForm__clinit)
    local this : i64 = (jnew (deref jcid_CommandCurrentSelectionForm) (deref jsize_CommandCurrentSelectionForm))
    (CommandCurrentSelectionForm__init_6 (deref this) p_title p_items p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandCurrentSelectionForm__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn CommandCurrentSelectionForm__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_updateAll_2__hOU this (deref l_graphics) (jm_getAllitems_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_initAnimations_0 i64 -> i64
fn CommandCurrentSelectionForm__m_initAnimations_0 (this)
    returning i64
    let this = (jI this)
    local l_nullAnimation : i64 = (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (CommandCurrentSelectionForm__uget_selectedAnimationArray this))
    local jfirst_N75437 : bool = true
    loop ()
        jfirst_N75437 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jr_aset (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index) (deref l_nullAnimation))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this))
    local jfirst_N75551 : bool = true
    loop ()
        jfirst_N75551 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jr_aset (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index) (deref l_nullAnimation))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_addAll_1__pA__xABCustomItemA i64 i64 -> i64
fn CommandCurrentSelectionForm__m_addAll_1__pA__xABCustomItemA (this p_items)
    returning i64
    let this = (jI this)
    let p_items = (jI p_items)
    local l_items : i64 = p_items
    local l_index : i64 = (jr_alen (deref l_items))
    local jfirst_N75690 : bool = true
    loop ()
        jfirst_N75690 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_addAt_2__hIO this (deref l_index) (jr_aget (deref l_items) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_addAt_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_addAt_2__pIO__xint_ABCustomItem (this p_index p_item)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buttonColor : i64 = (jgetf_TRANSPARENT_GREY (deref l_basicColorFactory))
    local l_selectedButtonColor : i64 = (jgetf_TRANSPARENT_RED (deref l_basicColorFactory))
    local l_width : i64 = (jm_getMinimumWidth_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getMinimumHeight_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedBorder : i64 = 3:i64
    local l_offset : i64 = (ji (0:i64 - (ji ((CommandCurrentSelectionForm__uget_halfBorder this) + (deref l_adjustedBorder)))))
    local l_rectWidth : i64 = (ji ((ji ((deref l_width) + (CommandCurrentSelectionForm__uget_border this))) - (deref l_adjustedBorder)))
    local l_rectHeight : i64 = (ji ((ji ((deref l_height) + (CommandCurrentSelectionForm__uget_border this))) - (deref l_adjustedBorder)))
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        (jr_aset (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index) (RectangleAdjustedAnimation__new_5 (deref l_rectWidth) (deref l_rectHeight) (deref l_offset) (deref l_offset) (deref l_selectedButtonColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jr_aset (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index) (RectangleFilledAdjustedAnimation__new_5 (deref l_rectWidth) (deref l_rectHeight) (deref l_offset) (deref l_offset) (deref l_selectedButtonColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_adjustedBorder = 4:i64
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        (jr_aset (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index) (RectangleAdjustedAnimation__new_5 (deref l_rectWidth) (deref l_rectHeight) (deref l_offset) (deref l_offset) (deref l_buttonColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jr_aset (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index) (RectangleFilledAdjustedAnimation__new_5 (deref l_rectWidth) (deref l_rectHeight) (deref l_offset) (deref l_offset) (deref l_buttonColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CommandCurrentSelectionForm__m_updateAll_2__pOA__xGraphics_ABCustomItemA i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_updateAll_2__pOA__xGraphics_ABCustomItemA (this p_graphics p_items)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_items = (jI p_items)
    local l_graphics : i64 = p_graphics
    local l_items : i64 = p_items
    local l_index : i64 = (jr_alen (deref l_items))
    local jfirst_N76875 : bool = true
    loop ()
        jfirst_N76875 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_preMeasurement_1__hO__xGraphics (jr_aget (deref l_items) (deref l_index)) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateAt_2__hIO this (deref l_index) (jr_aget (deref l_items) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_updateAt_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_updateAt_2__pIO__xint_ABCustomItem (this p_index p_item)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buttonColor : i64 = (jgetf_TRANSPARENT_GREY (deref l_basicColorFactory))
    local l_selectedButtonColor : i64 = (jgetf_TRANSPARENT_RED (deref l_basicColorFactory))
    local l_width : i64 = (jm_getMinimumWidth_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getMinimumHeight_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedBorder : i64 = 3:i64
    local l_offset : i64 = (ji (0:i64 - (ji ((CommandCurrentSelectionForm__uget_halfBorder this) + (deref l_adjustedBorder)))))
    local l_rectWidth : i64 = (ji ((ji ((deref l_width) + (CommandCurrentSelectionForm__uget_border this))) - (deref l_adjustedBorder)))
    local l_rectHeight : i64 = (ji ((ji ((deref l_height) + (CommandCurrentSelectionForm__uget_border this))) - (deref l_adjustedBorder)))
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        local l_rectangleAdjustedAnimation : i64 = (jr_aget (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWidth_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectWidth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHeight_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectHeight))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetX_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetY_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setBasicColorP_1__hO__xBasicColor (deref l_rectangleAdjustedAnimation) (deref l_selectedButtonColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_rectangleAdjustedAnimation : i64 = (jr_aget (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWidth_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectWidth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHeight_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectHeight))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetX_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetY_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setBasicColorP_1__hO__xBasicColor (deref l_rectangleAdjustedAnimation) (deref l_selectedButtonColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_adjustedBorder = 4:i64
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        local l_rectangleAdjustedAnimation : i64 = (jr_aget (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWidth_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectWidth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHeight_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectHeight))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetX_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetY_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setBasicColorP_1__hO__xBasicColor (deref l_rectangleAdjustedAnimation) (deref l_buttonColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_rectangleAdjustedAnimation : i64 = (jr_aget (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWidth_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectWidth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHeight_1__hI (deref l_rectangleAdjustedAnimation) (deref l_rectHeight))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetX_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setOffsetY_1__hI (deref l_rectangleAdjustedAnimation) (deref l_offset))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setBasicColorP_1__hO__xBasicColor (deref l_rectangleAdjustedAnimation) (deref l_buttonColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CommandCurrentSelectionForm__m_getSelectedCommand_0 i64 -> i64
fn CommandCurrentSelectionForm__m_getSelectedCommand_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (ScrollCurrentSelectionForm__m_getSelectedIndex_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandTextItem : i64 = (jm_get_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCommand_0 (deref l_commandTextItem))
# jsig CommandCurrentSelectionForm__m_append_1__pO__xABCustomItem i64 i64 -> i64
fn CommandCurrentSelectionForm__m_append_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    local l_result : i64 = (ScrollCurrentSelectionForm__m_append_1__hO__xABCustomItem this (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAt_2__hIO__xint_ABCustomItem this (deref l_result) (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result)
# jsig CommandCurrentSelectionForm__m_delete_1__pI i64 i64 -> i64
fn CommandCurrentSelectionForm__m_delete_1__pI (this p_itemNum)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    local l_itemNum : i64 = p_itemNum
    (ScrollCurrentSelectionForm__m_delete_1__hI this (deref l_itemNum))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_deleteAll_0 i64 -> i64
fn CommandCurrentSelectionForm__m_deleteAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_initAnimations_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__m_deleteAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_insert_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_insert_2__pIO__xint_ABCustomItem (this p_itemNum p_item)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    let p_item = (jI p_item)
    local l_itemNum : i64 = p_itemNum
    local l_item : i64 = p_item
    (ScrollCurrentSelectionForm__m_insert_2__hIO__xint_ABCustomItem this (deref l_itemNum) (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_set_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_set_2__pIO__xint_ABCustomItem (this p_itemNum p_item)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    let p_item = (jI p_item)
    local l_itemNum : i64 = p_itemNum
    local l_item : i64 = p_item
    (ScrollCurrentSelectionForm__m_set_2__hIO__xint_ABCustomItem this (deref l_itemNum) (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CommandCurrentSelectionForm__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (CommandCurrentSelectionForm__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandCurrentSelectionForm__m_paintItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_paintItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (CommandCurrentSelectionForm__uget_selectedAnimationArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScrollCurrentSelectionForm__m_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (deref l_x) (deref l_y))
# jsig CommandCurrentSelectionForm__m_paintUnselectedItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn CommandCurrentSelectionForm__m_paintUnselectedItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (CommandCurrentSelectionForm__uget_unSelectedAnimationArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScrollCurrentSelectionForm__m_paintUnselectedItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (deref l_x) (deref l_y))


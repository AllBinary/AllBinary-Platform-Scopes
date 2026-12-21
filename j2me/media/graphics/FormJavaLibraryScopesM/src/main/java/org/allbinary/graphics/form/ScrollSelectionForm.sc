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
# jclass ScrollSelectionForm extends PaintableForm
# jfield ScrollSelectionForm rectangleCollisionUtil border halfBorder buttonBasicColor scrollSelectionFormFormTypeItemIndexPaintable formTypeItemIndexDx paintable adjustedExtraBorder
global ScrollSelectionForm__sinit = 0:i64
global ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM = 0:i64
# jsig ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM -> i64
fn ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM ()
    returning i64
    (ScrollSelectionForm__clinit)
    return (deref ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM)
# jsig ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_FORM i64 -> i64
fn ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_FORM (v)
    returning i64
    let v = (jI v)
    (ScrollSelectionForm__clinit)
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM = v
    return v
global ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM = 0:i64
# jsig ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM -> i64
fn ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM ()
    returning i64
    (ScrollSelectionForm__clinit)
    return (deref ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM)
# jsig ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_HORIZONTAL_FORM i64 -> i64
fn ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_HORIZONTAL_FORM (v)
    returning i64
    let v = (jI v)
    (ScrollSelectionForm__clinit)
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM = v
    return v
global ScrollSelectionForm__sv_INSIDE_FORM = 0:i64
# jsig ScrollSelectionForm__sget_INSIDE_FORM -> i64
fn ScrollSelectionForm__sget_INSIDE_FORM ()
    returning i64
    (ScrollSelectionForm__clinit)
    return (deref ScrollSelectionForm__sv_INSIDE_FORM)
# jsig ScrollSelectionForm__sset_INSIDE_FORM i64 -> i64
fn ScrollSelectionForm__sset_INSIDE_FORM (v)
    returning i64
    let v = (jI v)
    (ScrollSelectionForm__clinit)
    ScrollSelectionForm__sv_INSIDE_FORM = v
    return v
global ScrollSelectionForm__sv_IS_IN_FORM = 0:i64
# jsig ScrollSelectionForm__sget_IS_IN_FORM -> i64
fn ScrollSelectionForm__sget_IS_IN_FORM ()
    returning i64
    (ScrollSelectionForm__clinit)
    return (deref ScrollSelectionForm__sv_IS_IN_FORM)
# jsig ScrollSelectionForm__sset_IS_IN_FORM i64 -> i64
fn ScrollSelectionForm__sset_IS_IN_FORM (v)
    returning i64
    let v = (jI v)
    (ScrollSelectionForm__clinit)
    ScrollSelectionForm__sv_IS_IN_FORM = v
    return v
global ScrollSelectionForm__sv_GET_SELECTED_INDEX = 0:i64
# jsig ScrollSelectionForm__sget_GET_SELECTED_INDEX -> i64
fn ScrollSelectionForm__sget_GET_SELECTED_INDEX ()
    returning i64
    (ScrollSelectionForm__clinit)
    return (deref ScrollSelectionForm__sv_GET_SELECTED_INDEX)
# jsig ScrollSelectionForm__sset_GET_SELECTED_INDEX i64 -> i64
fn ScrollSelectionForm__sset_GET_SELECTED_INDEX (v)
    returning i64
    let v = (jI v)
    (ScrollSelectionForm__clinit)
    ScrollSelectionForm__sv_GET_SELECTED_INDEX = v
    return v
# jsig ScrollSelectionForm__clinit -> i64
fn ScrollSelectionForm__clinit ()
    returning i64
    if ((deref ScrollSelectionForm__sinit) != 0:i64)
        return 0:i64
    ScrollSelectionForm__sinit = 1:i64
    (PaintableForm__clinit)
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_FORM = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    ScrollSelectionForm__sv_NULL_SCROLL_SELECTION_HORIZONTAL_FORM = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    ScrollSelectionForm__sv_INSIDE_FORM = (jr_str " inside form")
    ScrollSelectionForm__sv_IS_IN_FORM = (jr_str "isInForm")
    ScrollSelectionForm__sv_GET_SELECTED_INDEX = (jr_str "getSelectedIndexForPoint")
    return 0:i64
# jsig ScrollSelectionForm__initFields i64 -> i64
fn ScrollSelectionForm__initFields (this)
    returning i64
    let this = (jI this)
    (ScrollSelectionForm__uset_rectangleCollisionUtil this (RectangleCollisionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable this (ItemIndexPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollSelectionForm__uset_formTypeItemIndexDx this (ItemIndexDx__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollSelectionForm__uset_paintable this (ItemPaintableFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollSelectionForm__s_createForm_6__pSAOIOO i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__s_createForm_6__pSAOIOO (p_title p_items p_formPaintableFactory p_border p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ScrollSelectionForm__clinit)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_formPaintableFactory : i64 = p_formPaintableFactory
    local l_border : i64 = p_border
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    loop ()
        if (jt (jb ((deref l_formPaintableFactory) == (ItemPaintableFactory__s_getInstance_0))))
            return (ScrollSelectionForm__new_7 (deref l_title) (deref l_items) (deref l_formPaintableFactory) (deref l_border) -3:i64 (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
        else
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_logUtil : i64 = (LogUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS__xString_LogUtil_String (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            return (PaintableForm__s_getNullPaintableForm_0)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (PaintableForm__s_getNullPaintableForm_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollSelectionForm__s_getNullScrollSelectionForm_0 -> i64
fn ScrollSelectionForm__s_getNullScrollSelectionForm_0 ()
    returning i64
    (ScrollSelectionForm__clinit)
    if (jt (jb ((ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_FORM (ScrollSelectionForm__s_createForm_6__hSAUIUU (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jr_newArray 0:i64) (ItemPaintableFactory__s_getInstance_0) 0:i64 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_FORM)
# jsig ScrollSelectionForm__s_getNullScrollSelectionFormHorizontal_0 -> i64
fn ScrollSelectionForm__s_getNullScrollSelectionFormHorizontal_0 ()
    returning i64
    (ScrollSelectionForm__clinit)
    if (jt (jb ((ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ScrollSelectionForm__sset_NULL_SCROLL_SELECTION_HORIZONTAL_FORM (ScrollSelectionForm__s_createForm_6__hSAUIUU (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jr_newArray 0:i64) (ItemPaintableFactory__s_getInstance_0) 0:i64 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ScrollSelectionForm__sget_NULL_SCROLL_SELECTION_HORIZONTAL_FORM)
# jsig ScrollSelectionForm__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__init_7 (this p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_adjustedExtraBorder = (jI p_adjustedExtraBorder)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_formPaintableFactory : i64 = p_formPaintableFactory
    local l_border : i64 = p_border
    local l_adjustedExtraBorder : i64 = p_adjustedExtraBorder
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (PaintableForm__init_4 this (deref l_title) (deref l_items) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollSelectionForm__initFields this)
    (ScrollSelectionForm__uset_adjustedExtraBorder this (deref l_adjustedExtraBorder))
    (ScrollSelectionForm__uset_buttonBasicColor this (deref l_foregroundBasicColor))
    (ScrollSelectionForm__uset_border this (deref l_border))
    (ScrollSelectionForm__uset_halfBorder this (jishr (deref l_border) 1:i64))
    (ScrollSelectionForm__uset_paintable this (jm_getInstanceItemPaintable_1__hO (deref l_formPaintableFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollSelectionForm__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__new_7 (p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_adjustedExtraBorder = (jI p_adjustedExtraBorder)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ScrollSelectionForm__clinit)
    local this : i64 = (jnew (deref jcid_ScrollSelectionForm) (deref jsize_ScrollSelectionForm))
    (ScrollSelectionForm__init_7 (deref this) p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollSelectionForm__m_init_2__pOO__xRectangle_FormType i64 i64 i64 -> i64
fn ScrollSelectionForm__m_init_2__pOO__xRectangle_FormType (this p_rectangle p_formType)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    (PaintableForm__m_init_2__hOO__xRectangle_FormType this (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_formType) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory)))))
        (ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable this (ScrollSelectionFormHorizontalPaintable__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ScrollSelectionForm__uset_formTypeItemIndexDx this (ScrollSelectionFormHorizontalDx__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_formType) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
            (ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable this (ScrollSelectionFormVerticalPaintable__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (ScrollSelectionForm__uset_formTypeItemIndexDx this (ScrollSelectionFormVericalDx__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_formType) == (jgetf_TEMP_HORIZONTAL_FORM (deref l_formTypeFactory)))))
                (ScrollSelectionForm__uset_scrollSelectionFormFormTypeItemIndexPaintable this (ScrollSelectionFormTempHorizontalPaintable__new_1 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (ScrollSelectionForm__uset_formTypeItemIndexDx this (ScrollSelectionFormTempHorizontalDx__new_1 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((deref l_formType) == (jgetf_NULL_FORM_TYPE (deref l_formTypeFactory)))))
                    _;
                else
                    (jthrow (Exception__new_1 (jgetf_UNK (deref l_formTypeFactory))))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig ScrollSelectionForm__m_paintItemHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_paintItemHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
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
    local l_width : i64 = (jm_getMinimumWidth_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji ((ji ((deref l_x) + (deref l_width))) + (ScrollSelectionForm__uget_border this)))
# jsig ScrollSelectionForm__m_paintItemVertical_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_paintItemVertical_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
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
    local l_height : i64 = (jm_getMinimumHeight_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji ((ji ((deref l_y) + (deref l_height))) + (ScrollSelectionForm__uget_border this)))
# jsig ScrollSelectionForm__m_paintItemTempHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_paintItemTempHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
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
    return 0:i64
# jsig ScrollSelectionForm__m_getSelectedIndexForPointHorizontalDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_getSelectedIndexForPointHorizontalDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return (ji ((deref l_dx) - (ScrollSelectionForm__uget_halfBorder this)))
# jsig ScrollSelectionForm__m_getSelectedIndexForPointVerticalDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_getSelectedIndexForPointVerticalDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return (ji ((deref l_dx) + (jm_getDiffX_1__hO__xABCustomItem this (deref l_item))))
# jsig ScrollSelectionForm__m_getSelectedIndexForPointTempHorizontalDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_getSelectedIndexForPointTempHorizontalDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return (ji ((deref l_dx) + (jm_getDiffX_1__hO__xABCustomItem this (deref l_item))))
# jsig ScrollSelectionForm__m_append_1__pO__xABCustomItem i64 i64 -> i64
fn ScrollSelectionForm__m_append_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return (PaintableForm__m_append_1__hO__xABCustomItem this (deref l_item))
# jsig ScrollSelectionForm__m_getSelectedItem_1__pO__xGPoint i64 i64 -> i64
fn ScrollSelectionForm__m_getSelectedItem_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    local l_index : i64 = (jm_getSelectedIndexForPoint_1__hO__xGPoint this (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) != -1:i64)))
        return (jm_get_1__hI this (deref l_index))
    else
        return (ABCustomItem__s_getNullInstance_0)
# jsig ScrollSelectionForm__m_getItemIndex_1__pO__xABCustomItem i64 i64 -> i64
fn ScrollSelectionForm__m_getItemIndex_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    local l_nextItem : i64 = 0:i64
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84507 : bool = true
    loop ()
        if (not (deref jfirst_N84507))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84507 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextItem = (jm_get_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nextItem) == (deref l_item))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return -1:i64
# jsig ScrollSelectionForm__m_getStartIndex_0 i64 -> i64
fn ScrollSelectionForm__m_getStartIndex_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollSelectionForm__m_getSelectedIndexForPoint_1__pO__xGPoint i64 i64 -> i64
fn ScrollSelectionForm__m_getSelectedIndexForPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    local l_start : i64 = (jm_getStartIndex_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dx : i64 = (jm_getDx_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (jm_getDy_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_start))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TOTAL_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ScrollSelectionForm__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (ScrollSelectionForm__sget_GET_SELECTED_INDEX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = 0:i64
    local l_width : i64 = 0:i64
    local l_height : i64 = 0:i64
    local l_diffX : i64 = 0:i64
    local l_index : i64 = (deref l_start)
    local jfirst_N85469 : bool = true
    loop ()
        if (not (deref jfirst_N85469))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85469 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_item = (jm_get_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_width = (jm_getMinimumWidth_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        l_height = (jm_getMinimumHeight_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        l_diffX = (jm_getDx_4__hIOII__xint_ABCustomItem_int_int (ScrollSelectionForm__uget_formTypeItemIndexDx this) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isInside_6__hIIIIII (ScrollSelectionForm__uget_rectangleCollisionUtil this) (deref l_diffX) (ji ((deref l_dy) - (ScrollSelectionForm__uget_halfBorder this))) (ji ((ji ((deref l_diffX) + (deref l_width))) + (ScrollSelectionForm__uget_border this))) (ji ((ji ((ji ((deref l_dy) + (deref l_height))) + (ScrollSelectionForm__uget_halfBorder this))) + 1:i64)) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_ITEM_LABEL (deref l_commonLabels)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getLabel_0 (deref l_item)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (deref l_commonLabels)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (ScrollSelectionForm__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (ScrollSelectionForm__sget_GET_SELECTED_INDEX))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_index)
        if (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory)))))
            l_dx = (ji ((ji ((deref l_dx) + (deref l_width))) + (ScrollSelectionForm__uget_border this)))
            if (jt (jb ((deref l_dx) > (jm_getMaxX_0 (ScrollSelectionForm__uget_rectangle this)))))
                break;
            _;
        else
            if (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
                l_dy = (ji ((ji ((deref l_dy) + (deref l_height))) + (ScrollSelectionForm__uget_border this)))
                if (jt (jb ((deref l_dy) > (jm_getMaxY_0 (ScrollSelectionForm__uget_rectangle this)))))
                    break;
                _;
            else
                if (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_NULL_FORM_TYPE (deref l_formTypeFactory)))))
                    _;
                else
                    (jthrow (Exception__new_1 (jgetf_UNK (deref l_formTypeFactory))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return -1:i64
# jsig ScrollSelectionForm__m_processInputKey_1__pI i64 i64 -> i64
fn ScrollSelectionForm__m_processInputKey_1__pI (this p_gameKeyCode)
    returning i64
    let this = (jI this)
    let p_gameKeyCode = (jI p_gameKeyCode)
    local l_gameKeyCode : i64 = p_gameKeyCode
    local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 this) == 0:i64)))
        return -1:i64
    local l_index : i64 = (jm_getSelectedIndex_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory))))) or (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_TEMP_HORIZONTAL_FORM (deref l_formTypeFactory))))))))
        if (jt (jb ((deref l_gameKeyCode) == (Canvas__sget_RIGHT))))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        else
            if (jt (jb ((deref l_gameKeyCode) == (Canvas__sget_LEFT))))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            _;
        _;
    else
        if (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
            if (jt (jb ((deref l_gameKeyCode) == (Canvas__sget_DOWN))))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            else
                if (jt (jb ((deref l_gameKeyCode) == (Canvas__sget_UP))))
                    l_index = (ji ((deref l_index) - 1:i64))
                    _;
                _;
            _;
        else
            if (jt (jb ((ScrollSelectionForm__uget_formType this) == (jgetf_NULL_FORM_TYPE (deref l_formTypeFactory)))))
                _;
            else
                (jthrow (Exception__new_1 (jgetf_UNK (deref l_formTypeFactory))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    local l_max : i64 = (ji ((jm_size_0 this) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) < 0:i64)))
        (jm_setSelectedIndex_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_index) > (deref l_max))))
            (jm_setSelectedIndex_1__hI this (deref l_max))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_setSelectedIndex_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return -1:i64
# jsig ScrollSelectionForm__m_isInForm_1__pO__xGPoint i64 i64 -> i64
fn ScrollSelectionForm__m_isInForm_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    if (jt (jm_isInside_6__hUUIIII (ScrollSelectionForm__uget_rectangleCollisionUtil this) (ScrollSelectionForm__uget_x this) (ji ((ScrollSelectionForm__uget_y this) - (ScrollSelectionForm__uget_halfBorder this))) (ji ((jm_getMaxX_0 (ScrollSelectionForm__uget_rectangle this)) + (ScrollSelectionForm__uget_border this))) (ji ((jm_getMaxY_0 (ScrollSelectionForm__uget_rectangle this)) + (ScrollSelectionForm__uget_border this))) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point))))
        (jm_putF_3__hSOS (ScrollSelectionForm__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_toString_1__hO__xGPoint (StringUtil__s_getInstance_0) (deref l_point))) (ScrollSelectionForm__sget_INSIDE_FORM))) this (ScrollSelectionForm__sget_IS_IN_FORM))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    return 0:i64
# jsig ScrollSelectionForm__m_paintItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_paintItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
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
    (jm_paintXY_3__hOII__xGraphics_int_int (deref l_item) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getMinimumWidth_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getMinimumHeight_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jm_getButtonBasicColor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedBorder : i64 = 3:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (ji ((ji ((deref l_x) - (ScrollSelectionForm__uget_halfBorder this))) - (deref l_adjustedBorder))) (ji ((ji ((deref l_y) - (ScrollSelectionForm__uget_halfBorder this))) - (deref l_adjustedBorder))) (ji ((ji ((deref l_width) + (ScrollSelectionForm__uget_border this))) + (ScrollSelectionForm__uget_adjustedExtraBorder this))) (ji ((ji ((deref l_height) + (ScrollSelectionForm__uget_border this))) + (ScrollSelectionForm__uget_adjustedExtraBorder this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int (ScrollSelectionForm__uget_scrollSelectionFormFormTypeItemIndexPaintable this) (deref l_graphics) (deref l_index) (deref l_item) (deref l_x) (deref l_y))
# jsig ScrollSelectionForm__m_paintUnselectedItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionForm__m_paintUnselectedItem_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_x p_y)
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
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jm_getButtonBasicColor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintUnselected_3__hOII__xGraphics_int_int (deref l_item) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int (ScrollSelectionForm__uget_scrollSelectionFormFormTypeItemIndexPaintable this) (deref l_graphics) (deref l_index) (deref l_item) (deref l_x) (deref l_y))
# jsig ScrollSelectionForm__m_getDiffX_1__pO__xABCustomItem i64 i64 -> i64
fn ScrollSelectionForm__m_getDiffX_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return 0:i64
# jsig ScrollSelectionForm__m_getDx_0 i64 -> i64
fn ScrollSelectionForm__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollSelectionForm__uget_x this)
# jsig ScrollSelectionForm__m_getDy_0 i64 -> i64
fn ScrollSelectionForm__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollSelectionForm__uget_y this)
# jsig ScrollSelectionForm__m_setButtonBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn ScrollSelectionForm__m_setButtonBasicColor_1__pO__xBasicColor (this p_buttonBasicColor)
    returning i64
    let this = (jI this)
    let p_buttonBasicColor = (jI p_buttonBasicColor)
    local l_buttonBasicColor : i64 = p_buttonBasicColor
    (ScrollSelectionForm__uset_buttonBasicColor this (deref l_buttonBasicColor))
    return 0:i64
# jsig ScrollSelectionForm__m_getButtonBasicColor_0 i64 -> i64
fn ScrollSelectionForm__m_getButtonBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollSelectionForm__uget_buttonBasicColor this)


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
# jclass ScrollCurrentSelectionForm extends ScrollSelectionForm implements UpdateMyFontInterface
# jfield ScrollCurrentSelectionForm moveForSmallScreen updateMyFontProcessor myFontProcessor processor preItemIndexDx dx dy maxWidth
global ScrollCurrentSelectionForm__sinit = 0:i64
# jsig ScrollCurrentSelectionForm__clinit -> i64
fn ScrollCurrentSelectionForm__clinit ()
    returning i64
    if ((deref ScrollCurrentSelectionForm__sinit) != 0:i64)
        return 0:i64
    ScrollCurrentSelectionForm__sinit = 1:i64
    (ScrollSelectionForm__clinit)
    return 0:i64
# jsig ScrollCurrentSelectionForm__initFields i64 -> i64
fn ScrollCurrentSelectionForm__initFields (this)
    returning i64
    let this = (jI this)
    (ScrollCurrentSelectionForm__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_myFontProcessor this (ScrollCurrentSelectionForm__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_processor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_preItemIndexDx this (ItemIndexDx__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_maxWidth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollCurrentSelectionForm__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__init_8 (this p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_adjustedExtraBorder = (jI p_adjustedExtraBorder)
    let p_moveForSmallScreen = (jI p_moveForSmallScreen)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_formPaintableFactory : i64 = p_formPaintableFactory
    local l_border : i64 = p_border
    local l_adjustedExtraBorder : i64 = p_adjustedExtraBorder
    local l_moveForSmallScreen : i64 = p_moveForSmallScreen
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ScrollSelectionForm__init_7 this (deref l_title) (deref l_items) (deref l_formPaintableFactory) (deref l_border) (deref l_adjustedExtraBorder) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__initFields this)
    (ScrollCurrentSelectionForm__uset_moveForSmallScreen this (deref l_moveForSmallScreen))
    return 0:i64
# jsig ScrollCurrentSelectionForm__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__new_8 (p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_adjustedExtraBorder = (jI p_adjustedExtraBorder)
    let p_moveForSmallScreen = (jI p_moveForSmallScreen)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ScrollCurrentSelectionForm__clinit)
    local this : i64 = (jnew (deref jcid_ScrollCurrentSelectionForm) (deref jsize_ScrollCurrentSelectionForm))
    (ScrollCurrentSelectionForm__init_8 (deref this) p_title p_items p_formPaintableFactory p_border p_adjustedExtraBorder p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollCurrentSelectionForm__m_init_2__pOO__xRectangle_FormType i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_init_2__pOO__xRectangle_FormType (this p_rectangle p_formType)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    (ScrollSelectionForm__m_init_2__hOO__xRectangle_FormType this (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_formType) == (jgetf_TEMP_HORIZONTAL_FORM (deref l_formTypeFactory)))))
        (ScrollCurrentSelectionForm__uset_processor this (TempHorizontalFormProcessor__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ScrollCurrentSelectionForm__uset_preItemIndexDx this (TempHorizontalItemIndexDx__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_formType) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory)))))
            (ScrollCurrentSelectionForm__uset_processor this (HorizontalFormProcessor__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (ScrollCurrentSelectionForm__uset_preItemIndexDx this (HorizontalItemIndexDx__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_formType) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
                (ScrollCurrentSelectionForm__uset_processor this (VerticalFormProcessor__new_1 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (ScrollCurrentSelectionForm__uset_preItemIndexDx this (VerticalItemIndexDx__new_1 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((deref l_formType) == (jgetf_NULL_FORM_TYPE (deref l_formTypeFactory)))))
                    _;
                else
                    (jm_putF_3__hSOS (ScrollCurrentSelectionForm__uget_logUtil this) (jgetf_UNK (deref l_formTypeFactory)) this (jgetf_INIT (ScrollCurrentSelectionForm__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    (ScrollCurrentSelectionForm__uset_myFontProcessor this (ScrollCurrentSelectionForm__uget_updateMyFontProcessor this))
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (ScrollCurrentSelectionForm__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_processTempHorizontalForm_0 i64 -> i64
fn ScrollCurrentSelectionForm__m_processTempHorizontalForm_0 (this)
    returning i64
    let this = (jI this)
    (ScrollCurrentSelectionForm__uset_dx this (ji ((ji ((ScrollCurrentSelectionForm__uget_x this) - 30:i64)) + (jishr (jm_getWidth_0 (ScrollCurrentSelectionForm__uget_rectangle this)) 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_dy this (ScrollCurrentSelectionForm__uget_y this))
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_processHorizontalForm_0 i64 -> i64
fn ScrollCurrentSelectionForm__m_processHorizontalForm_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalWidth : i64 = 0:i64
    local l_item : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75104 : bool = true
    loop ()
        if (not (deref jfirst_N75104))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75104 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_item = (jm_get_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_totalWidth = (ji ((deref l_totalWidth) + (ji ((jm_getMinimumWidth_0 (deref l_item)) + (ScrollCurrentSelectionForm__uget_border this)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_dx this (ji ((ji ((ScrollCurrentSelectionForm__uget_x this) + (jishr (jm_getWidth_0 (ScrollCurrentSelectionForm__uget_rectangle this)) 1:i64))) - (jishr (deref l_totalWidth) 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_dy this (ji ((ScrollCurrentSelectionForm__uget_y this) + (jishr (jm_getHeight_0 (ScrollCurrentSelectionForm__uget_rectangle this)) 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (ScrollCurrentSelectionForm__uget_moveForSmallScreen this))
        local l_maxTitleHeight : i64 = 175:i64
        if (jt (jb ((ScrollCurrentSelectionForm__uget_dy this) < (deref l_maxTitleHeight))))
            (ScrollCurrentSelectionForm__uset_dy this (deref l_maxTitleHeight))
            _;
        _;
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_processVerticalForm_0 i64 -> i64
fn ScrollCurrentSelectionForm__m_processVerticalForm_0 (this)
    returning i64
    let this = (jI this)
    local l_totalHeight : i64 = 0:i64
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item2 : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75661 : bool = true
    loop ()
        if (not (deref jfirst_N75661))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75661 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_item2 = (jm_get_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((ScrollCurrentSelectionForm__uget_maxWidth this) < (jm_getMinimumWidth_0 (deref l_item2)))))
            (ScrollCurrentSelectionForm__uset_maxWidth this (jm_getMinimumWidth_0 (deref l_item2)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_totalHeight = (ji ((deref l_totalHeight) + (ji ((jm_getMinimumHeight_0 (deref l_item2)) + (ScrollCurrentSelectionForm__uget_border this)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollCurrentSelectionForm__uset_dx this (jidiv (ji ((jm_getWidth_0 (ScrollCurrentSelectionForm__uget_rectangle this)) - (ScrollCurrentSelectionForm__uget_maxWidth this))) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 this) > 0:i64)))
        (ScrollCurrentSelectionForm__uset_dy this (ji ((ScrollCurrentSelectionForm__uget_y this) + (jidiv (ji ((jm_getHeight_0 (ScrollCurrentSelectionForm__uget_rectangle this)) - (deref l_totalHeight))) 2:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (ScrollCurrentSelectionForm__uget_moveForSmallScreen this))
            local l_maxTitleHeight : i64 = 175:i64
            if (jt (jb ((ScrollCurrentSelectionForm__uget_dy this) < (deref l_maxTitleHeight))))
                (ScrollCurrentSelectionForm__uset_dy this (deref l_maxTitleHeight))
                _;
            _;
        _;
    else
        (ScrollCurrentSelectionForm__uset_dy this (ScrollCurrentSelectionForm__uget_y this))
        _;
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_getXTempHorizontalForm_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_getXTempHorizontalForm_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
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
    return (jm_getDiffX_1__hO__xABCustomItem this (deref l_item))
# jsig ScrollCurrentSelectionForm__m_getXHorizontalForm_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_getXHorizontalForm_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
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
    return 0:i64
# jsig ScrollCurrentSelectionForm__m_getXVerticalForm_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_getXVerticalForm_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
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
    return (ji ((jm_getDiffX_1__hO__xABCustomItem this (deref l_item)) + (ScrollCurrentSelectionForm__uget_halfBorder this)))
# jsig ScrollCurrentSelectionForm__m_getDiffX_1__pO__xABCustomItem i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_getDiffX_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return (jishr (ji ((ScrollCurrentSelectionForm__uget_maxWidth this) - (jm_getMinimumWidth_0 (deref l_item)))) 1:i64)
# jsig ScrollCurrentSelectionForm__m_getDx_0 i64 -> i64
fn ScrollCurrentSelectionForm__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollCurrentSelectionForm__uget_dx this)
# jsig ScrollCurrentSelectionForm__m_getDy_0 i64 -> i64
fn ScrollCurrentSelectionForm__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollCurrentSelectionForm__uget_dy this)
# jsig ScrollCurrentSelectionForm__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ScrollCurrentSelectionForm__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        (jm_process_0 (ScrollCurrentSelectionForm__uget_processor this))
        if ((deref jexc) != 0:i64)
            break;
        local l_delta : i64 = 0:i64
        local l_deltaX : i64 = (jm_getDx_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_deltaY : i64 = (jm_getDy_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_item : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N77117 : bool = true
        loop ()
            if (not (deref jfirst_N77117))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77117 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_item = (jm_get_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_diffX : i64 = (jm_getDx_4__hIOII__xint_ABCustomItem_int_int (ScrollCurrentSelectionForm__uget_preItemIndexDx this) (deref l_index) (deref l_item) (ScrollCurrentSelectionForm__uget_dx this) (ScrollCurrentSelectionForm__uget_dy this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) == (jm_getSelectedIndex_0 this))))
                l_delta = (jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (ji ((deref l_deltaX) + (deref l_diffX))) (deref l_deltaY))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_paint_4__hOIII__xGraphics_int_int_int (ScrollCurrentSelectionForm__uget_paintable this) (deref l_graphics) (deref l_index) (ji ((deref l_deltaX) + (deref l_diffX))) (deref l_deltaY))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                l_delta = (jm_paintUnselectedItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (ji ((deref l_deltaX) + (deref l_diffX))) (deref l_deltaY))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_paint_4__hOIII__xGraphics_int_int_int (ScrollCurrentSelectionForm__uget_paintable this) (deref l_graphics) (deref l_index) (ji ((deref l_deltaX) + (deref l_diffX))) (deref l_deltaY))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((ScrollCurrentSelectionForm__uget_formType this) == (jgetf_TEMP_HORIZONTAL_FORM (deref l_formTypeFactory)))))
                _;
            else
                if (jt (jb ((ScrollCurrentSelectionForm__uget_formType this) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory)))))
                    l_deltaX = (deref l_delta)
                    _;
                else
                    if (jt (jb ((ScrollCurrentSelectionForm__uget_formType this) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
                        l_deltaY = (deref l_delta)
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
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ScrollCurrentSelectionForm__uget_logUtil this) (jgetf_EXCEPTION (ScrollCurrentSelectionForm__uget_commonStrings this)) this (jgetf_PAINT (ScrollCurrentSelectionForm__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


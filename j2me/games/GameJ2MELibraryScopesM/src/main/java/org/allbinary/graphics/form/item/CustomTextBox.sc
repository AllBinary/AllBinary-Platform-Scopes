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
# jpackage org.allbinary.graphics.form.item
# jclass CustomTextBox extends GameCommandCanvas implements RawKeyEventListener
# jfield CustomTextBox textFieldItem inputFactory
global CustomTextBox__sinit = 0:i64
# jsig CustomTextBox__clinit -> i64
fn CustomTextBox__clinit ()
    returning i64
    if ((deref CustomTextBox__sinit) != 0:i64)
        return 0:i64
    CustomTextBox__sinit = 1:i64
    (GameCommandCanvas__clinit)
    return 0:i64
# jsig CustomTextBox__initFields i64 -> i64
fn CustomTextBox__initFields (this)
    returning i64
    let this = (jI this)
    (CustomTextBox__uset_inputFactory this (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTextBox__init_8 (this p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    let p_maxSize = (jI p_maxSize)
    let p_constraints = (jI p_constraints)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_cmdListener : i64 = p_cmdListener
    local l_label : i64 = p_label
    local l_text : i64 = p_text
    local l_maxSize : i64 = p_maxSize
    local l_constraints : i64 = p_constraints
    local l_font : i64 = p_font
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (GameCommandCanvas__init_4 this (deref l_cmdListener) (deref l_label) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textFieldItem : i64 = (ABTextFieldItem__new_10 this (TextItemVisitor__new_0) (jgetf_EMPTY_STRING (deref l_stringUtil)) (jgetf_EMPTY_STRING (deref l_stringUtil)) (deref l_maxSize) 0:i64 (jgetf_EMPTY_STRING (deref l_stringUtil)) (deref l_font) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setString_1__hS (deref l_textFieldItem) (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__uset_textFieldItem this (deref l_textFieldItem))
    (jm_setTitle_1__hS this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTextBox__new_8 (p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    let p_maxSize = (jI p_maxSize)
    let p_constraints = (jI p_constraints)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CustomTextBox__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextBox) (deref jsize_CustomTextBox))
    (CustomTextBox__init_8 (deref this) p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomTextBox__m_submit_0 i64 -> i64
fn CustomTextBox__m_submit_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomTextBox__m_onEventRaw_3__pIIZ i64 i64 i64 i64 -> i64
fn CustomTextBox__m_onEventRaw_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    (jm_putF_3__hSOS (CustomTextBox__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START (CustomTextBox__uget_commonStrings this))) (deref l_keyCode))) this (jr_str "onEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_keyPressed_1__pI i64 i64 -> i64
fn CustomTextBox__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_keyReleased_1__pI i64 i64 -> i64
fn CustomTextBox__m_keyReleased_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyReleasedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_keyRepeated_1__pI i64 i64 -> i64
fn CustomTextBox__m_keyRepeated_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyRepeatedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn CustomTextBox__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    loop ()
        (jm_putF_3__hSOU (CustomTextBox__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_keyCode))) this (jgetf_KEY_PRESSED (CustomTextBox__uget_gameInputStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_platformKeyFactory : i64 = (PlatformKeyFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_input : i64 = (jm_getInstanceById_1__hI (CustomTextBox__uget_inputFactory this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isSubmission_1__hO__xInput (deref l_platformKeyFactory) (deref l_input)))
            (jm_submit_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_keyPressed_1__hI (CustomTextBox__uget_textFieldItem this) (deref l_keyCode))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (CustomTextBox__uget_logUtil this) (jgetf_EXCEPTION (CustomTextBox__uget_commonStrings this)) this (jgetf_KEY_PRESSED (CustomTextBox__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_keyReleasedByDevice_2__pII i64 i64 i64 -> i64
fn CustomTextBox__m_keyReleasedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64
# jsig CustomTextBox__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CustomTextBox__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hU (deref l_graphics) (CustomTextBox__uget_backgroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIII (deref l_graphics) 0:i64 0:i64 (jm_getLastWidth_0 (CustomTextBox__uget_displayInfo this)) (jm_getLastHeight_0 (CustomTextBox__uget_displayInfo this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hU (deref l_graphics) (CustomTextBox__uget_foregroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (J2MEUtil__s_isJ2ME_0)))
        (jm_drawString_4__hUIII (deref l_graphics) (jm_getTitle_0 this) 8:i64 1:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) 8:i64 (ji ((jm_getHeight_0 (jm_getFont_0 (deref l_graphics))) + 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CustomTextBox__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (CustomTextBox__uget_textFieldItem this) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox__m_getTextFieldItem_0 i64 -> i64
fn CustomTextBox__m_getTextFieldItem_0 (this)
    returning i64
    let this = (jI this)
    return (CustomTextBox__uget_textFieldItem this)


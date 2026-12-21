#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.animation.text
# jclass CustomTextBoxIndexedAnimation extends IndexedAnimation implements RawKeyEventListener UpdateMyFontInterface TextInterface
# jfield CustomTextBoxIndexedAnimation customTextBox lastText hasChanged textChangeListener
global CustomTextBoxIndexedAnimation__sinit = 0:i64
# jsig CustomTextBoxIndexedAnimation__clinit -> i64
fn CustomTextBoxIndexedAnimation__clinit ()
    returning i64
    if ((deref CustomTextBoxIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    CustomTextBoxIndexedAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__initFields i64 -> i64
fn CustomTextBoxIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (CustomTextBoxIndexedAnimation__uset_lastText this (jgetf_INIT_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimation__uset_hasChanged this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimation__uset_textChangeListener this (TextChangeListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__init_1 i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__init_1 (this p_customTextBox)
    returning i64
    let this = (jI this)
    let p_customTextBox = (jI p_customTextBox)
    local l_customTextBox : i64 = p_customTextBox
    (IndexedAnimation__init_1 this (AnimationBehavior__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimation__initFields this)
    (CustomTextBoxIndexedAnimation__uset_customTextBox this (deref l_customTextBox))
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__new_1 i64 -> i64
fn CustomTextBoxIndexedAnimation__new_1 (p_customTextBox)
    returning i64
    let p_customTextBox = (jI p_customTextBox)
    (CustomTextBoxIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextBoxIndexedAnimation) (deref jsize_CustomTextBoxIndexedAnimation))
    (CustomTextBoxIndexedAnimation__init_1 (deref this) p_customTextBox)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomTextBoxIndexedAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_setForegroundBasicColorP_1__hO__xBasicColor (jm_getTextFieldItem_0 (CustomTextBoxIndexedAnimation__uget_customTextBox this)) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_setBackgroundBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_setBackgroundBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_setBackgroundBasicColorP_1__hO__xBasicColor (jm_getTextFieldItem_0 (CustomTextBoxIndexedAnimation__uget_customTextBox this)) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener i64 i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener (this p_text p_textChangeListener)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_textChangeListener = (jI p_textChangeListener)
    local l_text : i64 = p_text
    local l_textChangeListener : i64 = p_textChangeListener
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimation__uset_textChangeListener this (deref l_textChangeListener))
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onMeasure_0 (CustomTextBoxIndexedAnimation__uget_textChangeListener this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimation__uset_textChangeListener this (TextChangeListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_setText_1__pS i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    if (jt (jb ((CustomTextBoxIndexedAnimation__uget_lastText this) != (deref l_text))))
        (CustomTextBoxIndexedAnimation__uset_hasChanged this 1:i64)
        (CustomTextBoxIndexedAnimation__uset_lastText this (deref l_text))
        (jm_setString_1__hS (jm_getTextFieldItem_0 (CustomTextBoxIndexedAnimation__uget_customTextBox this)) (deref l_text))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_getText_0 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getString_0 (jm_getTextFieldItem_0 (CustomTextBoxIndexedAnimation__uget_customTextBox this)))
# jsig CustomTextBoxIndexedAnimation__m_onEventRaw_3__pIIZ i64 i64 i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_onEventRaw_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    (jm_onEventRaw_3__hIIZ (CustomTextBoxIndexedAnimation__uget_customTextBox this) (deref l_keyCode) (deref l_deviceId) (deref l_repeated))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_getFontHeight_0 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_getFontHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFontHeight_0 (jm_getTextFieldItem_0 (CustomTextBoxIndexedAnimation__uget_customTextBox this)))
# jsig CustomTextBoxIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (CustomTextBoxIndexedAnimation__uget_customTextBox this) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig CustomTextBoxIndexedAnimation__m_getWidth_0 i64 -> i64
fn CustomTextBoxIndexedAnimation__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (IndexedAnimation__m_getWidth_0 this)


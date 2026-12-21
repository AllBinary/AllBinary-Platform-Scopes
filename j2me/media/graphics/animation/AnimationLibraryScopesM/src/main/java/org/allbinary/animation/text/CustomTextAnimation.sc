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
# jpackage org.allbinary.animation.text
# jclass CustomTextAnimation extends TextAnimation implements TextInterface
# jfield CustomTextAnimation fontDebugFactory fontSize font lastText hasChanged textWidth
global CustomTextAnimation__sinit = 0:i64
# jsig CustomTextAnimation__clinit -> i64
fn CustomTextAnimation__clinit ()
    returning i64
    if ((deref CustomTextAnimation__sinit) != 0:i64)
        return 0:i64
    CustomTextAnimation__sinit = 1:i64
    (TextAnimation__clinit)
    return 0:i64
# jsig CustomTextAnimation__initFields i64 -> i64
fn CustomTextAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (CustomTextAnimation__uset_fontDebugFactory this (FontDebugFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimation__uset_lastText this (jgetf_INIT_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimation__uset_hasChanged this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimation__init_3 i64 i64 i64 i64 -> i64
fn CustomTextAnimation__init_3 (this p_text p_fontSize p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_text : i64 = p_text
    local l_fontSize : i64 = p_fontSize
    local l_animationBehavior : i64 = p_animationBehavior
    (TextAnimation__init_2 this (deref l_text) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimation__initFields this)
    (CustomTextAnimation__uset_fontSize this (deref l_fontSize))
    (CustomTextAnimation__uset_font this (Font__s_getFont_3__hIII (Font__sget_FACE_SYSTEM) (Font__sget_STYLE_PLAIN) (deref l_fontSize)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimation__new_3 i64 i64 i64 -> i64
fn CustomTextAnimation__new_3 (p_text p_fontSize p_animationBehavior)
    returning i64
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_animationBehavior = (jI p_animationBehavior)
    (CustomTextAnimation__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextAnimation) (deref jsize_CustomTextAnimation))
    (CustomTextAnimation__init_3 (deref this) p_text p_fontSize p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomTextAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CustomTextAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (CustomTextAnimation__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_existingFont : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_2__hOO (CustomTextAnimation__uget_fontDebugFactory this) (CustomTextAnimation__uget_font this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__m_paintXYNoUpdate_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_2__hOO__xFont_Graphics (CustomTextAnimation__uget_fontDebugFactory this) (deref l_existingFont) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimation__m_setScale_2__pDD i64 i64 i64 -> i64
fn CustomTextAnimation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    if (jt (jb ((jf (deref l_scaleX)) != (jf (deref l_scaleY)))))
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (CustomTextAnimation__uset_hasChanged this 1:i64)
    (CustomTextAnimation__uset_font this (Font__s_getFont_3__hIII (Font__sget_FACE_SYSTEM) (Font__sget_STYLE_PLAIN) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (CustomTextAnimation__uget_fontSize this)))) * (jf (deref l_scaleX))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener i64 i64 i64 -> i64
fn CustomTextAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener (this p_text p_textChangeListener)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_textChangeListener = (jI p_textChangeListener)
    local l_text : i64 = p_text
    local l_textChangeListener : i64 = p_textChangeListener
    (TextAnimation__m_setTextWithOnMeasure_2__hSO__xString_TextChangeListener this (deref l_text) (deref l_textChangeListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimation__m_setText_1__pS i64 i64 -> i64
fn CustomTextAnimation__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    if (jt (jb ((CustomTextAnimation__uget_lastText this) != (deref l_text))))
        (CustomTextAnimation__uset_hasChanged this 1:i64)
        (CustomTextAnimation__uset_lastText this (deref l_text))
        (TextAnimation__m_setText_1__hS this (deref l_text))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CustomTextAnimation__m_getText_0 i64 -> i64
fn CustomTextAnimation__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (CustomTextAnimation__uget_lastText this)
# jsig CustomTextAnimation__m_getWidth_0 i64 -> i64
fn CustomTextAnimation__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    if (jt (CustomTextAnimation__uget_hasChanged this))
        (CustomTextAnimation__uset_textWidth this (jm_stringWidth_1__hU (CustomTextAnimation__uget_font this) (jr_aget (CustomTextAnimation__uget_textArrayP this) 0:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (CustomTextAnimation__uset_hasChanged this 0:i64)
        _;
    return (CustomTextAnimation__uget_textWidth this)
# jsig CustomTextAnimation__m_getFontHeight_0 i64 -> i64
fn CustomTextAnimation__m_getFontHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (CustomTextAnimation__uget_font this))


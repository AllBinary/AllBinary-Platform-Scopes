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
# jclass TextAnimation extends IndexedAnimation implements UpdateMyFontInterface
# jfield TextAnimation updateMyFontProcessor myFontProcessor textArrayP anchor fontHeight offsetY textChangeListener
global TextAnimation__sinit = 0:i64
global TextAnimation__sv_fontTextureOffset = 0:i64
# jsig TextAnimation__sget_fontTextureOffset -> i64
fn TextAnimation__sget_fontTextureOffset ()
    returning i64
    (TextAnimation__clinit)
    return (deref TextAnimation__sv_fontTextureOffset)
# jsig TextAnimation__sset_fontTextureOffset i64 -> i64
fn TextAnimation__sset_fontTextureOffset (v)
    returning i64
    let v = (jI v)
    (TextAnimation__clinit)
    TextAnimation__sv_fontTextureOffset = v
    return v
# jsig TextAnimation__clinit -> i64
fn TextAnimation__clinit ()
    returning i64
    if ((deref TextAnimation__sinit) != 0:i64)
        return 0:i64
    TextAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    TextAnimation__sv_fontTextureOffset = 1:i64
    return 0:i64
# jsig TextAnimation__initFields i64 -> i64
fn TextAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (TextAnimation__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_myFontProcessor this (TextAnimation__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_textArrayP this (jgetf_ONE_EMPTY_STRING_ARRAY (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_offsetY this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_textChangeListener this (TextChangeListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextAnimation__s_isFontTextureOffset_0 -> i64
fn TextAnimation__s_isFontTextureOffset_0 ()
    returning i64
    (TextAnimation__clinit)
    return (TextAnimation__sget_fontTextureOffset)
# jsig TextAnimation__s_setFontTextureOffset_1__pZ i64 -> i64
fn TextAnimation__s_setFontTextureOffset_1__pZ (p_fontTextureOffset)
    returning i64
    let p_fontTextureOffset = (jI p_fontTextureOffset)
    (TextAnimation__clinit)
    local l_fontTextureOffset : i64 = p_fontTextureOffset
    (TextAnimation__sset_fontTextureOffset (deref l_fontTextureOffset))
    return 0:i64
# jsig TextAnimation__init_2 i64 i64 i64 -> i64
fn TextAnimation__init_2 (this p_text p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_text : i64 = p_text
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__initFields this)
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextAnimation__new_2 i64 i64 -> i64
fn TextAnimation__new_2 (p_text p_animationBehavior)
    returning i64
    let p_text = (jI p_text)
    let p_animationBehavior = (jI p_animationBehavior)
    (TextAnimation__clinit)
    local this : i64 = (jnew (deref jcid_TextAnimation) (deref jsize_TextAnimation))
    (TextAnimation__init_2 (deref this) p_text p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextAnimation__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn TextAnimation__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedFontHeight : i64 = (jr_d2i (jd (0.0:f64 - (jf (jd ((jf (jl2d (TextAnimation__uget_fontHeight this))) * (jf (jd 2.0:f64))))))))
    (TextAnimation__uset_offsetY this (do (if (jt (jb ((jt (TextAnimation__sget_fontTextureOffset)) and (jt (jm_isJOGL_0 (SWTJOGLProcessor__s_getInstance_0)))))) (deref l_adjustedFontHeight)) (else 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onMeasure_0 (TextAnimation__uget_textChangeListener this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_textChangeListener this (TextChangeListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextAnimation__m_nextFrame_0 i64 -> i64
fn TextAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TextAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (TextAnimation__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXYNoUpdate_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextAnimation__m_paintXYNoUpdate_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TextAnimation__m_paintXYNoUpdate_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOUI (TextAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (TextAnimation__uget_textArrayP this))
    local l_index : i64 = 0:i64
    local jfirst_N70257 : bool = true
    loop ()
        if (not (deref jfirst_N70257))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70257 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_drawString_4__hSIII (deref l_graphics) (jr_aget (TextAnimation__uget_textArrayP this) (deref l_index)) (deref l_x) (ji ((ji ((deref l_y) + (TextAnimation__uget_offsetY this))) + (ji ((deref l_index) * (TextAnimation__uget_fontHeight this))))) (TextAnimation__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener i64 i64 i64 -> i64
fn TextAnimation__m_setTextWithOnMeasure_2__pSO__xString_TextChangeListener (this p_text p_textChangeListener)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_textChangeListener = (jI p_textChangeListener)
    local l_text : i64 = p_text
    local l_textChangeListener : i64 = p_textChangeListener
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextAnimation__uset_textChangeListener this (deref l_textChangeListener))
    return 0:i64
# jsig TextAnimation__m_setText_1__pS i64 i64 -> i64
fn TextAnimation__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_length_0 (deref l_text)) > 0:i64)))
        local l_index : i64 = 0:i64
        local l_startIndex : i64 = 0:i64
        local l_endIndex : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_index) >= 0:i64)))
                l_startIndex = (deref l_index)
                l_index = (String__m_indexOfChar_2 (deref l_text) 10:i64 (deref l_startIndex))
                if ((deref jexc) != 0:i64)
                    break;
                l_endIndex = (deref l_index)
                if (jt (jb ((deref l_index) < 0:i64)))
                    l_endIndex = (jm_length_0 (deref l_text))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hS (deref l_list) (jm_substring_2__hII (deref l_text) (deref l_startIndex) (deref l_endIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_index) < 0:i64)))
                    break;
                l_index = (ji ((deref l_index) + 1:i64))
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        local l_textArray : i64 = (jr_newArray (jm_size_0 (deref l_list)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71330 : bool = true
        loop ()
            if (not (deref jfirst_N71330))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71330 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jr_aset (deref l_textArray) (deref l_index) (jm_get_1__hI (deref l_list) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TextAnimation__uset_textArrayP this (deref l_textArray))
        _;
    else
        (TextAnimation__uset_textArrayP this (jgetf_ONE_EMPTY_STRING_ARRAY (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TextAnimation__uset_myFontProcessor this (TextAnimation__uget_updateMyFontProcessor this))
    return 0:i64
# jsig TextAnimation__m_getTextArray_0 i64 -> i64
fn TextAnimation__m_getTextArray_0 (this)
    returning i64
    let this = (jI this)
    return (TextAnimation__uget_textArrayP this)
# jsig TextAnimation__m_getFontHeight_0 i64 -> i64
fn TextAnimation__m_getFontHeight_0 (this)
    returning i64
    let this = (jI this)
    return (TextAnimation__uget_fontHeight this)


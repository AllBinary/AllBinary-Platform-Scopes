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
# jpackage org.allbinary.graphics.color
# jclass BasicColor extends Object
# jfield BasicColor name value redComponent greenComponent blueComponent alphaComponent red green blue alpha
global BasicColor__sinit = 0:i64
# jsig BasicColor__clinit -> i64
fn BasicColor__clinit ()
    returning i64
    if ((deref BasicColor__sinit) != 0:i64)
        return 0:i64
    BasicColor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicColor__initFields i64 -> i64
fn BasicColor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicColor__init_3 i64 i64 i64 i64 -> i64
fn BasicColor__init_3 (this p_alphaValue p_value p_name)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_value = (jI p_value)
    let p_name = (jI p_name)
    local l_alphaValue : i64 = p_alphaValue
    local l_value : i64 = p_value
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColor__initFields this)
    (BasicColor__uset_name this (deref l_name))
    local l_tempValue : i64 = 0:i64
    local l_basicColorUtil : i64 = (BasicColorUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jgetf_isAlpha (deref l_basicColorUtil)))
        if (jt (jgetf_ffOpaque (deref l_basicColorUtil)))
            l_tempValue = ((deref l_alphaValue) | (deref l_value))
            _;
        else
            l_tempValue = (0:i64 | (deref l_value))
            _;
        _;
    else
        l_tempValue = (deref l_value)
        _;
    local l_alphaInt : i64 = ((jishr (deref l_tempValue) 24:i64) & 255:i64)
    (BasicColor__uset_alpha this (jr_i16 (deref l_alphaInt)))
    (BasicColor__uset_alphaComponent this (jd2f (jd ((jf (jd2f (jl2d (deref l_alphaInt)))) / (jf (jd 255.0:f64))))))
    local l_redInt : i64 = ((jishr (deref l_tempValue) 16:i64) & 255:i64)
    (BasicColor__uset_red this (jr_i16 (deref l_redInt)))
    (BasicColor__uset_redComponent this (jd2f (jd ((jf (jd2f (jl2d (deref l_redInt)))) / (jf (jd 255.0:f64))))))
    local l_greenInt : i64 = ((jishr (deref l_tempValue) 8:i64) & 255:i64)
    (BasicColor__uset_green this (jr_i16 (deref l_greenInt)))
    (BasicColor__uset_greenComponent this (jd2f (jd ((jf (jd2f (jl2d (deref l_greenInt)))) / (jf (jd 255.0:f64))))))
    local l_blueInt : i64 = ((deref l_tempValue) & 255:i64)
    (BasicColor__uset_blue this (jr_i16 (deref l_blueInt)))
    (BasicColor__uset_blueComponent this (jd2f (jd ((jf (jd2f (jl2d (deref l_blueInt)))) / (jf (jd 255.0:f64))))))
    (BasicColor__uset_value this (deref l_tempValue))
    return 0:i64
# jsig BasicColor__new_3 i64 i64 i64 -> i64
fn BasicColor__new_3 (p_alphaValue p_value p_name)
    returning i64
    let p_alphaValue = (jI p_alphaValue)
    let p_value = (jI p_value)
    let p_name = (jI p_name)
    (BasicColor__clinit)
    local this : i64 = (jnew (deref jcid_BasicColor) (deref jsize_BasicColor))
    (BasicColor__init_3 (deref this) p_alphaValue p_value p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColor__m_intValue_0 i64 -> i64
fn BasicColor__m_intValue_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_value this)
# jsig BasicColor__m_toInt_0 i64 -> i64
fn BasicColor__m_toInt_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_value this)
# jsig BasicColor__m_toString_0 i64 -> i64
fn BasicColor__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "BasicColor: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Alpha: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (BasicColor__uget_alpha this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Red: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (BasicColor__uget_red this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Green: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (BasicColor__uget_green this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Blue: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (BasicColor__uget_blue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (BasicColor__uget_value this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicColor__m_getName_0 i64 -> i64
fn BasicColor__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_name this)
# jsig BasicColor__m_getRedComponent_0 i64 -> i64
fn BasicColor__m_getRedComponent_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_redComponent this)
# jsig BasicColor__m_getGreenComponent_0 i64 -> i64
fn BasicColor__m_getGreenComponent_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_greenComponent this)
# jsig BasicColor__m_getBlueComponent_0 i64 -> i64
fn BasicColor__m_getBlueComponent_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_blueComponent this)
# jsig BasicColor__m_getAlphaComponent_0 i64 -> i64
fn BasicColor__m_getAlphaComponent_0 (this)
    returning i64
    let this = (jI this)
    return (BasicColor__uget_alphaComponent this)


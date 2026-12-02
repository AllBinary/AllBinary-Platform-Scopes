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
# jclass BasicColorUtil extends Object
# jfield BasicColorUtil ZERO_ARRAY ALPHA isAlpha ffOpaque
global BasicColorUtil__sinit = 0:i64
global BasicColorUtil__sv_instance = 0:i64
# jsig BasicColorUtil__sget_instance -> i64
fn BasicColorUtil__sget_instance ()
    returning i64
    (BasicColorUtil__clinit)
    return (deref BasicColorUtil__sv_instance)
# jsig BasicColorUtil__sset_instance i64 -> i64
fn BasicColorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicColorUtil__clinit)
    BasicColorUtil__sv_instance = v
    return v
# jsig BasicColorUtil__clinit -> i64
fn BasicColorUtil__clinit ()
    returning i64
    if ((deref BasicColorUtil__sinit) != 0:i64)
        return 0:i64
    BasicColorUtil__sinit = 1:i64
    (Object__clinit)
    BasicColorUtil__sv_instance = (BasicColorUtil__new_0)
    return 0:i64
# jsig BasicColorUtil__initFields i64 -> i64
fn BasicColorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BasicColorUtil__uset_ZERO_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorUtil__uset_ALPHA this (ji 4278190080:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorUtil__uset_isAlpha this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorUtil__uset_ffOpaque this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorUtil__init_0 i64 -> i64
fn BasicColorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicColorUtil__initFields this)
# jsig BasicColorUtil__new_0 -> i64
fn BasicColorUtil__new_0 ()
    returning i64
    (BasicColorUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorUtil) (deref jsize_BasicColorUtil))
    (BasicColorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorUtil__s_getInstance_0 -> i64
fn BasicColorUtil__s_getInstance_0 ()
    returning i64
    (BasicColorUtil__clinit)
    return (BasicColorUtil__sget_instance)
# jsig BasicColorUtil__m_getRGB_3__pIII i64 i64 i64 i64 -> i64
fn BasicColorUtil__m_getRGB_3__pIII (this p_red p_green p_blue)
    returning i64
    let this = (jI this)
    let p_red = (jI p_red)
    let p_green = (jI p_green)
    let p_blue = (jI p_blue)
    local l_red : i64 = p_red
    local l_green : i64 = p_green
    local l_blue : i64 = p_blue
    local l_value : i64 = 0:i64
    if (jt (BasicColorUtil__uget_isAlpha this))
        if (jt (BasicColorUtil__uget_ffOpaque this))
            l_value = (BasicColorUtil__uget_ALPHA this)
            _;
        _;
    l_value = ((jishl (deref l_red) 16:i64) | (deref l_value))
    l_value = ((jishl (deref l_green) 8:i64) | (deref l_value))
    l_value = ((deref l_blue) | (deref l_value))
    return (deref l_value)
# jsig BasicColorUtil__m_getARGB_4__pIIII i64 i64 i64 i64 i64 -> i64
fn BasicColorUtil__m_getARGB_4__pIIII (this p_alphaValue p_r p_g p_b)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_r = (jI p_r)
    let p_g = (jI p_g)
    let p_b = (jI p_b)
    local l_alphaValue : i64 = p_alphaValue
    local l_r : i64 = p_r
    local l_g : i64 = p_g
    local l_b : i64 = p_b
    return (ji ((ji ((ji (((jishl (deref l_alphaValue) 24:i64) & (BasicColorUtil__uget_ALPHA this)) + ((jishl (deref l_r) 16:i64) & 16711680:i64))) + ((jishl (deref l_g) 8:i64) & 65280:i64))) + ((deref l_b) & 255:i64)))
# jsig BasicColorUtil__m_get_2__pII i64 i64 i64 -> i64
fn BasicColorUtil__m_get_2__pII (this p_alphaValue p_color)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_color = (jI p_color)
    local l_alphaValue : i64 = p_alphaValue
    local l_color : i64 = p_color
    return (ji (((jishl (deref l_alphaValue) 24:i64) & (BasicColorUtil__uget_ALPHA this)) + (deref l_color)))
# jsig BasicColorUtil__m_invert_1__pI i64 i64 -> i64
fn BasicColorUtil__m_invert_1__pI (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    return ((ji (16777215:i64 - (deref l_color))) | (BasicColorUtil__uget_ALPHA this))


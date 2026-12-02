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
# jpackage org.allbinary.media.image.comparison.color
# jclass ColorDelta extends Object implements CacheableInterface
# jfield ColorDelta rgb1 rgb2 key
global ColorDelta__sinit = 0:i64
# jsig ColorDelta__clinit -> i64
fn ColorDelta__clinit ()
    returning i64
    if ((deref ColorDelta__sinit) != 0:i64)
        return 0:i64
    ColorDelta__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ColorDelta__initFields i64 -> i64
fn ColorDelta__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorDelta__init_2 i64 i64 i64 -> i64
fn ColorDelta__init_2 (this p_rgb1 p_rgb2)
    returning i64
    let this = (jI this)
    let p_rgb1 = (jI p_rgb1)
    let p_rgb2 = (jI p_rgb2)
    local l_rgb1 : i64 = p_rgb1
    local l_rgb2 : i64 = p_rgb2
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorDelta__initFields this)
    (jm_setRgb1_1__hI this (deref l_rgb1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRgb2_1__hI this (deref l_rgb2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorDelta__uset_key this (ColorDelta__s_getKey_2__hII (deref l_rgb1) (deref l_rgb2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorDelta__new_2 i64 i64 -> i64
fn ColorDelta__new_2 (p_rgb1 p_rgb2)
    returning i64
    let p_rgb1 = (jI p_rgb1)
    let p_rgb2 = (jI p_rgb2)
    (ColorDelta__clinit)
    local this : i64 = (jnew (deref jcid_ColorDelta) (deref jsize_ColorDelta))
    (ColorDelta__init_2 (deref this) p_rgb1 p_rgb2)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorDelta__m_getKey_0 i64 -> i64
fn ColorDelta__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (ColorDelta__uget_key this)
# jsig ColorDelta__s_getKey_2__pII i64 i64 -> i64
fn ColorDelta__s_getKey_2__pII (p_rgb1 p_rgb2)
    returning i64
    let p_rgb1 = (jI p_rgb1)
    let p_rgb2 = (jI p_rgb2)
    (ColorDelta__clinit)
    local l_rgb1 : i64 = p_rgb1
    local l_rgb2 : i64 = p_rgb2
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_strOfLong (deref l_rgb1))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (jr_strOfLong (deref l_rgb2))))
# jsig ColorDelta__m_getRgb1_0 i64 -> i64
fn ColorDelta__m_getRgb1_0 (this)
    returning i64
    let this = (jI this)
    return (ColorDelta__uget_rgb1 this)
# jsig ColorDelta__m_setRgb1_1__pI i64 i64 -> i64
fn ColorDelta__m_setRgb1_1__pI (this p_rgb1)
    returning i64
    let this = (jI this)
    let p_rgb1 = (jI p_rgb1)
    local l_rgb1 : i64 = p_rgb1
    (ColorDelta__uset_rgb1 this (deref l_rgb1))
    return 0:i64
# jsig ColorDelta__m_getRgb2_0 i64 -> i64
fn ColorDelta__m_getRgb2_0 (this)
    returning i64
    let this = (jI this)
    return (ColorDelta__uget_rgb2 this)
# jsig ColorDelta__m_setRgb2_1__pI i64 i64 -> i64
fn ColorDelta__m_setRgb2_1__pI (this p_rgb2)
    returning i64
    let this = (jI this)
    let p_rgb2 = (jI p_rgb2)
    local l_rgb2 : i64 = p_rgb2
    (ColorDelta__uset_rgb2 this (deref l_rgb2))
    return 0:i64
# jsig ColorDelta__m_toString_0 i64 -> i64
fn ColorDelta__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "ColorDelta: ")) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getKey_0 this))) (jr_str " RGB1: ")) (jm_getRgb1_0 this)) (jr_str " RGB2: ")) (jm_getRgb2_0 this)))


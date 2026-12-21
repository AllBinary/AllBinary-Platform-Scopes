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
# jclass ColorCacheable extends Object implements CacheableInterface
# jfield ColorCacheable key color
global ColorCacheable__sinit = 0:i64
# jsig ColorCacheable__clinit -> i64
fn ColorCacheable__clinit ()
    returning i64
    if ((deref ColorCacheable__sinit) != 0:i64)
        return 0:i64
    ColorCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ColorCacheable__initFields i64 -> i64
fn ColorCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorCacheable__init_1 i64 i64 -> i64
fn ColorCacheable__init_1 (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorCacheable__initFields this)
    (ColorCacheable__uset_key this (deref l_key))
    (ColorCacheable__uset_color this (Color__new_1 (jm_intValue_0 (deref l_key))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorCacheable__new_1 i64 -> i64
fn ColorCacheable__new_1 (p_key)
    returning i64
    let p_key = (jI p_key)
    (ColorCacheable__clinit)
    local this : i64 = (jnew (deref jcid_ColorCacheable) (deref jsize_ColorCacheable))
    (ColorCacheable__init_1 (deref this) p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorCacheable__m_getKey_0 i64 -> i64
fn ColorCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (ColorCacheable__uget_key this)
# jsig ColorCacheable__m_getColor_0 i64 -> i64
fn ColorCacheable__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (ColorCacheable__uget_color this)
# jsig ColorCacheable__m_setColor_1__pO__xColor i64 i64 -> i64
fn ColorCacheable__m_setColor_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (ColorCacheable__uset_color this (deref l_color))
    return 0:i64


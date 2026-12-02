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
# jpackage org.allbinary.layer.event
# jclass ScrollMapEvent extends AllBinaryEventObject
# jfield ScrollMapEvent dx dy
global ScrollMapEvent__sinit = 0:i64
# jsig ScrollMapEvent__clinit -> i64
fn ScrollMapEvent__clinit ()
    returning i64
    if ((deref ScrollMapEvent__sinit) != 0:i64)
        return 0:i64
    ScrollMapEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig ScrollMapEvent__initFields i64 -> i64
fn ScrollMapEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollMapEvent__init_1 i64 i64 -> i64
fn ScrollMapEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapEvent__initFields this)
    return 0:i64
# jsig ScrollMapEvent__new_1 i64 -> i64
fn ScrollMapEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (ScrollMapEvent__clinit)
    local this : i64 = (jnew (deref jcid_ScrollMapEvent) (deref jsize_ScrollMapEvent))
    (ScrollMapEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollMapEvent__m_setDx_1__pI i64 i64 -> i64
fn ScrollMapEvent__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (ScrollMapEvent__uset_dx this (deref l_dx))
    return 0:i64
# jsig ScrollMapEvent__m_getDx_0 i64 -> i64
fn ScrollMapEvent__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollMapEvent__uget_dx this)
# jsig ScrollMapEvent__m_setDy_1__pI i64 i64 -> i64
fn ScrollMapEvent__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (ScrollMapEvent__uset_dy this (deref l_dy))
    return 0:i64
# jsig ScrollMapEvent__m_getDy_0 i64 -> i64
fn ScrollMapEvent__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollMapEvent__uget_dy this)
# jsig ScrollMapEvent__m_setDxDy_2__pII i64 i64 i64 -> i64
fn ScrollMapEvent__m_setDxDy_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (ScrollMapEvent__uset_dx this (deref l_dx))
    (ScrollMapEvent__uset_dy this (deref l_dy))
    return 0:i64


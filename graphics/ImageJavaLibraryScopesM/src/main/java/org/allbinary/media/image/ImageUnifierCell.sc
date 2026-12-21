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
# jpackage org.allbinary.media.image
# jclass ImageUnifierCell extends Object
# jfield ImageUnifierCell width height
global ImageUnifierCell__sinit = 0:i64
# jsig ImageUnifierCell__clinit -> i64
fn ImageUnifierCell__clinit ()
    returning i64
    if ((deref ImageUnifierCell__sinit) != 0:i64)
        return 0:i64
    ImageUnifierCell__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageUnifierCell__initFields i64 -> i64
fn ImageUnifierCell__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierCell__init_2 i64 i64 i64 -> i64
fn ImageUnifierCell__init_2 (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierCell__initFields this)
    (jm_setWidth_1__hO__xInteger this (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hO__xInteger this (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierCell__new_2 i64 i64 -> i64
fn ImageUnifierCell__new_2 (p_width p_height)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (ImageUnifierCell__clinit)
    local this : i64 = (jnew (deref jcid_ImageUnifierCell) (deref jsize_ImageUnifierCell))
    (ImageUnifierCell__init_2 (deref this) p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierCell__m_getWidth_0 i64 -> i64
fn ImageUnifierCell__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierCell__uget_width this)
# jsig ImageUnifierCell__m_setWidth_1__pO__xInteger i64 i64 -> i64
fn ImageUnifierCell__m_setWidth_1__pO__xInteger (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (ImageUnifierCell__uset_width this (deref l_width))
    return 0:i64
# jsig ImageUnifierCell__m_getHeight_0 i64 -> i64
fn ImageUnifierCell__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierCell__uget_height this)
# jsig ImageUnifierCell__m_setHeight_1__pO__xInteger i64 i64 -> i64
fn ImageUnifierCell__m_setHeight_1__pO__xInteger (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (ImageUnifierCell__uset_height this (deref l_height))
    return 0:i64


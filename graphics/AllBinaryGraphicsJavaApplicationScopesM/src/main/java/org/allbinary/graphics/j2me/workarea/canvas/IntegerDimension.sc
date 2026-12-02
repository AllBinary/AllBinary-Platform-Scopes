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
# jpackage org.allbinary.graphics.j2me.workarea.canvas
# jclass IntegerDimension extends Object
# jfield IntegerDimension width height
global IntegerDimension__sinit = 0:i64
# jsig IntegerDimension__clinit -> i64
fn IntegerDimension__clinit ()
    returning i64
    if ((deref IntegerDimension__sinit) != 0:i64)
        return 0:i64
    IntegerDimension__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IntegerDimension__initFields i64 -> i64
fn IntegerDimension__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IntegerDimension__init_2 i64 i64 i64 -> i64
fn IntegerDimension__init_2 (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IntegerDimension__initFields this)
    (jm_setWidth_1__hI this (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hI this (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IntegerDimension__new_2 i64 i64 -> i64
fn IntegerDimension__new_2 (p_width p_height)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (IntegerDimension__clinit)
    local this : i64 = (jnew (deref jcid_IntegerDimension) (deref jsize_IntegerDimension))
    (IntegerDimension__init_2 (deref this) p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IntegerDimension__m_getWidth_0 i64 -> i64
fn IntegerDimension__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (IntegerDimension__uget_width this)
# jsig IntegerDimension__m_setWidth_1__pI i64 i64 -> i64
fn IntegerDimension__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (IntegerDimension__uset_width this (deref l_width))
    return 0:i64
# jsig IntegerDimension__m_getHeight_0 i64 -> i64
fn IntegerDimension__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (IntegerDimension__uget_height this)
# jsig IntegerDimension__m_setHeight_1__pI i64 i64 -> i64
fn IntegerDimension__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (IntegerDimension__uset_height this (deref l_height))
    return 0:i64


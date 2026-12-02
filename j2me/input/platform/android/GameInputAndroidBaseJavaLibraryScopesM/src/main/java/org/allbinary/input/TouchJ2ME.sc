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
# jpackage org.allbinary.input
# jclass TouchJ2ME extends Object
global TouchJ2ME__sinit = 0:i64
# jsig TouchJ2ME__clinit -> i64
fn TouchJ2ME__clinit ()
    returning i64
    if ((deref TouchJ2ME__sinit) != 0:i64)
        return 0:i64
    TouchJ2ME__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchJ2ME__initFields i64 -> i64
fn TouchJ2ME__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchJ2ME__init_0 i64 -> i64
fn TouchJ2ME__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchJ2ME__initFields this)
    return 0:i64
# jsig TouchJ2ME__new_0 -> i64
fn TouchJ2ME__new_0 ()
    returning i64
    (TouchJ2ME__clinit)
    local this : i64 = (jnew (deref jcid_TouchJ2ME) (deref jsize_TouchJ2ME))
    (TouchJ2ME__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchJ2ME__m_pointerDragged_2__pII i64 i64 i64 -> i64
fn TouchJ2ME__m_pointerDragged_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig TouchJ2ME__m_pointerPressed_2__pII i64 i64 i64 -> i64
fn TouchJ2ME__m_pointerPressed_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig TouchJ2ME__m_pointerReleased_2__pII i64 i64 i64 -> i64
fn TouchJ2ME__m_pointerReleased_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64


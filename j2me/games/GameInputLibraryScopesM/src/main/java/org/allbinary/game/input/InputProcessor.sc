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
# jpackage org.allbinary.game.input
# jclass InputProcessor extends Object
# jfield InputProcessor gameInputStrings
global InputProcessor__sinit = 0:i64
# jsig InputProcessor__clinit -> i64
fn InputProcessor__clinit ()
    returning i64
    if ((deref InputProcessor__sinit) != 0:i64)
        return 0:i64
    InputProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputProcessor__initFields i64 -> i64
fn InputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (InputProcessor__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputProcessor__init_0 i64 -> i64
fn InputProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputProcessor__initFields this)
# jsig InputProcessor__new_0 -> i64
fn InputProcessor__new_0 ()
    returning i64
    (InputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_InputProcessor) (deref jsize_InputProcessor))
    (InputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputProcessor__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn InputProcessor__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64
# jsig InputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int i64 i64 i64 i64 -> i64
fn InputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int (this p_canvas p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_canvas : i64 = p_canvas
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64


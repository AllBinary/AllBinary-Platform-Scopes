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
# jpackage org.allbinary.input.motion
# jclass MotionRecognizer extends Object
global MotionRecognizer__sinit = 0:i64
# jsig MotionRecognizer__clinit -> i64
fn MotionRecognizer__clinit ()
    returning i64
    if ((deref MotionRecognizer__sinit) != 0:i64)
        return 0:i64
    MotionRecognizer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRecognizer__initFields i64 -> i64
fn MotionRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionRecognizer__init_0 i64 -> i64
fn MotionRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MotionRecognizer__initFields this)
# jsig MotionRecognizer__new_0 -> i64
fn MotionRecognizer__new_0 ()
    returning i64
    (MotionRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_MotionRecognizer) (deref jsize_MotionRecognizer))
    (MotionRecognizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRecognizer__m_processStartMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn MotionRecognizer__m_processStartMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_deviceId = (jI p_deviceId)
    let p_modifiers = (jI p_modifiers)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_deviceId : i64 = p_deviceId
    local l_modifiers : i64 = p_modifiers
    return 0:i64
# jsig MotionRecognizer__m_processEndMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn MotionRecognizer__m_processEndMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_deviceId = (jI p_deviceId)
    let p_modifiers = (jI p_modifiers)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_deviceId : i64 = p_deviceId
    local l_modifiers : i64 = p_modifiers
    return 0:i64
# jsig MotionRecognizer__m_processDraggedMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn MotionRecognizer__m_processDraggedMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_deviceId = (jI p_deviceId)
    let p_modifiers = (jI p_modifiers)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_deviceId : i64 = p_deviceId
    local l_modifiers : i64 = p_modifiers
    return 0:i64


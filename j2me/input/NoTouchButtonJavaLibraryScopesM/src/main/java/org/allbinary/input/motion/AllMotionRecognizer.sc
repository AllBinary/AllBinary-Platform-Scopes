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
# jclass AllMotionRecognizer extends Object
# jfield AllMotionRecognizer id
global AllMotionRecognizer__sinit = 0:i64
global AllMotionRecognizer__sv_index = 0:i64
# jsig AllMotionRecognizer__sget_index -> i64
fn AllMotionRecognizer__sget_index ()
    returning i64
    (AllMotionRecognizer__clinit)
    return (deref AllMotionRecognizer__sv_index)
# jsig AllMotionRecognizer__sset_index i64 -> i64
fn AllMotionRecognizer__sset_index (v)
    returning i64
    let v = (jI v)
    (AllMotionRecognizer__clinit)
    AllMotionRecognizer__sv_index = v
    return v
# jsig AllMotionRecognizer__clinit -> i64
fn AllMotionRecognizer__clinit ()
    returning i64
    if ((deref AllMotionRecognizer__sinit) != 0:i64)
        return 0:i64
    AllMotionRecognizer__sinit = 1:i64
    (Object__clinit)
    AllMotionRecognizer__sv_index = 0:i64
    return 0:i64
# jsig AllMotionRecognizer__initFields i64 -> i64
fn AllMotionRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllMotionRecognizer__init_0 i64 -> i64
fn AllMotionRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRecognizer__initFields this)
    (AllMotionRecognizer__uset_id this (ji ((AllMotionRecognizer__sset_index (ji ((AllMotionRecognizer__sget_index) + 1:i64))) - 1:i64)))
    return 0:i64
# jsig AllMotionRecognizer__new_0 -> i64
fn AllMotionRecognizer__new_0 ()
    returning i64
    (AllMotionRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_AllMotionRecognizer) (deref jsize_AllMotionRecognizer))
    (AllMotionRecognizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllMotionRecognizer__m_processStartMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn AllMotionRecognizer__m_processStartMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
# jsig AllMotionRecognizer__m_processEndMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn AllMotionRecognizer__m_processEndMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
# jsig AllMotionRecognizer__m_processDraggedMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn AllMotionRecognizer__m_processDraggedMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
# jsig AllMotionRecognizer__m_processMovedMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn AllMotionRecognizer__m_processMovedMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
# jsig AllMotionRecognizer__m_processScrolledMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn AllMotionRecognizer__m_processScrolledMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
# jsig AllMotionRecognizer__m_getId_0 i64 -> i64
fn AllMotionRecognizer__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (AllMotionRecognizer__uget_id this)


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
# jclass OnlyTouchButtonRecognizer extends MotionRecognizer
# jfield OnlyTouchButtonRecognizer touchButtonRecognizer touchButtonProcessing
global OnlyTouchButtonRecognizer__sinit = 0:i64
# jsig OnlyTouchButtonRecognizer__clinit -> i64
fn OnlyTouchButtonRecognizer__clinit ()
    returning i64
    if ((deref OnlyTouchButtonRecognizer__sinit) != 0:i64)
        return 0:i64
    OnlyTouchButtonRecognizer__sinit = 1:i64
    (MotionRecognizer__clinit)
    return 0:i64
# jsig OnlyTouchButtonRecognizer__initFields i64 -> i64
fn OnlyTouchButtonRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    (OnlyTouchButtonRecognizer__uset_touchButtonProcessing this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OnlyTouchButtonRecognizer__init_0 i64 -> i64
fn OnlyTouchButtonRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionRecognizer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OnlyTouchButtonRecognizer__initFields this)
    (OnlyTouchButtonRecognizer__uset_touchButtonRecognizer this (TouchButtonRecognizer__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OnlyTouchButtonRecognizer__new_0 -> i64
fn OnlyTouchButtonRecognizer__new_0 ()
    returning i64
    (OnlyTouchButtonRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_OnlyTouchButtonRecognizer) (deref jsize_OnlyTouchButtonRecognizer))
    (OnlyTouchButtonRecognizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OnlyTouchButtonRecognizer__m_processStartMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn OnlyTouchButtonRecognizer__m_processStartMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    if (jt (jm_pressTouchButtonInput_3__hIII (OnlyTouchButtonRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId)))
        (OnlyTouchButtonRecognizer__uset_touchButtonProcessing this 1:i64)
        _;
    return 0:i64
# jsig OnlyTouchButtonRecognizer__m_processEndMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn OnlyTouchButtonRecognizer__m_processEndMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    if (jt (OnlyTouchButtonRecognizer__uget_touchButtonProcessing this))
        (OnlyTouchButtonRecognizer__uset_touchButtonProcessing this 0:i64)
        _;
    if (jt (jm_releaseTouchButtonInput_3__hIII (OnlyTouchButtonRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId)))
        return 0:i64
    return 0:i64
# jsig OnlyTouchButtonRecognizer__m_processDraggedMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn OnlyTouchButtonRecognizer__m_processDraggedMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    if (jt (OnlyTouchButtonRecognizer__uget_touchButtonProcessing this))
        (jm_pressTouchButtonInput_3__hIII (OnlyTouchButtonRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


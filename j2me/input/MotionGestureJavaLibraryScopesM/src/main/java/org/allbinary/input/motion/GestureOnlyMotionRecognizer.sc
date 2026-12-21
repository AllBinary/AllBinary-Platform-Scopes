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
# jclass GestureOnlyMotionRecognizer extends MotionRecognizer
# jfield GestureOnlyMotionRecognizer motionGestureRecognizer id
global GestureOnlyMotionRecognizer__sinit = 0:i64
global GestureOnlyMotionRecognizer__sv_index = 0:i64
# jsig GestureOnlyMotionRecognizer__sget_index -> i64
fn GestureOnlyMotionRecognizer__sget_index ()
    returning i64
    (GestureOnlyMotionRecognizer__clinit)
    return (deref GestureOnlyMotionRecognizer__sv_index)
# jsig GestureOnlyMotionRecognizer__sset_index i64 -> i64
fn GestureOnlyMotionRecognizer__sset_index (v)
    returning i64
    let v = (jI v)
    (GestureOnlyMotionRecognizer__clinit)
    GestureOnlyMotionRecognizer__sv_index = v
    return v
global GestureOnlyMotionRecognizer__sv_pointCircularPool = 0:i64
# jsig GestureOnlyMotionRecognizer__sget_pointCircularPool -> i64
fn GestureOnlyMotionRecognizer__sget_pointCircularPool ()
    returning i64
    (GestureOnlyMotionRecognizer__clinit)
    return (deref GestureOnlyMotionRecognizer__sv_pointCircularPool)
# jsig GestureOnlyMotionRecognizer__sset_pointCircularPool i64 -> i64
fn GestureOnlyMotionRecognizer__sset_pointCircularPool (v)
    returning i64
    let v = (jI v)
    (GestureOnlyMotionRecognizer__clinit)
    GestureOnlyMotionRecognizer__sv_pointCircularPool = v
    return v
# jsig GestureOnlyMotionRecognizer__clinit -> i64
fn GestureOnlyMotionRecognizer__clinit ()
    returning i64
    if ((deref GestureOnlyMotionRecognizer__sinit) != 0:i64)
        return 0:i64
    GestureOnlyMotionRecognizer__sinit = 1:i64
    (MotionRecognizer__clinit)
    GestureOnlyMotionRecognizer__sv_index = 0:i64
    GestureOnlyMotionRecognizer__sv_pointCircularPool = (GPointCircularPool__new_1 40:i64)
    return 0:i64
# jsig GestureOnlyMotionRecognizer__initFields i64 -> i64
fn GestureOnlyMotionRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GestureOnlyMotionRecognizer__init_0 i64 -> i64
fn GestureOnlyMotionRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionRecognizer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GestureOnlyMotionRecognizer__initFields this)
    (GestureOnlyMotionRecognizer__uset_id this (ji ((GestureOnlyMotionRecognizer__sset_index (ji ((GestureOnlyMotionRecognizer__sget_index) + 1:i64))) - 1:i64)))
    (GestureOnlyMotionRecognizer__uset_motionGestureRecognizer this (MotionGestureRecognizer__new_1 (GestureOnlyMotionRecognizer__uget_id this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GestureOnlyMotionRecognizer__new_0 -> i64
fn GestureOnlyMotionRecognizer__new_0 ()
    returning i64
    (GestureOnlyMotionRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_GestureOnlyMotionRecognizer) (deref jsize_GestureOnlyMotionRecognizer))
    (GestureOnlyMotionRecognizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GestureOnlyMotionRecognizer__m_processStartMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn GestureOnlyMotionRecognizer__m_processStartMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    local l_point : i64 = (jm_getNextInstance_0 (GestureOnlyMotionRecognizer__sget_pointCircularPool))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (deref l_point) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (deref l_point) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processPressedMotionEvent_3__hOII__xCustomGPoint_int_int (GestureOnlyMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GestureOnlyMotionRecognizer__m_processEndMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn GestureOnlyMotionRecognizer__m_processEndMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    local l_point : i64 = (jm_getNextInstance_0 (GestureOnlyMotionRecognizer__sget_pointCircularPool))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (deref l_point) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (deref l_point) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processReleasedMotionEvent_3__hOII__xCustomGPoint_int_int (GestureOnlyMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GestureOnlyMotionRecognizer__m_processDraggedMotionEvent_4__pIIII i64 i64 i64 i64 i64 -> i64
fn GestureOnlyMotionRecognizer__m_processDraggedMotionEvent_4__pIIII (this p_x p_y p_deviceId p_modifiers)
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
    local l_point : i64 = (jm_getNextInstance_0 (GestureOnlyMotionRecognizer__sget_pointCircularPool))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (deref l_point) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (deref l_point) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processDraggedMotionEvent_3__hOII__xCustomGPoint_int_int (GestureOnlyMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


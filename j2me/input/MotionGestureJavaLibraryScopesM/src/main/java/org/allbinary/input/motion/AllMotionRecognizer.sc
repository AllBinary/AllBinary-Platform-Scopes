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
# jclass AllMotionRecognizer extends MotionRecognizer
# jfield AllMotionRecognizer logUtil motionGestureRecognizer touchButtonProcessing touchButtonRecognizer id lastX lastY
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
global AllMotionRecognizer__sv_pointCircularPool = 0:i64
# jsig AllMotionRecognizer__sget_pointCircularPool -> i64
fn AllMotionRecognizer__sget_pointCircularPool ()
    returning i64
    (AllMotionRecognizer__clinit)
    return (deref AllMotionRecognizer__sv_pointCircularPool)
# jsig AllMotionRecognizer__sset_pointCircularPool i64 -> i64
fn AllMotionRecognizer__sset_pointCircularPool (v)
    returning i64
    let v = (jI v)
    (AllMotionRecognizer__clinit)
    AllMotionRecognizer__sv_pointCircularPool = v
    return v
# jsig AllMotionRecognizer__clinit -> i64
fn AllMotionRecognizer__clinit ()
    returning i64
    if ((deref AllMotionRecognizer__sinit) != 0:i64)
        return 0:i64
    AllMotionRecognizer__sinit = 1:i64
    (MotionRecognizer__clinit)
    AllMotionRecognizer__sv_index = 0:i64
    AllMotionRecognizer__sv_pointCircularPool = (GPointCircularPool__new_1 40:i64)
    return 0:i64
# jsig AllMotionRecognizer__initFields i64 -> i64
fn AllMotionRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    (AllMotionRecognizer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRecognizer__uset_touchButtonProcessing this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRecognizer__init_0 i64 -> i64
fn AllMotionRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionRecognizer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRecognizer__initFields this)
    (AllMotionRecognizer__uset_id this (ji ((AllMotionRecognizer__sset_index (ji ((AllMotionRecognizer__sget_index) + 1:i64))) - 1:i64)))
    (AllMotionRecognizer__uset_motionGestureRecognizer this (MotionGestureRecognizer__new_1 (AllMotionRecognizer__uget_id this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRecognizer__uset_touchButtonRecognizer this (TouchButtonRecognizer__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    if (jt (jm_pressTouchButtonInput_3__hIII (AllMotionRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId)))
        (AllMotionRecognizer__uset_touchButtonProcessing this 1:i64)
        _;
    if (jt (jnot (AllMotionRecognizer__uget_touchButtonProcessing this)))
        local l_point : i64 = (jm_getNextInstance_0 (AllMotionRecognizer__sget_pointCircularPool))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setX_1__hI (deref l_point) (deref l_x))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setY_1__hI (deref l_point) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processPressedMotionEvent_3__hOII__xCustomGPoint_int_int (AllMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    if (jt (jm_releaseTouchButtonInput_3__hIII (AllMotionRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId)))
        _;
    if (jt (jnot (AllMotionRecognizer__uget_touchButtonProcessing this)))
        local l_point : i64 = (jm_getNextInstance_0 (AllMotionRecognizer__sget_pointCircularPool))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setX_1__hI (deref l_point) (deref l_x))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setY_1__hI (deref l_point) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processReleasedMotionEvent_3__hOII__xCustomGPoint_int_int (AllMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (AllMotionRecognizer__uget_touchButtonProcessing this))
        (AllMotionRecognizer__uset_touchButtonProcessing this 0:i64)
        _;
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
    if (jt (AllMotionRecognizer__uget_touchButtonProcessing this))
        (jm_pressTouchButtonInput_3__hIII (AllMotionRecognizer__uget_touchButtonRecognizer this) (deref l_x) (deref l_y) (deref l_deviceId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (AllMotionRecognizer__uget_touchButtonProcessing this)))
        local l_point : i64 = (jm_getNextInstance_0 (AllMotionRecognizer__sget_pointCircularPool))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setX_1__hI (deref l_point) (deref l_x))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setY_1__hI (deref l_point) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processDraggedMotionEvent_3__hOII__xCustomGPoint_int_int (AllMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    if (jt (jb ((jt (jb ((deref l_x) != (AllMotionRecognizer__uget_lastX this)))) or (jt (jb ((deref l_y) != (AllMotionRecognizer__uget_lastY this)))))))
        (AllMotionRecognizer__uset_lastX this (deref l_x))
        (AllMotionRecognizer__uset_lastY this (deref l_y))
        local l_point : i64 = (jm_getNextInstance_0 (AllMotionRecognizer__sget_pointCircularPool))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setX_1__hI (deref l_point) (deref l_x))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setY_1__hI (deref l_point) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processMovedMotionEvent_3__hOII__xCustomGPoint_int_int (AllMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    local l_point : i64 = (jm_getNextInstance_0 (AllMotionRecognizer__sget_pointCircularPool))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (deref l_point) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (deref l_point) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processScrolledMotionEvent_3__hOII__xCustomGPoint_int_int (AllMotionRecognizer__uget_motionGestureRecognizer this) (deref l_point) (deref l_deviceId) (deref l_modifiers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRecognizer__m_getMotionGestureRecognizer_0 i64 -> i64
fn AllMotionRecognizer__m_getMotionGestureRecognizer_0 (this)
    returning i64
    let this = (jI this)
    return (AllMotionRecognizer__uget_motionGestureRecognizer this)


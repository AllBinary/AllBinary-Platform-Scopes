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
# jpackage org.allbinary.input.motion.gesture
# jclass MirrorMotionGestureEventUtil extends Object
# jfield MirrorMotionGestureEventUtil motionEventCircularPool
global MirrorMotionGestureEventUtil__sinit = 0:i64
global MirrorMotionGestureEventUtil__sv_instance = 0:i64
# jsig MirrorMotionGestureEventUtil__sget_instance -> i64
fn MirrorMotionGestureEventUtil__sget_instance ()
    returning i64
    (MirrorMotionGestureEventUtil__clinit)
    return (deref MirrorMotionGestureEventUtil__sv_instance)
# jsig MirrorMotionGestureEventUtil__sset_instance i64 -> i64
fn MirrorMotionGestureEventUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MirrorMotionGestureEventUtil__clinit)
    MirrorMotionGestureEventUtil__sv_instance = v
    return v
# jsig MirrorMotionGestureEventUtil__clinit -> i64
fn MirrorMotionGestureEventUtil__clinit ()
    returning i64
    if ((deref MirrorMotionGestureEventUtil__sinit) != 0:i64)
        return 0:i64
    MirrorMotionGestureEventUtil__sinit = 1:i64
    (Object__clinit)
    MirrorMotionGestureEventUtil__sv_instance = (MirrorMotionGestureEventUtil__new_0)
    return 0:i64
# jsig MirrorMotionGestureEventUtil__initFields i64 -> i64
fn MirrorMotionGestureEventUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MirrorMotionGestureEventUtil__init_0 i64 -> i64
fn MirrorMotionGestureEventUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorMotionGestureEventUtil__initFields this)
    (MirrorMotionGestureEventUtil__uset_motionEventCircularPool this (MotionEventCircularPool__s_createPool_1__hI (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorMotionGestureEventUtil__new_0 -> i64
fn MirrorMotionGestureEventUtil__new_0 ()
    returning i64
    (MirrorMotionGestureEventUtil__clinit)
    local this : i64 = (jnew (deref jcid_MirrorMotionGestureEventUtil) (deref jsize_MirrorMotionGestureEventUtil))
    (MirrorMotionGestureEventUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorMotionGestureEventUtil__m_mirrorVerticle_2__pOI__xMotionGestureEvent_int i64 i64 i64 -> i64
fn MirrorMotionGestureEventUtil__m_mirrorVerticle_2__pOI__xMotionGestureEvent_int (this p_motionGestureEvent p_halfWidth)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    let p_halfWidth = (jI p_halfWidth)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    local l_halfWidth : i64 = p_halfWidth
    local l_event : i64 = (jm_getInstance_1__hU (MirrorMotionGestureEventUtil__uget_motionEventCircularPool this) (jm_getMotionGesture_0 (deref l_motionGestureEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_previousNewX : i64 = (jm_getNewX_2__hII this (jm_getX_0 (jm_getPreviousPoint_0 (deref l_motionGestureEvent))) (deref l_halfWidth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentNewX : i64 = (jm_getNewX_2__hII this (jm_getX_0 (jm_getCurrentPoint_0 (deref l_motionGestureEvent))) (deref l_halfWidth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mirroredPreviousPoint : i64 = (jm_createXY_2__hII (deref l_pointFactory) (deref l_previousNewX) (jm_getY_0 (jm_getPreviousPoint_0 (deref l_motionGestureEvent))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mirroredCurrentPoint : i64 = (jm_createXY_2__hII (deref l_pointFactory) (deref l_currentNewX) (jm_getY_0 (jm_getCurrentPoint_0 (deref l_motionGestureEvent))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO__xGPoint (deref l_event) (deref l_mirroredPreviousPoint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_mirroredCurrentPoint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_event)
# jsig MirrorMotionGestureEventUtil__m_getNewX_2__pII i64 i64 i64 -> i64
fn MirrorMotionGestureEventUtil__m_getNewX_2__pII (this p_x p_halfWidth)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_halfWidth = (jI p_halfWidth)
    local l_x : i64 = p_x
    local l_halfWidth : i64 = p_halfWidth
    local l_newX : i64 = 0:i64
    if (jt (jb ((deref l_x) > (deref l_halfWidth))))
        l_newX = (ji ((deref l_halfWidth) - (ji ((deref l_x) - (deref l_halfWidth)))))
        _;
    else
        l_newX = (ji ((deref l_halfWidth) + (ji ((deref l_halfWidth) - (deref l_x)))))
        _;
    return (deref l_newX)
# jsig MirrorMotionGestureEventUtil__s_getInstance_0 -> i64
fn MirrorMotionGestureEventUtil__s_getInstance_0 ()
    returning i64
    (MirrorMotionGestureEventUtil__clinit)
    return (MirrorMotionGestureEventUtil__sget_instance)


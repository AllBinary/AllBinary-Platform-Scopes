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
# jpackage org.allbinary.input.motion.gesture.observer
# jclass MotionEventCircularPool extends Object
# jfield MotionEventCircularPool lockObject MIN eventPool
global MotionEventCircularPool__sinit = 0:i64
# jsig MotionEventCircularPool__clinit -> i64
fn MotionEventCircularPool__clinit ()
    returning i64
    if ((deref MotionEventCircularPool__sinit) != 0:i64)
        return 0:i64
    MotionEventCircularPool__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionEventCircularPool__initFields i64 -> i64
fn MotionEventCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    (MotionEventCircularPool__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionEventCircularPool__uset_MIN this (jm_getId_0 (jgetf_LAST_MOTION (TouchMotionGestureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionEventCircularPool__uset_eventPool this (AllBinaryEventCircularPool__new_1 (ji ((ji ((jgetf_MAX (InputFactory__s_getInstance_0)) - 1:i64)) - (MotionEventCircularPool__uget_MIN this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionEventCircularPool__s_createPool_1__pI i64 -> i64
fn MotionEventCircularPool__s_createPool_1__pI (p_id)
    returning i64
    let p_id = (jI p_id)
    (MotionEventCircularPool__clinit)
    local l_id : i64 = p_id
    return (MotionEventCircularPool__new_1 (deref l_id))
# jsig MotionEventCircularPool__init_1 i64 i64 -> i64
fn MotionEventCircularPool__init_1 (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionEventCircularPool__initFields this)
    (jm_initAllBinaryEventCircularPool_1__hO__xMotionEventFactory (MotionEventCircularPool__uget_eventPool this) (MotionEventFactory__new_2 (MotionEventCircularPool__uget_eventPool this) (deref l_id)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionEventCircularPool__new_1 i64 -> i64
fn MotionEventCircularPool__new_1 (p_id)
    returning i64
    let p_id = (jI p_id)
    (MotionEventCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_MotionEventCircularPool) (deref jsize_MotionEventCircularPool))
    (MotionEventCircularPool__init_1 (deref this) p_id)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionEventCircularPool__m_getInstance_1__pO__xMotionGestureInput i64 i64 -> i64
fn MotionEventCircularPool__m_getInstance_1__pO__xMotionGestureInput (this p_motionGestureInput)
    returning i64
    let this = (jI this)
    let p_motionGestureInput = (jI p_motionGestureInput)
    local l_motionGestureInput : i64 = p_motionGestureInput
    return (jm_getInstance_1__hI (MotionEventCircularPool__uget_eventPool this) (ji ((jm_getId_0 (deref l_motionGestureInput)) - (MotionEventCircularPool__uget_MIN this))))


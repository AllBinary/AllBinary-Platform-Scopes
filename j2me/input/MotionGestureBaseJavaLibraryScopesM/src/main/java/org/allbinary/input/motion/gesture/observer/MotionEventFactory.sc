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
# jclass MotionEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
# jfield MotionEventFactory source id
global MotionEventFactory__sinit = 0:i64
global MotionEventFactory__sv_index = 0:i64
# jsig MotionEventFactory__sget_index -> i64
fn MotionEventFactory__sget_index ()
    returning i64
    (MotionEventFactory__clinit)
    return (deref MotionEventFactory__sv_index)
# jsig MotionEventFactory__sset_index i64 -> i64
fn MotionEventFactory__sset_index (v)
    returning i64
    let v = (jI v)
    (MotionEventFactory__clinit)
    MotionEventFactory__sv_index = v
    return v
# jsig MotionEventFactory__clinit -> i64
fn MotionEventFactory__clinit ()
    returning i64
    if ((deref MotionEventFactory__sinit) != 0:i64)
        return 0:i64
    MotionEventFactory__sinit = 1:i64
    (Object__clinit)
    MotionEventFactory__sv_index = 0:i64
    return 0:i64
# jsig MotionEventFactory__initFields i64 -> i64
fn MotionEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionEventFactory__init_2 i64 i64 i64 -> i64
fn MotionEventFactory__init_2 (this p_source p_id)
    returning i64
    let this = (jI this)
    let p_source = (jI p_source)
    let p_id = (jI p_id)
    local l_source : i64 = p_source
    local l_id : i64 = p_id
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionEventFactory__initFields this)
    (MotionEventFactory__uset_source this (deref l_source))
    (MotionEventFactory__uset_id this (deref l_id))
    (MotionEventFactory__sset_index (jm_getId_0 (jgetf_LAST_MOTION (TouchMotionGestureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionEventFactory__new_2 i64 i64 -> i64
fn MotionEventFactory__new_2 (p_source p_id)
    returning i64
    let p_source = (jI p_source)
    let p_id = (jI p_id)
    (MotionEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_MotionEventFactory) (deref jsize_MotionEventFactory))
    (MotionEventFactory__init_2 (deref this) p_source p_id)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionEventFactory__m_getInstance_0 i64 -> i64
fn MotionEventFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_input : i64 = (jm_getInstanceById_1__hI (deref l_inputFactory) (ji ((MotionEventFactory__sset_index (ji ((MotionEventFactory__sget_index) + 1:i64))) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_input) == (jgetf_NO_INPUT (deref l_inputFactory)))))
        return (MotionGestureEvent__new_3 (MotionEventFactory__uget_source this) (MotionEventFactory__uget_id this) (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    else
        return (MotionGestureEvent__new_3 (MotionEventFactory__uget_source this) (MotionEventFactory__uget_id this) (deref l_input))


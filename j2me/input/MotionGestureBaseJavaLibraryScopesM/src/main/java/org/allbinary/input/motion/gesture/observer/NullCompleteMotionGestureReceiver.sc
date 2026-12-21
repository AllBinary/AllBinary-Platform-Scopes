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
# jclass NullCompleteMotionGestureReceiver extends Object implements CompleteMotionGestureListenerInterface
# jfield NullCompleteMotionGestureReceiver logUtil
global NullCompleteMotionGestureReceiver__sinit = 0:i64
# jsig NullCompleteMotionGestureReceiver__clinit -> i64
fn NullCompleteMotionGestureReceiver__clinit ()
    returning i64
    if ((deref NullCompleteMotionGestureReceiver__sinit) != 0:i64)
        return 0:i64
    NullCompleteMotionGestureReceiver__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NullCompleteMotionGestureReceiver__initFields i64 -> i64
fn NullCompleteMotionGestureReceiver__initFields (this)
    returning i64
    let this = (jI this)
    (NullCompleteMotionGestureReceiver__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCompleteMotionGestureReceiver__init_0 i64 -> i64
fn NullCompleteMotionGestureReceiver__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullCompleteMotionGestureReceiver__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (NullCompleteMotionGestureReceiver__uget_logUtil this) (jr_str "Null Gesture Reciever") this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCompleteMotionGestureReceiver__new_0 -> i64
fn NullCompleteMotionGestureReceiver__new_0 ()
    returning i64
    (NullCompleteMotionGestureReceiver__clinit)
    local this : i64 = (jnew (deref jcid_NullCompleteMotionGestureReceiver) (deref jsize_NullCompleteMotionGestureReceiver))
    (NullCompleteMotionGestureReceiver__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullCompleteMotionGestureReceiver__m_onMotionGestureCompleted_1__pO__xBasicArrayList i64 i64 -> i64
fn NullCompleteMotionGestureReceiver__m_onMotionGestureCompleted_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    return 0:i64


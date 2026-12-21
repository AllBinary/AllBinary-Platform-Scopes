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
# jclass ResolveCompleteMotionGestureListener extends Object implements CompleteMotionGestureListenerInterface
# jfield ResolveCompleteMotionGestureListener logUtil
global ResolveCompleteMotionGestureListener__sinit = 0:i64
# jsig ResolveCompleteMotionGestureListener__clinit -> i64
fn ResolveCompleteMotionGestureListener__clinit ()
    returning i64
    if ((deref ResolveCompleteMotionGestureListener__sinit) != 0:i64)
        return 0:i64
    ResolveCompleteMotionGestureListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ResolveCompleteMotionGestureListener__initFields i64 -> i64
fn ResolveCompleteMotionGestureListener__initFields (this)
    returning i64
    let this = (jI this)
    (ResolveCompleteMotionGestureListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResolveCompleteMotionGestureListener__init_0 i64 -> i64
fn ResolveCompleteMotionGestureListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResolveCompleteMotionGestureListener__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ResolveCompleteMotionGestureListener__uget_logUtil this) (jr_str "MotionGesture to CompleteMotionGesture Reciever") this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO__xGameKeyFromMotionGestureEventListener (CompleteMotionGestureInputEventHandler__s_getInstance_0) (GameKeyFromMotionGestureEventListener__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResolveCompleteMotionGestureListener__new_0 -> i64
fn ResolveCompleteMotionGestureListener__new_0 ()
    returning i64
    (ResolveCompleteMotionGestureListener__clinit)
    local this : i64 = (jnew (deref jcid_ResolveCompleteMotionGestureListener) (deref jsize_ResolveCompleteMotionGestureListener))
    (ResolveCompleteMotionGestureListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResolveCompleteMotionGestureListener__m_onMotionGestureCompleted_1__pO__xBasicArrayList i64 i64 -> i64
fn ResolveCompleteMotionGestureListener__m_onMotionGestureCompleted_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_configuration : i64 = (MotionGestureConfigurationFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandActionsList : i64 = (jm_getAssociateCommandActionsList_0 (deref l_configuration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_commandActionsList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N69522 : bool = true
    loop ()
        if (not (deref jfirst_N69522))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69522 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_association : i64 = (jr_aget (jgetf_objectArray (deref l_commandActionsList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isMotionGestureArrayEquals_1__hO__xBasicArrayList (deref l_association) (deref l_list)) == 1:i64)))
            local l_completeMotionGestureInputEvent : i64 = (jm_getCommandAction_0 (deref l_association))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyCompleteMotionGestureInputEvent (CompleteMotionGestureInputEventHandler__s_getInstance_0) (deref l_completeMotionGestureInputEvent))
            if ((deref jexc) != 0:i64)
                break;
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


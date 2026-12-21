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
# jpackage org.allbinary.game.input.motion.action
# jclass GameKeyCompleteMotionGestureInputEventFactory extends Object
# jfield GameKeyCompleteMotionGestureInputEventFactory logUtil eventList
global GameKeyCompleteMotionGestureInputEventFactory__sinit = 0:i64
global GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON = 0:i64
# jsig GameKeyCompleteMotionGestureInputEventFactory__sget_SINGLETON -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__sget_SINGLETON ()
    returning i64
    (GameKeyCompleteMotionGestureInputEventFactory__clinit)
    return (deref GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON)
# jsig GameKeyCompleteMotionGestureInputEventFactory__sset_SINGLETON i64 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GameKeyCompleteMotionGestureInputEventFactory__clinit)
    GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON = v
    return v
# jsig GameKeyCompleteMotionGestureInputEventFactory__clinit -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__clinit ()
    returning i64
    if ((deref GameKeyCompleteMotionGestureInputEventFactory__sinit) != 0:i64)
        return 0:i64
    GameKeyCompleteMotionGestureInputEventFactory__sinit = 1:i64
    (Object__clinit)
    GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON = (GameKeyCompleteMotionGestureInputEventFactory__new_0)
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEventFactory__initFields i64 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEventFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyCompleteMotionGestureInputEventFactory__uset_eventList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEventFactory__init_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameKeyCompleteMotionGestureInputEventFactory__initFields this)
# jsig GameKeyCompleteMotionGestureInputEventFactory__new_0 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__new_0 ()
    returning i64
    (GameKeyCompleteMotionGestureInputEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyCompleteMotionGestureInputEventFactory) (deref jsize_GameKeyCompleteMotionGestureInputEventFactory))
    (GameKeyCompleteMotionGestureInputEventFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0 ()
    returning i64
    (GameKeyCompleteMotionGestureInputEventFactory__clinit)
    return (GameKeyCompleteMotionGestureInputEventFactory__sget_SINGLETON)
# jsig GameKeyCompleteMotionGestureInputEventFactory__m_add_1__pO__xGameKeyCompleteMotionGestureInputEvent i64 i64 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__m_add_1__pO__xGameKeyCompleteMotionGestureInputEvent (this p_gameKeyCompleteMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyCompleteMotionGestureInputEvent = (jI p_gameKeyCompleteMotionGestureInputEvent)
    local l_gameKeyCompleteMotionGestureInputEvent : i64 = p_gameKeyCompleteMotionGestureInputEvent
    (jm_add_1__hO__xGameKeyCompleteMotionGestureInputEvent (GameKeyCompleteMotionGestureInputEventFactory__uget_eventList this) (deref l_gameKeyCompleteMotionGestureInputEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyCompleteMotionGestureInputEventFactory__m_updateAll_0 i64 -> i64
fn GameKeyCompleteMotionGestureInputEventFactory__m_updateAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameKeyCompleteMotionGestureInputEventFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_size_0 (GameKeyCompleteMotionGestureInputEventFactory__uget_eventList this)))) this (jr_str "updateAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (GameKeyCompleteMotionGestureInputEventFactory__uget_eventList this)) - 1:i64))
    local jfirst_N68532 : bool = true
    loop ()
        if (not (deref jfirst_N68532))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68532 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_gameKeyCompleteMotionGestureInputEvent : i64 = (jr_aget (jgetf_objectArray (GameKeyCompleteMotionGestureInputEventFactory__uget_eventList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_0 (deref l_gameKeyCompleteMotionGestureInputEvent))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


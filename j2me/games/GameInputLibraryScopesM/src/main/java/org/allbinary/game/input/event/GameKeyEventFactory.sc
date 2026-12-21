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
# jpackage org.allbinary.game.input.event
# jclass GameKeyEventFactory extends Object
# jfield GameKeyEventFactory logUtil TOUCH_BUTTON_SOURCE_ID MOTION_GESTURE_SOURCE_ID MAX_SOURCES ARRAY
global GameKeyEventFactory__sinit = 0:i64
global GameKeyEventFactory__sv_instance = 0:i64
# jsig GameKeyEventFactory__sget_instance -> i64
fn GameKeyEventFactory__sget_instance ()
    returning i64
    (GameKeyEventFactory__clinit)
    return (deref GameKeyEventFactory__sv_instance)
# jsig GameKeyEventFactory__sset_instance i64 -> i64
fn GameKeyEventFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameKeyEventFactory__clinit)
    GameKeyEventFactory__sv_instance = v
    return v
# jsig GameKeyEventFactory__clinit -> i64
fn GameKeyEventFactory__clinit ()
    returning i64
    if ((deref GameKeyEventFactory__sinit) != 0:i64)
        return 0:i64
    GameKeyEventFactory__sinit = 1:i64
    (Object__clinit)
    GameKeyEventFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameKeyEventFactory__initFields i64 -> i64
fn GameKeyEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyEventFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventFactory__uset_TOUCH_BUTTON_SOURCE_ID this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventFactory__uset_MOTION_GESTURE_SOURCE_ID this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventFactory__uset_MAX_SOURCES this 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventFactory__uset_ARRAY this (jr_newArray2 (GameKeyEventFactory__uget_MAX_SOURCES this) (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventFactory__s_getInstance_0 -> i64
fn GameKeyEventFactory__s_getInstance_0 ()
    returning i64
    (GameKeyEventFactory__clinit)
    if (jt (jb ((GameKeyEventFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameKeyEventFactory__sset_instance (GameKeyEventFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameKeyEventFactory__sget_instance)
# jsig GameKeyEventFactory__init_0 i64 -> i64
fn GameKeyEventFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventFactory__initFields this)
    return 0:i64
# jsig GameKeyEventFactory__new_0 -> i64
fn GameKeyEventFactory__new_0 ()
    returning i64
    (GameKeyEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyEventFactory) (deref jsize_GameKeyEventFactory))
    (GameKeyEventFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyEventFactory__m_init_0 i64 -> i64
fn GameKeyEventFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_nullUtil : i64 = (NullUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (GameKeyEventFactory__uget_MAX_SOURCES this)
    local jfirst_N68434 : bool = true
    loop ()
        jfirst_N68434 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_index2 : i64 = (deref l_size)
        local jfirst_N68442 : bool = true
        loop ()
            jfirst_N68442 = false
            if (not (jt (jb ((do (l_index2 = (ji ((deref l_index2) - 1:i64))) (deref l_index2)) >= 0:i64))))
                break;
            (jr_aset (jr_aget (GameKeyEventFactory__uget_ARRAY this) (deref l_index)) (deref l_index2) (GameKeyEvent__s_createEvent_3__hUII (jgetf_NULL_OBJECT (deref l_nullUtil)) (deref l_index) (deref l_index2)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventFactory__m_getInstanceForKey_2__pOI__xGameKeyEventSourceInterface_int i64 i64 i64 -> i64
fn GameKeyEventFactory__m_getInstanceForKey_2__pOI__xGameKeyEventSourceInterface_int (this p_anyType p_key)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_key = (jI p_key)
    local l_anyType : i64 = p_anyType
    local l_key : i64 = p_key
    local l_gameKeyEvent : i64 = (jr_aget (jr_aget (GameKeyEventFactory__uget_ARRAY this) (jm_getSourceId_0 (deref l_anyType))) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_gameKeyEvent)
# jsig GameKeyEventFactory__m_getInstanceForInput_2__pOO__xGameKeyEventSourceInterface_Input i64 i64 i64 -> i64
fn GameKeyEventFactory__m_getInstanceForInput_2__pOO__xGameKeyEventSourceInterface_Input (this p_anyType p_input)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_input = (jI p_input)
    local l_anyType : i64 = p_anyType
    local l_input : i64 = p_input
    local l_gameKeyEvent : i64 = (jr_aget (jr_aget (GameKeyEventFactory__uget_ARRAY this) (jm_getSourceId_0 (deref l_anyType))) (jm_getId_0 (deref l_input)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_gameKeyEvent)


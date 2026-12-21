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
# jpackage org.allbinary.input.motion.button
# jclass ReleaseHelper extends Object
# jfield ReleaseHelper touchButtonRecognizer
global ReleaseHelper__sinit = 0:i64
# jsig ReleaseHelper__clinit -> i64
fn ReleaseHelper__clinit ()
    returning i64
    if ((deref ReleaseHelper__sinit) != 0:i64)
        return 0:i64
    ReleaseHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ReleaseHelper__initFields i64 -> i64
fn ReleaseHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ReleaseHelper__init_1 i64 i64 -> i64
fn ReleaseHelper__init_1 (this p_touchButtonRecognizer)
    returning i64
    let this = (jI this)
    let p_touchButtonRecognizer = (jI p_touchButtonRecognizer)
    local l_touchButtonRecognizer : i64 = p_touchButtonRecognizer
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseHelper__initFields this)
    (ReleaseHelper__uset_touchButtonRecognizer this (deref l_touchButtonRecognizer))
    return 0:i64
# jsig ReleaseHelper__new_1 i64 -> i64
fn ReleaseHelper__new_1 (p_touchButtonRecognizer)
    returning i64
    let p_touchButtonRecognizer = (jI p_touchButtonRecognizer)
    (ReleaseHelper__clinit)
    local this : i64 = (jnew (deref jcid_ReleaseHelper) (deref jsize_ReleaseHelper))
    (ReleaseHelper__init_1 (deref this) p_touchButtonRecognizer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ReleaseHelper__m_release_2__pOI__xTouchButtonInput_int i64 i64 i64 -> i64
fn ReleaseHelper__m_release_2__pOI__xTouchButtonInput_int (this p_touchButtonInput p_deviceId)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_deviceId = (jI p_deviceId)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_deviceId : i64 = p_deviceId
    local l_nextTouchButtonInput : i64 = 0:i64
    local l_gameKeyEvent : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (jgetf_currentlyPressedTouchButtonSingleton (ReleaseHelper__uget_touchButtonRecognizer this))) - 1:i64))
    local jfirst_N67207 : bool = true
    loop ()
        if (not (deref jfirst_N67207))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67207 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_nextTouchButtonInput = (jm_get_1__hI (jgetf_currentlyPressedTouchButtonSingleton (ReleaseHelper__uget_touchButtonRecognizer this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_gameKeyEvent = (jm_getGameKeyEvent_0 (deref l_nextTouchButtonInput))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO__xGameKeyEvent (jgetf_upGameKeyEventHandler (ReleaseHelper__uget_touchButtonRecognizer this)) (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (jgetf_upGameKeyEventHandler (ReleaseHelper__uget_touchButtonRecognizer this)) (deref l_deviceId)) (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAt_1__hI (jgetf_currentlyPressedTouchButtonSingleton (ReleaseHelper__uget_touchButtonRecognizer this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass MultitouchReleaseHelper extends ReleaseHelper
global MultitouchReleaseHelper__sinit = 0:i64
# jsig MultitouchReleaseHelper__clinit -> i64
fn MultitouchReleaseHelper__clinit ()
    returning i64
    if ((deref MultitouchReleaseHelper__sinit) != 0:i64)
        return 0:i64
    MultitouchReleaseHelper__sinit = 1:i64
    (ReleaseHelper__clinit)
    return 0:i64
# jsig MultitouchReleaseHelper__initFields i64 -> i64
fn MultitouchReleaseHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultitouchReleaseHelper__init_1 i64 i64 -> i64
fn MultitouchReleaseHelper__init_1 (this p_touchButtonRecognizer)
    returning i64
    let this = (jI this)
    let p_touchButtonRecognizer = (jI p_touchButtonRecognizer)
    local l_touchButtonRecognizer : i64 = p_touchButtonRecognizer
    (ReleaseHelper__init_1 this (deref l_touchButtonRecognizer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultitouchReleaseHelper__initFields this)
    return 0:i64
# jsig MultitouchReleaseHelper__new_1 i64 -> i64
fn MultitouchReleaseHelper__new_1 (p_touchButtonRecognizer)
    returning i64
    let p_touchButtonRecognizer = (jI p_touchButtonRecognizer)
    (MultitouchReleaseHelper__clinit)
    local this : i64 = (jnew (deref jcid_MultitouchReleaseHelper) (deref jsize_MultitouchReleaseHelper))
    (MultitouchReleaseHelper__init_1 (deref this) p_touchButtonRecognizer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultitouchReleaseHelper__m_release_2__pOI__xTouchButtonInput_int i64 i64 i64 -> i64
fn MultitouchReleaseHelper__m_release_2__pOI__xTouchButtonInput_int (this p_touchButtonInput p_deviceId)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_deviceId = (jI p_deviceId)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_deviceId : i64 = p_deviceId
    local l_cancelTouchButtonInput : i64 = (jm_getCancel_1__hO__xTouchButtonInput (CancelTouchButtonInputFactory__s_getInstance_0) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextTouchButtonInput : i64 = 0:i64
    local l_gameKeyEvent : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (jgetf_currentlyPressedTouchButtonSingleton (MultitouchReleaseHelper__uget_touchButtonRecognizer this))) - 1:i64))
    local jfirst_N67291 : bool = true
    loop ()
        if (not (deref jfirst_N67291))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67291 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_nextTouchButtonInput = (jm_get_1__hI (jgetf_currentlyPressedTouchButtonSingleton (MultitouchReleaseHelper__uget_touchButtonRecognizer this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_cancelTouchButtonInput) == (deref l_nextTouchButtonInput))))
            l_gameKeyEvent = (jm_getGameKeyEvent_0 (deref l_nextTouchButtonInput))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jgetf_upGameKeyEventHandler (MultitouchReleaseHelper__uget_touchButtonRecognizer this)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (jgetf_upGameKeyEventHandler (MultitouchReleaseHelper__uget_touchButtonRecognizer this)) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeAt_1__hI (jgetf_currentlyPressedTouchButtonSingleton (MultitouchReleaseHelper__uget_touchButtonRecognizer this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass TouchButtonRecognizer extends Object
# jfield TouchButtonRecognizer lockObject logUtil rectangleCollisionUtil upGameKeyEventHandler downGameKeyEventHandler lastPressedTouchButtonInput currentlyPressedTouchButtonSingleton releaseHelper
global TouchButtonRecognizer__sinit = 0:i64
# jsig TouchButtonRecognizer__clinit -> i64
fn TouchButtonRecognizer__clinit ()
    returning i64
    if ((deref TouchButtonRecognizer__sinit) != 0:i64)
        return 0:i64
    TouchButtonRecognizer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchButtonRecognizer__initFields i64 -> i64
fn TouchButtonRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonRecognizer__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_rectangleCollisionUtil this (RectangleCollisionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_upGameKeyEventHandler this (UpGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_downGameKeyEventHandler this (DownGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_lastPressedTouchButtonInput this (jgetf_NONE (BasicTouchInputFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__uset_currentlyPressedTouchButtonSingleton this (CurrentlyPressedTouchButtonSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonRecognizer__init_0 i64 -> i64
fn TouchButtonRecognizer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonRecognizer__initFields this)
    if (jt (jm_isMultiTouch_0 (TouchScreenFactory__s_getInstance_0)))
        (TouchButtonRecognizer__uset_releaseHelper this (MultitouchReleaseHelper__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (TouchButtonRecognizer__uset_releaseHelper this (ReleaseHelper__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TouchButtonRecognizer__new_0 -> i64
fn TouchButtonRecognizer__new_0 ()
    returning i64
    (TouchButtonRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonRecognizer) (deref jsize_TouchButtonRecognizer))
    (TouchButtonRecognizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonRecognizer__m_processRelease_2__pOI__xTouchButtonInput_int i64 i64 i64 -> i64
fn TouchButtonRecognizer__m_processRelease_2__pOI__xTouchButtonInput_int (this p_touchButtonInput p_deviceId)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_deviceId = (jI p_deviceId)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_deviceId : i64 = p_deviceId
    (jm_release_2__hOI__xTouchButtonInput_int (TouchButtonRecognizer__uget_releaseHelper this) (deref l_touchButtonInput) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyEvent : i64 = (jm_getGameKeyEvent_0 (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameKeyEvent (TouchButtonRecognizer__uget_upGameKeyEventHandler this) (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (TouchButtonRecognizer__uget_upGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xTouchButtonInput (TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonRecognizer__m_releaseTouchButtonInput_3__pIII i64 i64 i64 i64 -> i64
fn TouchButtonRecognizer__m_releaseTouchButtonInput_3__pIII (this p_x p_y p_deviceId)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_deviceId = (jI p_deviceId)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_deviceId : i64 = p_deviceId
    local l_touchButtonInput : i64 = (TouchButtonRecognizer__uget_lastPressedTouchButtonInput this)
    if (jt (jm_contains_1__hO__xTouchButtonInput (TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton this) (deref l_touchButtonInput)))
        (TouchButtonRecognizer__uset_lastPressedTouchButtonInput this (jgetf_NONE (BasicTouchInputFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processRelease_2__hOI__xTouchButtonInput_int this (deref l_touchButtonInput) (deref l_deviceId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    else
        local l_list : i64 = (jm_getList_0 (TouchButtonFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectangle : i64 = 0:i64
        local l_point : i64 = 0:i64
        local l_touchButton : i64 = 0:i64
        local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
        local jfirst_N69767 : bool = true
        loop ()
            if (not (deref jfirst_N69767))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N69767 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            l_touchButton = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_rectangle = (jm_getRectangle_0 (deref l_touchButton))
            if ((deref jexc) != 0:i64)
                break;
            l_point = (jm_getPoint_0 (deref l_rectangle))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isInside_6__hIIIIII (TouchButtonRecognizer__uget_rectangleCollisionUtil this) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (jm_getMaxX_0 (deref l_rectangle)) (jm_getMaxY_0 (deref l_rectangle)) (deref l_x) (deref l_y)))
                l_touchButtonInput = (jm_getTouchButtonInput_0 (deref l_touchButton))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_processRelease_2__hOI__xTouchButtonInput_int this (deref l_touchButtonInput) (deref l_deviceId))
                if ((deref jexc) != 0:i64)
                    break;
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TouchButtonRecognizer__m_pressTouchButtonInput_3__pIII i64 i64 i64 i64 -> i64
fn TouchButtonRecognizer__m_pressTouchButtonInput_3__pIII (this p_x p_y p_deviceId)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_deviceId = (jI p_deviceId)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_deviceId : i64 = p_deviceId
    local l_list : i64 = (jm_getList_0 (TouchButtonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = 0:i64
    local l_point : i64 = 0:i64
    local l_touchButton : i64 = 0:i64
    local l_touchButtonInput : i64 = 0:i64
    local l_gameKeyEvent : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N70583 : bool = true
    loop ()
        if (not (deref jfirst_N70583))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70583 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_touchButton = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_rectangle = (jm_getRectangle_0 (deref l_touchButton))
        if ((deref jexc) != 0:i64)
            break;
        l_point = (jm_getPoint_0 (deref l_rectangle))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isInside_6__hIIIIII (TouchButtonRecognizer__uget_rectangleCollisionUtil this) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (jm_getMaxX_0 (deref l_rectangle)) (jm_getMaxY_0 (deref l_rectangle)) (deref l_x) (deref l_y)))
            l_touchButtonInput = (jm_getTouchButtonInput_0 (deref l_touchButton))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_contains_1__hO__xTouchButtonInput (TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton this) (deref l_touchButtonInput))))
                (jm_release_2__hOI__xTouchButtonInput_int (TouchButtonRecognizer__uget_releaseHelper this) (deref l_touchButtonInput) (deref l_deviceId))
                if ((deref jexc) != 0:i64)
                    break;
                (TouchButtonRecognizer__uset_lastPressedTouchButtonInput this (deref l_touchButtonInput))
                (jm_add_1__hO__xTouchButtonInput (TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton this) (deref l_touchButtonInput))
                if ((deref jexc) != 0:i64)
                    break;
                l_gameKeyEvent = (jm_getGameKeyEvent_0 (deref l_touchButtonInput))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_fireEvent_1__hO__xGameKeyEvent (TouchButtonRecognizer__uget_downGameKeyEventHandler this) (deref l_gameKeyEvent))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (TouchButtonRecognizer__uget_downGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


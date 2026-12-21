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
# jpackage org.allbinary.input.automation.robot
# jclass NullInputRobot extends AbstractInputRobot implements InputRobotInterface
# jfield NullInputRobot logUtil
global NullInputRobot__sinit = 0:i64
global NullInputRobot__sv_LIBRARY_NAME = 0:i64
# jsig NullInputRobot__sget_LIBRARY_NAME -> i64
fn NullInputRobot__sget_LIBRARY_NAME ()
    returning i64
    (NullInputRobot__clinit)
    return (deref NullInputRobot__sv_LIBRARY_NAME)
# jsig NullInputRobot__sset_LIBRARY_NAME i64 -> i64
fn NullInputRobot__sset_LIBRARY_NAME (v)
    returning i64
    let v = (jI v)
    (NullInputRobot__clinit)
    NullInputRobot__sv_LIBRARY_NAME = v
    return v
global NullInputRobot__sv_NAME = 0:i64
# jsig NullInputRobot__sget_NAME -> i64
fn NullInputRobot__sget_NAME ()
    returning i64
    (NullInputRobot__clinit)
    return (deref NullInputRobot__sv_NAME)
# jsig NullInputRobot__sset_NAME i64 -> i64
fn NullInputRobot__sset_NAME (v)
    returning i64
    let v = (jI v)
    (NullInputRobot__clinit)
    NullInputRobot__sv_NAME = v
    return v
# jsig NullInputRobot__clinit -> i64
fn NullInputRobot__clinit ()
    returning i64
    if ((deref NullInputRobot__sinit) != 0:i64)
        return 0:i64
    NullInputRobot__sinit = 1:i64
    (AbstractInputRobot__clinit)
    NullInputRobot__sv_LIBRARY_NAME = (jr_str "null")
    NullInputRobot__sv_NAME = (jr_str "NULL")
    return 0:i64
# jsig NullInputRobot__initFields i64 -> i64
fn NullInputRobot__initFields (this)
    returning i64
    let this = (jI this)
    (NullInputRobot__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__init_0 i64 -> i64
fn NullInputRobot__init_0 (this)
    returning i64
    let this = (jI this)
    (AbstractInputRobot__init_1 this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullInputRobot__initFields this)
    return 0:i64
# jsig NullInputRobot__new_0 -> i64
fn NullInputRobot__new_0 ()
    returning i64
    (NullInputRobot__clinit)
    local this : i64 = (jnew (deref jcid_NullInputRobot) (deref jsize_NullInputRobot))
    (NullInputRobot__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullInputRobot__m_getName_0 i64 -> i64
fn NullInputRobot__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (NullInputRobot__sget_NAME)
# jsig NullInputRobot__m_getHelpSet_0 i64 -> i64
fn NullInputRobot__m_getHelpSet_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullInputRobot__m_getMousePoint_0 i64 -> i64
fn NullInputRobot__m_getMousePoint_0 (this)
    returning i64
    let this = (jI this)
    return (PointFactory__s_getInstance_2__hII 0:i64 0:i64)
# jsig NullInputRobot__m_keyPress_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_keyPress_1__pO__xInteger (this p_keycode)
    returning i64
    let this = (jI this)
    let p_keycode = (jI p_keycode)
    local l_keycode : i64 = p_keycode
    (jm_putF_3__hSOS (NullInputRobot__uget_logUtil this) (jr_concat (jr_str "KeyCode: ") (jr_strOf (deref l_keycode))) this (jr_str "keyPress"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_keyRelease_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_keyRelease_1__pO__xInteger (this p_keycode)
    returning i64
    let this = (jI this)
    let p_keycode = (jI p_keycode)
    local l_keycode : i64 = p_keycode
    (jm_putF_3__hSOS (NullInputRobot__uget_logUtil this) (jr_concat (jr_str "KeyCode: ") (jr_strOf (deref l_keycode))) this (jr_str "keyRelease"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_mouseMove_2__pOO__xInteger_Integer i64 i64 i64 -> i64
fn NullInputRobot__m_mouseMove_2__pOO__xInteger_Integer (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_putF_3__hSOS (NullInputRobot__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "X: ") (jr_strOf (deref l_x))) (jr_str " Y: ")) (jr_strOf (deref l_y))) this (jr_str "mouseMove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_mousePress_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_mousePress_1__pO__xInteger (this p_buttons)
    returning i64
    let this = (jI this)
    let p_buttons = (jI p_buttons)
    local l_buttons : i64 = p_buttons
    (jm_putF_3__hSOS (NullInputRobot__uget_logUtil this) (jr_concat (jr_str "Buttons: ") (jr_strOf (deref l_buttons))) this (jr_str "mousePress"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_mouseRelease_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_mouseRelease_1__pO__xInteger (this p_buttons)
    returning i64
    let this = (jI this)
    let p_buttons = (jI p_buttons)
    local l_buttons : i64 = p_buttons
    (jm_putF_3__hSOS (NullInputRobot__uget_logUtil this) (jr_concat (jr_str "Buttons: ") (jr_strOf (deref l_buttons))) this (jr_str "mouseRelease"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_createScreenCapture_1__pO__xRectangle i64 i64 -> i64
fn NullInputRobot__m_createScreenCapture_1__pO__xRectangle (this p_screenRect)
    returning i64
    let this = (jI this)
    let p_screenRect = (jI p_screenRect)
    local l_screenRect : i64 = p_screenRect
    return 0:i64
# jsig NullInputRobot__m_delay_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_delay_1__pO__xInteger (this p_ms)
    returning i64
    let this = (jI this)
    let p_ms = (jI p_ms)
    local l_ms : i64 = p_ms
    return 0:i64
# jsig NullInputRobot__m_getAutoDelay_0 i64 -> i64
fn NullInputRobot__m_getAutoDelay_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig NullInputRobot__m_getPixelColor_2__pOO__xInteger_Integer i64 i64 i64 -> i64
fn NullInputRobot__m_getPixelColor_2__pOO__xInteger_Integer (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig NullInputRobot__m_isAutoWaitForIdle_0 i64 -> i64
fn NullInputRobot__m_isAutoWaitForIdle_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullInputRobot__m_mouseWheel_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_mouseWheel_1__pO__xInteger (this p_wheelAmt)
    returning i64
    let this = (jI this)
    let p_wheelAmt = (jI p_wheelAmt)
    local l_wheelAmt : i64 = p_wheelAmt
    return 0:i64
# jsig NullInputRobot__m_setAutoDelay_1__pO__xInteger i64 i64 -> i64
fn NullInputRobot__m_setAutoDelay_1__pO__xInteger (this p_ms)
    returning i64
    let this = (jI this)
    let p_ms = (jI p_ms)
    local l_ms : i64 = p_ms
    return 0:i64
# jsig NullInputRobot__m_setAutoWaitForIdle_1__pZ i64 i64 -> i64
fn NullInputRobot__m_setAutoWaitForIdle_1__pZ (this p_isOn)
    returning i64
    let this = (jI this)
    let p_isOn = (jI p_isOn)
    local l_isOn : i64 = p_isOn
    return 0:i64
# jsig NullInputRobot__m_toString_0 i64 -> i64
fn NullInputRobot__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "DirectXWindowsInputRobot")
# jsig NullInputRobot__m_waitForIdle_0 i64 -> i64
fn NullInputRobot__m_waitForIdle_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullInputRobot__m_mouseMove_1__pO__xPoint i64 i64 -> i64
fn NullInputRobot__m_mouseMove_1__pO__xPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (AbstractInputRobot__m_mouseMove_1__hO__xPoint this (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_mouseMoveToTarget_1__pO__xRectangle i64 i64 -> i64
fn NullInputRobot__m_mouseMoveToTarget_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (AbstractInputRobot__m_mouseMoveToTarget_1__hO__xRectangle this (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullInputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer i64 i64 i64 i64 -> i64
fn NullInputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer (this p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (AbstractInputRobot__m_mouseMoveToTarget_3__hOOO__xRectangle_Integer_Integer this (deref l_rectangle) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


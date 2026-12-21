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
# jclass InputRobot extends Object implements InputRobotInterface
# jfield InputRobot logUtil robot
global InputRobot__sinit = 0:i64
global InputRobot__sv_NAME = 0:i64
# jsig InputRobot__sget_NAME -> i64
fn InputRobot__sget_NAME ()
    returning i64
    (InputRobot__clinit)
    return (deref InputRobot__sv_NAME)
# jsig InputRobot__sset_NAME i64 -> i64
fn InputRobot__sset_NAME (v)
    returning i64
    let v = (jI v)
    (InputRobot__clinit)
    InputRobot__sv_NAME = v
    return v
# jsig InputRobot__clinit -> i64
fn InputRobot__clinit ()
    returning i64
    if ((deref InputRobot__sinit) != 0:i64)
        return 0:i64
    InputRobot__sinit = 1:i64
    (Object__clinit)
    InputRobot__sv_NAME = (jr_str "Java Robot")
    return 0:i64
# jsig InputRobot__initFields i64 -> i64
fn InputRobot__initFields (this)
    returning i64
    let this = (jI this)
    (InputRobot__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__init_1 i64 i64 -> i64
fn InputRobot__init_1 (this p_graphicsDevice)
    returning i64
    let this = (jI this)
    let p_graphicsDevice = (jI p_graphicsDevice)
    local l_graphicsDevice : i64 = p_graphicsDevice
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputRobot__initFields this)
    (InputRobot__uset_robot this (Robot__new_1 (deref l_graphicsDevice)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__new_1 i64 -> i64
fn InputRobot__new_1 (p_graphicsDevice)
    returning i64
    let p_graphicsDevice = (jI p_graphicsDevice)
    (InputRobot__clinit)
    local this : i64 = (jnew (deref jcid_InputRobot) (deref jsize_InputRobot))
    (InputRobot__init_1 (deref this) p_graphicsDevice)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputRobot__m_getName_0 i64 -> i64
fn InputRobot__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (InputRobot__sget_NAME)
# jsig InputRobot__m_getHelpSet_0 i64 -> i64
fn InputRobot__m_getHelpSet_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputRobot__m_getMousePoint_0 i64 -> i64
fn InputRobot__m_getMousePoint_0 (this)
    returning i64
    let this = (jI this)
    local l_point : i64 = (jm_getLocation_0 (MouseInfo__s_getPointerInfo_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_point)
# jsig InputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer i64 i64 i64 i64 -> i64
fn InputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer (this p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_point : i64 = (PointHelper__s_getCenterPoint_1__hO__xRectangle (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_mouseMove_2__hUU (InputRobot__uget_robot this) (jladd (jgetf_x (deref l_point)) (deref l_x)) (jladd (jgetf_y (deref l_point)) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_message : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Moved Mouse To: x: ")) (jgetf_x (deref l_point))) (jr_str " y: ")) (jgetf_y (deref l_point))) (jr_str " in the middle of: ")) (jm_toString_1__hO__xRectangle (StringUtil__s_getInstance_0) (deref l_rectangle))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputRobot__uget_logUtil this) (deref l_message) this (jr_str "moveMouseToTarget"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseMove_1__pO__xPoint i64 i64 -> i64
fn InputRobot__m_mouseMove_1__pO__xPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (jm_mouseMove_2__hII this (jgetf_x (deref l_point)) (jgetf_y (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseMove_2__pII i64 i64 i64 -> i64
fn InputRobot__m_mouseMove_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_mouseMove_2__hII (InputRobot__uget_robot this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_message : i64 = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Moved Mouse To: x: ")) (deref l_x)) (jr_str " y: ")) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputRobot__uget_logUtil this) (deref l_message) this (jr_str "moveMouse"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseMoveToTarget_1__pO__xRectangle i64 i64 -> i64
fn InputRobot__m_mouseMoveToTarget_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (jm_mouseMoveToTarget_3__hOII__xRectangle_int_int this (deref l_rectangle) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_createScreenCapture_1__pO__xRectangle i64 i64 -> i64
fn InputRobot__m_createScreenCapture_1__pO__xRectangle (this p_screenRect)
    returning i64
    let this = (jI this)
    let p_screenRect = (jI p_screenRect)
    local l_screenRect : i64 = p_screenRect
    return (jm_createScreenCapture_1__hO__xRectangle (InputRobot__uget_robot this) (deref l_screenRect))
# jsig InputRobot__m_delay_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_delay_1__pO__xInteger (this p_ms)
    returning i64
    let this = (jI this)
    let p_ms = (jI p_ms)
    local l_ms : i64 = p_ms
    (jm_delay_1__hO__xInteger (InputRobot__uget_robot this) (deref l_ms))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_getAutoDelay_0 i64 -> i64
fn InputRobot__m_getAutoDelay_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAutoDelay_0 (InputRobot__uget_robot this))
# jsig InputRobot__m_getPixelColor_2__pOO__xInteger_Integer i64 i64 i64 -> i64
fn InputRobot__m_getPixelColor_2__pOO__xInteger_Integer (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return (jm_getPixelColor_2__hOO__xInteger_Integer (InputRobot__uget_robot this) (deref l_x) (deref l_y))
# jsig InputRobot__m_isAutoWaitForIdle_0 i64 -> i64
fn InputRobot__m_isAutoWaitForIdle_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isAutoWaitForIdle_0 (InputRobot__uget_robot this))
# jsig InputRobot__m_keyPress_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_keyPress_1__pO__xInteger (this p_keycode)
    returning i64
    let this = (jI this)
    let p_keycode = (jI p_keycode)
    local l_keycode : i64 = p_keycode
    (jm_keyPress_1__hO__xInteger (InputRobot__uget_robot this) (deref l_keycode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_keyRelease_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_keyRelease_1__pO__xInteger (this p_keycode)
    returning i64
    let this = (jI this)
    let p_keycode = (jI p_keycode)
    local l_keycode : i64 = p_keycode
    (jm_keyRelease_1__hO__xInteger (InputRobot__uget_robot this) (deref l_keycode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseMove_2__pOO__xInteger_Integer i64 i64 i64 -> i64
fn InputRobot__m_mouseMove_2__pOO__xInteger_Integer (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_mouseMove_2__hOO__xInteger_Integer (InputRobot__uget_robot this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mousePress_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_mousePress_1__pO__xInteger (this p_buttons)
    returning i64
    let this = (jI this)
    let p_buttons = (jI p_buttons)
    local l_buttons : i64 = p_buttons
    (jm_mousePress_1__hO__xInteger (InputRobot__uget_robot this) (deref l_buttons))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseRelease_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_mouseRelease_1__pO__xInteger (this p_buttons)
    returning i64
    let this = (jI this)
    let p_buttons = (jI p_buttons)
    local l_buttons : i64 = p_buttons
    (jm_mouseRelease_1__hO__xInteger (InputRobot__uget_robot this) (deref l_buttons))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_mouseWheel_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_mouseWheel_1__pO__xInteger (this p_wheelAmt)
    returning i64
    let this = (jI this)
    let p_wheelAmt = (jI p_wheelAmt)
    local l_wheelAmt : i64 = p_wheelAmt
    (jm_mouseWheel_1__hO__xInteger (InputRobot__uget_robot this) (deref l_wheelAmt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_setAutoDelay_1__pO__xInteger i64 i64 -> i64
fn InputRobot__m_setAutoDelay_1__pO__xInteger (this p_ms)
    returning i64
    let this = (jI this)
    let p_ms = (jI p_ms)
    local l_ms : i64 = p_ms
    (jm_setAutoDelay_1__hO__xInteger (InputRobot__uget_robot this) (deref l_ms))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_setAutoWaitForIdle_1__pZ i64 i64 -> i64
fn InputRobot__m_setAutoWaitForIdle_1__pZ (this p_isOn)
    returning i64
    let this = (jI this)
    let p_isOn = (jI p_isOn)
    local l_isOn : i64 = p_isOn
    (jm_setAutoWaitForIdle_1__hZ (InputRobot__uget_robot this) (deref l_isOn))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_toString_0 i64 -> i64
fn InputRobot__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (InputRobot__uget_robot this))
# jsig InputRobot__m_waitForIdle_0 i64 -> i64
fn InputRobot__m_waitForIdle_0 (this)
    returning i64
    let this = (jI this)
    (jm_waitForIdle_0 (InputRobot__uget_robot this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobot__m_on_0 i64 -> i64
fn InputRobot__m_on_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputRobot__m_off_0 i64 -> i64
fn InputRobot__m_off_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


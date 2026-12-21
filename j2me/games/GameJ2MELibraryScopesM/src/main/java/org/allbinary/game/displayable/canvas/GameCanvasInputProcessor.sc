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
# jpackage org.allbinary.game.displayable.canvas
# jclass GameCanvasInputProcessor extends InputProcessor
# jfield GameCanvasInputProcessor logUtil allBinaryGameCanvas downGameKeyEventHandler upGameKeyEventHandler downKeyEventHandler smallIntegerSingletonFactory inputToGameKeyMapping NONE gameKeyEventFactory
global GameCanvasInputProcessor__sinit = 0:i64
# jsig GameCanvasInputProcessor__clinit -> i64
fn GameCanvasInputProcessor__clinit ()
    returning i64
    if ((deref GameCanvasInputProcessor__sinit) != 0:i64)
        return 0:i64
    GameCanvasInputProcessor__sinit = 1:i64
    (InputProcessor__clinit)
    return 0:i64
# jsig GameCanvasInputProcessor__initFields i64 -> i64
fn GameCanvasInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (GameCanvasInputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_downGameKeyEventHandler this (DownGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_upGameKeyEventHandler this (UpGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_downKeyEventHandler this (DownKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_smallIntegerSingletonFactory this (SmallIntegerSingletonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_inputToGameKeyMapping this (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCanvasInputProcessor__init_1 i64 i64 -> i64
fn GameCanvasInputProcessor__init_1 (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (InputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasInputProcessor__initFields this)
    (GameCanvasInputProcessor__uset_allBinaryGameCanvas this (deref l_allBinaryGameCanvas))
    (jm_init_1__hO (GameCanvasInputProcessor__uget_inputToGameKeyMapping this) (GameCanvasInputProcessor__uget_allBinaryGameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCanvasInputProcessor__new_1 i64 -> i64
fn GameCanvasInputProcessor__new_1 (p_allBinaryGameCanvas)
    returning i64
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    (GameCanvasInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_GameCanvasInputProcessor) (deref jsize_GameCanvasInputProcessor))
    (GameCanvasInputProcessor__init_1 (deref this) p_allBinaryGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameCanvasInputProcessor__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn GameCanvasInputProcessor__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (GameCanvasInputProcessor__uget_inputToGameKeyMapping this) (GameCanvasInputProcessor__uget_allBinaryGameCanvas this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (GameCanvasInputProcessor__uget_NONE this))))
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (GameCanvasInputProcessor__uget_gameKeyEventFactory this) (GameCanvasInputProcessor__uget_allBinaryGameCanvas this) (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (GameCanvasInputProcessor__uget_downGameKeyEventHandler this) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (GameCanvasInputProcessor__uget_downGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameCanvasInputProcessor__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (GameCanvasInputProcessor__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_ADD_KEY_EVENT (GameCanvasInputProcessor__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_keyCodeAsInteger : i64 = (jm_getAtNoThrow_1__hI (GameCanvasInputProcessor__uget_smallIntegerSingletonFactory this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEventI_1__hO__xInteger (GameCanvasInputProcessor__uget_downKeyEventHandler this) (deref l_keyCodeAsInteger))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEventI_1__hO__xInteger (jm_getInstanceForDevice_1__hI (GameCanvasInputProcessor__uget_downKeyEventHandler this) (deref l_deviceId)) (deref l_keyCodeAsInteger))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameCanvasInputProcessor__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_ADD_KEY_EVENT (GameCanvasInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCanvasInputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int i64 i64 i64 i64 -> i64
fn GameCanvasInputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int (this p_canvas p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_canvas : i64 = p_canvas
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_removeGameKeyEvent_4__hOIIZ__xCanvas_int_int_boolean this (deref l_canvas) (deref l_keyCode) (deref l_deviceId) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCanvasInputProcessor__m_removeGameKeyEvent_4__pOIIZ__xCanvas_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn GameCanvasInputProcessor__m_removeGameKeyEvent_4__pOIIZ__xCanvas_int_int_boolean (this p_canvas p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_canvas : i64 = p_canvas
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI__xCanvas_int (GameCanvasInputProcessor__uget_inputToGameKeyMapping this) (deref l_canvas) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (GameCanvasInputProcessor__uget_NONE this))))
            local l_gameKeyEventSourceInterface : i64 = (deref l_canvas)
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO__xGameKeyEventSourceInterface_GameKey (GameCanvasInputProcessor__uget_gameKeyEventFactory this) (deref l_gameKeyEventSourceInterface) (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (GameCanvasInputProcessor__uget_upGameKeyEventHandler this) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (GameCanvasInputProcessor__uget_upGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameCanvasInputProcessor__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (GameCanvasInputProcessor__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_REMOVE_KEY_EVENT (GameCanvasInputProcessor__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameCanvasInputProcessor__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_REMOVE_KEY_EVENT (GameCanvasInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


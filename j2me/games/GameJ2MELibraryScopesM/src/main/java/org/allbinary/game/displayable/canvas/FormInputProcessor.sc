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
# jclass FormInputProcessor extends InputProcessor
# jfield FormInputProcessor logUtil commonStrings gameKeyEventFactory downKeyEventHandler upGameKeyEventHandler inputFactory platformKeyFactory allBinaryGameCanvas
global FormInputProcessor__sinit = 0:i64
# jsig FormInputProcessor__clinit -> i64
fn FormInputProcessor__clinit ()
    returning i64
    if ((deref FormInputProcessor__sinit) != 0:i64)
        return 0:i64
    FormInputProcessor__sinit = 1:i64
    (InputProcessor__clinit)
    return 0:i64
# jsig FormInputProcessor__initFields i64 -> i64
fn FormInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (FormInputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_downKeyEventHandler this (DownKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_upGameKeyEventHandler this (UpGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_inputFactory this (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__uset_platformKeyFactory this (PlatformKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FormInputProcessor__init_1 i64 i64 -> i64
fn FormInputProcessor__init_1 (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (InputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormInputProcessor__initFields this)
    (FormInputProcessor__uset_allBinaryGameCanvas this (deref l_allBinaryGameCanvas))
    return 0:i64
# jsig FormInputProcessor__new_1 i64 -> i64
fn FormInputProcessor__new_1 (p_allBinaryGameCanvas)
    returning i64
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    (FormInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_FormInputProcessor) (deref jsize_FormInputProcessor))
    (FormInputProcessor__init_1 (deref this) p_allBinaryGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FormInputProcessor__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn FormInputProcessor__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    loop ()
        (PreLogUtil__s_put_3__hSOU (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_KEY_CODE_LABEL (FormInputProcessor__uget_inputFactory this))) (deref l_keyCode)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jgetf_DEVICE_ID_LABEL (FormInputProcessor__uget_inputFactory this))) (deref l_deviceId))) this (jgetf_KEY_PRESSED (FormInputProcessor__uget_gameInputStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_input : i64 = (jm_getInstanceById_1__hI (FormInputProcessor__uget_inputFactory this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (FormInputProcessor__uget_gameKeyEventFactory this) (FormInputProcessor__uget_allBinaryGameCanvas this) (deref l_input))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEventForGameKeyEvent_1__hO__xGameKeyEvent (FormInputProcessor__uget_downKeyEventHandler this) (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (FormInputProcessor__uget_commonStrings this)) this (jgetf_ADD_KEY_EVENT (FormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FormInputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int i64 i64 i64 i64 -> i64
fn FormInputProcessor__m_keyReleasedByDevice_3__pOII__xCanvas_int_int (this p_canvas p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_canvas : i64 = p_canvas
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    loop ()
        local l_input : i64 = (jm_getInstanceById_1__hI (FormInputProcessor__uget_inputFactory this) (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEnter_1__hO__xInput (FormInputProcessor__uget_platformKeyFactory this) (deref l_input)))
            (PreLogUtil__s_put_3__hSOU (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_KEY_CODE_LABEL (FormInputProcessor__uget_inputFactory this))) (deref l_keyCode)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jgetf_DEVICE_ID_LABEL (FormInputProcessor__uget_inputFactory this))) (deref l_deviceId))) this (jgetf_KEY_RELEASED (FormInputProcessor__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_gameKey : i64 = (jgetf_KEY_NUM0 (GameKeyFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_gameKeyEventSourceInterface : i64 = (deref l_canvas)
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO__xGameKeyEventSourceInterface_GameKey (FormInputProcessor__uget_gameKeyEventFactory this) (deref l_gameKeyEventSourceInterface) (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (FormInputProcessor__uget_upGameKeyEventHandler this) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (FormInputProcessor__uget_upGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (FormInputProcessor__uget_commonStrings this)) this (jgetf_ADD_KEY_EVENT (FormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


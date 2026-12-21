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
# jclass GameCommandCanvas extends MyCanvas implements MenuListener DisplayChangeEventListener UpdateMyFontInterface
# jfield GameCommandCanvas repaintProcessor gameInputStrings foregroundBasicColor backgroundBasicColor inputToGameKeyMapping gameKeyFactory gameKeyEventFactory downGameKeyEventHandler upGameKeyEventHandler repaintBehavior updateMyFontProcessor myFontProcessor foregroundColor backgroundColor menuInputProcessor menuPaintable menuForm isSingleKeyRepeatableProcessing fontHeight
global GameCommandCanvas__sinit = 0:i64
global GameCommandCanvas__sv_id = 0:i64
# jsig GameCommandCanvas__sget_id -> i64
fn GameCommandCanvas__sget_id ()
    returning i64
    (GameCommandCanvas__clinit)
    return (deref GameCommandCanvas__sv_id)
# jsig GameCommandCanvas__sset_id i64 -> i64
fn GameCommandCanvas__sset_id (v)
    returning i64
    let v = (jI v)
    (GameCommandCanvas__clinit)
    GameCommandCanvas__sv_id = v
    return v
# jsig GameCommandCanvas__clinit -> i64
fn GameCommandCanvas__clinit ()
    returning i64
    if ((deref GameCommandCanvas__sinit) != 0:i64)
        return 0:i64
    GameCommandCanvas__sinit = 1:i64
    (MyCanvas__clinit)
    GameCommandCanvas__sv_id = 0:i64
    return 0:i64
# jsig GameCommandCanvas__initFields i64 -> i64
fn GameCommandCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (GameCommandCanvas__uset_repaintProcessor this (jm_create_1__hO (ScreenRepaintProcessorFactory__s_getInstance_0) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_inputToGameKeyMapping this (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_gameKeyFactory this (GameKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_downGameKeyEventHandler this (DownGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_upGameKeyEventHandler this (UpGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_myFontProcessor this (GameCommandCanvas__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_menuInputProcessor this (NoMenuInputProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_menuPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_menuForm this (PaintableForm__s_getNullPaintableForm_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_isSingleKeyRepeatableProcessing this (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__init_4 i64 i64 i64 i64 i64 -> i64
fn GameCommandCanvas__init_4 (this p_cmdListener p_name p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_cmdListener : i64 = p_cmdListener
    local l_name : i64 = p_name
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (MyCanvas__init_2 this (deref l_name) (jgetf_EMPTY_CHILD_NAME_LIST (CanvasStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__initFields this)
    (GameCommandCanvas__uset_repaintBehavior this (RepaintBehavior__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    (GameCommandCanvas__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    (GameCommandCanvas__uset_foregroundColor this (jm_intValue_0 (GameCommandCanvas__uget_foregroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_backgroundColor this (jm_intValue_0 (GameCommandCanvas__uget_backgroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cmdListener) != (NullCommandListener__sget_NULL_COMMAND_LISTENER))))
        loop ()
            (jm_initMenu_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_process_0 (GameCommandCanvas__uget_repaintProcessor this))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jthrow (RuntimeException__new_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameCommandCanvas__new_4 i64 i64 i64 i64 -> i64
fn GameCommandCanvas__new_4 (p_cmdListener p_name p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (GameCommandCanvas__clinit)
    local this : i64 = (jnew (deref jcid_GameCommandCanvas) (deref jsize_GameCommandCanvas))
    (GameCommandCanvas__init_4 (deref this) p_cmdListener p_name p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameCommandCanvas__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn GameCommandCanvas__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        local l_font : i64 = (jm_getFont_0 (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (GameCommandCanvas__uget_commonStrings this))) (jgetf_FD_WIDTH (GameCommandCanvas__uget_canvasStrings this))) (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font))) (jgetf_FD_HEIGHT (GameCommandCanvas__uget_canvasStrings this))) (jm_getHeight_0 (deref l_font)))) this (jgetf_UPDATE_MEASUREMENT (GameCommandCanvas__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (GameCommandCanvas__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
        if ((deref jexc) != 0:i64)
            break;
        local l_rectangle : i64 = (jm_createRectangle_1__hI this (jm_size_0 (GameCommandCanvas__uget_menuForm this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_2__hOU (GameCommandCanvas__uget_menuForm this) (deref l_rectangle) (jgetf_VERTICAL_CENTER_FORM (FormTypeFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameCommandCanvas__uget_logUtil this) (jgetf_EXCEPTION (GameCommandCanvas__uget_commonStrings this)) this (jgetf_ON_DISPLAY_CHANGE_EVENT (GameCommandCanvas__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameCommandCanvas__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn GameCommandCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (GameCommandCanvas__uget_commonStrings this))) (jm_toString_0 (DisplayInfoSingleton__s_getInstance_0)))) this (jgetf_ON_DISPLAY_CHANGE_EVENT (GameCommandCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_myFontProcessor this (GameCommandCanvas__uget_updateMyFontProcessor this))
    return 0:i64
# jsig GameCommandCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn GameCommandCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (GameCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_initMenu_0 i64 -> i64
fn GameCommandCanvas__m_initMenu_0 (this)
    returning i64
    let this = (jI this)
    local l_form : i64 = (jm_createForm_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__uset_menuForm this (deref l_form))
    if (jt (jb ((deref l_form) != (ScrollSelectionFormNoneFactory__s_getInstance_0))))
        (jm_setMenuInputProcessor_1__hO__xImmediateCommandFormInputProcessor this (ImmediateCommandFormInputProcessor__new_4 (BasicArrayListD__new_0) -1:i64 this (deref l_form)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (GameCommandCanvas__uset_menuPaintable this (FormPaintable__new_1 (deref l_form)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_onChangeRepaint_1__hO (GameCommandCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_createForm_0 i64 -> i64
fn GameCommandCanvas__m_createForm_0 (this)
    returning i64
    let this = (jI this)
    local l_items : i64 = (jm_getInstance_3__hUOO (CommandTextItemArrayFactory__new_1 (AllCommandsVisitor__new_0)) (jm_getCommandStack_0 this) (GameCommandCanvas__uget_backgroundBasicColor this) (GameCommandCanvas__uget_foregroundBasicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (jm_createRectangle_1__hI this (jr_alen (deref l_items)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommandCurrentSelectionFormFactory__s_getInstance_8__hSAOUIZOO (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_items) (deref l_rectangle) (jgetf_VERTICAL_CENTER_FORM (FormTypeFactory__s_getInstance_0)) 15:i64 0:i64 (GameCommandCanvas__uget_backgroundBasicColor this) (GameCommandCanvas__uget_foregroundBasicColor this))
# jsig GameCommandCanvas__m_createRectangle_1__pI i64 i64 -> i64
fn GameCommandCanvas__m_createRectangle_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    local l_height : i64 = (ji ((deref l_size) * (GameCommandCanvas__uget_fontHeight this)))
    local l_startY : i64 = (ji ((jidiv (ji ((jm_getLastHeight_0 (GameCommandCanvas__uget_displayInfo this)) * 2:i64)) 3:i64) - (deref l_height)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) 30:i64 (deref l_startY)) (ji ((jm_getLastWidth_0 (GameCommandCanvas__uget_displayInfo this)) - 30:i64)) (deref l_startY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rectangle)
# jsig GameCommandCanvas__m_open_0 i64 -> i64
fn GameCommandCanvas__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jgetf_START (GameCommandCanvas__uget_commonStrings this)) this (jr_str "open"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (BasicMotionGesturesHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO (GameKeyEventHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_close_0 i64 -> i64
fn GameCommandCanvas__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jgetf_START (GameCommandCanvas__uget_commonStrings this)) this (jgetf_CLOSE (GameCommandCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (BasicMotionGesturesHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (GameKeyEventHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_update_0 i64 -> i64
fn GameCommandCanvas__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (GameCommandCanvas__uget_repaintProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_getSourceId_0 i64 -> i64
fn GameCommandCanvas__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (GameCommandCanvas__sget_id)
# jsig GameCommandCanvas__m_keyPressed_1__pI i64 i64 -> i64
fn GameCommandCanvas__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_keyReleased_1__pI i64 i64 -> i64
fn GameCommandCanvas__m_keyReleased_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyReleasedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_keyRepeated_1__pI i64 i64 -> i64
fn GameCommandCanvas__m_keyRepeated_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyRepeatedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn GameCommandCanvas__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_putF_3__hSOU (GameCommandCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_keyCode))) this (jgetf_KEY_PRESSED (GameCommandCanvas__uget_gameInputStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addGameKeyEvent_3__hIIZ this (deref l_keyCode) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_keyReleasedByDevice_2__pII i64 i64 i64 -> i64
fn GameCommandCanvas__m_keyReleasedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_removeGameKeyEvent_3__hIIZ this (deref l_keyCode) (deref l_deviceId) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_keyRepeatedByDevice_2__pII i64 i64 i64 -> i64
fn GameCommandCanvas__m_keyRepeatedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    if (jt (GameCommandCanvas__uget_isSingleKeyRepeatableProcessing this))
        (jm_addGameKeyEvent_3__hIIZ this (deref l_keyCode) (deref l_deviceId) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameCommandCanvas__m_addGameKeyEvent_3__pIIZ i64 i64 i64 i64 -> i64
fn GameCommandCanvas__m_addGameKeyEvent_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (GameCommandCanvas__uget_inputToGameKeyMapping this) this (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (jgetf_NONE (GameCommandCanvas__uget_gameKeyFactory this)))))
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (GameCommandCanvas__uget_gameKeyEventFactory this) this (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (GameCommandCanvas__uget_downGameKeyEventHandler this) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (GameCommandCanvas__uget_downGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (GameCommandCanvas__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_ADD_KEY_EVENT (GameCommandCanvas__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameCommandCanvas__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_ADD_KEY_EVENT (GameCommandCanvas__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_removeGameKeyEvent_3__pIIZ i64 i64 i64 i64 -> i64
fn GameCommandCanvas__m_removeGameKeyEvent_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (GameCommandCanvas__uget_inputToGameKeyMapping this) this (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (jgetf_NONE (GameCommandCanvas__uget_gameKeyFactory this)))))
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (GameCommandCanvas__uget_gameKeyEventFactory this) this (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (GameCommandCanvas__uget_upGameKeyEventHandler this) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (jm_getInstanceForDevice_1__hI (GameCommandCanvas__uget_upGameKeyEventHandler this) (deref l_deviceId)) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameCommandCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (GameCommandCanvas__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_REMOVE_KEY_EVENT (GameCommandCanvas__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameCommandCanvas__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_REMOVE_KEY_EVENT (GameCommandCanvas__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameCommandCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (GameCommandCanvas__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (GameCommandCanvas__uget_menuPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_1__hO (GameCommandCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCommandCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor i64 i64 -> i64
fn GameCommandCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor (this p_menuInputProcessor)
    returning i64
    let this = (jI this)
    let p_menuInputProcessor = (jI p_menuInputProcessor)
    local l_menuInputProcessor : i64 = p_menuInputProcessor
    (GameCommandCanvas__uset_menuInputProcessor this (deref l_menuInputProcessor))
    return 0:i64
# jsig GameCommandCanvas__m_getMenuInputProcessor_0 i64 -> i64
fn GameCommandCanvas__m_getMenuInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (GameCommandCanvas__uget_menuInputProcessor this)


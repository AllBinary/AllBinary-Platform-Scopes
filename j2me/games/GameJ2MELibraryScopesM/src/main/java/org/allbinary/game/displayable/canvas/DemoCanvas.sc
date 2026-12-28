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
# jclass DemoCanvas extends RunnableCanvas implements GameCanvasRunnableInterface MenuListener DisplayChangeEventListener DemoPaintableInterface
# jfield DemoCanvas basicColorFactory myCommandsFactory gameAdStateFactory gameInputStrings gameStateFactory threadFactoryUtil formUtil fullscreenPaintable basicGameDemoPaintable specialAnimationInterface paintedSpecialAnimationInterface fullScreenUtil gameCanvas highScoresHelper realHighScoresPaintable highScoresPaintable state canvasThread timeDelayHelper basicColor abeClientInformation highScoresFactoryInterface menuInputProcessor menuForm gameInitializationInterfaceFactoryInterface initialized demoGameRunnable defaultPaintableInterface paintableInterface overlayPaintable progressPaintable tempWait inputToGameKeyMapping gameRunnable isSingleKeyRepeatableProcessing NONE gameKeyEventFactory lastKeyNotMapped SET_STATE baseGameStatistics
global DemoCanvas__sinit = 0:i64
global DemoCanvas__sv_id = 0:i64
# jsig DemoCanvas__sget_id -> i64
fn DemoCanvas__sget_id ()
    returning i64
    (DemoCanvas__clinit)
    return (deref DemoCanvas__sv_id)
# jsig DemoCanvas__sset_id i64 -> i64
fn DemoCanvas__sset_id (v)
    returning i64
    let v = (jI v)
    (DemoCanvas__clinit)
    DemoCanvas__sv_id = v
    return v
global DemoCanvas__sv_BOT_GAME_STATS = 0:i64
# jsig DemoCanvas__sget_BOT_GAME_STATS -> i64
fn DemoCanvas__sget_BOT_GAME_STATS ()
    returning i64
    (DemoCanvas__clinit)
    return (deref DemoCanvas__sv_BOT_GAME_STATS)
# jsig DemoCanvas__sset_BOT_GAME_STATS i64 -> i64
fn DemoCanvas__sset_BOT_GAME_STATS (v)
    returning i64
    let v = (jI v)
    (DemoCanvas__clinit)
    DemoCanvas__sv_BOT_GAME_STATS = v
    return v
global DemoCanvas__sv_TYPE = 0:i64
# jsig DemoCanvas__sget_TYPE -> i64
fn DemoCanvas__sget_TYPE ()
    returning i64
    (DemoCanvas__clinit)
    return (deref DemoCanvas__sv_TYPE)
# jsig DemoCanvas__sset_TYPE i64 -> i64
fn DemoCanvas__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (DemoCanvas__clinit)
    DemoCanvas__sv_TYPE = v
    return v
# jsig DemoCanvas__clinit -> i64
fn DemoCanvas__clinit ()
    returning i64
    if ((deref DemoCanvas__sinit) != 0:i64)
        return 0:i64
    DemoCanvas__sinit = 1:i64
    (RunnableCanvas__clinit)
    DemoCanvas__sv_id = 0:i64
    DemoCanvas__sv_BOT_GAME_STATS = (jr_str "Bot Game Statistics: ")
    DemoCanvas__sv_TYPE = 3:i64
    return 0:i64
# jsig DemoCanvas__initFields i64 -> i64
fn DemoCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (DemoCanvas__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_myCommandsFactory this (MyCommandsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameAdStateFactory this (GameAdStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_threadFactoryUtil this (ThreadFactoryUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_formUtil this (FormUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_fullscreenPaintable this (jgetf_paintable (FullScreenPaintableFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_basicGameDemoPaintable this (StatePaintableFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_specialAnimationInterface this (SpecialAnimation__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_paintedSpecialAnimationInterface this (SpecialAnimation__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_fullScreenUtil this (FullScreenUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameCanvas this (NullGameCanvas__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_highScoresHelper this (HighScoresHelper__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_realHighScoresPaintable this (HighScoresPaintable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_highScoresPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_state this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_canvasThread this (NullThread__sget_NULL_THREAD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_timeDelayHelper this (TimeDelayHelper__new_1 6000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_basicColor this (jgetf_RED (DemoCanvas__uget_basicColorFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_menuInputProcessor this (NoMenuInputProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_menuForm this (ScrollSelectionForm__s_getNullScrollSelectionForm_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_defaultPaintableInterface this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_paintableInterface this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_progressPaintable this (ProgressCanvasFactory__s_getLazyInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_tempWait this (jgetf_WAIT (NullWaitGameRunnable__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_inputToGameKeyMapping this (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameRunnable this (NullWaitGameRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_isSingleKeyRepeatableProcessing this (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_lastKeyNotMapped this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_SET_STATE this (jr_str "setState"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_baseGameStatistics this (GameStatisticsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn DemoCanvas__init_7 (this p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_paintable = (jI p_paintable)
    let p_overlayPaintable = (jI p_overlayPaintable)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_isContinue = (jI p_isContinue)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_commandListener : i64 = p_commandListener
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_paintable : i64 = p_paintable
    local l_overlayPaintable : i64 = p_overlayPaintable
    local l_gameInitializationInterfaceFactoryInterface : i64 = p_gameInitializationInterfaceFactoryInterface
    local l_isContinue : i64 = p_isContinue
    (RunnableCanvas__init_3 this (deref l_commandListener) (jgetf_DEFAULT_CHILD_NAME_LIST (CurrentDisplayableFactory__s_getInstance_0)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__initFields this)
    (DemoCanvas__uset_abeClientInformation this (deref l_abeClientInformation))
    (jm_setWait_1__hI this (jgetf_WAIT (NullWaitGameRunnable__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameInitializationInterfaceFactoryInterface this (deref l_gameInitializationInterfaceFactoryInterface))
    (jm_initDemo_3__hOOO (GameInitializationUtil__s_getInstance_0) (deref l_abeClientInformation) this (deref l_gameInitializationInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hZ (ResizableListenerHandler__s_getInstance_0) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_overlayPaintable this (deref l_overlayPaintable))
    (DemoCanvas__uset_highScoresFactoryInterface this (deref l_highScoresFactoryInterface))
    (jm_setDefaultPaintableInterface_1__hO__xPaintable this (deref l_paintable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaintableInterface_1__hO this (jm_getDefaultPaintableInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isContinue))
        (jm_addCommand_1__hU this (jgetf_CONTINUE_COMMAND (GameCommandsFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_SOUND (GameFeatureFactory__s_getInstance_0))))
        (jm_mediaInit_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (DemoCanvas__uset_demoGameRunnable this (DemoGameStartupRunnable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn DemoCanvas__new_7 (p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_paintable = (jI p_paintable)
    let p_overlayPaintable = (jI p_overlayPaintable)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_isContinue = (jI p_isContinue)
    (DemoCanvas__clinit)
    local this : i64 = (jnew (deref jcid_DemoCanvas) (deref jsize_DemoCanvas))
    (DemoCanvas__init_7 (deref this) p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoCanvas__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn DemoCanvas__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn DemoCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    loop ()
        (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (DemoCanvas__uget_commonLabels this))) (jm_toString_0 (DemoCanvas__uget_displayInfo this)))) this (jgetf_ON_DISPLAY_CHANGE_EVENT (DemoCanvas__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_scrollSelectionForm : i64 = (jm_getMenuForm_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_scrollSelectionForm) != 0:i64)))
            local l_formType : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_rectangle : i64 = (jm_createFormRectangle_0 (DemoCanvas__uget_formUtil this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_init_2__hOO__xRectangle_FormType (deref l_scrollSelectionForm) (deref l_rectangle) (deref l_formType))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_init_0 (DemoCanvas__uget_overlayPaintable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DemoCanvas__uget_logUtil this) (jgetf_EXCEPTION (DemoCanvas__uget_commonStrings this)) this (jgetf_ON_DISPLAY_CHANGE_EVENT (DemoCanvas__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_getCustomCommands_0 i64 -> i64
fn DemoCanvas__m_getCustomCommands_0 (this)
    returning i64
    let this = (jI this)
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (J2MEUtil__s_isHTML_0))
        local l_commandArray : i64 = (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jgetf_START_COMMAND (deref l_gameCommandsFactory))) (jr_aput ja1 1:i64 (jgetf_DISPLAY (HighScoreCommands__s_getInstance_0))) (jr_aput ja1 2:i64 (GameInputMappingCanvas__sget_DISPLAY)) (jr_aput ja1 3:i64 (jgetf_DISPLAY_ABOUT (deref l_gameCommandsFactory))) ja1)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_commandArray)
    else
        local l_commandList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_commandList) (jgetf_START_COMMAND (deref l_gameCommandsFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_inApplicationPurchaseFactory : i64 = (InApplicationPurchaseFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isEnabled_0 (deref l_inApplicationPurchaseFactory)))
            local l_list : i64 = (jm_getList_0 (LockableFeatureFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (jb ((jm_size_0 (deref l_list)) > 0:i64))) and (jt (jnot (jm_isPurchased_1__hO__xLockableFeature (deref l_inApplicationPurchaseFactory) (jm_get_1__hI (deref l_list) 0:i64)))))))
                (jm_add_1__hU (deref l_commandList) (jgetf_BUY_COMMAND (deref l_gameCommandsFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        (jm_add_1__hU (deref l_commandList) (jgetf_DISPLAY (HighScoreCommands__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            local l_isOverScan : i64 = (jm_isOverScan_0 (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (SWTUtil__sget_isSWT))
                (jm_add_1__hU (deref l_commandList) (GameInputMappingCanvas__sget_DISPLAY))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jnot (deref l_isOverScan)))
                    (jm_add_1__hU (deref l_commandList) (jgetf_DISPLAY_OPTIONS (deref l_gameCommandsFactory)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hU (deref l_commandList) (jgetf_DISPLAY_LOAD_FORM (deref l_gameCommandsFactory)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hU (deref l_commandList) (GameInputMappingCanvas__sget_DISPLAY))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_commandList) (jgetf_DISPLAY_ABOUT (deref l_gameCommandsFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commandArray : i64 = (jm_toArray_0 (deref l_commandList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_commandArray)
# jsig DemoCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn DemoCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandArray : i64 = (jm_getCustomCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_commandArray))
    local l_index : i64 = 0:i64
    local jfirst_N107519 : bool = true
    loop ()
        if (not (deref jfirst_N107519))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N107519 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_addCommand_1__hO__xCommand this (jr_aget (deref l_commandArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomGameMenuUtil__s_add_1__hO this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_initPostPaint_0 i64 -> i64
fn DemoCanvas__m_initPostPaint_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoCanvas__m_mediaInit_0 i64 -> i64
fn DemoCanvas__m_mediaInit_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryMediaManager__s_init_1__hU__xEarlySoundsFactory (EarlySoundsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_itemStateChanged_1__pO__xLcduiItem i64 i64 -> i64
fn DemoCanvas__m_itemStateChanged_1__pO__xLcduiItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (DemoCanvas__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_initMenu_0 i64 -> i64
fn DemoCanvas__m_initMenu_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandTextItemArrayFactory : i64 = (jm_getCommandTextItemArrayFactory_0 (DemoLimitedCommandTextItemArrayFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_items : i64 = (jm_getInstance_3__hUUU (deref l_commandTextItemArrayFactory) (jm_getCommandStack_0 this) (jgetf_BLACK (DemoCanvas__uget_basicColorFactory this)) (jgetf_WHITE (DemoCanvas__uget_basicColorFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formType : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (jm_createFormRectangle_0 (DemoCanvas__uget_formUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (DemoCanvas__uget_commonLabels this))) (jm_toString_0 (DemoCanvas__uget_displayInfo this)))) this (jr_str "initMenu"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scrollSelectionForm : i64 = (CommandCurrentSelectionFormFactory__s_getInstance_8__hSAOOIZUU (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_items) (deref l_rectangle) (deref l_formType) 15:i64 1:i64 (jgetf_BLACK (DemoCanvas__uget_basicColorFactory this)) (jgetf_WHITE (DemoCanvas__uget_basicColorFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMenuForm_1__hO__xScrollSelectionForm this (deref l_scrollSelectionForm))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formType2 : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle2 : i64 = (jm_createFormRectangle_0 (DemoCanvas__uget_formUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO__xRectangle_FormType (deref l_scrollSelectionForm) (deref l_rectangle2) (deref l_formType2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getMenuForm_0 this) != (ScrollSelectionFormNoneFactory__s_getInstance_0))))
        (jm_setMenuInputProcessor_1__hO__xCommandFormInputProcessor this (CommandFormInputProcessor__new_4 (BasicArrayListD__new_0) -1:i64 this (jm_getMenuForm_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_open_0 i64 -> i64
fn DemoCanvas__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_addListenerInterface_1__hO (BasicMotionGesturesHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO (GameKeyEventHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_close_0 i64 -> i64
fn DemoCanvas__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeListener_1__hO (BasicMotionGesturesHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (GameKeyEventHandler__s_getInstance_0) (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_getSourceId_0 i64 -> i64
fn DemoCanvas__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__sget_id)
# jsig DemoCanvas__m_keyPressed_1__pI i64 i64 -> i64
fn DemoCanvas__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_keyReleased_1__pI i64 i64 -> i64
fn DemoCanvas__m_keyReleased_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyReleasedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_keyRepeated_1__pI i64 i64 -> i64
fn DemoCanvas__m_keyRepeated_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyRepeatedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn DemoCanvas__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_addGameKeyEvent_2__hIZ this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_keyReleasedByDevice_2__pII i64 i64 i64 -> i64
fn DemoCanvas__m_keyReleasedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_removeGameKeyEvent_2__hIZ this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_keyRepeatedByDevice_2__pII i64 i64 i64 -> i64
fn DemoCanvas__m_keyRepeatedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    if (jt (DemoCanvas__uget_isSingleKeyRepeatableProcessing this))
        (jm_addGameKeyEvent_2__hIZ this (deref l_keyCode) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DemoCanvas__m_addGameKeyEvent_2__pIZ i64 i64 i64 -> i64
fn DemoCanvas__m_addGameKeyEvent_2__pIZ (this p_keyCode p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_repeated : i64 = p_repeated
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (DemoCanvas__uget_inputToGameKeyMapping this) this (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (DemoCanvas__uget_NONE this))))
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (DemoCanvas__uget_gameKeyEventFactory this) this (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (DownGameKeyEventHandler__s_getInstance_0) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((DemoCanvas__uget_lastKeyNotMapped this) != (deref l_keyCode))))
                (DemoCanvas__uset_lastKeyNotMapped this (deref l_keyCode))
                (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (DemoCanvas__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_ADD_KEY_EVENT (DemoCanvas__uget_gameInputStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DemoCanvas__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_ADD_KEY_EVENT (DemoCanvas__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_removeGameKeyEvent_2__pIZ i64 i64 i64 -> i64
fn DemoCanvas__m_removeGameKeyEvent_2__pIZ (this p_keyCode p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_repeated : i64 = p_repeated
    loop ()
        local l_gameKey : i64 = (jm_getInstanceForCanvas_2__hOI (DemoCanvas__uget_inputToGameKeyMapping this) this (deref l_keyCode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKey) != (DemoCanvas__uget_NONE this))))
            local l_gameKeyEvent : i64 = (jm_getInstanceForInput_2__hOO (DemoCanvas__uget_gameKeyEventFactory this) this (deref l_gameKey))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xGameKeyEvent (UpGameKeyEventHandler__s_getInstance_0) (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_NO_KEY (DemoCanvas__uget_gameInputStrings this))) (deref l_keyCode))) this (jgetf_REMOVE_KEY_EVENT (DemoCanvas__uget_gameInputStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DemoCanvas__uget_logUtil this) (jr_str "Key Event Error") this (jgetf_REMOVE_KEY_EVENT (DemoCanvas__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_pause_0 i64 -> i64
fn DemoCanvas__m_pause_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaused_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameRunnable this (NullWaitGameRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_pause_0 (DemoCanvas__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_unPause_0 i64 -> i64
fn DemoCanvas__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    (jm_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_unPause_0 (DemoCanvas__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameRunnable this (jgetf_gameRunnable (DemoCanvas__uget_gameCanvas this)))
    (jm_setPaused_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_isPausable_0 i64 -> i64
fn DemoCanvas__m_isPausable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUsedRunnable_0 (CurrentDisplayableFactory__s_getInstance_0)) == (NullWaitGameRunnable__s_getInstance_0))))
        return 1:i64
    else
        return 0:i64
# jsig DemoCanvas__m_isGameOver_0 i64 -> i64
fn DemoCanvas__m_isGameOver_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_NOT_IMPLEMENTED (DemoCanvas__uget_commonStrings this))) (jr_str " since not a game"))) this (jr_str "isGameOver"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_setLoadStateHashtable_1__pO__xABHashtable i64 i64 -> i64
fn DemoCanvas__m_setLoadStateHashtable_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Trying to continue a demo lol - only continue a game canvas not the demo") this (jr_str "setLoadStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_getLoadStateHashtable_0 i64 -> i64
fn DemoCanvas__m_getLoadStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Trying to continue a demo lol - only continue a game canvas not the demo") this (jr_str "getLoadStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_NULL_TABLE (DemoCanvas__uget_stdUtil this))
# jsig DemoCanvas__m_getCurrentStateHashtable_0 i64 -> i64
fn DemoCanvas__m_getCurrentStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Trying to save the AI lol") this (jr_str "getCurrentStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_NULL_TABLE (DemoCanvas__uget_stdUtil this))
# jsig DemoCanvas__m_setHighScoreSubmitted_1__pZ i64 i64 -> i64
fn DemoCanvas__m_setHighScoreSubmitted_1__pZ (this p_isNotUsed)
    returning i64
    let this = (jI this)
    let p_isNotUsed = (jI p_isNotUsed)
    local l_isNotUsed : i64 = p_isNotUsed
    return 0:i64
# jsig DemoCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn DemoCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (DemoCanvas__uget_paintableInterface this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (DemoCanvas__uget_paintedSpecialAnimationInterface this) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (DemoCanvas__uget_highScoresPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (jm_getBasicGameDemoPaintable_0 this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (DemoCanvas__uget_overlayPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (DemoCanvas__uget_fullscreenPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (DemoCanvas__uget_progressPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn DemoCanvas__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintThreed_1__hO__xGraphics (DemoCanvas__uget_paintableInterface this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (DemoCanvas__uget_paintedSpecialAnimationInterface this) (deref l_graphics) 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_processGameOver_0 i64 -> i64
fn DemoCanvas__m_processGameOver_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Not Implemented since not a game") this (jr_str "setGameOver"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_demoStateChange_0 i64 -> i64
fn DemoCanvas__m_demoStateChange_0 (this)
    returning i64
    let this = (jI this)
    local l_newState : i64 = (ji ((DemoCanvas__uget_state this) + 1:i64))
    if (jt (jb ((deref l_newState) > 2:i64)))
        l_newState = 0:i64
        _;
    else
        if (jt (jb ((deref l_newState) == 2:i64)))
            if (jt (jnot (jm_isAnyHighScores_0 (DemoCanvas__uget_highScoresHelper this))))
                l_newState = 0:i64
                _;
            else
                local l_highScores : i64 = (jm_getNextHighScores_0 (DemoCanvas__uget_highScoresHelper this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_highScores) == (NullHighScoresSingletonFactory__s_getInstance_0))))
                    l_newState = 0:i64
                    _;
                else
                    (jm_setHighScores_1__hO__xHighScores (jm_getRealHighScoresPaintable_0 this) (deref l_highScores))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    (jm_setState_1__hI this (deref l_newState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateDemoState_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_updateDemoState_0 i64 -> i64
fn DemoCanvas__m_updateDemoState_0 (this)
    returning i64
    let this = (jI this)
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_createInstance_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (DemoCanvas__uget_state this))) this (DemoCanvas__uget_SET_STATE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setState_1__hI (jm_getBasicGameDemoPaintable_0 this) (DemoCanvas__uget_state this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((DemoCanvas__uget_state this) == 0:i64)))
        (DemoCanvas__uset_highScoresPaintable this (NullPaintable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (DemoCanvas__uset_paintedSpecialAnimationInterface this (jm_getSpecialAnimationInterface_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jnot (jm_isRunning_0 (DemoCanvas__uget_demoGameRunnable this)))) and (jt (jm_isInitialized_0 (DemoCanvas__uget_gameCanvas this))))))
            (jm_reset_0 (jm_getSpecialAnimationInterface_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((DemoCanvas__uget_state this) == 1:i64)))
            (DemoCanvas__uset_paintedSpecialAnimationInterface this (SpecialAnimation__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((DemoCanvas__uget_state this) == 2:i64)))
                (DemoCanvas__uset_highScoresPaintable this (jm_getRealHighScoresPaintable_0 this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (DemoCanvas__uget_gameAdStateFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processPageAdState_0 (deref l_gameAdState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_getNextRandom_0 i64 -> i64
fn DemoCanvas__m_getNextRandom_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (DemoCanvas__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_createGameLayerManager_1__pI i64 i64 -> i64
fn DemoCanvas__m_createGameLayerManager_1__pI (this p_randomValue)
    returning i64
    let this = (jI this)
    let p_randomValue = (jI p_randomValue)
    local l_randomValue : i64 = p_randomValue
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (DemoCanvas__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_createRunnable_1__pI i64 i64 -> i64
fn DemoCanvas__m_createRunnable_1__pI (this p_randomLevel)
    returning i64
    let this = (jI this)
    let p_randomLevel = (jI p_randomLevel)
    local l_randomLevel : i64 = p_randomLevel
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (DemoCanvas__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_create_0 i64 -> i64
fn DemoCanvas__m_create_0 (this)
    returning i64
    let this = (jI this)
    (PreLogUtil__s_put_3__hSOS (jgetf_START (DemoCanvas__uget_commonStrings this)) this (jr_str "create"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_highScoresPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_randomLevel : i64 = (jm_getNextRandom_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_gameCanvas this (jm_createRunnable_1__hI this (deref l_randomLevel)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_basicColor this (jm_getForegroundBasicColor_0 (jm_getLayerManager_0 (DemoCanvas__uget_gameCanvas this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO (jm_getRealHighScoresPaintable_0 this) (DemoCanvas__uget_basicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameCanvasStartListener_1__hO (DemoCanvas__uget_gameCanvas this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameInfo : i64 = (jm_getGameInfo_0 (jm_getLayerManager_0 (DemoCanvas__uget_gameCanvas this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fetchHighScores_2__hOO (jm_getHighScoresFactoryInterface_0 this) (deref l_gameInfo) (DemoCanvas__uget_highScoresHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_start_0 i64 -> i64
fn DemoCanvas__m_start_0 (this)
    returning i64
    let this = (jI this)
    local l_gameCanvas : i64 = (DemoCanvas__uget_gameCanvas this)
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Game Thread in DemoCanvas: ")) (jm_toString_1__hO__xAllBinaryGameCanvas (DemoCanvas__uget_stringUtil this) (deref l_gameCanvas)))) this (jgetf_START (DemoCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_canvasThread this (jm_getInstanceGameCanvasRunnable_1__hO__xAllBinaryGameCanvas (DemoCanvas__uget_threadFactoryUtil this) (deref l_gameCanvas)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setThread_1__hO (DemoCanvas__uget_gameCanvas this) (DemoCanvas__uget_canvasThread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_1__hO (DemoCanvas__uget_threadFactoryUtil this) (DemoCanvas__uget_canvasThread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getWait_0 this) == (jgetf_WAIT (NullWaitGameRunnable__s_getInstance_0)))))
        (jm_setWait_1__hI this (jm_getTempWait_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DemoCanvas__m_preDemoProcess_0 i64 -> i64
fn DemoCanvas__m_preDemoProcess_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jnot (jm_isInitialized_0 (DemoCanvas__uget_gameCanvas this)))) or (jt (jb ((jm_getTitle_0 (DemoCanvas__uget_gameCanvas this)) == (NullGameCanvas__sget_NO_GAME)))))))
        if (jt (AllBinaryMediaManager__s_update_0))
            if (jt (jnot (jm_process_0 (PrimaryPlayerQueueFactory__s_getInstance_0))))
                (jm_process_0 (SecondaryPlayerQueueFactory__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    (jm_update_0 (DemoCanvas__uget_overlayPaintable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_process_0 i64 -> i64
fn DemoCanvas__m_process_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__m_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processInputList_0 (jm_getMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_preDemoProcess_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((DemoCanvas__uget_state this) == 0:i64)))
        local l_indexedAnimationBehavior : i64 = (jm_getAnimationBehavior_0 (jm_getSpecialAnimationInterface_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jgetf_loopIndex (deref l_indexedAnimationBehavior)) < 1:i64)))
            (jm_setStartTimeTNT_0 (DemoCanvas__uget_timeDelayHelper this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_demoGameMidlet : i64 = (jm_getCustomCommandListener_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((DemoCanvas__uget_gameCanvas this) != (NullGameCanvas__s_getInstance_0)))) and (jt (jm_isGameOver_0 (DemoCanvas__uget_gameCanvas this))))))
            (jm_stopGameDemo_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_randomLevel : i64 = (jm_getNextRandom_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_gameInfo : i64 = (jm_getGameInfo_0 (jm_getLayerManager_0 (DemoCanvas__uget_gameCanvas this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setCurrentLevel_1__hI (deref l_gameInfo) (deref l_randomLevel))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setGameOver_1__hZ (DemoCanvas__uget_gameCanvas this) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_start_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jt (jb ((DemoCanvas__uget_gameCanvas this) == (NullGameCanvas__s_getInstance_0)))) and (jt (jm_isReady_0 (deref l_demoGameMidlet))))))
                if (jt (jnot (jm_isRunning_0 (DemoCanvas__uget_demoGameRunnable this))))
                    (jm_startDemoGame_0 this)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setRunning_1__hZ (DemoCanvas__uget_demoGameRunnable this) 1:i64)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    local l_thread : i64 = (jm_getInstanceForRunnable_1__hO (DemoCanvas__uget_threadFactoryUtil this) (DemoCanvas__uget_demoGameRunnable this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setThread_1__hO__xThread (DemoCanvas__uget_demoGameRunnable this) (deref l_thread))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_start_1__hO__xThread (DemoCanvas__uget_threadFactoryUtil this) (deref l_thread))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig DemoCanvas__m_startDemoGame_0 i64 -> i64
fn DemoCanvas__m_startDemoGame_0 (this)
    returning i64
    let this = (jI this)
    (DemoCanvasProgressUtil__s_showProgress_1__hO this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_stopGameDemo_0 i64 -> i64
fn DemoCanvas__m_stopGameDemo_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((DemoCanvas__uget_gameCanvas this) != (NullGameCanvas__s_getInstance_0))))
        (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Set Running False") this (jr_str "stopGameDemo"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ (DemoCanvas__uget_gameCanvas this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_join_1__hO (ThreadUtil__s_getInstance_0) (DemoCanvas__uget_canvasThread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_showGamePaintable_0 i64 -> i64
fn DemoCanvas__m_showGamePaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_METHOD_NAME : i64 = (jr_str "showGamePaintable")
    (PreLogUtil__s_put_3__hSOS (jgetf_START (DemoCanvas__uget_commonStrings this)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isDefault : i64 = (J2MEUtil__s_isHTML_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((DemoCanvas__uget_gameCanvas this) != (NullGameCanvas__s_getInstance_0)))) and (jt (jb ((jt (jb ((jt (jm_isRunning_0 (DemoCanvas__uget_gameCanvas this))) or (jt (deref l_isDefault))))) or (jt (SWTUtil__sget_isSWT)))))))) and (jt (jnot (jb ((jm_getType_0 (DemoCanvas__uget_gameCanvas this)) == (NullGameCanvas__sget_TYPE))))))))
        (DemoCanvas__uset_gameRunnable this (jgetf_gameRunnable (DemoCanvas__uget_gameCanvas this)))
        (PreLogUtil__s_put_3__hSOS (jr_str "Showing Game") this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPaintableInterface_1__hO this (DemoCanvas__uget_gameCanvas this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (DemoCanvas__uset_gameRunnable this (NullWaitGameRunnable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_put_3__hSOS (jr_str "Not Showing Game") this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPaintableInterface_1__hO this (jm_getDefaultPaintableInterface_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DemoCanvas__m_isReadyForStateChange_0 i64 -> i64
fn DemoCanvas__m_isReadyForStateChange_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((jt (jnot (jm_isRunning_0 (DemoCanvas__uget_demoGameRunnable this)))) and (jt (jm_isInitialized_0 (DemoCanvas__uget_gameCanvas this)))))
# jsig DemoCanvas__m_processGame_0 i64 -> i64
fn DemoCanvas__m_processGame_0 (this)
    returning i64
    let this = (jI this)
    (jm_run_0 (DemoCanvas__uget_gameRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isComplete_0 (DemoCanvas__uget_specialAnimationInterface this)))) and (jt (jm_isReadyForStateChange_0 this)))))
        (jm_nextFrame_0 (DemoCanvas__uget_specialAnimationInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jm_isTimeTNT_0 (DemoCanvas__uget_timeDelayHelper this))) and (jt (jm_isReadyForStateChange_0 this)))))
        (jm_demoStateChange_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_process_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DemoCanvas__m_run_0 i64 -> i64
fn DemoCanvas__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jgetf_START_RUNNABLE (DemoCanvas__uget_commonStrings this)) this (jgetf_RUN (DemoCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Demo Thread"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCurrentThread_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_LOAD_ONDEMAND (MainFeatureFactory__s_getInstance_0))))
            (jm_end_0 (deref l_progressCanvas))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Demo Thread Running"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_initOnRun_2__hOU (DemoCanvas__uget_fullScreenUtil this) this (jm_getCustomCommandListener_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_initMenu_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_initPostPaint_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateDemoState_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory))))
            loop ()
                if (jt (jb ((jt (jb ((DemoCanvas__uget_gameCanvas this) == (NullGameCanvas__s_getInstance_0)))) or (jt (jnot (jm_isInitialized_0 (DemoCanvas__uget_gameCanvas this)))))))
                    (jm_setStartTimeTNT_0 (DemoCanvas__uget_loopTimeHelper this))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_processGame_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_processLoopSleep_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            local l_demoGameRunnable : i64 = (DemoGameRunnable__new_1 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setRunnable_1__hO__xDemoGameRunnable (deref l_currentDisplayableFactory) (deref l_demoGameRunnable))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setMyCanvas_1__hO (deref l_currentDisplayableFactory) this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_onResume_0 (OpenGLThreadUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory)))) or (jt (J2MEUtil__s_isHTML_0)))))
            local l_demoGameRunnable : i64 = (DemoGameRunnable__new_1 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setRunnable_1__hO__xDemoGameRunnable (deref l_currentDisplayableFactory) (deref l_demoGameRunnable))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setMyCanvas_1__hO (deref l_currentDisplayableFactory) this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_runCanvasLoop_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DemoCanvas__uget_logUtil this) (jgetf_EXCEPTION (DemoCanvas__uget_commonStrings this)) this (jgetf_RUN (DemoCanvas__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jgetf_END_RUNNABLE (DemoCanvas__uget_commonStrings this)) this (jgetf_RUN (DemoCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_runCanvasLoop_0 i64 -> i64
fn DemoCanvas__m_runCanvasLoop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isRunning_0 this))
            (jm_run3_0 this)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_end_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_run3_0 i64 -> i64
fn DemoCanvas__m_run3_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTimeTNT_0 (DemoCanvas__uget_loopTimeHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processGame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processLoopSleep_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_setRunning_1__pZ i64 i64 -> i64
fn DemoCanvas__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (RunnableCanvas__m_setRunning_1__hZ this (deref l_running))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_running))
            _;
        else
            if (jt (jb ((jt (jb ((jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (deref l_openGLFeatureFactory)))) or (jt (J2MEUtil__s_isHTML_0))))) or (jt (SWTUtil__sget_isSWT)))))
                local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_clearRunnable_0 (deref l_currentDisplayableFactory))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_end_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (DemoCanvas__uget_logUtil this) (jgetf_EXCEPTION (DemoCanvas__uget_commonStrings this)) this (DemoCanvas__uget_SET_RUNNING this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_end_0 i64 -> i64
fn DemoCanvas__m_end_0 (this)
    returning i64
    let this = (jI this)
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (DemoCanvas__uget_baseGameStatistics this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (DemoCanvas__sget_BOT_GAME_STATS)) (jm_toString_0 (DemoCanvas__uget_baseGameStatistics this))) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (DemoCanvas__uget_baseGameStatistics this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_LOAD_ONDEMAND (MainFeatureFactory__s_getInstance_0))))
        (jm_start_0 (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Demo End") this (jgetf_RUN (DemoCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_stopGameDemo_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_setGameState_1__pO__xGameState i64 i64 -> i64
fn DemoCanvas__m_setGameState_1__pO__xGameState (this p_gameState)
    returning i64
    let this = (jI this)
    let p_gameState = (jI p_gameState)
    local l_gameState : i64 = p_gameState
    return 0:i64
# jsig DemoCanvas__m_getGameState_0 i64 -> i64
fn DemoCanvas__m_getGameState_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_PLAYING_GAME_STATE (DemoCanvas__uget_gameStateFactory this))
# jsig DemoCanvas__m_getGameCanvasRunnableInterface_0 i64 -> i64
fn DemoCanvas__m_getGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_gameCanvas this)
# jsig DemoCanvas__m_isDemoLoading_0 i64 -> i64
fn DemoCanvas__m_isDemoLoading_0 (this)
    returning i64
    let this = (jI this)
    local l_gameCanvas : i64 = (DemoCanvas__uget_gameCanvas this)
    if (jt (jb ((deref l_gameCanvas) == (NullGameCanvas__s_getInstance_0))))
        return 1:i64
    else
        if (jt (jm_isInitialized_0 (deref l_gameCanvas)))
            return 0:i64
        _;
    return 1:i64
# jsig DemoCanvas__m_getState_0 i64 -> i64
fn DemoCanvas__m_getState_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_state this)
# jsig DemoCanvas__m_setState_1__pI i64 i64 -> i64
fn DemoCanvas__m_setState_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    (DemoCanvas__uset_state this (deref l_state))
    return 0:i64
# jsig DemoCanvas__m_isHighScoreSubmitted_0 i64 -> i64
fn DemoCanvas__m_isHighScoreSubmitted_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoCanvas__uget_logUtil this) (jr_str "Wow the AI got a high score!") this (jr_str "isHighScoreSubmitted"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvas__m_getRealHighScoresPaintable_0 i64 -> i64
fn DemoCanvas__m_getRealHighScoresPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_realHighScoresPaintable this)
# jsig DemoCanvas__m_setSpecialAnimationInterface_1__pO__xSpecialAnimation i64 i64 -> i64
fn DemoCanvas__m_setSpecialAnimationInterface_1__pO__xSpecialAnimation (this p_specialAnimationInterface)
    returning i64
    let this = (jI this)
    let p_specialAnimationInterface = (jI p_specialAnimationInterface)
    local l_specialAnimationInterface : i64 = p_specialAnimationInterface
    (jm_setFrame_1__hI (deref l_specialAnimationInterface) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvas__uset_specialAnimationInterface this (deref l_specialAnimationInterface))
    return 0:i64
# jsig DemoCanvas__m_getSpecialAnimationInterface_0 i64 -> i64
fn DemoCanvas__m_getSpecialAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_specialAnimationInterface this)
# jsig DemoCanvas__m_setPaintableInterface_1__pO__xPaintableInterface i64 i64 -> i64
fn DemoCanvas__m_setPaintableInterface_1__pO__xPaintableInterface (this p_paintableInterface)
    returning i64
    let this = (jI this)
    let p_paintableInterface = (jI p_paintableInterface)
    local l_paintableInterface : i64 = p_paintableInterface
    (DemoCanvas__uset_paintableInterface this (deref l_paintableInterface))
    return 0:i64
# jsig DemoCanvas__m_getPaintableInterface_0 i64 -> i64
fn DemoCanvas__m_getPaintableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_paintableInterface this)
# jsig DemoCanvas__m_setDefaultPaintableInterface_1__pO__xPaintable i64 i64 -> i64
fn DemoCanvas__m_setDefaultPaintableInterface_1__pO__xPaintable (this p_defaultPaintableInterface)
    returning i64
    let this = (jI this)
    let p_defaultPaintableInterface = (jI p_defaultPaintableInterface)
    local l_defaultPaintableInterface : i64 = p_defaultPaintableInterface
    (DemoCanvas__uset_defaultPaintableInterface this (deref l_defaultPaintableInterface))
    return 0:i64
# jsig DemoCanvas__m_getDefaultPaintableInterface_0 i64 -> i64
fn DemoCanvas__m_getDefaultPaintableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_defaultPaintableInterface this)
# jsig DemoCanvas__m_getHighScoresFactoryInterface_0 i64 -> i64
fn DemoCanvas__m_getHighScoresFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_highScoresFactoryInterface this)
# jsig DemoCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor i64 i64 -> i64
fn DemoCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor (this p_menuInputProcessor)
    returning i64
    let this = (jI this)
    let p_menuInputProcessor = (jI p_menuInputProcessor)
    local l_menuInputProcessor : i64 = p_menuInputProcessor
    (DemoCanvas__uset_menuInputProcessor this (deref l_menuInputProcessor))
    return 0:i64
# jsig DemoCanvas__m_getMenuInputProcessor_0 i64 -> i64
fn DemoCanvas__m_getMenuInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_menuInputProcessor this)
# jsig DemoCanvas__m_getMenuForm_0 i64 -> i64
fn DemoCanvas__m_getMenuForm_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_menuForm this)
# jsig DemoCanvas__m_setMenuForm_1__pO__xScrollSelectionForm i64 i64 -> i64
fn DemoCanvas__m_setMenuForm_1__pO__xScrollSelectionForm (this p_menuForm)
    returning i64
    let this = (jI this)
    let p_menuForm = (jI p_menuForm)
    local l_menuForm : i64 = p_menuForm
    (DemoCanvas__uset_menuForm this (deref l_menuForm))
    return 0:i64
# jsig DemoCanvas__m_isInitialized_0 i64 -> i64
fn DemoCanvas__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_initialized this)
# jsig DemoCanvas__m_getOverlayPaintable_0 i64 -> i64
fn DemoCanvas__m_getOverlayPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_overlayPaintable this)
# jsig DemoCanvas__m_setBasicGameDemoPaintable_1__pO__xStatePaintable i64 i64 -> i64
fn DemoCanvas__m_setBasicGameDemoPaintable_1__pO__xStatePaintable (this p_basicGameDemoPaintable)
    returning i64
    let this = (jI this)
    let p_basicGameDemoPaintable = (jI p_basicGameDemoPaintable)
    local l_basicGameDemoPaintable : i64 = p_basicGameDemoPaintable
    (DemoCanvas__uset_basicGameDemoPaintable this (deref l_basicGameDemoPaintable))
    return 0:i64
# jsig DemoCanvas__m_getBasicGameDemoPaintable_0 i64 -> i64
fn DemoCanvas__m_getBasicGameDemoPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_basicGameDemoPaintable this)
# jsig DemoCanvas__m_setTempWait_1__pI i64 i64 -> i64
fn DemoCanvas__m_setTempWait_1__pI (this p_tempWait)
    returning i64
    let this = (jI this)
    let p_tempWait = (jI p_tempWait)
    local l_tempWait : i64 = p_tempWait
    (DemoCanvas__uset_tempWait this (deref l_tempWait))
    return 0:i64
# jsig DemoCanvas__m_getTempWait_0 i64 -> i64
fn DemoCanvas__m_getTempWait_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_tempWait this)
# jsig DemoCanvas__m_isSingleThread_0 i64 -> i64
fn DemoCanvas__m_isSingleThread_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0))) or (jt (SWTUtil__sget_isSWT))))
# jsig DemoCanvas__m_isRunningInAnotherThread_0 i64 -> i64
fn DemoCanvas__m_isRunningInAnotherThread_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory))))
        return 1:i64
    else
        return (jm_isRunning_0 this)
# jsig DemoCanvas__m_getGameInitializationInterfaceFactoryInterface_0 i64 -> i64
fn DemoCanvas__m_getGameInitializationInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__uget_gameInitializationInterfaceFactoryInterface this)
# jsig DemoCanvas__m_getType_0 i64 -> i64
fn DemoCanvas__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (DemoCanvas__sget_TYPE)
# jsig DemoCanvas__m_getTitle_0 i64 -> i64
fn DemoCanvas__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (RunnableCanvas__m_getTitle_0 this)
# jsig DemoCanvas__m_isPaused_0 i64 -> i64
fn DemoCanvas__m_isPaused_0 (this)
    returning i64
    let this = (jI this)
    return (RunnableCanvas__m_isPaused_0 this)


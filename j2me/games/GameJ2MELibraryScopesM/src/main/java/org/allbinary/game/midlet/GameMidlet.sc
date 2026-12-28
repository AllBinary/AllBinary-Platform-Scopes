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
# jpackage org.allbinary.game.midlet
# jclass GameMidlet extends ProgressMidlet implements CommandListener
# jfield GameMidlet lockObject enumerationUtil basicColorFactory features midletStrings myCommandsFactory gameStrings gameAdStateFactory gameStateFactory tsUtil DISPLAYABLE COMMAND_NAME NO_COMMAND NO_DISPLAYABLE COMMAND_ACTION PAUSE_APP_BACKGROUND UN_PAUSE_APP_BACKGROUND aboutCommandProcessor webCommandProcessor gameMidletStateFactory gameStartTimeHelper fullScreenUtil debugInterface allbinaryGameCanvasRunnableInterface thread loadGameForm isFullScreen resized startedBefore
global GameMidlet__sinit = 0:i64
# jsig GameMidlet__clinit -> i64
fn GameMidlet__clinit ()
    returning i64
    if ((deref GameMidlet__sinit) != 0:i64)
        return 0:i64
    GameMidlet__sinit = 1:i64
    (ProgressMidlet__clinit)
    return 0:i64
# jsig GameMidlet__initFields i64 -> i64
fn GameMidlet__initFields (this)
    returning i64
    let this = (jI this)
    (GameMidlet__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_midletStrings this (MidletStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_myCommandsFactory this (MyCommandsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_gameStrings this (GameStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_gameAdStateFactory this (GameAdStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_DISPLAYABLE this (jr_str " Displayable: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_COMMAND_NAME this (jr_str "command Name/Label: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_NO_COMMAND this (jr_str "No Command"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_NO_DISPLAYABLE this (jr_str "No Displayable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_COMMAND_ACTION this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "GameMidlet::")) (jgetf_COMMAND_ACTION (GameMidlet__uget_midletStrings this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_PAUSE_APP_BACKGROUND this (jr_str "pauseAppBackground"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_UN_PAUSE_APP_BACKGROUND this (jr_str "unPauseAppBackground"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_aboutCommandProcessor this (AboutCommandProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_webCommandProcessor this (WebCommandProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_gameMidletStateFactory this (GameMidletStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_gameStartTimeHelper this (TimeDelayHelper__new_1 240:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_fullScreenUtil this (FullScreenUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_allbinaryGameCanvasRunnableInterface this (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_thread this (NullThread__sget_NULL_THREAD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_startedBefore this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__init_1 i64 i64 -> i64
fn GameMidlet__init_1 (this p_clientInformationFactory)
    returning i64
    let this = (jI this)
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    local l_clientInformationFactory : i64 = p_clientInformationFactory
    (ProgressMidlet__init_1 this (deref l_clientInformationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__initFields this)
    (jm_initWithRange_2__hII (SmallIntegerSingletonFactory__s_getInstance_0) 657:i64 6:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_loadGameForm this (CommandForm__s_getNullCommandForm_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO (deref l_progressCanvas) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hU__xChangedGameFeatureListener (GameFeatureEventHandler__s_getInstance_0) (ChangedGameFeatureListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GamePersistanceSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_debugInterface this (DebugFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__new_1 i64 -> i64
fn GameMidlet__new_1 (p_clientInformationFactory)
    returning i64
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    (GameMidlet__clinit)
    local this : i64 = (jnew (deref jcid_GameMidlet) (deref jsize_GameMidlet))
    (GameMidlet__init_1 (deref this) p_clientInformationFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameMidlet__m_init_0 i64 -> i64
fn GameMidlet__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameMidlet__m_setDemo_0 i64 -> i64
fn GameMidlet__m_setDemo_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (GameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_createGame_0 i64 -> i64
fn GameMidlet__m_createGame_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (GameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_mediaShutdown_0 i64 -> i64
fn GameMidlet__m_mediaShutdown_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (GameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_stopAll_0 i64 -> i64
fn GameMidlet__m_stopAll_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameMidlet__m_pauseApp_0 i64 -> i64
fn GameMidlet__m_pauseApp_0 (this)
    returning i64
    let this = (jI this)
    (jm_pauseAppBackground_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameMidlet__uget_gameAdStateFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_stopAll_0 (jm_getAdvertisements_0 (deref l_gameAdState)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_pauseAppBackground_1__pZ i64 i64 -> i64
fn GameMidlet__m_pauseAppBackground_1__pZ (this p_background)
    returning i64
    let this = (jI this)
    let p_background = (jI p_background)
    local l_background : i64 = p_background
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (GameMidlet__uget_PAUSE_APP_BACKGROUND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((GameMidlet__uget_allbinaryGameCanvasRunnableInterface this) != (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))
        (jm_pause_0 (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "<<<<<< Null") this (GameMidlet__uget_PAUSE_APP_BACKGROUND this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_shutdown_0 (AllBinarySensorManager__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_unPauseApp_0 i64 -> i64
fn GameMidlet__m_unPauseApp_0 (this)
    returning i64
    let this = (jI this)
    (jm_unPauseAppBackground_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameMidlet__uget_gameAdStateFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startAll_0 (jm_getAdvertisements_0 (deref l_gameAdState)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_unPauseAppBackground_1__pZ i64 i64 -> i64
fn GameMidlet__m_unPauseAppBackground_1__pZ (this p_background)
    returning i64
    let this = (jI this)
    let p_background = (jI p_background)
    local l_background : i64 = p_background
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (GameMidlet__uget_UN_PAUSE_APP_BACKGROUND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (AllBinarySensorManager__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameCanvasRunnableInterface : i64 = (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)
    if (jt (jb ((deref l_gameCanvasRunnableInterface) != (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))
        (jm_unPause_0 (deref l_gameCanvasRunnableInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "<<<<<< Null") this (GameMidlet__uget_UN_PAUSE_APP_BACKGROUND this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameMidlet__m_destroyAppInRunnable_2__pZZ i64 i64 i64 -> i64
fn GameMidlet__m_destroyAppInRunnable_2__pZZ (this p_unconditional p_isProgress)
    returning i64
    let this = (jI this)
    let p_unconditional = (jI p_unconditional)
    let p_isProgress = (jI p_isProgress)
    local l_unconditional : i64 = p_unconditional
    local l_isProgress : i64 = p_isProgress
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isProgress))
        (jm_start_0 (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_commandAction_2__hUO this (jgetf_SET_DISPLAYABLE (GameMidlet__uget_myCommandsFactory this)) (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_destroyApp_1__hZ this (deref l_unconditional))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isProgress))
        (jm_end_0 (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameMidlet__m_destroyApp_1__pZ i64 i64 -> i64
fn GameMidlet__m_destroyApp_1__pZ (this p_unconditional)
    returning i64
    let this = (jI this)
    let p_unconditional = (jI p_unconditional)
    local l_unconditional : i64 = p_unconditional
    local l_METHOD_NAME : i64 = (jr_str "GameMidlet::destroyApp")
    loop ()
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (GameStatisticsFactory__s_getInstance_0)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameMidlet__uget_gameAdStateFactory this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_stopAll_0 (jm_getAdvertisements_0 (deref l_gameAdState)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDestroyed_0 this)))
            (jm_stopGameCanvasRunnableInterface_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setGameCanvasRunnableInterface_1__hU this (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))
            if ((deref jexc) != 0:i64)
                break;
            (jm_mediaShutdown_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "Midlet Managment Error: Midlet Should Only Be Destroyed Once") this (deref l_METHOD_NAME))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (ProgressMidlet__m_destroyApp_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jgetf_END (GameMidlet__uget_commonStrings this)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameMidlet__uget_logUtil this) (jgetf_EXCEPTION (GameMidlet__uget_commonStrings this)) this (deref l_METHOD_NAME) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_END (GameMidlet__uget_commonStrings this)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_startApp_0 i64 -> i64
fn GameMidlet__m_startApp_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameMidlet__uget_gameAdStateFactory this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startAll_0 (jm_getAdvertisements_0 (deref l_gameAdState)))
        if ((deref jexc) != 0:i64)
            break;
        local l_START_APP : i64 = (jr_str "startApp")
        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (deref l_START_APP))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameCanvasRunnableInterface : i64 = (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)
        if (jt (jb ((deref l_gameCanvasRunnableInterface) == (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))
            (jm_setCurrentGameState_1__hU (GameMidlet__uget_gameMidletStateFactory this) (jgetf_NO_GAME_STATE (GameMidlet__uget_gameStateFactory this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setDemo_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "GameCanvasRunnableInterface is available") this (deref l_START_APP))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_gameCanvasRunnableInterface) == (jm_getCurrentDisplayable_0 this))))
                (jm_unPauseAppBackground_1__hZ this 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "GameCanvasRunnableInterface is not current displayable") this (deref l_START_APP))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameMidlet__uget_logUtil this) (jgetf_EXCEPTION (GameMidlet__uget_commonStrings this)) this (jr_str "startApp") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_destroyApp_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_notifyDestroyed_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_commandAction_2__pOO__xCommand_Displayable i64 i64 i64 -> i64
fn GameMidlet__m_commandAction_2__pOO__xCommand_Displayable (this p_command p_displayable)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_displayable = (jI p_displayable)
    local l_command : i64 = p_command
    local l_displayable : i64 = p_displayable
    loop ()
        local l_displayableAsString : i64 = (GameMidlet__uget_NO_DISPLAYABLE this)
        if (jt (jb ((deref l_displayable) != 0:i64)))
            l_displayableAsString = (jm_toString_0 (deref l_displayable))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_label : i64 = (GameMidlet__uget_NO_COMMAND this)
        if (jt (jb ((deref l_command) != 0:i64)))
            l_label = (jm_getLabel_0 (deref l_command))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (GameMidlet__uget_COMMAND_NAME this)) (deref l_label)) (GameMidlet__uget_DISPLAYABLE this)) (deref l_displayableAsString))) this (GameMidlet__uget_COMMAND_ACTION this))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_allbinaryGameCanvasRunnableInterface : i64 = (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)
        local l_gameCanvasRunnableInterface : i64 = (deref l_allbinaryGameCanvasRunnableInterface)
        if (jt (jb ((deref l_command) == (jgetf_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))))
            if (jt (jb ((jt (jb ((jm_getCurrent_0 (jm_getDisplay_0 this)) != (deref l_gameCanvasRunnableInterface)))) and (jt (jb ((jm_getType_0 (deref l_allbinaryGameCanvasRunnableInterface)) != (jm_getType_0 (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))))))
                (jm_setDisplay_1__hO__xDisplayable this (deref l_gameCanvasRunnableInterface))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_unPauseAppBackground_1__hZ this 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_command) == (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))))
                local l_menuListener : i64 = (deref l_displayable)
                (jm_close_0 (deref l_menuListener))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setDisplay_1__hO__xDisplayable this (deref l_gameCanvasRunnableInterface))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_unPauseAppBackground_1__hZ this 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((deref l_command) == (jgetf_EXIT_COMMAND (deref l_gameCommandsFactory)))))
                    if (jt (jb ((jm_size_0 (jm_getEventListenerInterfaceListP_0 (GameMidletEventHandler__s_getInstance_0))) == 0:i64)))
                        (jm_exitProgress_1__hZ this 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_fireEvent_1__hO__xDemoGameMidletEvent (GameMidletEventHandler__s_getInstance_0) (DemoGameMidletEvent__new_2 this (jgetf_NONE (DemoGameMidletStateFactory__s_getInstance_0))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((deref l_command) == (jgetf_EXIT_WITHOUT_PROGRESS_COMMAND (deref l_gameCommandsFactory)))))
                        (jm_exitProgress_1__hZ this 0:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jt (jb ((jt (jb ((deref l_command) == (jgetf_START_COMMAND (deref l_gameCommandsFactory))))) or (jt (jb ((deref l_command) == (jgetf_RESTART_COMMAND (deref l_gameCommandsFactory)))))))) or (jt (jb ((deref l_command) == (jgetf_CONTINUE_COMMAND (deref l_gameCommandsFactory))))))))
                            if (jt (jb ((jt (jb ((jm_getCurrentGameState_0 (GameMidlet__uget_gameMidletStateFactory this)) != (jgetf_PLAYING_GAME_STATE (GameMidlet__uget_gameStateFactory this))))) or (jt (jb ((deref l_command) == (jgetf_RESTART_COMMAND (deref l_gameCommandsFactory))))))))
                                if (jt (jm_isTimeTNT_0 (GameMidlet__uget_gameStartTimeHelper this)))
                                    if (jt (jb ((jt (jb ((deref l_command) == (jgetf_START_COMMAND (deref l_gameCommandsFactory))))) and (jt (jm_isDemoLoading_0 this)))))
                                        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "Trying to Start Game Before Loading Complete") this (jgetf_COMMAND_ACTION (GameMidlet__uget_midletStrings this)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        (GameMidlet__uset_startedBefore this 1:i64)
                                        (jm_createGame_0 this)
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setCurrentGameState_1__hU (GameMidlet__uget_gameMidletStateFactory this) (jgetf_PLAYING_GAME_STATE (GameMidlet__uget_gameStateFactory this)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
                                else
                                    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "Starting Game Too Often") this (jgetf_COMMAND_ACTION (GameMidlet__uget_midletStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            else
                                (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "Already in playing state") this (GameMidlet__uget_COMMAND_ACTION this))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        else
                            if (jt (jb ((deref l_command) == (jgetf_BUY_COMMAND (deref l_gameCommandsFactory)))))
                                local l_inApplicationPurchaseFactory : i64 = (InApplicationPurchaseFactory__s_getInstance_0)
                                if ((deref jexc) != 0:i64)
                                    break;
                                local l_list : i64 = (jm_getList_0 (LockableFeatureFactory__s_getInstance_0))
                                if ((deref jexc) != 0:i64)
                                    break;
                                local l_lockableFeature : i64 = (jm_get_1__hI (deref l_list) 0:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jb ((jt (jb ((jm_size_0 (deref l_list)) > 0:i64))) and (jt (jnot (jm_isPurchased_1__hO__xLockableFeature (deref l_inApplicationPurchaseFactory) (deref l_lockableFeature)))))))
                                    (jm_purchase_1__hO__xLockableFeature (deref l_inApplicationPurchaseFactory) (deref l_lockableFeature))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    (jm_fireSuccess_1__hS (TextNotificationUtil__s_getInstance_0) (jr_str "Already Purchased"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            else
                                if (jt (jb ((deref l_command) == (jgetf_QUIT_COMMAND (deref l_gameCommandsFactory)))))
                                    if (jt (jm_isTimeTNT_0 (GameMidlet__uget_gameStartTimeHelper this)))
                                        if (jt (jb (jisa (jclass (deref l_displayable)) (deref jcid_HighScoreTextBox))))
                                            local l_menuListener : i64 = (deref l_displayable)
                                            (jm_close_0 (deref l_menuListener))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        (jm_stopGameCanvasRunnableInterface_0 this)
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setCurrentGameState_1__hU (GameMidlet__uget_gameMidletStateFactory this) (jgetf_NO_GAME_STATE (GameMidlet__uget_gameStateFactory this)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setDemo_0 this)
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
                                else
                                    if (jt (jb ((deref l_command) == (jgetf_RESUME_COMMAND (GameMidlet__uget_myCommandsFactory this)))))
                                        (jm_unPauseAppBackground_1__hZ this 0:i64)
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        if (jt (jb ((deref l_command) == (jgetf_PAUSE_COMMAND (GameMidlet__uget_myCommandsFactory this)))))
                                            (jm_pauseAppBackground_1__hZ this 0:i64)
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        else
                                            if (jt (jb ((deref l_command) == (jgetf_SET_DISPLAYABLE (GameMidlet__uget_myCommandsFactory this)))))
                                                (jm_pauseAppBackground_1__hZ this 0:i64)
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                (jm_setDisplay_1__hO__xDisplayable this (deref l_displayable))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            else
                                                if (jt (jb ((deref l_command) == (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)))))
                                                    (jm_pauseAppBackground_1__hZ this 0:i64)
                                                    if ((deref jexc) != 0:i64)
                                                        break;
                                                    local l_menuListener : i64 = (deref l_displayable)
                                                    (jm_open_0 (deref l_menuListener))
                                                    if ((deref jexc) != 0:i64)
                                                        break;
                                                    (jm_setDisplay_1__hO__xDisplayable this (deref l_displayable))
                                                    if ((deref jexc) != 0:i64)
                                                        break;
                                                    _;
                                                else
                                                    if (jt (jb ((deref l_command) == (jgetf_START_TRACE (deref l_gameCommandsFactory)))))
                                                        (jm_start_0 (GameMidlet__uget_debugInterface this))
                                                        if ((deref jexc) != 0:i64)
                                                            break;
                                                        local l_gameCanvas : i64 = (deref l_allbinaryGameCanvasRunnableInterface)
                                                        (jm_addCommand_1__hU (deref l_gameCanvas) (jgetf_STOP_TRACE (deref l_gameCommandsFactory)))
                                                        if ((deref jexc) != 0:i64)
                                                            break;
                                                        (jm_removeCommand_1__hU (deref l_gameCanvas) (jgetf_START_TRACE (deref l_gameCommandsFactory)))
                                                        if ((deref jexc) != 0:i64)
                                                            break;
                                                        _;
                                                    else
                                                        if (jt (jb ((deref l_command) == (jgetf_STOP_TRACE (deref l_gameCommandsFactory)))))
                                                            (jm_pauseAppBackground_1__hZ this 0:i64)
                                                            if ((deref jexc) != 0:i64)
                                                                break;
                                                            (jm_stop_0 (GameMidlet__uget_debugInterface this))
                                                            if ((deref jexc) != 0:i64)
                                                                break;
                                                            (jm_unPauseAppBackground_1__hZ this 0:i64)
                                                            if ((deref jexc) != 0:i64)
                                                                break;
                                                            local l_gameCanvas : i64 = (deref l_allbinaryGameCanvasRunnableInterface)
                                                            (jm_addCommand_1__hU (deref l_gameCanvas) (jgetf_START_TRACE (deref l_gameCommandsFactory)))
                                                            if ((deref jexc) != 0:i64)
                                                                break;
                                                            (jm_removeCommand_1__hU (deref l_gameCanvas) (jgetf_STOP_TRACE (deref l_gameCommandsFactory)))
                                                            if ((deref jexc) != 0:i64)
                                                                break;
                                                            _;
                                                        else
                                                            if (jt (jb ((deref l_command) == (jgetf_DEFAULT_OPTIONS (deref l_gameCommandsFactory)))))
                                                                local l_tempDisplayable : i64 = (deref l_displayable)
                                                                if (jt (jb (jisa (jclass (deref l_tempDisplayable)) (deref jcid_GameOptionsForm))))
                                                                    (jm_setDefault_1__hO__xCommandForm (GameFeatureFormUtil__s_getInstance_0) (deref l_tempDisplayable))
                                                                    if ((deref jexc) != 0:i64)
                                                                        break;
                                                                    _;
                                                                _;
                                                            else
                                                                if (jt (jb ((deref l_command) == (GameInputMappingInstructionsCanvas__sget_DISPLAY))))
                                                                    local l_tempDisplayable : i64 = (deref l_displayable)
                                                                    if (jt (jb (jisa (jclass (deref l_tempDisplayable)) (deref jcid_GameInputMappingCanvas))))
                                                                        local l_gameInputMappingCanvas : i64 = (deref l_tempDisplayable)
                                                                        (jm_update_0 (deref l_gameInputMappingCanvas))
                                                                        if ((deref jexc) != 0:i64)
                                                                            break;
                                                                        _;
                                                                    (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_getInputMappingInstructionsCanvas_0 this))
                                                                    if ((deref jexc) != 0:i64)
                                                                        break;
                                                                    _;
                                                                else
                                                                    if (jt (jm_isHighScoreCommand_1__hO__xCommand (HighScoreCommandsFactory__s_getInstance_0) (deref l_command)))
                                                                        local l_tempDisplayable : i64 = (deref l_displayable)
                                                                        if (jt (jb (jisa (jclass (deref l_tempDisplayable)) (deref jcid_HighScoresCanvas))))
                                                                            local l_highScoresCanvas : i64 = (deref l_tempDisplayable)
                                                                            (jm_updateCommand_1__hO__xCommand (deref l_highScoresCanvas) (deref l_command))
                                                                            if ((deref jexc) != 0:i64)
                                                                                break;
                                                                            _;
                                                                        _;
                                                                    else
                                                                        if (jt (jb ((deref l_command) == (jgetf_DISPLAY (HighScoreCommands__s_getInstance_0)))))
                                                                            (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_createHighScoresCanvas_0 this))
                                                                            if ((deref jexc) != 0:i64)
                                                                                break;
                                                                            _;
                                                                        else
                                                                            if (jt (jb ((deref l_command) == (GameInputMappingInstructionsCanvas__sget_CLOSE))))
                                                                                local l_menuListener : i64 = (deref l_displayable)
                                                                                (jm_close_0 (deref l_menuListener))
                                                                                if ((deref jexc) != 0:i64)
                                                                                    break;
                                                                                (jm_commandAction_2__hUU this (GameInputMappingCanvas__sget_DISPLAY) (NullCanvas__sget_NULL_CANVAS))
                                                                                if ((deref jexc) != 0:i64)
                                                                                    break;
                                                                                _;
                                                                            else
                                                                                if (jt (jb ((deref l_command) == (GameInputMappingCanvas__sget_DISPLAY))))
                                                                                    if (jt (J2MEUtil__s_isHTML_0))
                                                                                        (jm_pauseAppBackground_1__hZ this 0:i64)
                                                                                        if ((deref jexc) != 0:i64)
                                                                                            break;
                                                                                        _;
                                                                                    (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_getInputMappingCanvas_0 this))
                                                                                    if ((deref jexc) != 0:i64)
                                                                                        break;
                                                                                    _;
                                                                                else
                                                                                    if (jt (jb ((deref l_command) == (GameInputMappingCanvas__sget_DEFAULT))))
                                                                                        local l_tempDisplayable : i64 = (deref l_displayable)
                                                                                        if (jt (jb (jisa (jclass (deref l_tempDisplayable)) (deref jcid_GameInputMappingCanvas))))
                                                                                            local l_gameInputMappingCanvas : i64 = (deref l_tempDisplayable)
                                                                                            (jm_setDefault_0 (deref l_gameInputMappingCanvas))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            _;
                                                                                        _;
                                                                                    else
                                                                                        if (jt (jb ((deref l_command) == (InGameOptionsForm__sget_DISPLAY))))
                                                                                            (jm_pauseAppBackground_1__hZ this 0:i64)
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "In Game Options"))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            local l_layerManager : i64 = (jm_createGameLayerManager_0 this)
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            local l_inGameOptionsFormFactory : i64 = (InGameOptionsFormFactory__s_getInstance_0)
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            (jm_init_5__hOOSUU (deref l_inGameOptionsFormFactory) this (InGameFeatures__new_0) (jr_str "Options In Game") (jm_getBackgroundBasicColor_0 (deref l_layerManager)) (jm_getForegroundBasicColor_0 (deref l_layerManager)))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            local l_inGameOptionsForm : i64 = (jm_get_0 (deref l_inGameOptionsFormFactory))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            (jm_setItemStateListener_1__hO__xGameCanvasRunnableInterface (deref l_inGameOptionsForm) (deref l_allbinaryGameCanvasRunnableInterface))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (deref l_inGameOptionsForm))
                                                                                            if ((deref jexc) != 0:i64)
                                                                                                break;
                                                                                            _;
                                                                                        else
                                                                                            if (jt (jb ((deref l_command) == (InGameOptionsForm__sget_DEFAULT))))
                                                                                                local l_inGameOptionsForm : i64 = (jm_get_0 (InGameOptionsFormFactory__s_getInstance_0))
                                                                                                if ((deref jexc) != 0:i64)
                                                                                                    break;
                                                                                                (jm_setDefault_1__hO__xInGameOptionsForm (GameFeatureFormUtil__s_getInstance_0) (deref l_inGameOptionsForm))
                                                                                                if ((deref jexc) != 0:i64)
                                                                                                    break;
                                                                                                _;
                                                                                            else
                                                                                                if (jt (jb ((deref l_command) == (jgetf_DISPLAY_OPTIONS (deref l_gameCommandsFactory)))))
                                                                                                    (AllBinaryMediaManager__s_setMuted_1__hZ 1:i64)
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    (jm_stopAll_0 this)
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    (GameMidlet__uset_isFullScreen this (jm_isFeature_1__hU (GameMidlet__uget_features this) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory))))
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    (jm_fireEvent_1__hZ (ResizableListenerHandler__s_getInstance_0) 1:i64)
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    (jm_setResized_1__hZ this 0:i64)
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_getGameOptionsForm_0 this))
                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                        break;
                                                                                                    _;
                                                                                                else
                                                                                                    if (jt (jb ((deref l_command) == (jgetf_CLOSE_OPTIONS (deref l_gameCommandsFactory)))))
                                                                                                        (jm_fireEvent_1__hZ (ResizableListenerHandler__s_getInstance_0) 0:i64)
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_commandAction_2__hUO this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)) (deref l_displayable))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        local l_stringBuffer : i64 = (StringMaker__new_0)
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Close isFullScreen/change: "))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_appendboolean_1__hZ (deref l_stringBuffer) (GameMidlet__uget_isFullScreen this))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isScreenChange_1__hZ (GameMidlet__uget_fullScreenUtil this) (GameMidlet__uget_isFullScreen this)))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " isResized: "))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isResized_0 this))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (GameMidlet__uget_COMMAND_ACTION this))
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        if (jt (jb ((jt (jm_isResized_0 this)) or (jt (jm_isScreenChange_1__hZ (GameMidlet__uget_fullScreenUtil this) (GameMidlet__uget_isFullScreen this))))))
                                                                                                            (jm_updateFullScreen_0 this)
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            _;
                                                                                                        (AllBinaryMediaManager__s_setMuted_1__hZ 0:i64)
                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                            break;
                                                                                                        _;
                                                                                                    else
                                                                                                        if (jt (jb ((deref l_command) == (jgetf_DISPLAY_LOAD_FORM (deref l_gameCommandsFactory)))))
                                                                                                            (jm_pauseAppBackground_1__hZ this 0:i64)
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            local l_keyValuePersistance : i64 = (GamePersistanceSingleton__s_getInstance_0)
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            (jm_clear_0 (deref l_keyValuePersistance))
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            (jm_loadAll_1__hU (deref l_keyValuePersistance) (GameMidlet__uget_abeClientInformation this))
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            if (jt (jb ((jm_getLoadGameForm_0 this) == (CommandForm__s_getNullCommandForm_0))))
                                                                                                                local l_layerManager : i64 = (jm_createGameLayerManager_0 this)
                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                    break;
                                                                                                                (jm_setLoadGameForm_1__hO__xLoadGameForm this (LoadGameForm__new_4 this (jr_str "Load Game") (jm_getBackgroundBasicColor_0 (deref l_layerManager)) (jm_getForegroundBasicColor_0 (deref l_layerManager))))
                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                    break;
                                                                                                                _;
                                                                                                            else
                                                                                                                (jm_update_0 (jm_getLoadGameForm_0 this))
                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                    break;
                                                                                                                _;
                                                                                                            (jm_commandAction_2__hUO this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_getLoadGameForm_0 this))
                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                break;
                                                                                                            _;
                                                                                                        else
                                                                                                            if (jt (jb ((deref l_command) == (jgetf_LOAD_FILE (deref l_gameCommandsFactory)))))
                                                                                                                local l_loadGameForm : i64 = (jm_getLoadGameForm_0 this)
                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                    break;
                                                                                                                local l_index : i64 = (jm_getSelectedId_0 (deref l_loadGameForm))
                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                    break;
                                                                                                                if (jt (jb ((deref l_index) != -1:i64)))
                                                                                                                    local l_keyValuePersistance : i64 = (GamePersistanceSingleton__s_getInstance_0)
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    (jm_setStartStateHashtable_1__hU__xABHashtable this (jm_get_1__hI (deref l_keyValuePersistance) (deref l_index)))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    local l_menuListener : i64 = (jm_getLoadGameForm_0 this)
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    (jm_close_0 (deref l_menuListener))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (BasicMotionGesturesHandler__s_getInstance_0)) this (GameMidlet__uget_COMMAND_ACTION this))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    (jm_commandAction_2__hUU this (jgetf_START_COMMAND (deref l_gameCommandsFactory)) (NullCanvas__sget_NULL_CANVAS))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (BasicMotionGesturesHandler__s_getInstance_0)) this (GameMidlet__uget_COMMAND_ACTION this))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    _;
                                                                                                                _;
                                                                                                            else
                                                                                                                if (jt (jb ((deref l_command) == (jgetf_DELETE_FILE (deref l_gameCommandsFactory)))))
                                                                                                                    local l_loadGameForm : i64 = (jm_getLoadGameForm_0 this)
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    local l_index : i64 = (jm_getSelectedText_0 (deref l_loadGameForm))
                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                        break;
                                                                                                                    if (jt (jb ((deref l_index) != -1:i64)))
                                                                                                                        local l_keyValuePersistance : i64 = (GamePersistanceSingleton__s_getInstance_0)
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_delete_2__hUI (deref l_keyValuePersistance) (GameMidlet__uget_abeClientInformation this) (deref l_index))
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_clear_0 (deref l_keyValuePersistance))
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_loadAllSize_2__hUI (deref l_keyValuePersistance) (GameMidlet__uget_abeClientInformation this) 1:i64)
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_update_0 (jm_getLoadGameForm_0 this))
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        _;
                                                                                                                    _;
                                                                                                                else
                                                                                                                    if (jt (jb ((deref l_command) == (jgetf_SAVE (deref l_gameCommandsFactory)))))
                                                                                                                        local l_keyValuePersistance : i64 = (GamePersistanceSingleton__s_getInstance_0)
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_pauseAppBackground_1__hZ this 0:i64)
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_save_2__hUO (deref l_keyValuePersistance) (GameMidlet__uget_abeClientInformation this) (jm_getCurrentStateHashtable_0 this))
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        (jm_unPauseAppBackground_1__hZ this 0:i64)
                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                            break;
                                                                                                                        _;
                                                                                                                    else
                                                                                                                        if (jt (jb ((deref l_command) == (HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND))))
                                                                                                                            (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "Submitted Score") this (GameMidlet__uget_COMMAND_ACTION this))
                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                break;
                                                                                                                            if (jt (jb (jisa (jclass (deref l_displayable)) (deref jcid_HighScoreTextBox))))
                                                                                                                                local l_highScoreTextBox : i64 = (deref l_displayable)
                                                                                                                                (jsetf_submitted (deref l_highScoreTextBox) 1:i64)
                                                                                                                                _;
                                                                                                                            (jm_setHighScoreSubmitted_1__hZ (deref l_allbinaryGameCanvasRunnableInterface) 1:i64)
                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                break;
                                                                                                                            (jm_commandAction_2__hUO this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)) (deref l_displayable))
                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                break;
                                                                                                                            _;
                                                                                                                        else
                                                                                                                            if (jt (jb ((deref l_command) == (jgetf_DISPLAY_ABOUT (deref l_gameCommandsFactory)))))
                                                                                                                                (jm_process_3__hOUO (GameMidlet__uget_aboutCommandProcessor this) this (jgetf_SET_MENU_DISPLAYABLE (deref l_gameCommandsFactory)) (jm_getAboutCanvas_0 this))
                                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                                    break;
                                                                                                                                _;
                                                                                                                            else
                                                                                                                                if (jt (jb ((deref l_command) == (jgetf_OPEN_WEB_URL (deref l_gameCommandsFactory)))))
                                                                                                                                    (jm_process_3__hOUU (GameMidlet__uget_webCommandProcessor this) this (jgetf_OPEN_WEB_URL (deref l_gameCommandsFactory)) (NullCanvas__sget_NULL_CANVAS))
                                                                                                                                    if ((deref jexc) != 0:i64)
                                                                                                                                        break;
                                                                                                                                    _;
                                                                                                                                else
                                                                                                                                    if (jt (jb ((deref l_command) == (jgetf_TOGGLE_KEYBOARD (deref l_gameCommandsFactory)))))
                                                                                                                                        local l_virtualKeyboardEventHandler : i64 = (VirtualKeyboardEventHandler__s_getInstance_0)
                                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                                            break;
                                                                                                                                        (jm_fireEvent_1__hU (deref l_virtualKeyboardEventHandler) (jgetf_SHOW_EVENT (deref l_virtualKeyboardEventHandler)))
                                                                                                                                        if ((deref jexc) != 0:i64)
                                                                                                                                            break;
                                                                                                                                        _;
                                                                                                                                    else
                                                                                                                                        if (jt (jb ((jm_compareTo_2__hSS (GameMidlet__uget_tsUtil this) (jm_getLabel_0 (deref l_command)) (jm_getLabel_0 (jgetf_TOGGLE_FULLSCREEN (deref l_gameCommandsFactory)))) == 0:i64)))
                                                                                                                                            local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
                                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                                break;
                                                                                                                                            local l_isFullScreen : i64 = (jm_isFeature_1__hU (GameMidlet__uget_features this) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory)))
                                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                                break;
                                                                                                                                            if (jt (deref l_isFullScreen))
                                                                                                                                                (jm_removeDefault_1__hU (GameMidlet__uget_features this) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory)))
                                                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                                                    break;
                                                                                                                                                _;
                                                                                                                                            else
                                                                                                                                                (jm_addDefault_1__hU (GameMidlet__uget_features this) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory)))
                                                                                                                                                if ((deref jexc) != 0:i64)
                                                                                                                                                    break;
                                                                                                                                                _;
                                                                                                                                            (jm_updateFullScreen_0 this)
                                                                                                                                            if ((deref jexc) != 0:i64)
                                                                                                                                                break;
                                                                                                                                            _;
                                                                                                                                        _;
                                                                                                                                    _;
                                                                                                                                _;
                                                                                                                            _;
                                                                                                                        _;
                                                                                                                    _;
                                                                                                                _;
                                                                                                            _;
                                                                                                        _;
                                                                                                    _;
                                                                                                _;
                                                                                            _;
                                                                                        _;
                                                                                    _;
                                                                                _;
                                                                            _;
                                                                        _;
                                                                    _;
                                                                _;
                                                            _;
                                                        _;
                                                    _;
                                                _;
                                            _;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameMidlet__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (GameMidlet__uget_commonStrings this))) (jm_getLabel_0 (deref l_command)))) this (jgetf_COMMAND_ACTION (GameMidlet__uget_midletStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_command) != (jgetf_EXIT_COMMAND (GameCommandsFactory__s_getInstance_0)))))
            (jm_exitProgress_1__hZ this 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_updateFullScreen_0 i64 -> i64
fn GameMidlet__m_updateFullScreen_0 (this)
    returning i64
    let this = (jI this)
    local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isFullScreen : i64 = (jm_isFeature_1__hU (GameMidlet__uget_features this) (jgetf_FULL_SCREEN (deref l_mainFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayable : i64 = (jm_getCurrent_0 (jm_getDisplay_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (jisa (jclass (deref l_displayable)) (deref jcid_Canvas))))
        local l_canvas : i64 = (deref l_displayable)
        (jm_setFullScreenMode_1__hZ (deref l_canvas) (deref l_isFullScreen))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameMidlet__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameMidlet__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_getInputMappingInstructionsCanvas_0 i64 -> i64
fn GameMidlet__m_getInputMappingInstructionsCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (GameInputMappingInstructionsCanvas__new_2 this (jm_createGameLayerManager_0 this))
# jsig GameMidlet__m_getInputMappingCanvas_0 i64 -> i64
fn GameMidlet__m_getInputMappingCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (GameInputMappingCanvas__new_4 (GameMidlet__uget_abeClientInformation this) this (jm_createGameLayerManager_0 this) (jm_getHelpPaintable_0 this))
# jsig GameMidlet__m_getAboutCanvas_0 i64 -> i64
fn GameMidlet__m_getAboutCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPaintablesCanvas__new_4 this (jgetf_ABOUT (CanvasStrings__s_getInstance_0)) (jm_createGameLayerManager_0 this) (jgetf_paintableArray (AboutPaintableFactory__s_getInstance_0)))
# jsig GameMidlet__m_getHelpPaintable_0 i64 -> i64
fn GameMidlet__m_getHelpPaintable_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (GameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_createHighScoresCanvas_0 i64 -> i64
fn GameMidlet__m_createHighScoresCanvas_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (GameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_startGameCanvasRunnableInterface_0 i64 -> i64
fn GameMidlet__m_startGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    local l_threadFactoryUtil : i64 = (ThreadFactoryUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidlet__uset_thread this (jm_getInstanceGameCanvasRunnable_1__hO (deref l_threadFactoryUtil) (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Thread Priority: ")) (jm_getPriority_0 (GameMidlet__uget_thread this)))) this (jr_str "startGameCanvasRunnableInterface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setThread_1__hO (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this) (GameMidlet__uget_thread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_1__hO (deref l_threadFactoryUtil) (GameMidlet__uget_thread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_stopGameCanvasRunnableInterface_0 i64 -> i64
fn GameMidlet__m_stopGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE (GameMidlet__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (GameNotificationEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (ColorChangeEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameEventHandlerUtil__s_removeAllListeners_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameCanvasRunnableInterface : i64 = (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)
    if (jt (jb ((deref l_gameCanvasRunnableInterface) != (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))
        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Set Running False: ")) (jm_toString_0 (deref l_gameCanvasRunnableInterface)))) this (jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE (GameMidlet__uget_gameStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ (deref l_gameCanvasRunnableInterface) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jr_str "StopGame - Could Not Stop") this (jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE (GameMidlet__uget_gameStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_join_1__hO (ThreadUtil__s_getInstance_0) (GameMidlet__uget_thread this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (GameMidlet__uget_features this) (jgetf_LOAD_ALL (MainFeatureFactory__s_getInstance_0))))
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Stopped Game Runnable"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Stopped Main Runnable"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_END (GameMidlet__uget_commonStrings this)) this (jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE (GameMidlet__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_getGameCanvasRunnableInterface_0 i64 -> i64
fn GameMidlet__m_getGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this)
# jsig GameMidlet__m_setGameCanvasRunnableInterface_1__pO__xGameCanvasRunnableInterface i64 i64 -> i64
fn GameMidlet__m_setGameCanvasRunnableInterface_1__pO__xGameCanvasRunnableInterface (this p_gameCanvasRunnableInterface)
    returning i64
    let this = (jI this)
    let p_gameCanvasRunnableInterface = (jI p_gameCanvasRunnableInterface)
    local l_gameCanvasRunnableInterface : i64 = p_gameCanvasRunnableInterface
    (GameMidlet__uset_allbinaryGameCanvasRunnableInterface this (deref l_gameCanvasRunnableInterface))
    return 0:i64
# jsig GameMidlet__m_createGameLayerManager_0 i64 -> i64
fn GameMidlet__m_createGameLayerManager_0 (this)
    returning i64
    let this = (jI this)
    local l_gameInfo : i64 = (GameInfo__new_5 (jgetf_SINGLE_PLAYER (GameTypeFactory__s_getInstance_0)) (GameMode__sget_SERVER) (jgetf_PLAYER_TYPE_ONE (PlayerTypesFactory__s_getInstance_0)) 1:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryGameLayerManager__new_3 (jgetf_BLACK (GameMidlet__uget_basicColorFactory this)) (jgetf_WHITE (GameMidlet__uget_basicColorFactory this)) (deref l_gameInfo))
# jsig GameMidlet__m_getGameOptionsForm_0 i64 -> i64
fn GameMidlet__m_getGameOptionsForm_0 (this)
    returning i64
    let this = (jI this)
    local l_layerManager : i64 = (jm_createGameLayerManager_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_init_4__hOSUU (GameOptionsFormFactory__s_getInstance_0) this (jr_str "Game Options") (jm_getBackgroundBasicColor_0 (deref l_layerManager)) (jm_getForegroundBasicColor_0 (deref l_layerManager)))
# jsig GameMidlet__m_save_0 i64 -> i64
fn GameMidlet__m_save_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOU (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (jgetf_SAVE (GameMidlet__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getCurrentStateHashtable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_2__hUO (GamePersistanceSingleton__s_getInstance_0) (GameMidlet__uget_abeClientInformation this) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidlet__m_getCurrentStateHashtable_0 i64 -> i64
fn GameMidlet__m_getCurrentStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameMidlet__uget_logUtil this) (jgetf_START (GameMidlet__uget_commonStrings this)) this (jr_str "getCurrentStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((GameMidlet__uget_allbinaryGameCanvasRunnableInterface this) != (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE))))
        local l_currentHashtable : i64 = (jm_getCurrentStateHashtable_0 (GameMidlet__uget_allbinaryGameCanvasRunnableInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_enumeration : i64 = (jm_keys_0 (deref l_currentHashtable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_key : i64 = 0:i64
        loop ()
            if (jt (jm_hasMoreElements_1__hO__xEnumeration (GameMidlet__uget_enumerationUtil this) (deref l_enumeration)))
                l_key = (jm_nextElement_1__hO__xEnumeration (GameMidlet__uget_enumerationUtil this) (deref l_enumeration))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hOU (deref l_hashtable) (deref l_key) (jm_get_1__hO__xAny (deref l_currentHashtable) (deref l_key)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashtable)
# jsig GameMidlet__m_setLoadGameForm_1__pO__xLoadGameForm i64 i64 -> i64
fn GameMidlet__m_setLoadGameForm_1__pO__xLoadGameForm (this p_loadGameForm)
    returning i64
    let this = (jI this)
    let p_loadGameForm = (jI p_loadGameForm)
    local l_loadGameForm : i64 = p_loadGameForm
    (GameMidlet__uset_loadGameForm this (deref l_loadGameForm))
    return 0:i64
# jsig GameMidlet__m_getLoadGameForm_0 i64 -> i64
fn GameMidlet__m_getLoadGameForm_0 (this)
    returning i64
    let this = (jI this)
    return (GameMidlet__uget_loadGameForm this)
# jsig GameMidlet__m_setResized_1__pZ i64 i64 -> i64
fn GameMidlet__m_setResized_1__pZ (this p_resized)
    returning i64
    let this = (jI this)
    let p_resized = (jI p_resized)
    local l_resized : i64 = p_resized
    (GameMidlet__uset_resized this (deref l_resized))
    return 0:i64
# jsig GameMidlet__m_isResized_0 i64 -> i64
fn GameMidlet__m_isResized_0 (this)
    returning i64
    let this = (jI this)
    return (GameMidlet__uget_resized this)
# jsig GameMidlet__m_isDemoLoading_0 i64 -> i64
fn GameMidlet__m_isDemoLoading_0 (this)
    returning i64
    let this = (jI this)
    if (jt (GameMidlet__uget_startedBefore this))
        return 0:i64
    local l_displayable : i64 = (jm_getCurrent_0 (jm_getDisplay_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (jisa (jclass (deref l_displayable)) (deref jcid_DemoCanvas))))
        local l_demoCanvas : i64 = (deref l_displayable)
        if (jt (jm_isDemoLoading_0 (deref l_demoCanvas)))
            return 1:i64
        _;
    return 0:i64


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
# jclass AllBinaryGameCanvas extends RunnableCanvas implements AllBinaryGameCanvasInterface GameCanvasRunnableInterface MenuListener IntermissionCompositeInterface IntermissionEnableListenerInterface PopupMenuInterface DisplayChangeEventListener UpdateMyFontInterface
# jfield AllBinaryGameCanvas basicColorFactory basicSetColorUtil touchFeatureFactory openGLFeatureFactory touchButtonFactory gameAdStateFactory gameStrings gameInputStrings gameStateFactory gameTickTimeDelayHelper gameTickDisplayInfoSingleton gameRunnable gamePauseRunnable formUtil myFormUtil updateMyFontProcessor myFontProcessor gameSpecificPaintable sensorGameUpdateProcessor endGameInfo startIntermissionInterface endLevelIntermissionInterface gameLayerManager gameState gameOver initialized gameStateTimeHelper highScoresHelper highScoreSubmitted realHighScoresPaintable highScoresPaintable localPlayerGameInputList isCheating hashtable isSingleKeyRepeatableProcessing gameInitializationInterfaceFactoryInterface touchButtonsPaintable touchPaintable cheatProcessor gameInputProcessor endGameProcessor realEndGameProcessor startIntermissionProcessor realStartIntermissionProcessor endGamePaintable endGameStatePaintable nonBotPaintable intermissionPaintable startIntermissionPaintable mainStateProcessor processGameProcessor highScoresFactoryInterface startLevel mainMenuInputProcessor popupMenuInputProcessor menuInputProcessor menuForm formPaintable openMenuPaintable menuPaintable currentTouchInputFactory colorFillPaintable baseGameStatistics primaryPlayerQueue secondaryPlayerQueue BUILD_GAME gameTypeFactory screenCapture basicMotionGesturesHandler gameKeyEventHandler gameBehavior menuBehavior progressPaintable fontHeightP gameCanvasStartListener rawGameInputProcessor rawInputProcessor inputProcessor YIELD_SLEEP
global AllBinaryGameCanvas__sinit = 0:i64
global AllBinaryGameCanvas__sv_id = 0:i64
# jsig AllBinaryGameCanvas__sget_id -> i64
fn AllBinaryGameCanvas__sget_id ()
    returning i64
    (AllBinaryGameCanvas__clinit)
    return (deref AllBinaryGameCanvas__sv_id)
# jsig AllBinaryGameCanvas__sset_id i64 -> i64
fn AllBinaryGameCanvas__sset_id (v)
    returning i64
    let v = (jI v)
    (AllBinaryGameCanvas__clinit)
    AllBinaryGameCanvas__sv_id = v
    return v
global AllBinaryGameCanvas__sv_TYPE = 0:i64
# jsig AllBinaryGameCanvas__sget_TYPE -> i64
fn AllBinaryGameCanvas__sget_TYPE ()
    returning i64
    (AllBinaryGameCanvas__clinit)
    return (deref AllBinaryGameCanvas__sv_TYPE)
# jsig AllBinaryGameCanvas__sset_TYPE i64 -> i64
fn AllBinaryGameCanvas__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (AllBinaryGameCanvas__clinit)
    AllBinaryGameCanvas__sv_TYPE = v
    return v
# jsig AllBinaryGameCanvas__clinit -> i64
fn AllBinaryGameCanvas__clinit ()
    returning i64
    if ((deref AllBinaryGameCanvas__sinit) != 0:i64)
        return 0:i64
    AllBinaryGameCanvas__sinit = 1:i64
    (RunnableCanvas__clinit)
    AllBinaryGameCanvas__sv_id = 0:i64
    AllBinaryGameCanvas__sv_TYPE = 2:i64
    return 0:i64
# jsig AllBinaryGameCanvas__initFields i64 -> i64
fn AllBinaryGameCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameCanvas__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_touchFeatureFactory this (TouchFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_openGLFeatureFactory this (OpenGLFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_touchButtonFactory this (TouchButtonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameAdStateFactory this (GameAdStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameStrings this (GameStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameInputStrings this (GameInputStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameTickDisplayInfoSingleton this (GameTickDisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameRunnable this (GameCanvasRunnable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gamePauseRunnable this (GameCanvasPauseRunnable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_formUtil this (FormUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_myFormUtil this (MyFormUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_myFontProcessor this (AllBinaryGameCanvas__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameSpecificPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_sensorGameUpdateProcessor this (SingleSensorGameUpdateProcessor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_endGameInfo this (EndGameInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_startIntermissionInterface this (Intermission__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_endLevelIntermissionInterface this (Intermission__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameLayerManager this (AllBinaryGameLayerManager__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameState this (jgetf_NO_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameStateTimeHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_realHighScoresPaintable this (HighScoresPaintable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_highScoresPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_localPlayerGameInputList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_hashtable this (jgetf_NULL_TABLE (AllBinaryGameCanvas__uget_stdUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameInitializationInterfaceFactoryInterface this (BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_touchButtonsPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_touchPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_cheatProcessor this (NoPlayerGameInput__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameInputProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_endGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_realEndGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_startIntermissionProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_realStartIntermissionProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_endGamePaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_endGameStatePaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_nonBotPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_intermissionPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_startIntermissionPaintable this (NullInitUpdatePaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_mainStateProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_processGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_mainMenuInputProcessor this (NoMenuInputProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_popupMenuInputProcessor this (NoMenuInputProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_menuInputProcessor this (NoMenuInputProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_menuForm this (ScrollSelectionForm__s_getNullScrollSelectionForm_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_formPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_openMenuPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_menuPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_currentTouchInputFactory this (NoButtonsTouchInputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_colorFillPaintable this (jm_getInstance_2__hUZ (ColorFillPaintableFactory__s_getInstance_0) (jgetf_BLACK (AllBinaryGameCanvas__uget_basicColorFactory this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_baseGameStatistics this (GameStatisticsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_primaryPlayerQueue this (PrimaryPlayerQueueFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_secondaryPlayerQueue this (SecondaryPlayerQueueFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_BUILD_GAME this (jr_str "buildGame"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameTypeFactory this (GameTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_screenCapture this (ScreenCaptureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_basicMotionGesturesHandler this (BasicMotionGesturesHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameKeyEventHandler this (GameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_progressPaintable this (ProgressCanvasFactory__s_getLazyInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameCanvasStartListener this (NullDemoPaintable__sget_NULL_DEMO_PAINTABLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_rawGameInputProcessor this (GameCanvasInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_rawInputProcessor this (FormInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_inputProcessor this (jm_getRawGameInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_YIELD_SLEEP this 100:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryGameCanvas__init_5 (this p_commandListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_gameLayerManager = (jI p_gameLayerManager)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_buffered = (jI p_buffered)
    local l_commandListener : i64 = p_commandListener
    local l_gameLayerManager : i64 = p_gameLayerManager
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_gameInitializationInterfaceFactoryInterface : i64 = p_gameInitializationInterfaceFactoryInterface
    local l_buffered : i64 = p_buffered
    (RunnableCanvas__init_3 this (deref l_commandListener) (jgetf_EMPTY_CHILD_NAME_LIST (CanvasStrings__s_getInstance_0)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__initFields this)
    (AllBinaryGameCanvas__uset_highScoresHelper this (jm_createHighScoresHelper_0 (deref l_highScoresFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameInitializationInterfaceFactoryInterface this (deref l_gameInitializationInterfaceFactoryInterface))
    (jm_init_2__hOZ__xAllBinaryGameLayerManager_boolean this (deref l_gameLayerManager) (deref l_buffered))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_highScoresFactoryInterface this (deref l_highScoresFactoryInterface))
    if (jt (jb ((jt (jb ((jm_getGameType_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))) == (jgetf_BOT (AllBinaryGameCanvas__uget_gameTypeFactory this))))) or (jt (jb ((jm_getGameType_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))) == (jgetf_NONE (AllBinaryGameCanvas__uget_gameTypeFactory this))))))))
        (AllBinaryGameCanvas__uset_gameBehavior this (DemoGameBehavior__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AllBinaryGameCanvas__uset_menuBehavior this (BaseMenuBehavior__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (AllBinaryGameCanvas__uset_gameBehavior this (BaseGameBehavior__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AllBinaryGameCanvas__uset_menuBehavior this (jm_getInGameMenuBehavior_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initPopupMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initSpecialPaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryGameCanvas__new_5 (p_commandListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_gameLayerManager = (jI p_gameLayerManager)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_buffered = (jI p_buffered)
    (AllBinaryGameCanvas__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryGameCanvas) (deref jsize_AllBinaryGameCanvas))
    (AllBinaryGameCanvas__init_5 (deref this) p_commandListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryGameCanvas__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        local l_font : i64 = (jm_getFont_0 (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this))) (jgetf_FD_WIDTH (AllBinaryGameCanvas__uget_canvasStrings this))) (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font))) (jgetf_FD_HEIGHT (AllBinaryGameCanvas__uget_canvasStrings this))) (jm_getHeight_0 (deref l_font)))) this (jgetf_UPDATE_MEASUREMENT (AllBinaryGameCanvas__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (AllBinaryGameCanvas__uset_fontHeightP this (jm_getHeight_0 (deref l_font)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateMeasurement_1__hO__xGraphics (AllBinaryGameCanvas__uget_myFormUtil this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        local l_popupMenuRectangle : i64 = (jm_getPopupMenuRectangle_0 (AllBinaryGameCanvas__uget_myFormUtil this))
        if ((deref jexc) != 0:i64)
            break;
        local l_basicPopupMenuPaintable : i64 = (jm_getOpenMenuPaintable_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_1__hO__xRectangle (deref l_basicPopupMenuPaintable) (deref l_popupMenuRectangle))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getPopupMenuInputProcessor_0 this) != (NoMenuInputProcessor__s_getInstance_0))))
            local l_popupMenuInputProcessor : i64 = (jm_getPopupMenuInputProcessor_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_init_1__hO__xRectangle (deref l_popupMenuInputProcessor) (deref l_popupMenuRectangle))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AllBinaryGameCanvas__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_ON_DISPLAY_CHANGE_EVENT (AllBinaryGameCanvas__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_getInGameMenuBehavior_0 i64 -> i64
fn AllBinaryGameCanvas__m_getInGameMenuBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (InGameMenuBehavior__s_getInstance_0)
# jsig AllBinaryGameCanvas__m_setCurrentThread_0 i64 -> i64
fn AllBinaryGameCanvas__m_setCurrentThread_0 (this)
    returning i64
    let this = (jI this)
    if (jt (J2MEUtil__s_isHTML_0))
        (RunnableCanvas__m_setCurrentThreadFake_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (RunnableCanvas__m_setCurrentThread_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn AllBinaryGameCanvas__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn AllBinaryGameCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    loop ()
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this))) (jm_toString_0 (DisplayInfoSingleton__s_getInstance_0)))) this (jgetf_UPDATE_MEASUREMENT (AllBinaryGameCanvas__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (AllBinaryGameCanvas__uset_myFontProcessor this (AllBinaryGameCanvas__uget_updateMyFontProcessor this))
        (jm_onDisplayChangeEvent_2__hOO (AllBinaryGameCanvas__uget_menuBehavior this) this (deref l_displayChangeEvent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_ON_DISPLAY_CHANGE_EVENT (AllBinaryGameCanvas__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateMenuFromEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn AllBinaryGameCanvas__m_updateMenuFromEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    local l_formType : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (jm_createFormRectangle_0 (AllBinaryGameCanvas__uget_formUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO__xRectangle_FormType (AllBinaryGameCanvas__uget_menuForm this) (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((AllBinaryGameCanvas__uget_currentTouchInputFactory this) != (NoButtonsTouchInputFactory__s_getInstance_0))))
        (jm_toggle_2__hZU__xboolean_BasicArrayList (AllBinaryGameCanvas__uget_touchButtonFactory this) (jm_isPaused_0 this) (jm_getList_0 (AllBinaryGameCanvas__uget_currentTouchInputFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (AllBinaryGameCanvas__uset_myFontProcessor this (AllBinaryGameCanvas__uget_updateMyFontProcessor this))
    return 0:i64
# jsig AllBinaryGameCanvas__m_processSleep_0 i64 -> i64
fn AllBinaryGameCanvas__m_processSleep_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__m_processSleep_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AllBinaryMediaManager__s_update_0))
        if (jt (jnot (jm_process_0 (AllBinaryGameCanvas__uget_primaryPlayerQueue this))))
            (jm_process_0 (AllBinaryGameCanvas__uget_secondaryPlayerQueue this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jb ((jm_processInputList_0 (AllBinaryGameCanvas__uget_menuInputProcessor this)) != -1:i64)))
        (jm_process_0 (AllBinaryGameCanvas__uget_runnableCanvasRefreshHelper this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_initPopupMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_initPopupMenu_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AllBinaryGameCanvas__uget_popupMenuInputProcessor this) == (NoMenuInputProcessor__s_getInstance_0))))
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_popupMenuRectangle : i64 = (jm_getPopupMenuRectangle_0 (AllBinaryGameCanvas__uget_myFormUtil this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_TOUCH_ENABLED (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
            (jm_setOpenMenuPaintable_1__hO__xBasicPopupMenuPaintable this (BasicPopupMenuPaintable__new_3 (deref l_popupMenuRectangle) (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPopupMenuInputProcessor_1__hO__xPopupMenuInputProcessor this (PopupMenuInputProcessor__new_4 (BasicArrayListD__new_0) -1:i64 this (deref l_popupMenuRectangle)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_initMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_initMenu_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_initMenu_1__hO (AllBinaryGameCanvas__uget_menuBehavior this) this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jr_str "initMenu") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initMenu2_0 i64 -> i64
fn AllBinaryGameCanvas__m_initMenu2_0 (this)
    returning i64
    let this = (jI this)
    (jm_closeMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formType : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameLimitedCommandTextItemArrayFactory : i64 = (GameLimitedCommandTextItemArrayFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandTextItemArrayFactory : i64 = (jm_getCommandTextItemArrayFactory_0 (deref l_gameLimitedCommandTextItemArrayFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_items : i64 = (jm_getInstance_3__hUUU (deref l_commandTextItemArrayFactory) (jm_getCommandStack_0 this) (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (jm_createFormRectangle_0 (AllBinaryGameCanvas__uget_formUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMenuForm_1__hU__xScrollSelectionForm this (CommandCurrentSelectionFormFactory__s_getInstance_8__hSAOOIZUU__xString_ABCustomItemA_Rectangle_FormType_int_boolean_BasicColor_BasicColor (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_items) (deref l_rectangle) (deref l_formType) 25:i64 0:i64 (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getMenuForm_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_TOUCH_ENABLED (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
        (AllBinaryGameCanvas__uset_mainMenuInputProcessor this (PopupCommandFormInputProcessor__new_5 (BasicArrayListD__new_0) -1:i64 this (deref l_scrollSelectionForm) (jm_getPopupMenuInputProcessor_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    (jm_setMenuInputProcessor_1__hO this (jm_getPopupMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_scrollSelectionForm) != (ScrollSelectionFormNoneFactory__s_getInstance_0))))
        (jm_setFormPaintable_1__hO__xFormPaintable this (FormPaintable__new_1 (deref l_scrollSelectionForm)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    (jm_closeMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateMenu_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_updateMenu_1__hO (AllBinaryGameCanvas__uget_menuBehavior this) this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jr_str "initMenu") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateMenu2_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateMenu2_0 (this)
    returning i64
    let this = (jI this)
    local l_scrollSelectionForm : i64 = (jm_getMenuForm_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_deleteAll_0 (deref l_scrollSelectionForm))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameLimitedCommandTextItemArrayFactory : i64 = (GameLimitedCommandTextItemArrayFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commandTextItemArrayFactory : i64 = (jm_getCommandTextItemArrayFactory_0 (deref l_gameLimitedCommandTextItemArrayFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_items : i64 = (jm_getInstance_3__hUUU (deref l_commandTextItemArrayFactory) (jm_getCommandStack_0 this) (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_items))
    local l_index : i64 = 0:i64
    local jfirst_N113777 : bool = true
    loop ()
        if (not (deref jfirst_N113777))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N113777 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hO (deref l_scrollSelectionForm) (jr_aget (deref l_items) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formType : i64 = (jm_getFormType_0 (FormTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (jm_createFormRectangle_0 (AllBinaryGameCanvas__uget_formUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO__xRectangle_FormType (deref l_scrollSelectionForm) (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_pause_0 i64 -> i64
fn AllBinaryGameCanvas__m_pause_0 (this)
    returning i64
    let this = (jI this)
    (jm_pause_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_closeMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__m_pause_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toggle_2__hZU__xboolean_BasicArrayList (AllBinaryGameCanvas__uget_touchButtonFactory this) (jm_isPaused_0 this) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (AllBinaryGameCanvas__uget_tsUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_unPause_0 i64 -> i64
fn AllBinaryGameCanvas__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_UNPAUSE (AllBinaryGameCanvas__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_closeMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (AllBinaryGameCanvas__uget_tsUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__m_unPause_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toggle_2__hZU__xboolean_BasicArrayList (AllBinaryGameCanvas__uget_touchButtonFactory this) (jm_isPaused_0 this) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_unPause_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_isPausable_0 i64 -> i64
fn AllBinaryGameCanvas__m_isPausable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUsedRunnable_0 (CurrentDisplayableFactory__s_getInstance_0)) == (NullWaitGameRunnable__s_getInstance_0))))
        return 1:i64
    else
        return 0:i64
# jsig AllBinaryGameCanvas__m_popupMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_popupMenu_0 (this)
    returning i64
    let this = (jI this)
    (jm_popupMenu_1__hO (AllBinaryGameCanvas__uget_menuBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_popupMenu2_0 i64 -> i64
fn AllBinaryGameCanvas__m_popupMenu2_0 (this)
    returning i64
    let this = (jI this)
    (jm_add_1__hU__xSound (AllBinaryGameCanvas__uget_primaryPlayerQueue this) (SelectSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMenuPaintable_1__hO this (jm_getFormPaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMenuInputProcessor_1__hO this (AllBinaryGameCanvas__uget_mainMenuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (AllBinaryGameCanvas__uget_basicMotionGesturesHandler this) (AllBinaryGameCanvas__uget_mainMenuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_mainMenuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_toggleMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_toggleMenu_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_TOGGLE_MENU (AllBinaryGameCanvas__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getMenuPaintable_0 this) == (jm_getOpenMenuPaintable_0 this))))
        (jm_pause_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateMenu_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_popupMenu_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_getMenuPaintable_0 this) == (jm_getFormPaintable_0 this))))
            (jm_add_1__hU__xSound (AllBinaryGameCanvas__uget_primaryPlayerQueue this) (SelectSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_unPause_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_closeMenu_0 i64 -> i64
fn AllBinaryGameCanvas__m_closeMenu_0 (this)
    returning i64
    let this = (jI this)
    (jm_closeMenu_1__hO (AllBinaryGameCanvas__uget_menuBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_closeMenu2_0 i64 -> i64
fn AllBinaryGameCanvas__m_closeMenu2_0 (this)
    returning i64
    let this = (jI this)
    (jm_setMenuPaintable_1__hO this (jm_getOpenMenuPaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (AllBinaryGameCanvas__uget_basicMotionGesturesHandler this) (AllBinaryGameCanvas__uget_mainMenuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_mainMenuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMenuInputProcessor_1__hO this (jm_getPopupMenuInputProcessor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_open_0 i64 -> i64
fn AllBinaryGameCanvas__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_addListenerInterface_1__hO (AllBinaryGameCanvas__uget_basicMotionGesturesHandler this) (AllBinaryGameCanvas__uget_menuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_menuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_close_0 i64 -> i64
fn AllBinaryGameCanvas__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeListener_1__hO (AllBinaryGameCanvas__uget_basicMotionGesturesHandler this) (AllBinaryGameCanvas__uget_menuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_menuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (AllBinaryGameCanvas__uget_primaryPlayerQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (AllBinaryGameCanvas__uget_secondaryPlayerQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_processorInit_0 i64 -> i64
fn AllBinaryGameCanvas__m_processorInit_0 (this)
    returning i64
    let this = (jI this)
    (jm_setMainStateProcessor_1__hU__xProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProcessGameProcessorInit_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_setProcessGameProcessorInit_0 i64 -> i64
fn AllBinaryGameCanvas__m_setProcessGameProcessorInit_0 (this)
    returning i64
    let this = (jI this)
    (jm_setProcessGameProcessor_1__hO__xGameProcessor this (GameProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initSpecialPaint_0 i64 -> i64
fn AllBinaryGameCanvas__m_initSpecialPaint_0 (this)
    returning i64
    let this = (jI this)
    (jm_initSpecialPaint_1__hO (AllBinaryGameCanvas__uget_menuBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_init_2__pOZ__xAllBinaryGameLayerManager_boolean i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_init_2__pOZ__xAllBinaryGameLayerManager_boolean (this p_gameLayerManager p_buffered)
    returning i64
    let this = (jI this)
    let p_gameLayerManager = (jI p_gameLayerManager)
    let p_buffered = (jI p_buffered)
    local l_gameLayerManager : i64 = p_gameLayerManager
    local l_buffered : i64 = p_buffered
    (jm_setStartTimeTNT_0 (AllBinaryGameCanvas__uget_gameStateTimeHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHighScoreSubmitted_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_gameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (deref l_buffered)))
        local l_BUFF_MESSAGE : i64 = (jr_str "XXX Not Buffering Causes Concurrency Issues XXX")
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (deref l_BUFF_MESSAGE) this (jgetf_CONSTRUCTOR (AllBinaryGameCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Buffering is disabled")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setGameInputProcessor_1__hU__xProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_CHEATING (GameFeatureFactory__s_getInstance_0))))
        (AllBinaryGameCanvas__uset_isCheating this 1:i64)
        (AllBinaryGameCanvas__uset_cheatProcessor this (CheatGameInputProcessor__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_cheatProcessor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (AllBinaryGameCanvas__uset_isCheating this 0:i64)
        (AllBinaryGameCanvas__uset_cheatProcessor this (NoPlayerGameInput__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (AllBinaryGameCanvas__uset_realEndGameProcessor this (EndGameProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEndGameProcessor_1__hU__xProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_realStartIntermissionProcessor this (StartIntermissionProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_startIntermissionProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEndGameStatePaintable_1__hO__xEndGamePaintable this (EndGamePaintable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEndGamePaintable_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIntermissionPaintable_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setListener_1__hO (jm_getStartIntermissionInterface_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_notifyIntermission_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_notifyIntermission_1__pZ (this p_enable)
    returning i64
    let this = (jI this)
    let p_enable = (jI p_enable)
    local l_enable : i64 = p_enable
    if (jt (deref l_enable))
        (AllBinaryGameCanvas__uset_startIntermissionProcessor this (AllBinaryGameCanvas__uget_realStartIntermissionProcessor this))
        _;
    else
        (AllBinaryGameCanvas__uset_startIntermissionProcessor this (Processor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (deref l_enable))
        (jm_setIntermissionPaintable_1__hO this (jm_getStartIntermissionPaintable_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setIntermissionPaintable_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_mediaInit_0 i64 -> i64
fn AllBinaryGameCanvas__m_mediaInit_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (AllBinaryGameCanvas__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initConfigurable_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn AllBinaryGameCanvas__m_initConfigurable_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Setting Configurables"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initGame_3__hOOO (GameInitializationUtil__s_getInstance_0) (deref l_abeClientInformation) this (AllBinaryGameCanvas__uget_gameInitializationInterfaceFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeatureFactory : i64 = (GameFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_changedGameFeatureListener : i64 = (ChangedGameFeatureListener__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isChangedFeature_1__hU (deref l_changedGameFeatureListener) (jgetf_SOUND (deref l_gameFeatureFactory))))
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (StringMaker__new_0) (jr_str "Sound Changing To: ")) (jm_isFeature_1__hU (deref l_features) (jgetf_SOUND (deref l_gameFeatureFactory))))) this (jr_str "initConfigurable"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_mediaInit_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hU (deref l_changedGameFeatureListener) (jgetf_SOUND (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_sensorFeatureFactory : i64 = (SensorFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jm_isChangedFeature_1__hU (deref l_changedGameFeatureListener) (jgetf_ORIENTATION_SENSORS (deref l_sensorFeatureFactory)))) or (jt (jm_isChangedFeature_1__hU (deref l_changedGameFeatureListener) (jgetf_NO_ORIENTATION (deref l_sensorFeatureFactory))))))) or (jt (jm_isChangedFeature_1__hU (deref l_changedGameFeatureListener) (jgetf_SIMULATED_ORIENTATION_SENSORS (deref l_sensorFeatureFactory)))))))
        (jm_remove_1__hU (deref l_changedGameFeatureListener) (jgetf_NO_ORIENTATION (deref l_sensorFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hU (deref l_changedGameFeatureListener) (jgetf_ORIENTATION_SENSORS (deref l_sensorFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hU (deref l_changedGameFeatureListener) (jgetf_SIMULATED_ORIENTATION_SENSORS (deref l_sensorFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_loadResourceLoadingLevel_1__hU this (jgetf_LOAD_GAME (deref l_resourceLoadingLevelFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initApp_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn AllBinaryGameCanvas__m_initApp_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_initConfigurable_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processorInit_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_1__hO (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this) (AllBinaryGameCanvas__uget_gameLayerManager this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_sendNotifications_1__hO (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this) (AllBinaryGameCanvas__uget_gameLayerManager this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initTouch_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initTouch_0 i64 -> i64
fn AllBinaryGameCanvas__m_initTouch_0 (this)
    returning i64
    let this = (jI this)
    local l_gameInitializedEvent : i64 = (jgetf_EVENT (GameInitializationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setResourceLoadingLevel_1__hU (deref l_gameInitializedEvent) (jgetf_LOAD_TOUCH (deref l_resourceLoadingLevelFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameInitializedEvent (GameInitializedEventHandler__s_getInstance_0) (deref l_gameInitializedEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_defaultList_0 (AllBinaryGameCanvas__uget_touchButtonFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTouch_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_postInitTouch_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateCurrentTouchInputFactory_1__pO__xBaseTouchInput i64 i64 -> i64
fn AllBinaryGameCanvas__m_updateCurrentTouchInputFactory_1__pO__xBaseTouchInput (this p_nextTouchInput)
    returning i64
    let this = (jI this)
    let p_nextTouchInput = (jI p_nextTouchInput)
    local l_nextTouchInput : i64 = p_nextTouchInput
    if (jt (jb ((deref l_nextTouchInput) != (AllBinaryGameCanvas__uget_currentTouchInputFactory this))))
        (AllBinaryGameCanvas__uset_currentTouchInputFactory this (deref l_nextTouchInput))
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (AllBinaryGameCanvas__uget_currentTouchInputFactory this)) this (jgetf_UDPATE_CURRENT_TOUCH_INPUT_FACTORY (AllBinaryGameCanvas__uget_gameInputStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_toggle_2__hZU__xboolean_BasicArrayList (AllBinaryGameCanvas__uget_touchButtonFactory this) (jm_isPaused_0 this) (jm_getList_0 (AllBinaryGameCanvas__uget_currentTouchInputFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateTouch_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateTouch_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateTouch_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateTouch2_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateTouch2_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
        if (jt (jb ((ji ((jm_getCurrentLevel_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))) - (jm_getStartLevel_0 this))) == 1:i64)))
            (jm_setTouchPaintableP_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_postInitTouch_0 i64 -> i64
fn AllBinaryGameCanvas__m_postInitTouch_0 (this)
    returning i64
    let this = (jI this)
    (jm_setTouchButtonsPaintable_1__hU__xPaintable this (TouchButtonsPaintableFactory__s_getInstance_1__hU__xBasicColor (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScreenButtonPaintable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn AllBinaryGameCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_addCommands_0 i64 -> i64
fn AllBinaryGameCanvas__m_addCommands_0 (this)
    returning i64
    let this = (jI this)
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_myCommandsFactory : i64 = (MyCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((DebugFactory__s_getInstance_0) != (NoDebug__s_getInstance_0))))
        (jm_addCommand_1__hU this (jgetf_START_TRACE (deref l_gameCommandsFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_addCommand_1__hU this (jgetf_RESTART_COMMAND (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_PAUSE_COMMAND (deref l_myCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_QUIT_COMMAND (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isOverScan : i64 = (jm_isOverScan_0 (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (J2MEUtil__s_isHTML_0))
        _;
    else
        if (jt (SWTUtil__sget_isSWT))
            _;
        else
            if (jt (jnot (deref l_isOverScan)))
                if (jt (jb ((jt (jm_isTouch_0 (TouchScreenFactory__s_getInstance_0))) and (jt (jm_isAny_0 (InGameFeatures__new_0))))))
                    (jm_addCommand_1__hU this (InGameOptionsForm__sget_DISPLAY))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                (jm_addCommand_1__hU this (jgetf_SAVE (deref l_gameCommandsFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_addCommand_1__hU this (jgetf_DISPLAY_LOAD_FORM (deref l_gameCommandsFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_itemStateChanged_1__pO__xLcduiItem i64 i64 -> i64
fn AllBinaryGameCanvas__m_itemStateChanged_1__pO__xLcduiItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    loop ()
        local l_itemLabel : i64 = (jm_getLabel_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_ITEM_LABEL (AllBinaryGameCanvas__uget_commonLabels this))) (deref l_itemLabel))) this (jr_str "itemStateChanged"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_ChoiceGroup))))
            local l_gameFeatureUtil : i64 = (GameFeatureUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isExclusive_1__hS (deref l_gameFeatureUtil) (deref l_itemLabel)))
                (jm_updateExclusiveForChoiceGroup_1__hO__xChoiceGroup (deref l_gameFeatureUtil) (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_updateMultiple_1__hO__xChoiceGroup (deref l_gameFeatureUtil) (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jm_process_1__hO (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this) (AllBinaryGameCanvas__uget_gameLayerManager this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateTouch_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateScreenButtonPaintable_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_sendNotifications_1__hO (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this) (AllBinaryGameCanvas__uget_gameLayerManager this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jr_str "itemStateChanged") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateScreenButtonPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateScreenButtonPaintable_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateScreenButtonPaintable_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateScreenButtonPaintable2_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateScreenButtonPaintable2_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
        (jm_setTouchPaintableP_1__hO this (jm_getTouchButtonsPaintable_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setStartLevel_1__hI this (jm_getCurrentLevel_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_SHOW_SCREEN_BUTTONS (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
            (jm_setTouchPaintableP_1__hO this (jm_getTouchButtonsPaintable_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_HIDE_SCREEN_BUTTONS (AllBinaryGameCanvas__uget_touchFeatureFactory this))))
                (jm_setTouchPaintableP_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_setTouchPaintableP_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_getLayerManager_0 i64 -> i64
fn AllBinaryGameCanvas__m_getLayerManager_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameLayerManager this)
# jsig AllBinaryGameCanvas__m_setLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn AllBinaryGameCanvas__m_setLayerManager_1__pO__xAllBinaryGameLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    (AllBinaryGameCanvas__uset_gameLayerManager this (deref l_layerManager))
    return 0:i64
# jsig AllBinaryGameCanvas__m_isGameOver_0 i64 -> i64
fn AllBinaryGameCanvas__m_isGameOver_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameOver this)
# jsig AllBinaryGameCanvas__m_setGameOver_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_setGameOver_1__pZ (this p_gameOver)
    returning i64
    let this = (jI this)
    let p_gameOver = (jI p_gameOver)
    local l_gameOver : i64 = p_gameOver
    (AllBinaryGameCanvas__uset_gameOver this (deref l_gameOver))
    return 0:i64
# jsig AllBinaryGameCanvas__m_processGameOver_0 i64 -> i64
fn AllBinaryGameCanvas__m_processGameOver_0 (this)
    returning i64
    let this = (jI this)
    (PreLogUtil__s_put_3__hSOS (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_SET_GAME_OVER (AllBinaryGameCanvas__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameOver_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removePauseCommand_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameState_1__hU this (jgetf_SHOW_END_RESULT_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEndGamePaintable_1__hO this (jm_getEndGameStatePaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_isHighScoreSubmitted_0 i64 -> i64
fn AllBinaryGameCanvas__m_isHighScoreSubmitted_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_highScoreSubmitted this)
# jsig AllBinaryGameCanvas__m_setHighScoreSubmitted_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_setHighScoreSubmitted_1__pZ (this p_highScoreSubmitted)
    returning i64
    let this = (jI this)
    let p_highScoreSubmitted = (jI p_highScoreSubmitted)
    local l_highScoreSubmitted : i64 = p_highScoreSubmitted
    (AllBinaryGameCanvas__uset_highScoreSubmitted this (deref l_highScoreSubmitted))
    if (jt (deref l_highScoreSubmitted))
        (jm_setSelectedHighScores_1__hU__xHighScores (AllBinaryGameCanvas__uget_highScoresHelper this) (NullHighScoresSingletonFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (StringMaker__new_0) (jr_str "isHighScoreSubmitted: ")) (deref l_highScoreSubmitted))) this (jr_str "setHighScoreSubmitted"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_getGameState_0 i64 -> i64
fn AllBinaryGameCanvas__m_getGameState_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameState this)
# jsig AllBinaryGameCanvas__m_setGameState_1__pO__xGameState i64 i64 -> i64
fn AllBinaryGameCanvas__m_setGameState_1__pO__xGameState (this p_gameState)
    returning i64
    let this = (jI this)
    let p_gameState = (jI p_gameState)
    local l_gameState : i64 = p_gameState
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_GAME_STATE (AllBinaryGameCanvas__uget_gameStrings this))) (jm_toString_1__hO__xGameState (AllBinaryGameCanvas__uget_stringUtil this) (deref l_gameState)))) this (jgetf_SET_GAME_STATE (AllBinaryGameCanvas__uget_gameStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_gameState this (deref l_gameState))
    (jm_setStartTimeTNT_0 (AllBinaryGameCanvas__uget_gameStateTimeHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateEndGameProcessor_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateGameKeyEventProcessor_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameState_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateGameState_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateGameState_0 (this)
    returning i64
    let this = (jI this)
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (AllBinaryGameCanvas__uget_gameAdStateFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processAdState_2__hOU (deref l_gameAdState) (AllBinaryGameCanvas__uget_gameState this) (jm_getGameType_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((AllBinaryGameCanvas__uget_gameState this) != (jgetf_PLAYING_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this)))))
        (jm_processPageAdState_0 (deref l_gameAdState))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateGameKeyEventProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateGameKeyEventProcessor_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jm_getGameState_0 this) != (jgetf_PLAYING_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this))))) or (jt (AllBinaryGameCanvas__uget_isCheating this)))))
        _;
    else
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_removeAllGameKeyInputListenersOnBuild_0 i64 -> i64
fn AllBinaryGameCanvas__m_removeAllGameKeyInputListenersOnBuild_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAllGameKeyInputListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_removeAllGameKeyInputListeners_0 i64 -> i64
fn AllBinaryGameCanvas__m_removeAllGameKeyInputListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAllGameKeyInputListeners_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_removeAllGameKeyInputListeners2_0 i64 -> i64
fn AllBinaryGameCanvas__m_removeAllGameKeyInputListeners2_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jr_str "Remove PlayerInput Listeners") this (jr_str "removeAllGameKeyInputListeners"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (AllBinaryGameCanvas__uget_localPlayerGameInputList this)) - 1:i64))
    local jfirst_N122708 : bool = true
    loop ()
        if (not (deref jfirst_N122708))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N122708 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_playerGameInput : i64 = (jm_get_1__hI (AllBinaryGameCanvas__uget_localPlayerGameInputList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeKeyInputListener_1__hO__xPlayerGameInput this (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeNonAIInputGameKeyEvents_0 (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_removeKeyInputListener_1__pO__xPlayerGameInput i64 i64 -> i64
fn AllBinaryGameCanvas__m_removeKeyInputListener_1__pO__xPlayerGameInput (this p_playerGameInput)
    returning i64
    let this = (jI this)
    let p_playerGameInput = (jI p_playerGameInput)
    local l_playerGameInput : i64 = p_playerGameInput
    (jm_removeListener_1__hO__xPlayerGameInput (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (deref l_playerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateEndGameProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateEndGameProcessor_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateEndGameProcessor_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateEndGameProcessor2_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateEndGameProcessor2_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jm_getGameState_0 this) == (jgetf_SHOW_END_RESULT_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this))))) or (jt (jb ((jm_getGameState_0 this) == (jgetf_SHOW_HIGH_SCORE_GAME_STATE (AllBinaryGameCanvas__uget_gameStateFactory this))))))))
        (jm_setEndGameProcessor_1__hO this (AllBinaryGameCanvas__uget_realEndGameProcessor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setEndGameProcessor_1__hU__xProcessor this (Processor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_buildGameInit_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_buildGameInit_1__pZ (this p_isPortion)
    returning i64
    let this = (jI this)
    let p_isPortion = (jI p_isPortion)
    local l_isPortion : i64 = p_isPortion
    return 0:i64
# jsig AllBinaryGameCanvas__m_cleanupGame_0 i64 -> i64
fn AllBinaryGameCanvas__m_cleanupGame_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_CLEANUP (AllBinaryGameCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 10:i64 (jr_str "Cleaning Up"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (AllBinaryGameCanvas__uget_primaryPlayerQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (AllBinaryGameCanvas__uget_secondaryPlayerQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GameLevelDisplayChangeEventListenersFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_loadResourceLoadingLevel_1__pO__xResourceLoadingLevel i64 i64 -> i64
fn AllBinaryGameCanvas__m_loadResourceLoadingLevel_1__pO__xResourceLoadingLevel (this p_resourceLoadingLevel)
    returning i64
    let this = (jI this)
    let p_resourceLoadingLevel = (jI p_resourceLoadingLevel)
    local l_resourceLoadingLevel : i64 = p_resourceLoadingLevel
    local l_gameInitializedEvent : i64 = (jgetf_EVENT (GameInitializationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setResourceLoadingLevel_1__hO__xResourceLoadingLevel (deref l_gameInitializedEvent) (deref l_resourceLoadingLevel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameInitializedEvent (GameInitializedEventHandler__s_getInstance_0) (deref l_gameInitializedEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_loadResources_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_loadResources_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_gameInitializedEvent : i64 = (jgetf_EVENT (GameInitializationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLevel_1__hI (deref l_gameInitializedEvent) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameInitializedEvent (GameInitializedEventHandler__s_getInstance_0) (deref l_gameInitializedEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_updateColor_0 i64 -> i64
fn AllBinaryGameCanvas__m_updateColor_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryGameCanvas__m_buildGame_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_buildGame_1__pI (this p_portion)
    returning i64
    let this = (jI this)
    let p_portion = (jI p_portion)
    local l_portion : i64 = p_portion
    (jm_endRecording_0 (AllBinaryGameCanvas__uget_screenCapture this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startRecording_0 (AllBinaryGameCanvas__uget_screenCapture this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_portion) (jr_str "Generic Build"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllGameKeyInputListenersOnBuild_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateTouch_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_portion) (jr_str "High Scores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fetchHighScores_2__hUO (AllBinaryGameCanvas__uget_highScoresFactoryInterface this) (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (AllBinaryGameCanvas__uget_highScoresHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHighScoresPaintable_1__hU__xPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_portion) (jr_str "Finishing."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hUO (jm_getEndGameInfoP_0 this) (jm_getGameInfo_0 (jm_getLayerManager_0 this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_isSingleKeyRepeatableProcessing this (jm_isFeature_1__hU (deref l_features) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameOver_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_portion) (jr_str "Finishing.."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateColor_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 (jm_getStartIntermissionPaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isRunningInAnotherThread_0 this)))
        return 0:i64
    (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_portion) (jr_str "Finishing..."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isMainCanvas_0 this)) or (jt (jnot (jm_isInitialized_0 this))))))
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_LOAD_ONDEMAND (MainFeatureFactory__s_getInstance_0))))
            if (jt (jb ((jm_getCustomCommandListener_0 this) != 0:i64)))
                (jm_end_0 (deref l_progressCanvas))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_end_0 (deref l_progressCanvas))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setInitialized_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getCustomCommandListener_0 this) == (NullCommandListener__sget_NULL_COMMAND_LISTENER))))
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jr_str "Show Game Paintable in DemoCanvas Thread") this (AllBinaryGameCanvas__uget_BUILD_GAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_showGamePaintable_0 (AllBinaryGameCanvas__uget_gameCanvasStartListener this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jr_str "No GameCanvasStartListener") this (AllBinaryGameCanvas__uget_BUILD_GAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setBasicColorP_1__hU__xBasicColor (AllBinaryGameCanvas__uget_colorFillPaintable this) (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_buildGame_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_buildGame2_0 i64 -> i64
fn AllBinaryGameCanvas__m_buildGame2_0 (this)
    returning i64
    let this = (jI this)
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_ENABLE_PLAYER_GAME_INPUTS (AllBinaryGameCanvas__uget_gameInputStrings this))) (jm_size_0 (AllBinaryGameCanvas__uget_localPlayerGameInputList this)))) this (AllBinaryGameCanvas__uget_BUILD_GAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_playerGameInput : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (AllBinaryGameCanvas__uget_localPlayerGameInputList this)) - 1:i64))
    local jfirst_N125304 : bool = true
    loop ()
        if (not (deref jfirst_N125304))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N125304 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_playerGameInput = (jm_get_1__hI (AllBinaryGameCanvas__uget_localPlayerGameInputList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_ENABLE_PLAYER_GAME_INPUT (AllBinaryGameCanvas__uget_gameInputStrings this))) (jm_toString_0 (deref l_playerGameInput)))) this (AllBinaryGameCanvas__uget_BUILD_GAME this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeNonAIInputGameKeyEvents_0 (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addKeyInputListener_1__hO__xPlayerGameInput this (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_addKeyInputListener_1__pO__xPlayerGameInput i64 i64 -> i64
fn AllBinaryGameCanvas__m_addKeyInputListener_1__pO__xPlayerGameInput (this p_playerGameInput)
    returning i64
    let this = (jI this)
    let p_playerGameInput = (jI p_playerGameInput)
    local l_playerGameInput : i64 = p_playerGameInput
    (jm_addListenerForPlayer_2__hOI__xPlayerGameInput_int (GameKeyEventHandler__s_getInstance_0) (deref l_playerGameInput) (jm_getPlayerInputId_0 (deref l_playerGameInput)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_setGameCanvasStartListener_1__pO__xDemoPaintableInterface i64 i64 -> i64
fn AllBinaryGameCanvas__m_setGameCanvasStartListener_1__pO__xDemoPaintableInterface (this p_gameCanvasStartListener)
    returning i64
    let this = (jI this)
    let p_gameCanvasStartListener = (jI p_gameCanvasStartListener)
    local l_gameCanvasStartListener : i64 = p_gameCanvasStartListener
    (AllBinaryGameCanvas__uset_gameCanvasStartListener this (deref l_gameCanvasStartListener))
    return 0:i64
# jsig AllBinaryGameCanvas__m_loadState_0 i64 -> i64
fn AllBinaryGameCanvas__m_loadState_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_START (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_LOAD (AllBinaryGameCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getLoadStateHashtable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_hashtable) != 0:i64))) and (jt (jb ((jm_size_0 (deref l_hashtable)) > 0:i64))))))
        local l_levelAsString : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (GameInfo__sget_LEVEL_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_level : i64 = (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_levelAsString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_gameInfo : i64 = (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setCurrentLevel_1__hI (deref l_gameInfo) (deref l_level))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_getLoadStateHashtable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getLoadStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (AllBinaryGameCanvas__uget_commonLabels this))) (jm_toString_1__hO (AllBinaryGameCanvas__uget_stringUtil this) (AllBinaryGameCanvas__uget_hashtable this)))) this (jr_str "getLoadStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryGameCanvas__uget_hashtable this)
# jsig AllBinaryGameCanvas__m_setLoadStateHashtable_1__pO__xABHashtable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setLoadStateHashtable_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (AllBinaryGameCanvas__uget_commonLabels this))) (jm_toString_1__hO__xABHashtable (AllBinaryGameCanvas__uget_stringUtil this) (deref l_hashtable)))) this (jr_str "setLoadStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__uset_hashtable this (deref l_hashtable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getCurrentStateHashtable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getCurrentStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (jm_createHashtable_0 (AllBinaryGameCanvas__uget_stdUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_level : i64 = (jm_getCurrentLevel_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jm_toString_0 (GameInfo__sget_LEVEL_NAME)) (jr_strOfLong (deref l_level)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "End: ")) (jm_toString_1__hO__xABHashtable (AllBinaryGameCanvas__uget_stringUtil this) (deref l_hashtable)))) this (jr_str "getCurrentStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)
# jsig AllBinaryGameCanvas__m_paintGameOver_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_paintGameOver_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (AllBinaryGameCanvas__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_draw_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_draw_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOU__xGraphics_BasicColor (AllBinaryGameCanvas__uget_basicSetColorUtil this) (deref l_graphics) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_gameSpecificPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_clear_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_clear_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (AllBinaryGameCanvas__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_nextRefresh_0 (AllBinaryGameCanvas__uget_baseGameStatistics this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_draw_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_menuPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_progressPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig AllBinaryGameCanvas__m_processEndLevelIntermissionGameState_0 i64 -> i64
fn AllBinaryGameCanvas__m_processEndLevelIntermissionGameState_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryGameCanvas__m_nonBotPaint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_nonBotPaint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_endGamePaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_intermissionPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintIntermission_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (AllBinaryGameCanvas__uget_touchPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_paintIntermission_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryGameCanvas__m_paintIntermission_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyPressed_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyPressedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyReleased_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyReleased_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyReleasedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyRepeated_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyRepeated_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    (jm_keyRepeatedByDevice_2__hII this (deref l_keyCode) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_keyPressedByDevice_2__hII (AllBinaryGameCanvas__uget_inputProcessor this) (deref l_keyCode) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyRepeatedByDevice_2__pII i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyRepeatedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    if (jt (AllBinaryGameCanvas__uget_isSingleKeyRepeatableProcessing this))
        (jm_keyPressedByDevice_2__hII (AllBinaryGameCanvas__uget_inputProcessor this) (deref l_keyCode) (deref l_deviceId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_keyReleasedByDevice_2__pII i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_keyReleasedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    (jm_keyReleasedByDevice_3__hOII (AllBinaryGameCanvas__uget_inputProcessor this) this (deref l_keyCode) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_handleRawKey_3__pIIZ i64 i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_handleRawKey_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    return 0:i64
# jsig AllBinaryGameCanvas__m_endProgress_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_endProgress_1__pZ (this p_isProgress)
    returning i64
    let this = (jI this)
    let p_isProgress = (jI p_isProgress)
    local l_isProgress : i64 = p_isProgress
    local l_portion : i64 = 30:i64
    if (jt (jb ((jt (deref l_isProgress)) and (jt (jm_isMainCanvas_0 this)))))
        local l_myCommandsFactory : i64 = (MyCommandsFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_commandAction_2__hUO (jm_getCustomCommandListener_0 this) (jgetf_SET_DISPLAYABLE (deref l_myCommandsFactory)) (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_portion = 4:i64
        _;
    return (deref l_portion)
# jsig AllBinaryGameCanvas__m_processPlayingGame_0 i64 -> i64
fn AllBinaryGameCanvas__m_processPlayingGame_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (AllBinaryGameCanvas__uget_cheatProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 (jm_getInputSensor_0 (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (AllBinaryGameCanvas__uget_gameInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (AllBinaryGameCanvas__uget_gameLayerManager this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (AllBinaryGameCanvas__uget_startIntermissionProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_threadInit_0 i64 -> i64
fn AllBinaryGameCanvas__m_threadInit_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryGameCanvas__m_processGame_0 i64 -> i64
fn AllBinaryGameCanvas__m_processGame_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__m_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AllBinaryMediaManager__s_update_0))
        if (jt (jnot (jm_process_0 (AllBinaryGameCanvas__uget_primaryPlayerQueue this))))
            (jm_process_0 (AllBinaryGameCanvas__uget_secondaryPlayerQueue this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_process_0 (AllBinaryGameCanvas__uget_mainStateProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processInputList_0 (AllBinaryGameCanvas__uget_menuInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (AllBinaryGameCanvas__uget_endGameProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_nextFrame_0 (AllBinaryGameCanvas__uget_baseGameStatistics this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_notifyDonePainting_0 i64 -> i64
fn AllBinaryGameCanvas__m_notifyDonePainting_0 (this)
    returning i64
    let this = (jI this)
    (jm_notifyObject_1__hU (AllBinaryGameCanvas__uget_threadObjectUtil this) (AllBinaryGameCanvas__uget_lockObject this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_shouldWait_0 i64 -> i64
fn AllBinaryGameCanvas__m_shouldWait_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AndroidUtil__s_isAndroid_0))
        _;
    else
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_2D (AllBinaryGameCanvas__uget_openGLFeatureFactory this))))
            _;
        else
            if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (AllBinaryGameCanvas__uget_openGLFeatureFactory this))))
                local l_openGLImageSpecificFactory : i64 = (OpenGLImageSpecificFactory__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                loop ()
                    if (jt (jgetf_updating (deref l_openGLImageSpecificFactory)))
                        (Thread__s_sleep_1__hL (AllBinaryGameCanvas__uget_YIELD_SLEEP this))
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    else
                        break;
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_run_0 i64 -> i64
fn AllBinaryGameCanvas__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_START_RUNNABLE (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 50:i64 (jr_str "Game Thread"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCurrentThread_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getCustomCommandListener_0 this) == (NullCommandListener__sget_NULL_COMMAND_LISTENER))))
            (Thread__s_sleep_1__hL (AllBinaryGameCanvas__uget_YIELD_SLEEP this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_shouldWait_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_threadInit_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getCustomCommandListener_0 this) == (NullCommandListener__sget_NULL_COMMAND_LISTENER))))
            (Thread__s_sleep_1__hL (AllBinaryGameCanvas__uget_YIELD_SLEEP this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_open_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_gameAdState : i64 = (jm_getCurrentInstance_0 (AllBinaryGameCanvas__uget_gameAdStateFactory this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 (deref l_gameAdState))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameIsReady_1__hZ (deref l_gameAdState) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_run_1__hO (AllBinaryGameCanvas__uget_gameBehavior this) this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_END_RUNNABLE (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_run2_0 i64 -> i64
fn AllBinaryGameCanvas__m_run2_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (AllBinaryGameCanvas__uget_openGLFeatureFactory this)))) or (jt (J2MEUtil__s_isHTML_0)))))
        if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (AllBinaryGameCanvas__uget_openGLFeatureFactory this))))
            (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_getName_0 (jgetf_OPENGL_AS_GAME_THREAD (AllBinaryGameCanvas__uget_openGLFeatureFactory this))) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (J2MEUtil__s_isHTML_0))
            (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jgetf_HTML (GraphicsStrings__s_getInstance_0)) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunnable_1__hO (deref l_currentDisplayableFactory) (AllBinaryGameCanvas__uget_gameRunnable this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setDisplayable_1__hO (deref l_currentDisplayableFactory) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_onResume_0 (OpenGLThreadUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS (AllBinaryGameCanvas__uget_openGLFeatureFactory this))))
            (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jm_getName_0 (jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS (AllBinaryGameCanvas__uget_openGLFeatureFactory this))) this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_onResume_0 (OpenGLThreadUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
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
            _;
        else
            (jm_putF_3__hSOS (AllBinaryGameCanvas__uget_logUtil this) (jr_str "this thread") this (jgetf_RUN (AllBinaryGameCanvas__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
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
            _;
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_run3_0 i64 -> i64
fn AllBinaryGameCanvas__m_run3_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTime_1__hL (AllBinaryGameCanvas__uget_loopTimeHelper this) (jm_setStartTime_0 (AllBinaryGameCanvas__uget_gameTickTimeDelayHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 (AllBinaryGameCanvas__uget_gameTickDisplayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processGame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processLoopSleep_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_setRunning_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_setRunning_1__pZ (this p_running)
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
        if (jt (deref l_running))
            _;
        else
            if (jt (jb ((jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (AllBinaryGameCanvas__uget_openGLFeatureFactory this)))) or (jt (SWTUtil__sget_isSWT)))))
                if (jt (jb ((jm_getGameType_0 (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))) != (jgetf_BOT (AllBinaryGameCanvas__uget_gameTypeFactory this)))))
                    local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_clearRunnable_0 (deref l_currentDisplayableFactory))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_end_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AllBinaryGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryGameCanvas__uget_commonStrings this)) this (AllBinaryGameCanvas__uget_SET_RUNNING this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_end_0 i64 -> i64
fn AllBinaryGameCanvas__m_end_0 (this)
    returning i64
    let this = (jI this)
    (jm_endRecording_0 (AllBinaryGameCanvas__uget_screenCapture this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (AllBinaryGameCanvas__uget_baseGameStatistics this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_toString_0 (AllBinaryGameCanvas__uget_baseGameStatistics this))) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (AllBinaryGameCanvas__uget_baseGameStatistics this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (AllBinaryGameCanvas__uget_cheatProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllGameKeyInputListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_endGameThread_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_endGameThread_0 i64 -> i64
fn AllBinaryGameCanvas__m_endGameThread_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeListener_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GameLevelDisplayChangeEventListenersFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (AllBinaryGameCanvas__uget_gameAdStateFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_notPlayingAdState_0 (deref l_gameAdState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_createHighScore_1__pL i64 i64 -> i64
fn AllBinaryGameCanvas__m_createHighScore_1__pL (this p_score)
    returning i64
    let this = (jI this)
    let p_score = (jI p_score)
    local l_score : i64 = p_score
    local l_gameInfo : i64 = (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScore__new_4 0:i64 (jr_str "NONE") (GameInfo__new_5 (jm_getGameType_0 (deref l_gameInfo)) (jm_getGameMode_0 (deref l_gameInfo)) (jgetf_PLAYER_TYPE_ONE (PlayerTypesFactory__s_getInstance_0)) 0:i64 0:i64) (deref l_score))
# jsig AllBinaryGameCanvas__m_setHighScore_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_setHighScore_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean (this p_abeClientInformation p_name p_score p_autoSubmit p_isLast)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_name = (jI p_name)
    let p_score = (jI p_score)
    let p_autoSubmit = (jI p_autoSubmit)
    let p_isLast = (jI p_isLast)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_name : i64 = p_name
    local l_score : i64 = p_score
    local l_autoSubmit : i64 = p_autoSubmit
    local l_isLast : i64 = p_isLast
    (jm_setHighScore_6__hOOSLZZ (AllBinaryGameCanvas__uget_gameBehavior this) (deref l_abeClientInformation) this (deref l_name) (deref l_score) (deref l_autoSubmit) (deref l_isLast))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_setHighScore2_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryGameCanvas__m_setHighScore2_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean (this p_abeClientInformation p_name p_score p_autoSubmit p_isLast)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_name = (jI p_name)
    let p_score = (jI p_score)
    let p_autoSubmit = (jI p_autoSubmit)
    let p_isLast = (jI p_isLast)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_name : i64 = p_name
    local l_score : i64 = p_score
    local l_autoSubmit : i64 = p_autoSubmit
    local l_isLast : i64 = p_isLast
    local l_highScore : i64 = (jm_createHighScore_1__hL this (deref l_score))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textBox : i64 = (HighScoreTextBox__new_9 (AllBinaryGameCanvas__uget_highScoresFactoryInterface this) (AllBinaryGameCanvas__uget_highScoresHelper this) (deref l_abeClientInformation) (jm_getGameInfo_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getCustomCommandListener_0 this) (deref l_name) (deref l_highScore) (jm_getBackgroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)) (jm_getForegroundBasicColor_0 (AllBinaryGameCanvas__uget_gameLayerManager this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isLast))
        (jm_commandAction_2__hUO (jm_getCustomCommandListener_0 this) (jgetf_SET_MENU_DISPLAYABLE (GameCommandsFactory__s_getInstance_0)) (deref l_textBox))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (deref l_autoSubmit))
        (jm_runTask_1__hO__xSaveHighScoreRunnable (SecondaryThreadPool__s_getInstance_0) (SaveHighScoreRunnable__new_2 (deref l_isLast) (deref l_textBox)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryGameCanvas__m_getGameStateTimeHelper_0 i64 -> i64
fn AllBinaryGameCanvas__m_getGameStateTimeHelper_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameStateTimeHelper this)
# jsig AllBinaryGameCanvas__m_setInitialized_1__pZ i64 i64 -> i64
fn AllBinaryGameCanvas__m_setInitialized_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (AllBinaryGameCanvas__uset_initialized this (deref l_initialized))
    return 0:i64
# jsig AllBinaryGameCanvas__m_isInitialized_0 i64 -> i64
fn AllBinaryGameCanvas__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_initialized this)
# jsig AllBinaryGameCanvas__m_getSourceId_0 i64 -> i64
fn AllBinaryGameCanvas__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__sget_id)
# jsig AllBinaryGameCanvas__m_setProgressPaintable_1__pO__xPaintableInterface i64 i64 -> i64
fn AllBinaryGameCanvas__m_setProgressPaintable_1__pO__xPaintableInterface (this p_paintable)
    returning i64
    let this = (jI this)
    let p_paintable = (jI p_paintable)
    local l_paintable : i64 = p_paintable
    (AllBinaryGameCanvas__uset_progressPaintable this (deref l_paintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getStartIntermissionInterface_0 i64 -> i64
fn AllBinaryGameCanvas__m_getStartIntermissionInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_startIntermissionInterface this)
# jsig AllBinaryGameCanvas__m_getEndLevelIntermissionInterface_0 i64 -> i64
fn AllBinaryGameCanvas__m_getEndLevelIntermissionInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_endLevelIntermissionInterface this)
# jsig AllBinaryGameCanvas__m_setTouchPaintableP_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setTouchPaintableP_1__pO__xPaintable (this p_paintable)
    returning i64
    let this = (jI this)
    let p_paintable = (jI p_paintable)
    local l_paintable : i64 = p_paintable
    (AllBinaryGameCanvas__uset_touchPaintable this (deref l_paintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getTouchPaintableP_0 i64 -> i64
fn AllBinaryGameCanvas__m_getTouchPaintableP_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_touchPaintable this)
# jsig AllBinaryGameCanvas__m_setEndGamePaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setEndGamePaintable_1__pO__xPaintable (this p_endGamePaintable)
    returning i64
    let this = (jI this)
    let p_endGamePaintable = (jI p_endGamePaintable)
    local l_endGamePaintable : i64 = p_endGamePaintable
    (AllBinaryGameCanvas__uset_endGamePaintable this (deref l_endGamePaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getEndGamePaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getEndGamePaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_endGamePaintable this)
# jsig AllBinaryGameCanvas__m_setIntermissionPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setIntermissionPaintable_1__pO__xPaintable (this p_intermissionPaintable)
    returning i64
    let this = (jI this)
    let p_intermissionPaintable = (jI p_intermissionPaintable)
    local l_intermissionPaintable : i64 = p_intermissionPaintable
    (AllBinaryGameCanvas__uset_intermissionPaintable this (deref l_intermissionPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getIntermissionPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getIntermissionPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_intermissionPaintable this)
# jsig AllBinaryGameCanvas__m_getEndGameInfoP_0 i64 -> i64
fn AllBinaryGameCanvas__m_getEndGameInfoP_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_endGameInfo this)
# jsig AllBinaryGameCanvas__m_setHighScoresPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setHighScoresPaintable_1__pO__xPaintable (this p_highScoresPaintable)
    returning i64
    let this = (jI this)
    let p_highScoresPaintable = (jI p_highScoresPaintable)
    local l_highScoresPaintable : i64 = p_highScoresPaintable
    (AllBinaryGameCanvas__uset_highScoresPaintable this (deref l_highScoresPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getHighScoresPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getHighScoresPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_highScoresPaintable this)
# jsig AllBinaryGameCanvas__m_getRealHighScoresPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getRealHighScoresPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_realHighScoresPaintable this)
# jsig AllBinaryGameCanvas__m_clearPlayerGameInputList_0 i64 -> i64
fn AllBinaryGameCanvas__m_clearPlayerGameInputList_0 (this)
    returning i64
    let this = (jI this)
    local l_playerGameInput : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (AllBinaryGameCanvas__uget_localPlayerGameInputList this)) - 1:i64))
    local jfirst_N134719 : bool = true
    loop ()
        if (not (deref jfirst_N134719))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N134719 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_playerGameInput = (jm_get_1__hI (AllBinaryGameCanvas__uget_localPlayerGameInputList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeListener_1__hO__xPlayerGameInput (AllBinaryGameCanvas__uget_gameKeyEventHandler this) (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (AllBinaryGameCanvas__uget_localPlayerGameInputList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_addPlayerGameInput_1__pO__xPlayerGameInput i64 i64 -> i64
fn AllBinaryGameCanvas__m_addPlayerGameInput_1__pO__xPlayerGameInput (this p_playerGameInput)
    returning i64
    let this = (jI this)
    let p_playerGameInput = (jI p_playerGameInput)
    local l_playerGameInput : i64 = p_playerGameInput
    (jm_add_1__hO__xPlayerGameInput (AllBinaryGameCanvas__uget_localPlayerGameInputList this) (deref l_playerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor (this p_menuInputProcessor)
    returning i64
    let this = (jI this)
    let p_menuInputProcessor = (jI p_menuInputProcessor)
    local l_menuInputProcessor : i64 = p_menuInputProcessor
    (AllBinaryGameCanvas__uset_menuInputProcessor this (deref l_menuInputProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getMenuInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getMenuInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_menuInputProcessor this)
# jsig AllBinaryGameCanvas__m_getMenuForm_0 i64 -> i64
fn AllBinaryGameCanvas__m_getMenuForm_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_menuForm this)
# jsig AllBinaryGameCanvas__m_setMenuForm_1__pO__xScrollSelectionForm i64 i64 -> i64
fn AllBinaryGameCanvas__m_setMenuForm_1__pO__xScrollSelectionForm (this p_menuForm)
    returning i64
    let this = (jI this)
    let p_menuForm = (jI p_menuForm)
    local l_menuForm : i64 = p_menuForm
    (AllBinaryGameCanvas__uset_menuForm this (deref l_menuForm))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getStartLevel_0 i64 -> i64
fn AllBinaryGameCanvas__m_getStartLevel_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_startLevel this)
# jsig AllBinaryGameCanvas__m_setStartLevel_1__pI i64 i64 -> i64
fn AllBinaryGameCanvas__m_setStartLevel_1__pI (this p_startLevel)
    returning i64
    let this = (jI this)
    let p_startLevel = (jI p_startLevel)
    local l_startLevel : i64 = p_startLevel
    (AllBinaryGameCanvas__uset_startLevel this (deref l_startLevel))
    return 0:i64
# jsig AllBinaryGameCanvas__m_setTouchButtonsPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setTouchButtonsPaintable_1__pO__xPaintable (this p_touchButtonsPaintable)
    returning i64
    let this = (jI this)
    let p_touchButtonsPaintable = (jI p_touchButtonsPaintable)
    local l_touchButtonsPaintable : i64 = p_touchButtonsPaintable
    (AllBinaryGameCanvas__uset_touchButtonsPaintable this (deref l_touchButtonsPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getTouchButtonsPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getTouchButtonsPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_touchButtonsPaintable this)
# jsig AllBinaryGameCanvas__m_setGameInputProcessor_1__pO__xProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setGameInputProcessor_1__pO__xProcessor (this p_gameInputProcessor)
    returning i64
    let this = (jI this)
    let p_gameInputProcessor = (jI p_gameInputProcessor)
    local l_gameInputProcessor : i64 = p_gameInputProcessor
    (AllBinaryGameCanvas__uset_gameInputProcessor this (deref l_gameInputProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getGameInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getGameInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameInputProcessor this)
# jsig AllBinaryGameCanvas__m_setEndGameProcessor_1__pO__xProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setEndGameProcessor_1__pO__xProcessor (this p_endGameProcessor)
    returning i64
    let this = (jI this)
    let p_endGameProcessor = (jI p_endGameProcessor)
    local l_endGameProcessor : i64 = p_endGameProcessor
    (AllBinaryGameCanvas__uset_endGameProcessor this (deref l_endGameProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getEndGameProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getEndGameProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_endGameProcessor this)
# jsig AllBinaryGameCanvas__m_setEndGameStatePaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setEndGameStatePaintable_1__pO__xPaintable (this p_endGameStatePaintable)
    returning i64
    let this = (jI this)
    let p_endGameStatePaintable = (jI p_endGameStatePaintable)
    local l_endGameStatePaintable : i64 = p_endGameStatePaintable
    (AllBinaryGameCanvas__uset_endGameStatePaintable this (deref l_endGameStatePaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getEndGameStatePaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getEndGameStatePaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_endGameStatePaintable this)
# jsig AllBinaryGameCanvas__m_setNonBotPaintableP_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setNonBotPaintableP_1__pO__xPaintable (this p_nonBotPaintable)
    returning i64
    let this = (jI this)
    let p_nonBotPaintable = (jI p_nonBotPaintable)
    local l_nonBotPaintable : i64 = p_nonBotPaintable
    (AllBinaryGameCanvas__uset_nonBotPaintable this (deref l_nonBotPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getNonBotPaintableP_0 i64 -> i64
fn AllBinaryGameCanvas__m_getNonBotPaintableP_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_nonBotPaintable this)
# jsig AllBinaryGameCanvas__m_setStartIntermissionPaintable_1__pO__xInitUpdatePaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setStartIntermissionPaintable_1__pO__xInitUpdatePaintable (this p_startIntermissionPaintable)
    returning i64
    let this = (jI this)
    let p_startIntermissionPaintable = (jI p_startIntermissionPaintable)
    local l_startIntermissionPaintable : i64 = p_startIntermissionPaintable
    (AllBinaryGameCanvas__uset_startIntermissionPaintable this (deref l_startIntermissionPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getStartIntermissionPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getStartIntermissionPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_startIntermissionPaintable this)
# jsig AllBinaryGameCanvas__m_setMainStateProcessor_1__pO__xProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setMainStateProcessor_1__pO__xProcessor (this p_mainStateProcessor)
    returning i64
    let this = (jI this)
    let p_mainStateProcessor = (jI p_mainStateProcessor)
    local l_mainStateProcessor : i64 = p_mainStateProcessor
    (AllBinaryGameCanvas__uset_mainStateProcessor this (deref l_mainStateProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getMainStateProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getMainStateProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_mainStateProcessor this)
# jsig AllBinaryGameCanvas__m_setProcessGameProcessor_1__pO__xProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setProcessGameProcessor_1__pO__xProcessor (this p_processGameProcessor)
    returning i64
    let this = (jI this)
    let p_processGameProcessor = (jI p_processGameProcessor)
    local l_processGameProcessor : i64 = p_processGameProcessor
    (AllBinaryGameCanvas__uset_processGameProcessor this (deref l_processGameProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getProcessGameProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getProcessGameProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_processGameProcessor this)
# jsig AllBinaryGameCanvas__m_setOpenMenuPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setOpenMenuPaintable_1__pO__xPaintable (this p_openMenuPaintable)
    returning i64
    let this = (jI this)
    let p_openMenuPaintable = (jI p_openMenuPaintable)
    local l_openMenuPaintable : i64 = p_openMenuPaintable
    (AllBinaryGameCanvas__uset_openMenuPaintable this (deref l_openMenuPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getOpenMenuPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getOpenMenuPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_openMenuPaintable this)
# jsig AllBinaryGameCanvas__m_setPopupMenuInputProcessor_1__pO__xBasicMenuInputProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setPopupMenuInputProcessor_1__pO__xBasicMenuInputProcessor (this p_popupMenuInputProcessor)
    returning i64
    let this = (jI this)
    let p_popupMenuInputProcessor = (jI p_popupMenuInputProcessor)
    local l_popupMenuInputProcessor : i64 = p_popupMenuInputProcessor
    (AllBinaryGameCanvas__uset_popupMenuInputProcessor this (deref l_popupMenuInputProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getPopupMenuInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getPopupMenuInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_popupMenuInputProcessor this)
# jsig AllBinaryGameCanvas__m_getSensorGameUpdateProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getSensorGameUpdateProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_sensorGameUpdateProcessor this)
# jsig AllBinaryGameCanvas__m_getRawGameInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getRawGameInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_rawGameInputProcessor this)
# jsig AllBinaryGameCanvas__m_getRawInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getRawInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_rawInputProcessor this)
# jsig AllBinaryGameCanvas__m_setInputProcessor_1__pO__xInputProcessor i64 i64 -> i64
fn AllBinaryGameCanvas__m_setInputProcessor_1__pO__xInputProcessor (this p_inputProcessor)
    returning i64
    let this = (jI this)
    let p_inputProcessor = (jI p_inputProcessor)
    local l_inputProcessor : i64 = p_inputProcessor
    (AllBinaryGameCanvas__uset_inputProcessor this (deref l_inputProcessor))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getInputProcessor_0 i64 -> i64
fn AllBinaryGameCanvas__m_getInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_inputProcessor this)
# jsig AllBinaryGameCanvas__m_setMenuPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setMenuPaintable_1__pO__xPaintable (this p_menuPaintable)
    returning i64
    let this = (jI this)
    let p_menuPaintable = (jI p_menuPaintable)
    local l_menuPaintable : i64 = p_menuPaintable
    (AllBinaryGameCanvas__uset_menuPaintable this (deref l_menuPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getMenuPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getMenuPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_menuPaintable this)
# jsig AllBinaryGameCanvas__m_setFormPaintable_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setFormPaintable_1__pO__xPaintable (this p_formPaintable)
    returning i64
    let this = (jI this)
    let p_formPaintable = (jI p_formPaintable)
    local l_formPaintable : i64 = p_formPaintable
    (AllBinaryGameCanvas__uset_formPaintable this (deref l_formPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getFormPaintable_0 i64 -> i64
fn AllBinaryGameCanvas__m_getFormPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_formPaintable this)
# jsig AllBinaryGameCanvas__m_setGameSpecificPaintableP_1__pO__xPaintable i64 i64 -> i64
fn AllBinaryGameCanvas__m_setGameSpecificPaintableP_1__pO__xPaintable (this p_gameSpecificPaintable)
    returning i64
    let this = (jI this)
    let p_gameSpecificPaintable = (jI p_gameSpecificPaintable)
    local l_gameSpecificPaintable : i64 = p_gameSpecificPaintable
    (AllBinaryGameCanvas__uset_gameSpecificPaintable this (deref l_gameSpecificPaintable))
    return 0:i64
# jsig AllBinaryGameCanvas__m_getGameSpecificPaintableP_0 i64 -> i64
fn AllBinaryGameCanvas__m_getGameSpecificPaintableP_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__uget_gameSpecificPaintable this)
# jsig AllBinaryGameCanvas__m_isSingleThread_0 i64 -> i64
fn AllBinaryGameCanvas__m_isSingleThread_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0))) or (jt (SWTUtil__sget_isSWT))))
# jsig AllBinaryGameCanvas__m_isRunningInAnotherThread_0 i64 -> i64
fn AllBinaryGameCanvas__m_isRunningInAnotherThread_0 (this)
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
# jsig AllBinaryGameCanvas__m_getType_0 i64 -> i64
fn AllBinaryGameCanvas__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameCanvas__sget_TYPE)
# jsig AllBinaryGameCanvas__m_getTitle_0 i64 -> i64
fn AllBinaryGameCanvas__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (RunnableCanvas__m_getTitle_0 this)
# jsig AllBinaryGameCanvas__m_isPaused_0 i64 -> i64
fn AllBinaryGameCanvas__m_isPaused_0 (this)
    returning i64
    let this = (jI this)
    return (RunnableCanvas__m_isPaused_0 this)


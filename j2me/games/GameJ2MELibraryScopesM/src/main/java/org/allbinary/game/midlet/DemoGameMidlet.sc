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
# jclass DemoGameMidlet extends GameMidlet
global DemoGameMidlet__sinit = 0:i64
# jsig DemoGameMidlet__clinit -> i64
fn DemoGameMidlet__clinit ()
    returning i64
    if ((deref DemoGameMidlet__sinit) != 0:i64)
        return 0:i64
    DemoGameMidlet__sinit = 1:i64
    (GameMidlet__clinit)
    return 0:i64
# jsig DemoGameMidlet__initFields i64 -> i64
fn DemoGameMidlet__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameMidlet__init_1 i64 i64 -> i64
fn DemoGameMidlet__init_1 (this p_clientInformationFactory)
    returning i64
    let this = (jI this)
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    local l_clientInformationFactory : i64 = p_clientInformationFactory
    (GameMidlet__init_1 this (deref l_clientInformationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidlet__initFields this)
    return 0:i64
# jsig DemoGameMidlet__new_1 i64 -> i64
fn DemoGameMidlet__new_1 (p_clientInformationFactory)
    returning i64
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    (DemoGameMidlet__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameMidlet) (deref jsize_DemoGameMidlet))
    (DemoGameMidlet__init_1 (deref this) p_clientInformationFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameMidlet__m_isContinue_0 i64 -> i64
fn DemoGameMidlet__m_isContinue_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (jm_getStartStateHashtable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_hashtable) != 0:i64))) and (jt (jb ((jm_size_0 (deref l_hashtable)) > 0:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig DemoGameMidlet__m_getHighestLevel_0 i64 -> i64
fn DemoGameMidlet__m_getHighestLevel_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig DemoGameMidlet__m_createDemoGameCanvasRunnableInterface_0 i64 -> i64
fn DemoGameMidlet__m_createDemoGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoGameMidlet__uget_logUtil this) (jgetf_NOT_IMPLEMENTED (DemoGameMidlet__uget_commonStrings this)) this (jgetf_CREATE (DemoGameMidlet__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE)
# jsig DemoGameMidlet__m_createGameCanvasRunnable_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn DemoGameMidlet__m_createGameCanvasRunnable_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (DemoGameMidlet__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameMidlet__m_createGameCanvasRunnableInterface_0 i64 -> i64
fn DemoGameMidlet__m_createGameCanvasRunnableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (jm_createGameCanvasRunnable_1__hU this (jm_createGameLayerManager_0 this))
# jsig DemoGameMidlet__m_demoSetup_0 i64 -> i64
fn DemoGameMidlet__m_demoSetup_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameMidlet__m_postDemoSetup_0 i64 -> i64
fn DemoGameMidlet__m_postDemoSetup_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameMidlet__m_setDemo_0 i64 -> i64
fn DemoGameMidlet__m_setDemo_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (DemoGameMidlet__uget_logUtil this) (jgetf_START (DemoGameMidlet__uget_commonStrings this)) this (jr_str "setDemo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_runTask_1__hO__xDemoRunnable (PrimaryThreadPool__s_getInstance_0) (DemoRunnable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameMidlet__m_createGame_0 i64 -> i64
fn DemoGameMidlet__m_createGame_0 (this)
    returning i64
    let this = (jI this)
    local l_CREATE_GAME : i64 = (jr_str "createGame")
    (jm_putF_3__hSOS (DemoGameMidlet__uget_logUtil this) (jgetf_START (DemoGameMidlet__uget_commonStrings this)) this (deref l_CREATE_GAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getStartStateHashtable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStartStateHashtable_1__hU this (jgetf_NULL_TABLE (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_runTask_1__hO__xCreateGameRunnable (PrimaryThreadPool__s_getInstance_0) (CreateGameRunnable__new_2 this (deref l_hashtable)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DemoGameMidlet__uget_logUtil this) (jgetf_END (DemoGameMidlet__uget_commonStrings this)) this (deref l_CREATE_GAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameMidlet__m_isReady_0 i64 -> i64
fn DemoGameMidlet__m_isReady_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64


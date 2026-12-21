#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullGameCanvasRunnable extends Object implements GameCanvasRunnableInterface
# jfield NullGameCanvasRunnable gameStateFactory
global NullGameCanvasRunnable__sinit = 0:i64
global NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE = 0:i64
# jsig NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE -> i64
fn NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE ()
    returning i64
    (NullGameCanvasRunnable__clinit)
    return (deref NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE)
# jsig NullGameCanvasRunnable__sset_NULL_GAME_CANVAS_RUNNABLE i64 -> i64
fn NullGameCanvasRunnable__sset_NULL_GAME_CANVAS_RUNNABLE (v)
    returning i64
    let v = (jI v)
    (NullGameCanvasRunnable__clinit)
    NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE = v
    return v
# jsig NullGameCanvasRunnable__clinit -> i64
fn NullGameCanvasRunnable__clinit ()
    returning i64
    if ((deref NullGameCanvasRunnable__sinit) != 0:i64)
        return 0:i64
    NullGameCanvasRunnable__sinit = 1:i64
    (Object__clinit)
    NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE = (NullGameCanvasRunnable__new_0)
    return 0:i64
# jsig NullGameCanvasRunnable__initFields i64 -> i64
fn NullGameCanvasRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (NullGameCanvasRunnable__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvasRunnable__init_0 i64 -> i64
fn NullGameCanvasRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullGameCanvasRunnable__initFields this)
# jsig NullGameCanvasRunnable__new_0 -> i64
fn NullGameCanvasRunnable__new_0 ()
    returning i64
    (NullGameCanvasRunnable__clinit)
    local this : i64 = (jnew (deref jcid_NullGameCanvasRunnable) (deref jsize_NullGameCanvasRunnable))
    (NullGameCanvasRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullGameCanvasRunnable__m_getTitle_0 i64 -> i64
fn NullGameCanvasRunnable__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig NullGameCanvasRunnable__m_isInitialized_0 i64 -> i64
fn NullGameCanvasRunnable__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_isPaused_0 i64 -> i64
fn NullGameCanvasRunnable__m_isPaused_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_unPause_0 i64 -> i64
fn NullGameCanvasRunnable__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_pause_0 i64 -> i64
fn NullGameCanvasRunnable__m_pause_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_isHighScoreSubmitted_0 i64 -> i64
fn NullGameCanvasRunnable__m_isHighScoreSubmitted_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_setHighScoreSubmitted_1__pZ i64 i64 -> i64
fn NullGameCanvasRunnable__m_setHighScoreSubmitted_1__pZ (this p_highScoreSubmitted)
    returning i64
    let this = (jI this)
    let p_highScoreSubmitted = (jI p_highScoreSubmitted)
    local l_highScoreSubmitted : i64 = p_highScoreSubmitted
    return 0:i64
# jsig NullGameCanvasRunnable__m_processGameOver_0 i64 -> i64
fn NullGameCanvasRunnable__m_processGameOver_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_isGameOver_0 i64 -> i64
fn NullGameCanvasRunnable__m_isGameOver_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn NullGameCanvasRunnable__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    return 0:i64
# jsig NullGameCanvasRunnable__m_getCurrentStateHashtable_0 i64 -> i64
fn NullGameCanvasRunnable__m_getCurrentStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig NullGameCanvasRunnable__m_getLoadStateHashtable_0 i64 -> i64
fn NullGameCanvasRunnable__m_getLoadStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig NullGameCanvasRunnable__m_setLoadStateHashtable_1__pO__xABHashtable i64 i64 -> i64
fn NullGameCanvasRunnable__m_setLoadStateHashtable_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    return 0:i64
# jsig NullGameCanvasRunnable__m_getType_0 i64 -> i64
fn NullGameCanvasRunnable__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig NullGameCanvasRunnable__m_setGameState_1__pO__xGameState i64 i64 -> i64
fn NullGameCanvasRunnable__m_setGameState_1__pO__xGameState (this p_gameState)
    returning i64
    let this = (jI this)
    let p_gameState = (jI p_gameState)
    local l_gameState : i64 = p_gameState
    return 0:i64
# jsig NullGameCanvasRunnable__m_getGameState_0 i64 -> i64
fn NullGameCanvasRunnable__m_getGameState_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NO_GAME_STATE (NullGameCanvasRunnable__uget_gameStateFactory this))
# jsig NullGameCanvasRunnable__m_itemStateChanged_1__pO__xLcduiItem i64 i64 -> i64
fn NullGameCanvasRunnable__m_itemStateChanged_1__pO__xLcduiItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return 0:i64
# jsig NullGameCanvasRunnable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NullGameCanvasRunnable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig NullGameCanvasRunnable__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn NullGameCanvasRunnable__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig NullGameCanvasRunnable__m_isRunning_0 i64 -> i64
fn NullGameCanvasRunnable__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvasRunnable__m_setRunning_1__pZ i64 i64 -> i64
fn NullGameCanvasRunnable__m_setRunning_1__pZ (this p_isRunning)
    returning i64
    let this = (jI this)
    let p_isRunning = (jI p_isRunning)
    local l_isRunning : i64 = p_isRunning
    return 0:i64
# jsig NullGameCanvasRunnable__m_setThread_1__pO__xThread i64 i64 -> i64
fn NullGameCanvasRunnable__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig NullGameCanvasRunnable__m_run_0 i64 -> i64
fn NullGameCanvasRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


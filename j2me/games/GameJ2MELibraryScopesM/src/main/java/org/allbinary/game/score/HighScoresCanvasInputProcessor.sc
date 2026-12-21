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
# jpackage org.allbinary.game.score
# jclass HighScoresCanvasInputProcessor extends PlayerGameInput
# jfield HighScoresCanvasInputProcessor highScoresCanvas
global HighScoresCanvasInputProcessor__sinit = 0:i64
# jsig HighScoresCanvasInputProcessor__clinit -> i64
fn HighScoresCanvasInputProcessor__clinit ()
    returning i64
    if ((deref HighScoresCanvasInputProcessor__sinit) != 0:i64)
        return 0:i64
    HighScoresCanvasInputProcessor__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig HighScoresCanvasInputProcessor__initFields i64 -> i64
fn HighScoresCanvasInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScoresCanvasInputProcessor__init_1 i64 i64 -> i64
fn HighScoresCanvasInputProcessor__init_1 (this p_highScoresCanvas)
    returning i64
    let this = (jI this)
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    local l_highScoresCanvas : i64 = p_highScoresCanvas
    (PlayerGameInput__init_3 this (BasicArrayListD__new_0) (BasicArrayListD__new_0) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasInputProcessor__initFields this)
    (HighScoresCanvasInputProcessor__uset_highScoresCanvas this (deref l_highScoresCanvas))
    return 0:i64
# jsig HighScoresCanvasInputProcessor__new_1 i64 -> i64
fn HighScoresCanvasInputProcessor__new_1 (p_highScoresCanvas)
    returning i64
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    (HighScoresCanvasInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresCanvasInputProcessor) (deref jsize_HighScoresCanvasInputProcessor))
    (HighScoresCanvasInputProcessor__init_1 (deref this) p_highScoresCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresCanvasInputProcessor__m_open_0 i64 -> i64
fn HighScoresCanvasInputProcessor__m_open_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_close_0 i64 -> i64
fn HighScoresCanvasInputProcessor__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_onPressGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn HighScoresCanvasInputProcessor__m_onPressGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (PlayerGameInput__m_onPressGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn HighScoresCanvasInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (PlayerGameInput__m_onDownGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn HighScoresCanvasInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (PlayerGameInput__m_onUpGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HighScoresCanvasInputProcessor__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig HighScoresCanvasInputProcessor__m_getHighScoresCanvas_0 i64 -> i64
fn HighScoresCanvasInputProcessor__m_getHighScoresCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresCanvasInputProcessor__uget_highScoresCanvas this)


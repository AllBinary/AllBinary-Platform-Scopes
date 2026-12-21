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
# jpackage org.allbinary.game.input
# jclass ScrollMapUpGameInputProcessor extends ScrollMapGameInputProcessor
global ScrollMapUpGameInputProcessor__sinit = 0:i64
# jsig ScrollMapUpGameInputProcessor__clinit -> i64
fn ScrollMapUpGameInputProcessor__clinit ()
    returning i64
    if ((deref ScrollMapUpGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    ScrollMapUpGameInputProcessor__sinit = 1:i64
    (ScrollMapGameInputProcessor__clinit)
    return 0:i64
# jsig ScrollMapUpGameInputProcessor__initFields i64 -> i64
fn ScrollMapUpGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollMapUpGameInputProcessor__init_1 i64 i64 -> i64
fn ScrollMapUpGameInputProcessor__init_1 (this p_scrollMapPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_scrollMapPlayerGameInput = (jI p_scrollMapPlayerGameInput)
    local l_scrollMapPlayerGameInput : i64 = p_scrollMapPlayerGameInput
    (ScrollMapGameInputProcessor__init_1 this (deref l_scrollMapPlayerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapUpGameInputProcessor__initFields this)
    return 0:i64
# jsig ScrollMapUpGameInputProcessor__new_1 i64 -> i64
fn ScrollMapUpGameInputProcessor__new_1 (p_scrollMapPlayerGameInput)
    returning i64
    let p_scrollMapPlayerGameInput = (jI p_scrollMapPlayerGameInput)
    (ScrollMapUpGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ScrollMapUpGameInputProcessor) (deref jsize_ScrollMapUpGameInputProcessor))
    (ScrollMapUpGameInputProcessor__init_1 (deref this) p_scrollMapPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollMapUpGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn ScrollMapUpGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_up_0 (ScrollMapUpGameInputProcessor__uget_scrollMapPlayerGameInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


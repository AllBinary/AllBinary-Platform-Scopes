#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass RTSPlayerLeftGameInputProcessor extends RTSPlayerGameInputProcessor
global RTSPlayerLeftGameInputProcessor__sinit = 0:i64
# jsig RTSPlayerLeftGameInputProcessor__clinit -> i64
fn RTSPlayerLeftGameInputProcessor__clinit ()
    returning i64
    if ((deref RTSPlayerLeftGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    RTSPlayerLeftGameInputProcessor__sinit = 1:i64
    (RTSPlayerGameInputProcessor__clinit)
    return 0:i64
# jsig RTSPlayerLeftGameInputProcessor__initFields i64 -> i64
fn RTSPlayerLeftGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSPlayerLeftGameInputProcessor__init_1 i64 i64 -> i64
fn RTSPlayerLeftGameInputProcessor__init_1 (this p_rtsPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_rtsPlayerGameInput = (jI p_rtsPlayerGameInput)
    local l_rtsPlayerGameInput : i64 = p_rtsPlayerGameInput
    (RTSPlayerGameInputProcessor__init_1 this (deref l_rtsPlayerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerLeftGameInputProcessor__initFields this)
    return 0:i64
# jsig RTSPlayerLeftGameInputProcessor__new_1 i64 -> i64
fn RTSPlayerLeftGameInputProcessor__new_1 (p_rtsPlayerGameInput)
    returning i64
    let p_rtsPlayerGameInput = (jI p_rtsPlayerGameInput)
    (RTSPlayerLeftGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_RTSPlayerLeftGameInputProcessor) (deref jsize_RTSPlayerLeftGameInputProcessor))
    (RTSPlayerLeftGameInputProcessor__init_1 (deref this) p_rtsPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSPlayerLeftGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn RTSPlayerLeftGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_left_0 (RTSPlayerLeftGameInputProcessor__uget_rtsPlayerGameInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


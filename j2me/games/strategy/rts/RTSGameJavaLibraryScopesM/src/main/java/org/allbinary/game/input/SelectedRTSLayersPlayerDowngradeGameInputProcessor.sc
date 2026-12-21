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
# jclass SelectedRTSLayersPlayerDowngradeGameInputProcessor extends SelectedRTSLayersPlayerGameInputProcessor
global SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit = 0:i64
# jsig SelectedRTSLayersPlayerDowngradeGameInputProcessor__clinit -> i64
fn SelectedRTSLayersPlayerDowngradeGameInputProcessor__clinit ()
    returning i64
    if ((deref SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SelectedRTSLayersPlayerDowngradeGameInputProcessor__sinit = 1:i64
    (SelectedRTSLayersPlayerGameInputProcessor__clinit)
    return 0:i64
# jsig SelectedRTSLayersPlayerDowngradeGameInputProcessor__initFields i64 -> i64
fn SelectedRTSLayersPlayerDowngradeGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectedRTSLayersPlayerDowngradeGameInputProcessor__init_1 i64 i64 -> i64
fn SelectedRTSLayersPlayerDowngradeGameInputProcessor__init_1 (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    (SelectedRTSLayersPlayerGameInputProcessor__init_1 this (deref l_selectedRTSLayersPlayerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerDowngradeGameInputProcessor__initFields this)
    return 0:i64
# jsig SelectedRTSLayersPlayerDowngradeGameInputProcessor__new_1 i64 -> i64
fn SelectedRTSLayersPlayerDowngradeGameInputProcessor__new_1 (p_selectedRTSLayersPlayerGameInput)
    returning i64
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    (SelectedRTSLayersPlayerDowngradeGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SelectedRTSLayersPlayerDowngradeGameInputProcessor) (deref jsize_SelectedRTSLayersPlayerDowngradeGameInputProcessor))
    (SelectedRTSLayersPlayerDowngradeGameInputProcessor__init_1 (deref this) p_selectedRTSLayersPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectedRTSLayersPlayerDowngradeGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn SelectedRTSLayersPlayerDowngradeGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_downgrade_0 (SelectedRTSLayersPlayerDowngradeGameInputProcessor__uget_selectedRTSLayersPlayerGameInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


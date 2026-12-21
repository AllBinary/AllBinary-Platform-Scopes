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
# jclass SelectedRTSLayersPlayerUpgradeGameInputProcessor extends SelectedRTSLayersPlayerGameInputProcessor
global SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit = 0:i64
# jsig SelectedRTSLayersPlayerUpgradeGameInputProcessor__clinit -> i64
fn SelectedRTSLayersPlayerUpgradeGameInputProcessor__clinit ()
    returning i64
    if ((deref SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit = 1:i64
    (SelectedRTSLayersPlayerGameInputProcessor__clinit)
    return 0:i64
# jsig SelectedRTSLayersPlayerUpgradeGameInputProcessor__initFields i64 -> i64
fn SelectedRTSLayersPlayerUpgradeGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectedRTSLayersPlayerUpgradeGameInputProcessor__init_1 i64 i64 -> i64
fn SelectedRTSLayersPlayerUpgradeGameInputProcessor__init_1 (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    (SelectedRTSLayersPlayerGameInputProcessor__init_1 this (deref l_selectedRTSLayersPlayerGameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerUpgradeGameInputProcessor__initFields this)
    return 0:i64
# jsig SelectedRTSLayersPlayerUpgradeGameInputProcessor__new_1 i64 -> i64
fn SelectedRTSLayersPlayerUpgradeGameInputProcessor__new_1 (p_selectedRTSLayersPlayerGameInput)
    returning i64
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    (SelectedRTSLayersPlayerUpgradeGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SelectedRTSLayersPlayerUpgradeGameInputProcessor) (deref jsize_SelectedRTSLayersPlayerUpgradeGameInputProcessor))
    (SelectedRTSLayersPlayerUpgradeGameInputProcessor__init_1 (deref this) p_selectedRTSLayersPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectedRTSLayersPlayerUpgradeGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn SelectedRTSLayersPlayerUpgradeGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_upgrade_0 (SelectedRTSLayersPlayerUpgradeGameInputProcessor__uget_selectedRTSLayersPlayerGameInput this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


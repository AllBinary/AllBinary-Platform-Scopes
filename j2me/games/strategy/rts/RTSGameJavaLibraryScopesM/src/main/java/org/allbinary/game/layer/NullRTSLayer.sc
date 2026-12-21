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
# jpackage org.allbinary.game.layer
# jclass NullRTSLayer extends NullPathFindingLayer implements RTSPlayerLayerInterface
global NullRTSLayer__sinit = 0:i64
global NullRTSLayer__sv_NULL_RTS_LAYER = 0:i64
# jsig NullRTSLayer__sget_NULL_RTS_LAYER -> i64
fn NullRTSLayer__sget_NULL_RTS_LAYER ()
    returning i64
    (NullRTSLayer__clinit)
    return (deref NullRTSLayer__sv_NULL_RTS_LAYER)
# jsig NullRTSLayer__sset_NULL_RTS_LAYER i64 -> i64
fn NullRTSLayer__sset_NULL_RTS_LAYER (v)
    returning i64
    let v = (jI v)
    (NullRTSLayer__clinit)
    NullRTSLayer__sv_NULL_RTS_LAYER = v
    return v
# jsig NullRTSLayer__clinit -> i64
fn NullRTSLayer__clinit ()
    returning i64
    if ((deref NullRTSLayer__sinit) != 0:i64)
        return 0:i64
    NullRTSLayer__sinit = 1:i64
    (NullPathFindingLayer__clinit)
    NullRTSLayer__sv_NULL_RTS_LAYER = (NullRTSLayer__new_0)
    return 0:i64
# jsig NullRTSLayer__initFields i64 -> i64
fn NullRTSLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRTSLayer__init_0 i64 -> i64
fn NullRTSLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (NullPathFindingLayer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRTSLayer__initFields this)
# jsig NullRTSLayer__new_0 -> i64
fn NullRTSLayer__new_0 ()
    returning i64
    (NullRTSLayer__clinit)
    local this : i64 = (jnew (deref jcid_NullRTSLayer) (deref jsize_NullRTSLayer))
    (NullRTSLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRTSLayer__m_getName_0 i64 -> i64
fn NullRTSLayer__m_getName_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NullRTSLayer__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_initInputProcessors_0 i64 -> i64
fn NullRTSLayer__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getGameNotificationHud_0 i64 -> i64
fn NullRTSLayer__m_getGameNotificationHud_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getCurrentScrollSelectionForm_0 i64 -> i64
fn NullRTSLayer__m_getCurrentScrollSelectionForm_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_setCurrentScrollSelectionForm_1__pO__xScrollSelectionForm i64 i64 -> i64
fn NullRTSLayer__m_setCurrentScrollSelectionForm_1__pO__xScrollSelectionForm (this p_currentScrollSelectionForm)
    returning i64
    let this = (jI this)
    let p_currentScrollSelectionForm = (jI p_currentScrollSelectionForm)
    local l_currentScrollSelectionForm : i64 = p_currentScrollSelectionForm
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getBuildingScrollSelectionForm_0 i64 -> i64
fn NullRTSLayer__m_getBuildingScrollSelectionForm_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getPlayerGameInput_0 i64 -> i64
fn NullRTSLayer__m_getPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn NullRTSLayer__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_onDestroyed_1__pO__xDestroyedEvent i64 i64 -> i64
fn NullRTSLayer__m_onDestroyed_1__pO__xDestroyedEvent (this p_destroyedEvent)
    returning i64
    let this = (jI this)
    let p_destroyedEvent = (jI p_destroyedEvent)
    local l_destroyedEvent : i64 = p_destroyedEvent
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NullRTSLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getCapital_0 i64 -> i64
fn NullRTSLayer__m_getCapital_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getRTSFormInput_0 i64 -> i64
fn NullRTSLayer__m_getRTSFormInput_0 (this)
    returning i64
    let this = (jI this)
    return (NullRTSFormInputFactory__s_getInstance_0)
# jsig NullRTSLayer__m_add_1__pO__xSound i64 i64 -> i64
fn NullRTSLayer__m_add_1__pO__xSound (this p_sound)
    returning i64
    let this = (jI this)
    let p_sound = (jI p_sound)
    local l_sound : i64 = p_sound
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_getPlayerOwnedRTSLayers_0 i64 -> i64
fn NullRTSLayer__m_getPlayerOwnedRTSLayers_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRTSLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 i64 -> i64
fn NullRTSLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass GameInputProcessor extends Object
global GameInputProcessor__sinit = 0:i64
global GameInputProcessor__sv_instance = 0:i64
# jsig GameInputProcessor__sget_instance -> i64
fn GameInputProcessor__sget_instance ()
    returning i64
    (GameInputProcessor__clinit)
    return (deref GameInputProcessor__sv_instance)
# jsig GameInputProcessor__sset_instance i64 -> i64
fn GameInputProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputProcessor__clinit)
    GameInputProcessor__sv_instance = v
    return v
# jsig GameInputProcessor__clinit -> i64
fn GameInputProcessor__clinit ()
    returning i64
    if ((deref GameInputProcessor__sinit) != 0:i64)
        return 0:i64
    GameInputProcessor__sinit = 1:i64
    (Object__clinit)
    GameInputProcessor__sv_instance = (GameInputProcessor__new_0)
    return 0:i64
# jsig GameInputProcessor__initFields i64 -> i64
fn GameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputProcessor__s_getInstance_0 -> i64
fn GameInputProcessor__s_getInstance_0 ()
    returning i64
    (GameInputProcessor__clinit)
    return (GameInputProcessor__sget_instance)
# jsig GameInputProcessor__init_0 i64 -> i64
fn GameInputProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessor__initFields this)
    return 0:i64
# jsig GameInputProcessor__new_0 -> i64
fn GameInputProcessor__new_0 ()
    returning i64
    (GameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_GameInputProcessor) (deref jsize_GameInputProcessor))
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn GameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig GameInputProcessor__m_processReleasedEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn GameInputProcessor__m_processReleasedEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig GameInputProcessor__m_processAnalog_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int i64 i64 i64 i64 -> i64
fn GameInputProcessor__m_processAnalog_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int (this p_allbinaryLayerManager p_gameKeyEvent p_analogValue)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    let p_analogValue = (jI p_analogValue)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    local l_analogValue : i64 = p_analogValue
    return 0:i64
# jsig GameInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_Integer i64 i64 i64 -> i64
fn GameInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_Integer (this p_allbinaryLayerManager p_keyAsInteger)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_keyAsInteger = (jI p_keyAsInteger)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_keyAsInteger : i64 = p_keyAsInteger
    return 0:i64
# jsig GameInputProcessor__m_processReleased_2__pOO__xAllBinaryLayerManager_Integer i64 i64 i64 -> i64
fn GameInputProcessor__m_processReleased_2__pOO__xAllBinaryLayerManager_Integer (this p_allbinaryLayerManager p_keyAsInteger)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_keyAsInteger = (jI p_keyAsInteger)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_keyAsInteger : i64 = p_keyAsInteger
    return 0:i64


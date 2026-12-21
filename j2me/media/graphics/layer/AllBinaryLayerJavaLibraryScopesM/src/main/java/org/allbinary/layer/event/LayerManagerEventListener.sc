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
# jpackage org.allbinary.layer.event
# jclass LayerManagerEventListener extends Object implements LayerManagerEventListenerInterface
global LayerManagerEventListener__sinit = 0:i64
# jsig LayerManagerEventListener__clinit -> i64
fn LayerManagerEventListener__clinit ()
    returning i64
    if ((deref LayerManagerEventListener__sinit) != 0:i64)
        return 0:i64
    LayerManagerEventListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerManagerEventListener__initFields i64 -> i64
fn LayerManagerEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerManagerEventListener__init_0 i64 -> i64
fn LayerManagerEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerManagerEventListener__initFields this)
# jsig LayerManagerEventListener__new_0 -> i64
fn LayerManagerEventListener__new_0 ()
    returning i64
    (LayerManagerEventListener__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerEventListener) (deref jsize_LayerManagerEventListener))
    (LayerManagerEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn LayerManagerEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64
# jsig LayerManagerEventListener__m_onCreateLayerManagerEvent_1__pO__xLayerManagerEvent i64 i64 -> i64
fn LayerManagerEventListener__m_onCreateLayerManagerEvent_1__pO__xLayerManagerEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    return 0:i64
# jsig LayerManagerEventListener__m_onDeleteLayerManagerEvent_1__pO__xLayerManagerEvent i64 i64 -> i64
fn LayerManagerEventListener__m_onDeleteLayerManagerEvent_1__pO__xLayerManagerEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    return 0:i64


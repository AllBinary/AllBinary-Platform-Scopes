#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer.building.event
# jclass LocalPlayerBuildingEventHandler extends BasicEventHandler
global LocalPlayerBuildingEventHandler__sinit = 0:i64
global LocalPlayerBuildingEventHandler__sv_eventHandler = 0:i64
# jsig LocalPlayerBuildingEventHandler__sget_eventHandler -> i64
fn LocalPlayerBuildingEventHandler__sget_eventHandler ()
    returning i64
    (LocalPlayerBuildingEventHandler__clinit)
    return (deref LocalPlayerBuildingEventHandler__sv_eventHandler)
# jsig LocalPlayerBuildingEventHandler__sset_eventHandler i64 -> i64
fn LocalPlayerBuildingEventHandler__sset_eventHandler (v)
    returning i64
    let v = (jI v)
    (LocalPlayerBuildingEventHandler__clinit)
    LocalPlayerBuildingEventHandler__sv_eventHandler = v
    return v
# jsig LocalPlayerBuildingEventHandler__clinit -> i64
fn LocalPlayerBuildingEventHandler__clinit ()
    returning i64
    if ((deref LocalPlayerBuildingEventHandler__sinit) != 0:i64)
        return 0:i64
    LocalPlayerBuildingEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    LocalPlayerBuildingEventHandler__sv_eventHandler = (LocalPlayerBuildingEventHandler__new_0)
    return 0:i64
# jsig LocalPlayerBuildingEventHandler__initFields i64 -> i64
fn LocalPlayerBuildingEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LocalPlayerBuildingEventHandler__init_0 i64 -> i64
fn LocalPlayerBuildingEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerBuildingEventHandler__initFields this)
    return 0:i64
# jsig LocalPlayerBuildingEventHandler__new_0 -> i64
fn LocalPlayerBuildingEventHandler__new_0 ()
    returning i64
    (LocalPlayerBuildingEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_LocalPlayerBuildingEventHandler) (deref jsize_LocalPlayerBuildingEventHandler))
    (LocalPlayerBuildingEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LocalPlayerBuildingEventHandler__s_getInstance_0 -> i64
fn LocalPlayerBuildingEventHandler__s_getInstance_0 ()
    returning i64
    (LocalPlayerBuildingEventHandler__clinit)
    return (LocalPlayerBuildingEventHandler__sget_eventHandler)
# jsig LocalPlayerBuildingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn LocalPlayerBuildingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_buildingEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onBuildingEvent_1__hO__xRTSLayerEvent (deref l_buildingEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


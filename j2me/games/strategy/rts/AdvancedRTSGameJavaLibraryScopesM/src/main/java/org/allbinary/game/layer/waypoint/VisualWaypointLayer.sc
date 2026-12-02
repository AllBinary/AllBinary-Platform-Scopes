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
# jpackage org.allbinary.game.layer.waypoint
# jclass VisualWaypointLayer extends WaypointLayer
global VisualWaypointLayer__sinit = 0:i64
# jsig VisualWaypointLayer__clinit -> i64
fn VisualWaypointLayer__clinit ()
    returning i64
    if ((deref VisualWaypointLayer__sinit) != 0:i64)
        return 0:i64
    VisualWaypointLayer__sinit = 1:i64
    (WaypointLayer__clinit)
    return 0:i64
# jsig VisualWaypointLayer__initFields i64 -> i64
fn VisualWaypointLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VisualWaypointLayer__init_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn VisualWaypointLayer__init_10 (this p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_parentLayer : i64 = p_parentLayer
    local l_groupInterface : i64 = p_groupInterface
    local l_rootName : i64 = p_rootName
    local l_name : i64 = p_name
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    local l_proceduralAnimationInterfaceFactoryInterface : i64 = p_proceduralAnimationInterfaceFactoryInterface
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (WaypointLayer__init_10 this (deref l_remoteInfo) (deref l_parentLayer) (deref l_groupInterface) (deref l_rootName) (deref l_name) (deref l_animationInterfaceFactoryInterface) (deref l_proceduralAnimationInterfaceFactoryInterface) (deref l_rectangle) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VisualWaypointLayer__initFields this)
    return 0:i64
# jsig VisualWaypointLayer__new_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn VisualWaypointLayer__new_10 (p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (VisualWaypointLayer__clinit)
    local this : i64 = (jnew (deref jcid_VisualWaypointLayer) (deref jsize_VisualWaypointLayer))
    (VisualWaypointLayer__init_10 (deref this) p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VisualWaypointLayer__m_createHudPaintable_0 i64 -> i64
fn VisualWaypointLayer__m_createHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayerHudPaintable : i64 = (WaypointInfoHudPaintableSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (deref l_rtsLayerHudPaintable) (jm_getForegroundBasicColor_0 (VisualWaypointLayer__uget_allBinaryGameLayerManagerP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRtsLayer_1__hO (deref l_rtsLayerHudPaintable) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rtsLayerHudPaintable)
# jsig VisualWaypointLayer__m_getHudPaintable_0 i64 -> i64
fn VisualWaypointLayer__m_getHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayerHudPaintable : i64 = (WaypointInfoHudPaintableSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rtsLayerHudPaintable)


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.waypoint
# jclass WorkWaypoint extends Waypoint
global WorkWaypoint__sinit = 0:i64
global WorkWaypoint__sv_ID = 0:i64
# jsig WorkWaypoint__sget_ID -> i64
fn WorkWaypoint__sget_ID ()
    returning i64
    (WorkWaypoint__clinit)
    return (deref WorkWaypoint__sv_ID)
# jsig WorkWaypoint__sset_ID i64 -> i64
fn WorkWaypoint__sset_ID (v)
    returning i64
    let v = (jI v)
    (WorkWaypoint__clinit)
    WorkWaypoint__sv_ID = v
    return v
# jsig WorkWaypoint__clinit -> i64
fn WorkWaypoint__clinit ()
    returning i64
    if ((deref WorkWaypoint__sinit) != 0:i64)
        return 0:i64
    WorkWaypoint__sinit = 1:i64
    (Waypoint__clinit)
    WorkWaypoint__sv_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 25:i64)
    return 0:i64
# jsig WorkWaypoint__initFields i64 -> i64
fn WorkWaypoint__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkWaypoint__init_1 i64 i64 -> i64
fn WorkWaypoint__init_1 (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    (Waypoint__init_2 this (deref l_ownerLayer) (WorkSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkWaypoint__initFields this)
    return 0:i64
# jsig WorkWaypoint__new_1 i64 -> i64
fn WorkWaypoint__new_1 (p_ownerLayer)
    returning i64
    let p_ownerLayer = (jI p_ownerLayer)
    (WorkWaypoint__clinit)
    local this : i64 = (jnew (deref jcid_WorkWaypoint) (deref jsize_WorkWaypoint))
    (WorkWaypoint__init_1 (deref this) p_ownerLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkWaypoint__m_visit_1__pO__xUnitLayer i64 i64 -> i64
fn WorkWaypoint__m_visit_1__pO__xUnitLayer (this p_unitLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    local l_unitLayer : i64 = p_unitLayer
    if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_unitLayer)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (WorkWaypoint__uget_ownerLayer this)) 0:i64))))
        return 0:i64
    local l_size : i64 = (jm_size_0 (jm_getConnectedWaypointList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (jm_getGeographicMapCellPositionArea_0 (WorkWaypoint__uget_ownerLayer this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_outOfResources : i64 = 1:i64
        local l_geologicalGeographicMapCellPosition : i64 = 0:i64
        local l_geologicalResource : i64 = 0:i64
        local l_index : i64 = (jm_size_0 (deref l_occupyList))
        local jfirst_N79352 : bool = true
        loop ()
            jfirst_N79352 = false
            if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
                break;
            l_geologicalGeographicMapCellPosition = (jm_get_1__hI (deref l_occupyList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_geologicalResource = (jm_getGeologicalResource_0 (deref l_geologicalGeographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getTotal_0 (deref l_geologicalResource)) >= 1:i64)))
                l_outOfResources = 0:i64
                local l_maxResourceLoad : i64 = (jm_getMaxResourceLoad_0 (deref l_unitLayer))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeAt_1 (deref l_geologicalResource) (deref l_maxResourceLoad))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setLoad_1__hI (deref l_unitLayer) (deref l_maxResourceLoad))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_waypointInfoHudPaintable : i64 = (jm_getHudPaintable_0 (WorkWaypoint__uget_ownerLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((WorkWaypoint__uget_ownerLayer this) == (jm_getRtsLayer_0 (deref l_waypointInfoHudPaintable)))))
            (jm_updateSelectionInfo_0 (deref l_waypointInfoHudPaintable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jnot (deref l_outOfResources)))
            local l_unitWaypointBehavior : i64 = (jm_getWaypointBehavior_0 (deref l_unitLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_rtsLayer : i64 = 0:i64
            loop ()
                if (jt (jb ((jm_size_0 (jm_getConnectedWaypointList_0 this)) > 0:i64)))
                    l_rtsLayer = (jm_get_1__hI (jm_getConnectedWaypointList_0 this) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_isDestroyed_0 (deref l_rtsLayer)))
                        (jm_remove_1__hO__xRTSLayer (jm_getConnectedWaypointList_0 this) (deref l_rtsLayer))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jm_insertWaypoint_2__hIO__xint_RTSLayer (deref l_unitWaypointBehavior) 0:i64 (deref l_rtsLayer))
                        if ((deref jexc) != 0:i64)
                            break;
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig WorkWaypoint__m_getType_0 i64 -> i64
fn WorkWaypoint__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return 2:i64


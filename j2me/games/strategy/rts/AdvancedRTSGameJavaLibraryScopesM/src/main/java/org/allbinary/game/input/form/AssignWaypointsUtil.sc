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
# jpackage org.allbinary.game.input.form
# jclass AssignWaypointsUtil extends Object
# jfield AssignWaypointsUtil logUtil WAYPOINT_EVENT
global AssignWaypointsUtil__sinit = 0:i64
global AssignWaypointsUtil__sv_instance = 0:i64
# jsig AssignWaypointsUtil__sget_instance -> i64
fn AssignWaypointsUtil__sget_instance ()
    returning i64
    (AssignWaypointsUtil__clinit)
    return (deref AssignWaypointsUtil__sv_instance)
# jsig AssignWaypointsUtil__sset_instance i64 -> i64
fn AssignWaypointsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AssignWaypointsUtil__clinit)
    AssignWaypointsUtil__sv_instance = v
    return v
# jsig AssignWaypointsUtil__clinit -> i64
fn AssignWaypointsUtil__clinit ()
    returning i64
    if ((deref AssignWaypointsUtil__sinit) != 0:i64)
        return 0:i64
    AssignWaypointsUtil__sinit = 1:i64
    (Object__clinit)
    AssignWaypointsUtil__sv_instance = (AssignWaypointsUtil__new_0)
    return 0:i64
# jsig AssignWaypointsUtil__initFields i64 -> i64
fn AssignWaypointsUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AssignWaypointsUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AssignWaypointsUtil__uset_WAYPOINT_EVENT this (RTSLayerEvent__new_1 (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AssignWaypointsUtil__init_0 i64 -> i64
fn AssignWaypointsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AssignWaypointsUtil__initFields this)
# jsig AssignWaypointsUtil__new_0 -> i64
fn AssignWaypointsUtil__new_0 ()
    returning i64
    (AssignWaypointsUtil__clinit)
    local this : i64 = (jnew (deref jcid_AssignWaypointsUtil) (deref jsize_AssignWaypointsUtil))
    (AssignWaypointsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AssignWaypointsUtil__s_getInstance_0 -> i64
fn AssignWaypointsUtil__s_getInstance_0 ()
    returning i64
    (AssignWaypointsUtil__clinit)
    return (AssignWaypointsUtil__sget_instance)
# jsig AssignWaypointsUtil__m_set_2__pOO__xUnitLayer_AdvancedRTSGameLayer i64 i64 i64 -> i64
fn AssignWaypointsUtil__m_set_2__pOO__xUnitLayer_AdvancedRTSGameLayer (this p_unitLayer p_ownerAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    let p_ownerAdvancedRTSGameLayer = (jI p_ownerAdvancedRTSGameLayer)
    local l_unitLayer : i64 = p_unitLayer
    local l_ownerAdvancedRTSGameLayer : i64 = p_ownerAdvancedRTSGameLayer
    loop ()
        local l_list : i64 = (jm_getOwnedWaypointList_0 (jm_getWaypointBehavior_0 (deref l_ownerAdvancedRTSGameLayer)))
        if ((deref jexc) != 0:i64)
            break;
        local l_unitWaypointBehavior : i64 = (jm_getWaypointBehavior_0 (deref l_unitLayer))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
        local jfirst_N79164 : bool = true
        loop ()
            if (not (deref jfirst_N79164))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N79164 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            local l_ownedWaypointLayer : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setRtsLayer_1__hO__xRTSLayer (AssignWaypointsUtil__uget_WAYPOINT_EVENT this) (deref l_ownedWaypointLayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onWaypointEvent_1__hO (deref l_unitWaypointBehavior) (AssignWaypointsUtil__uget_WAYPOINT_EVENT this))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_waypointLayer : i64 = (jm_getWaypointLayer_0 (PrimaryWaypointHelper__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_waypointLayer) != (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))))
            (jm_setRtsLayer_1__hO__xPathFindingLayerInterface (AssignWaypointsUtil__uget_WAYPOINT_EVENT this) (deref l_waypointLayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onWaypointEvent_1__hO (deref l_unitWaypointBehavior) (AssignWaypointsUtil__uget_WAYPOINT_EVENT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (AssignWaypointsUtil__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "set") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.layer.building
# jclass SimulatedBuildingPropertiesFactory extends BuildingPropertiesFactory
global SimulatedBuildingPropertiesFactory__sinit = 0:i64
global SimulatedBuildingPropertiesFactory__sv_instanceC = 0:i64
# jsig SimulatedBuildingPropertiesFactory__sget_instanceC -> i64
fn SimulatedBuildingPropertiesFactory__sget_instanceC ()
    returning i64
    (SimulatedBuildingPropertiesFactory__clinit)
    return (deref SimulatedBuildingPropertiesFactory__sv_instanceC)
# jsig SimulatedBuildingPropertiesFactory__sset_instanceC i64 -> i64
fn SimulatedBuildingPropertiesFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (SimulatedBuildingPropertiesFactory__clinit)
    SimulatedBuildingPropertiesFactory__sv_instanceC = v
    return v
# jsig SimulatedBuildingPropertiesFactory__clinit -> i64
fn SimulatedBuildingPropertiesFactory__clinit ()
    returning i64
    if ((deref SimulatedBuildingPropertiesFactory__sinit) != 0:i64)
        return 0:i64
    SimulatedBuildingPropertiesFactory__sinit = 1:i64
    (BuildingPropertiesFactory__clinit)
    SimulatedBuildingPropertiesFactory__sv_instanceC = (SimulatedBuildingPropertiesFactory__new_0)
    return 0:i64
# jsig SimulatedBuildingPropertiesFactory__initFields i64 -> i64
fn SimulatedBuildingPropertiesFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimulatedBuildingPropertiesFactory__init_0 i64 -> i64
fn SimulatedBuildingPropertiesFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BuildingPropertiesFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimulatedBuildingPropertiesFactory__initFields this)
# jsig SimulatedBuildingPropertiesFactory__new_0 -> i64
fn SimulatedBuildingPropertiesFactory__new_0 ()
    returning i64
    (SimulatedBuildingPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_SimulatedBuildingPropertiesFactory) (deref jsize_SimulatedBuildingPropertiesFactory))
    (SimulatedBuildingPropertiesFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimulatedBuildingPropertiesFactory__s_getInstance_0 -> i64
fn SimulatedBuildingPropertiesFactory__s_getInstance_0 ()
    returning i64
    (SimulatedBuildingPropertiesFactory__clinit)
    return (SimulatedBuildingPropertiesFactory__sget_instanceC)
# jsig SimulatedBuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO__xBuildingLayer i64 i64 -> i64
fn SimulatedBuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    return 0:i64
# jsig SimulatedBuildingPropertiesFactory__m_getDamageFloaters_1__pO__xBuildingLayer i64 i64 -> i64
fn SimulatedBuildingPropertiesFactory__m_getDamageFloaters_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    local l_damageFloaters : i64 = (DamageFloaters__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimulatedBuildingPropertiesFactory__uset_damageFloatersPaintableInterface this (deref l_damageFloaters))
    return (deref l_damageFloaters)
# jsig SimulatedBuildingPropertiesFactory__m_getHealthBar_1__pO__xBuildingLayer i64 i64 -> i64
fn SimulatedBuildingPropertiesFactory__m_getHealthBar_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    return (NullPaintable__s_getInstance_0)
# jsig SimulatedBuildingPropertiesFactory__m_getHashtable_0 i64 -> i64
fn SimulatedBuildingPropertiesFactory__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig SimulatedBuildingPropertiesFactory__m_getTrackingEvent_1__pO__xBuildingLayer i64 i64 -> i64
fn SimulatedBuildingPropertiesFactory__m_getTrackingEvent_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    return (TrackingEvent__new_1 (TrackingEventHandler__s_getInstance_0))


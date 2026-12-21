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
# jclass BuildingPropertiesFactory extends Object
# jfield BuildingPropertiesFactory damageFloatersPaintableInterface
global BuildingPropertiesFactory__sinit = 0:i64
global BuildingPropertiesFactory__sv_instance = 0:i64
# jsig BuildingPropertiesFactory__sget_instance -> i64
fn BuildingPropertiesFactory__sget_instance ()
    returning i64
    (BuildingPropertiesFactory__clinit)
    return (deref BuildingPropertiesFactory__sv_instance)
# jsig BuildingPropertiesFactory__sset_instance i64 -> i64
fn BuildingPropertiesFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BuildingPropertiesFactory__clinit)
    BuildingPropertiesFactory__sv_instance = v
    return v
# jsig BuildingPropertiesFactory__clinit -> i64
fn BuildingPropertiesFactory__clinit ()
    returning i64
    if ((deref BuildingPropertiesFactory__sinit) != 0:i64)
        return 0:i64
    BuildingPropertiesFactory__sinit = 1:i64
    (Object__clinit)
    BuildingPropertiesFactory__sv_instance = (BuildingPropertiesFactory__new_0)
    return 0:i64
# jsig BuildingPropertiesFactory__initFields i64 -> i64
fn BuildingPropertiesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingPropertiesFactory__uset_damageFloatersPaintableInterface this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingPropertiesFactory__init_0 i64 -> i64
fn BuildingPropertiesFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BuildingPropertiesFactory__initFields this)
# jsig BuildingPropertiesFactory__new_0 -> i64
fn BuildingPropertiesFactory__new_0 ()
    returning i64
    (BuildingPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_BuildingPropertiesFactory) (deref jsize_BuildingPropertiesFactory))
    (BuildingPropertiesFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingPropertiesFactory__s_getInstance_0 -> i64
fn BuildingPropertiesFactory__s_getInstance_0 ()
    returning i64
    (BuildingPropertiesFactory__clinit)
    return (BuildingPropertiesFactory__sget_instance)
# jsig BuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO__xBuildingLayer i64 i64 -> i64
fn BuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    return (ji ((jidiv 10000:i64 (jm_getMaxLevel_0 (deref l_buildingLayer))) + (jirem 10000:i64 (jm_getMaxLevel_0 (deref l_buildingLayer)))))
# jsig BuildingPropertiesFactory__m_getDamageFloaters_1__pO__xBuildingLayer i64 i64 -> i64
fn BuildingPropertiesFactory__m_getDamageFloaters_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    local l_damageFloaters : i64 = (DamageFloaters__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_DAMAGE_FLOATERS (GameFeatureFactory__s_getInstance_0))))
        l_damageFloaters = (PtsDamageFloaters__new_1 (deref l_buildingLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BuildingPropertiesFactory__uset_damageFloatersPaintableInterface this (deref l_damageFloaters))
        _;
    else
        l_damageFloaters = (DamageFloaters__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_damageFloaters)
# jsig BuildingPropertiesFactory__m_getHealthBar_1__pO__xBuildingLayer i64 i64 -> i64
fn BuildingPropertiesFactory__m_getHealthBar_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    local l_healthBar : i64 = (NullPaintable__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_HEALTH_BARS (GameFeatureFactory__s_getInstance_0))))
        l_healthBar = (HealthBar__new_4 (deref l_buildingLayer) (jm_getHealthInterface_0 (deref l_buildingLayer)) (HealthBarTwodAnimation__new_2 (deref l_buildingLayer) (jgetf_BOTTOMLEFT (BasicHudFactory__s_getInstance_0))) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_healthBar)
# jsig BuildingPropertiesFactory__m_getHashtable_0 i64 -> i64
fn BuildingPropertiesFactory__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (jm_createHashtable_0 (StdUtil__s_getInstance_0))
# jsig BuildingPropertiesFactory__m_getTrackingEvent_1__pO__xBuildingLayer i64 i64 -> i64
fn BuildingPropertiesFactory__m_getTrackingEvent_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    return (TrackingEvent__new_1 (deref l_buildingLayer))


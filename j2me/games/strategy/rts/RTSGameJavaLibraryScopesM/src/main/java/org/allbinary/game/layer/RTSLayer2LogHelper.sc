#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass RTSLayer2LogHelper extends Object
global RTSLayer2LogHelper__sinit = 0:i64
global RTSLayer2LogHelper__sv_instance = 0:i64
# jsig RTSLayer2LogHelper__sget_instance -> i64
fn RTSLayer2LogHelper__sget_instance ()
    returning i64
    (RTSLayer2LogHelper__clinit)
    return (deref RTSLayer2LogHelper__sv_instance)
# jsig RTSLayer2LogHelper__sset_instance i64 -> i64
fn RTSLayer2LogHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSLayer2LogHelper__clinit)
    RTSLayer2LogHelper__sv_instance = v
    return v
# jsig RTSLayer2LogHelper__clinit -> i64
fn RTSLayer2LogHelper__clinit ()
    returning i64
    if ((deref RTSLayer2LogHelper__sinit) != 0:i64)
        return 0:i64
    RTSLayer2LogHelper__sinit = 1:i64
    (Object__clinit)
    RTSLayer2LogHelper__sv_instance = (RTSLayer2LogHelper__new_0)
    return 0:i64
# jsig RTSLayer2LogHelper__initFields i64 -> i64
fn RTSLayer2LogHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer2LogHelper__init_0 i64 -> i64
fn RTSLayer2LogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayer2LogHelper__initFields this)
# jsig RTSLayer2LogHelper__new_0 -> i64
fn RTSLayer2LogHelper__new_0 ()
    returning i64
    (RTSLayer2LogHelper__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayer2LogHelper) (deref jsize_RTSLayer2LogHelper))
    (RTSLayer2LogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayer2LogHelper__s_getInstance_0 -> i64
fn RTSLayer2LogHelper__s_getInstance_0 ()
    returning i64
    (RTSLayer2LogHelper__clinit)
    return (RTSLayer2LogHelper__sget_instance)
# jsig RTSLayer2LogHelper__m_steeringUp_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2LogHelper__m_steeringUp_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64
# jsig RTSLayer2LogHelper__m_steeringFireOrStop_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2LogHelper__m_steeringFireOrStop_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingAbove_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingAbove_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingChaseLeft_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingChaseLeft_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingChaseRight_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingChaseRight_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingDown_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingDown_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingChaseDown_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingChaseDown_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingChaseUp_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2LogHelper__m_buildingChaseUp_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingLeft_0 i64 -> i64
fn RTSLayer2LogHelper__m_buildingLeft_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer2LogHelper__m_buildingRight_0 i64 -> i64
fn RTSLayer2LogHelper__m_buildingRight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


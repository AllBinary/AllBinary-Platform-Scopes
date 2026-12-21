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
# jclass RTSLayer2SelectedLogHelper extends RTSLayer2LogHelper
# jfield RTSLayer2SelectedLogHelper logUtil TRACK_TO_FIRE_OR_MOVE BUILDING_CHASE
global RTSLayer2SelectedLogHelper__sinit = 0:i64
global RTSLayer2SelectedLogHelper__sv_instanceC = 0:i64
# jsig RTSLayer2SelectedLogHelper__sget_instanceC -> i64
fn RTSLayer2SelectedLogHelper__sget_instanceC ()
    returning i64
    (RTSLayer2SelectedLogHelper__clinit)
    return (deref RTSLayer2SelectedLogHelper__sv_instanceC)
# jsig RTSLayer2SelectedLogHelper__sset_instanceC i64 -> i64
fn RTSLayer2SelectedLogHelper__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (RTSLayer2SelectedLogHelper__clinit)
    RTSLayer2SelectedLogHelper__sv_instanceC = v
    return v
# jsig RTSLayer2SelectedLogHelper__clinit -> i64
fn RTSLayer2SelectedLogHelper__clinit ()
    returning i64
    if ((deref RTSLayer2SelectedLogHelper__sinit) != 0:i64)
        return 0:i64
    RTSLayer2SelectedLogHelper__sinit = 1:i64
    (RTSLayer2LogHelper__clinit)
    RTSLayer2SelectedLogHelper__sv_instanceC = (RTSLayer2SelectedLogHelper__new_0)
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__initFields i64 -> i64
fn RTSLayer2SelectedLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayer2SelectedLogHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer2SelectedLogHelper__uset_TRACK_TO_FIRE_OR_MOVE this (jr_str "trackTo:fireOrMove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer2SelectedLogHelper__uset_BUILDING_CHASE this (jr_str "buildingChase"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__init_0 i64 -> i64
fn RTSLayer2SelectedLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (RTSLayer2LogHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayer2SelectedLogHelper__initFields this)
# jsig RTSLayer2SelectedLogHelper__new_0 -> i64
fn RTSLayer2SelectedLogHelper__new_0 ()
    returning i64
    (RTSLayer2SelectedLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayer2SelectedLogHelper) (deref jsize_RTSLayer2SelectedLogHelper))
    (RTSLayer2SelectedLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayer2SelectedLogHelper__s_getInstance_0 -> i64
fn RTSLayer2SelectedLogHelper__s_getInstance_0 ()
    returning i64
    (RTSLayer2SelectedLogHelper__clinit)
    return (RTSLayer2SelectedLogHelper__sget_instanceC)
# jsig RTSLayer2SelectedLogHelper__m_steeringUp_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_steeringUp_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Up"))) this (RTSLayer2SelectedLogHelper__uget_TRACK_TO_FIRE_OR_MOVE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_steeringFireOrStop_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_steeringFireOrStop_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Fire/All Stop"))) this (RTSLayer2SelectedLogHelper__uget_TRACK_TO_FIRE_OR_MOVE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingAbove_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingAbove_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " Building Above"))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingChaseLeft_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingChaseLeft_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Going Left: ")) (deref l_angle))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingChaseRight_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingChaseRight_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Going Right: ")) (deref l_angle))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingDown_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingDown_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " Building Below"))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingChaseDown_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingChaseDown_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Going Down: ")) (deref l_angle))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingChaseUp_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingChaseUp_2__pOI__xPathFindingLayerInterface_int (this p_pathFindingLayerInterface p_angle)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    let p_angle = (jI p_angle)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    local l_angle : i64 = p_angle
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " steering - Going Up: ")) (deref l_angle))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingLeft_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingLeft_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " Building Left"))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer2SelectedLogHelper__m_buildingRight_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer2SelectedLogHelper__m_buildingRight_1__pO__xPathFindingLayerInterface (this p_pathFindingLayerInterface)
    returning i64
    let this = (jI this)
    let p_pathFindingLayerInterface = (jI p_pathFindingLayerInterface)
    local l_pathFindingLayerInterface : i64 = p_pathFindingLayerInterface
    (jm_putF_3__hSOS (RTSLayer2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_pathFindingLayerInterface))) (jr_str " Building Right"))) this (RTSLayer2SelectedLogHelper__uget_BUILDING_CHASE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.layer.waypoint
# jclass Waypoint2SelectedLogHelper extends Waypoint2LogHelper
# jfield Waypoint2SelectedLogHelper logUtil commonSeps positionStrings stringUtil ENEMY_POSSIBLE_TARGET CLOSE_RANGE SENSOR_RANGE ONLY_TARGETS SHORTER_THAN_CURRENT_TARGET_DISTANCE CURRENT_TARGET_DESTROYED CURRENT_TARGET_NOT_AVAILABLE PROCESS_POSSIBLE_TARGET
global Waypoint2SelectedLogHelper__sinit = 0:i64
global Waypoint2SelectedLogHelper__sv_instanceC = 0:i64
# jsig Waypoint2SelectedLogHelper__sget_instanceC -> i64
fn Waypoint2SelectedLogHelper__sget_instanceC ()
    returning i64
    (Waypoint2SelectedLogHelper__clinit)
    return (deref Waypoint2SelectedLogHelper__sv_instanceC)
# jsig Waypoint2SelectedLogHelper__sset_instanceC i64 -> i64
fn Waypoint2SelectedLogHelper__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (Waypoint2SelectedLogHelper__clinit)
    Waypoint2SelectedLogHelper__sv_instanceC = v
    return v
# jsig Waypoint2SelectedLogHelper__clinit -> i64
fn Waypoint2SelectedLogHelper__clinit ()
    returning i64
    if ((deref Waypoint2SelectedLogHelper__sinit) != 0:i64)
        return 0:i64
    Waypoint2SelectedLogHelper__sinit = 1:i64
    (Waypoint2LogHelper__clinit)
    Waypoint2SelectedLogHelper__sv_instanceC = (Waypoint2SelectedLogHelper__new_0)
    return 0:i64
# jsig Waypoint2SelectedLogHelper__initFields i64 -> i64
fn Waypoint2SelectedLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    (Waypoint2SelectedLogHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_positionStrings this (PositionStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_ENEMY_POSSIBLE_TARGET this (jr_str " Enemy Possible Target: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_CLOSE_RANGE this (jr_str "closeRange: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_SENSOR_RANGE this (jr_str " sensorRange: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_ONLY_TARGETS this (jr_str " Only Targets: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_SHORTER_THAN_CURRENT_TARGET_DISTANCE this (jr_str " isShorterThanCurrentTargetDistance: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_CURRENT_TARGET_DESTROYED this (jr_str " isCurrentTargetDestroyed: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_CURRENT_TARGET_NOT_AVAILABLE this (jr_str " isCurrentTargetNotAvailable: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Waypoint2SelectedLogHelper__uset_PROCESS_POSSIBLE_TARGET this (jr_str "selected: processPossibleTarget1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__init_0 i64 -> i64
fn Waypoint2SelectedLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Waypoint2LogHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Waypoint2SelectedLogHelper__initFields this)
# jsig Waypoint2SelectedLogHelper__new_0 -> i64
fn Waypoint2SelectedLogHelper__new_0 ()
    returning i64
    (Waypoint2SelectedLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_Waypoint2SelectedLogHelper) (deref jsize_Waypoint2SelectedLogHelper))
    (Waypoint2SelectedLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Waypoint2SelectedLogHelper__s_getInstance_0 -> i64
fn Waypoint2SelectedLogHelper__s_getInstance_0 ()
    returning i64
    (Waypoint2SelectedLogHelper__clinit)
    return (Waypoint2SelectedLogHelper__sget_instanceC)
# jsig Waypoint2SelectedLogHelper__m_initRange_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_initRange_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_closeRange p_sensorRange)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_closeRange = (jI p_closeRange)
    let p_sensorRange = (jI p_sensorRange)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_closeRange : i64 = p_closeRange
    local l_sensorRange : i64 = p_sensorRange
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_CLOSE_RANGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_closeRange))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_SENSOR_RANGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_sensorRange))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: initRange"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processPossibleTarget_6__pOOOIZZ__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int_boolean_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processPossibleTarget_6__pOOOIZZ__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int_boolean_boolean (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance p_isShorterThanCurrentTargetDistance p_isCurrentTargetDestroyed)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    let p_isShorterThanCurrentTargetDistance = (jI p_isShorterThanCurrentTargetDistance)
    let p_isCurrentTargetDestroyed = (jI p_isCurrentTargetDestroyed)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_isShorterThanCurrentTargetDistance : i64 = p_isShorterThanCurrentTargetDistance
    local l_isCurrentTargetDestroyed : i64 = p_isCurrentTargetDestroyed
    if (jt (jb ((jt (jm_isWaypointListEmptyOrOnlyTargets_0 (deref l_waypointBehaviorBase))) and (jt (jm_isInSensorRange_2__hOI__xCollidableDestroyableDamageableLayer_int (deref l_waypointBehaviorBase) (deref l_layerInterface) (deref l_anotherTargetDistance))))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_ONLY_TARGETS this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isWaypointListEmptyOrOnlyTargets_0 (deref l_waypointBehaviorBase)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_SHORTER_THAN_CURRENT_TARGET_DISTANCE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isShorterThanCurrentTargetDistance))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_CURRENT_TARGET_DESTROYED this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isCurrentTargetDestroyed))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_CURRENT_TARGET_NOT_AVAILABLE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (jb ((jm_getCurrentTargetLayerInterface_0 (deref l_waypointBehaviorBase)) == 0:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (Waypoint2SelectedLogHelper__uget_PROCESS_POSSIBLE_TARGET this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processSetTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processSetTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentTargetingStateString_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_ENEMY_POSSIBLE_TARGET this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " anotherTargetDistance: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processPossibleTarget2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processPossibleTargetCloser_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processPossibleTargetCloser_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentTargetingStateString_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Waypoint2SelectedLogHelper__uget_ENEMY_POSSIBLE_TARGET this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " anotherTargetDistance: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processPossibleTarget3"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_setTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_setTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " targeting: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " at: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " instead of: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentTargetingStateString_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: setTarget"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_setTargetPath_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_setTargetPath_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jr_str "Target Destroyed") this (jr_str "selected: setTargetPath"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_setTargetPathIgnoreNewPath_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_setTargetPathIgnoreNewPath_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Set Path To Target: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getCurrentTargetLayerInterface_0 (deref l_waypointBehaviorBase))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (Waypoint2SelectedLogHelper__uget_stringUtil this) (jm_getCurrentTargetLayerInterface_0 (deref l_waypointBehaviorBase))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: setTargetPath"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processWaypoint_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processWaypoint_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase p_targetLayer p_size)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    let p_targetLayer = (jI p_targetLayer)
    let p_size = (jI p_size)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_targetLayer : i64 = p_targetLayer
    local l_size : i64 = p_size
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Size: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Waypoint: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_targetLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Target: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (Waypoint2SelectedLogHelper__uget_stringUtil this) (jm_getCurrentTargetLayerInterface_0 (deref l_waypointBehaviorBase))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isTrackingWaypoint: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isTrackingWaypoint_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " WaypointOverridesAttacking: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isWaypointOverridesAttacking_0 (deref l_waypointBehaviorBase)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processWaypointTracked_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processWaypointTracked_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_waypointBehaviorBase)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " currentPathGeographicMapCellPosition: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (Waypoint2SelectedLogHelper__uget_stringUtil this) (jm_getCurrentPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " nextUnvisitedPathGeographicMapCellPosition: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (Waypoint2SelectedLogHelper__uget_stringUtil this) (jm_getNextUnvisitedPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Tracked: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (Waypoint2SelectedLogHelper__uget_stringUtil this) (jm_getTracked_0 (jm_getCurrentGeographicMapCellHistory_0 (deref l_waypointBehaviorBase)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processWaypointTrackedVisit_2__pOO__xPathFindingLayerInterface_GeographicMapCellPosition i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processWaypointTrackedVisit_2__pOO__xPathFindingLayerInterface_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Visited: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xGeographicMapCellPosition (Waypoint2SelectedLogHelper__uget_stringUtil this) (deref l_geographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processWaypointTrackedWithoutProgress_2__pOS__xPathFindingLayerInterface_String i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processWaypointTrackedWithoutProgress_2__pOS__xPathFindingLayerInterface_String (this p_associatedAdvancedRTSGameLayer p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_reason : i64 = p_reason
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (deref l_reason))) this (jr_str "turnTo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_wander_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_wander_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)) this (jr_str "wander"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_targetDestroyed_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_targetDestroyed_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " Target Destroyed"))) this (jr_str "selected: processTargeting"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processTargeting_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processTargeting_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (Waypoint2SelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DY_LABEL (Waypoint2SelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processTargeting"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_processTargetingNonWayPoint_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_processTargetingNonWayPoint_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Targeting Non Waypoint "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (Waypoint2SelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DY_LABEL (Waypoint2SelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: processTargeting"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_removeWaypoint_4__pOOOS__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_String i64 i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_removeWaypoint_4__pOOOS__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_String (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_waypointLayer p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_waypointLayer = (jI p_waypointLayer)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_waypointLayer : i64 = p_waypointLayer
    local l_reason : i64 = p_reason
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_unitWaypointBehavior2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " remove: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_waypointLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " because: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_reason))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: removeWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_removeWaypointList_3__pOOO__xPathFindingLayerInterface_WaypointBehaviorBase_BasicArrayList i64 i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_removeWaypointList_3__pOOO__xPathFindingLayerInterface_WaypointBehaviorBase_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_list)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_list = (jI p_list)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_list : i64 = p_list
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (Waypoint2SelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_unitWaypointBehavior2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Waypoints: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (Waypoint2SelectedLogHelper__uget_stringUtil this) (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: removeWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_removeWaypointClear_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_removeWaypointClear_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " Clearing removed waypoint"))) this (jr_str "selected: removeWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_clearTarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_clearTarget_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " Cleared Target"))) this (jr_str "selected: clearTarget"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_addWaypointFromUser_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_addWaypointFromUser_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Adding Waypoint to Selected: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_advancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getParentLayer_0 (deref l_advancedRTSGameLayer)) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " With Parent: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getParentLayer_0 (deref l_advancedRTSGameLayer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: onWaypointEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Waypoint2SelectedLogHelper__m_targetMovedSoRetarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2SelectedLogHelper__m_targetMovedSoRetarget_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (Waypoint2SelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " - target moved so retargeting"))) this (jr_str "turnTo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


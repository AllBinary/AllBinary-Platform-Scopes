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
# jpackage org.allbinary.game.layer.building
# jclass BuildingLayer extends AdvancedRTSGameLayer implements RotationAnimationInterfaceCompositeInterface TrackingEventListenerInterface
# jfield BuildingLayer buildingLevelCost productivity efficiency efficiencyPerLevel trackingEvent damageFloaters damageFloatersPaintableInterface healthBar pathsHashtable local timeDelayHelper
global BuildingLayer__sinit = 0:i64
# jsig BuildingLayer__clinit -> i64
fn BuildingLayer__clinit ()
    returning i64
    if ((deref BuildingLayer__sinit) != 0:i64)
        return 0:i64
    BuildingLayer__sinit = 1:i64
    (AdvancedRTSGameLayer__clinit)
    return 0:i64
# jsig BuildingLayer__initFields i64 -> i64
fn BuildingLayer__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingLayer__uset_timeDelayHelper this (TimeDelayHelper__new_1 3000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__s_createSimulated_0 -> i64
fn BuildingLayer__s_createSimulated_0 ()
    returning i64
    (BuildingLayer__clinit)
    local l_nullAnimationInterfaceFactoryInterface : i64 = (NullAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nullIndexedAnimationInterfaceFactoryInterface : i64 = (NullIndexedAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BuildingLayer__new_17 (RemoteInfo__sget_REMOTE_INFO) (SimulatedBuildingPropertiesFactory__s_getInstance_0) (AdvancedRTSProperties__s_createPropertiesSimulated_0) (jgetf_NULL_GROUP_ARRAY (GroupFactory__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Health__sget_NULL_HEALTH) (NullRTSFormInputFactory__s_getInstance_0) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (NullIndexedAnimationFactory__s_getFactoryInstance_0) (RectangleFactory__sget_SINGLETON) 0:i64 0:i64)
# jsig BuildingLayer__init_17 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BuildingLayer__init_17 (this p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_buildingPropertiesFactory = (jI p_buildingPropertiesFactory)
    let p_advancedRTSProperties = (jI p_advancedRTSProperties)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_healthInterface = (jI p_healthInterface)
    let p_rtsFormInput = (jI p_rtsFormInput)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_emptyAnimationInterfaceFactoryInterface = (jI p_emptyAnimationInterfaceFactoryInterface)
    let p_baseAnimationInterfaceFactoryInterface = (jI p_baseAnimationInterfaceFactoryInterface)
    let p_buildAnimationInterfaceFactoryInterface = (jI p_buildAnimationInterfaceFactoryInterface)
    let p_verticleBuildAnimationInterfaceFactoryInterface = (jI p_verticleBuildAnimationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_buildingPropertiesFactory : i64 = p_buildingPropertiesFactory
    local l_advancedRTSProperties : i64 = p_advancedRTSProperties
    local l_groupInterface : i64 = p_groupInterface
    local l_rootName : i64 = p_rootName
    local l_name : i64 = p_name
    local l_healthInterface : i64 = p_healthInterface
    local l_rtsFormInput : i64 = p_rtsFormInput
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    local l_emptyAnimationInterfaceFactoryInterface : i64 = p_emptyAnimationInterfaceFactoryInterface
    local l_baseAnimationInterfaceFactoryInterface : i64 = p_baseAnimationInterfaceFactoryInterface
    local l_buildAnimationInterfaceFactoryInterface : i64 = p_buildAnimationInterfaceFactoryInterface
    local l_verticleBuildAnimationInterfaceFactoryInterface : i64 = p_verticleBuildAnimationInterfaceFactoryInterface
    local l_proceduralAnimationInterfaceFactoryInterface : i64 = p_proceduralAnimationInterfaceFactoryInterface
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (AdvancedRTSGameLayer__init_18 this (deref l_remoteInfo) (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER) (deref l_advancedRTSProperties) (deref l_groupInterface) (deref l_rootName) (deref l_name) (deref l_healthInterface) (deref l_rtsFormInput) (deref l_animationInterfaceFactoryInterface) (deref l_emptyAnimationInterfaceFactoryInterface) (deref l_baseAnimationInterfaceFactoryInterface) (deref l_buildAnimationInterfaceFactoryInterface) (deref l_verticleBuildAnimationInterfaceFactoryInterface) (deref l_proceduralAnimationInterfaceFactoryInterface) (deref l_rectangle) (deref l_x) (deref l_y) (TileLayerPositionIntoViewPosition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__initFields this)
    (jm_setCollidableInferface_1__hO__xCollidableRTSBehavior this (CollidableRTSBehavior__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypoint_1__hO__xWaypoint (jm_getWaypointBehavior_0 this) (Waypoint__new_2 this (SelectSound__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_damageFloaters this (jm_getDamageFloaters_1__hO (deref l_buildingPropertiesFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_damageFloatersPaintableInterface this (jgetf_damageFloatersPaintableInterface (deref l_buildingPropertiesFactory)))
    (BuildingLayer__uset_healthBar this (jm_getHealthBar_1__hO (deref l_buildingPropertiesFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_pathsHashtable this (jm_getHashtable_0 (deref l_buildingPropertiesFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxLevel_1__hI this 30:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProductivity_1__hI this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEfficiency_1__hI this (jm_calculateEfficiency_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_efficiencyPerLevel this (jm_getEfficiencyPerLevel_1__hO (deref l_buildingPropertiesFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_efficiency this (BuildingLayer__uget_efficiencyPerLevel this))
    (jm_generateMoveOutOfBuildAreaPaths_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingLayer__uset_trackingEvent this (jm_getTrackingEvent_1__hO (deref l_buildingPropertiesFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__new_17 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BuildingLayer__new_17 (p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_buildingPropertiesFactory = (jI p_buildingPropertiesFactory)
    let p_advancedRTSProperties = (jI p_advancedRTSProperties)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_healthInterface = (jI p_healthInterface)
    let p_rtsFormInput = (jI p_rtsFormInput)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_emptyAnimationInterfaceFactoryInterface = (jI p_emptyAnimationInterfaceFactoryInterface)
    let p_baseAnimationInterfaceFactoryInterface = (jI p_baseAnimationInterfaceFactoryInterface)
    let p_buildAnimationInterfaceFactoryInterface = (jI p_buildAnimationInterfaceFactoryInterface)
    let p_verticleBuildAnimationInterfaceFactoryInterface = (jI p_verticleBuildAnimationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (BuildingLayer__clinit)
    local this : i64 = (jnew (deref jcid_BuildingLayer) (deref jsize_BuildingLayer))
    (BuildingLayer__init_17 (deref this) p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingLayer__m_initVisibility_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn BuildingLayer__m_initVisibility_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_advancedRTSPlayerLayerInterface : i64 = (deref l_rtsPlayerLayerInterface)
    if (jt (jm_isLocalPlayer_0 (deref l_advancedRTSPlayerLayerInterface)))
        (BuildingLayer__uset_local this 1:i64)
        (jm_addVisibility_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BuildingLayer__uset_local this 0:i64)
        _;
    (AdvancedRTSGameLayer__m_initVisibility_1__hO__xRTSPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_construct_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn BuildingLayer__m_construct_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    (AdvancedRTSGameLayer__m_construct_1__hO__xRTSPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TrackingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_onMovement_1__pO__xTrackingEvent i64 i64 -> i64
fn BuildingLayer__m_onMovement_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    loop ()
        local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_trackingEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_layerInterface)) 0:i64) != (jr_aget (jm_getGroupInterface_0 this) 0:i64))))
            (jm_onMovementFound_1__hO (deref l_layerInterface) (BuildingLayer__uget_trackingEvent this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BuildingLayer__uget_logUtil this) (jgetf_EXCEPTION (BuildingLayer__uget_commonStrings this)) this (jr_str "onMovement") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BuildingLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isDamaged_0 (jm_getHealthInterface_0 this)))
        (jm_setAnimationInterface_1__hU this (BuildingLayer__uget_destroyAnimationInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
        if (jt (jm_isReadyForExplosion_0 this))
            local l_currentFrame : i64 = (jm_getFrame_0 (BuildingLayer__uget_destroyAnimationInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_size : i64 = (ji ((jm_getSize_0 (BuildingLayer__uget_destroyAnimationInterface this)) - 1:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_currentFrame) == (deref l_size)))) and (jt (jnot (jm_isTimeTNT_0 (BuildingLayer__uget_timeDelayHelper this)))))))
                if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
                    (jm_setDestroyed_1__hZ this 1:i64)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                (jm_nextFrame_0 (BuildingLayer__uget_destroyAnimationInterface this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_setAnimationInterface_1__hU this (BuildingLayer__uget_destroyAnimationInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (ExplosionBasicSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_onSmallShakeEvent_0 (BuildingLayer__uget_shakeListener this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_vibrate_3__hUII (BuildingLayer__uget_vibration this) (BuildingLayer__uget_duration this) 0:i64 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setStartTimeTNT_0 (BuildingLayer__uget_timeDelayHelper this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setReadyForExplosion_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (AdvancedRTSGameLayer__m_processBuiltTick_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_nextFrame_0 (BuildingLayer__uget_indexedButShouldBeRotationAnimationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_calculateEfficiency_0 i64 -> i64
fn BuildingLayer__m_calculateEfficiency_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingLayer__uget_efficiencyPerLevel this)
# jsig BuildingLayer__m_getCost_0 i64 -> i64
fn BuildingLayer__m_getCost_0 (this)
    returning i64
    let this = (jI this)
    local l_total : i64 = (jm_getCostExponential_1__hL (RTSLayerUtil__s_getInstance_0) (ji ((jm_getLevel_0 this) * (jm_getBuildingLevelCost_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji (deref l_total))
# jsig BuildingLayer__m_getDowngradeCost_0 i64 -> i64
fn BuildingLayer__m_getDowngradeCost_0 (this)
    returning i64
    let this = (jI this)
    local l_downgradeCost : i64 = (jm_getCostExponential_1__hL (RTSLayerUtil__s_getInstance_0) (ji ((ji ((jm_getLevel_0 this) - 1:i64)) * (jm_getBuildingLevelCost_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BuildingLayer__uget_logUtil this) (jr_concat (jr_str "Cost: ") (jr_strOfLong (deref l_downgradeCost))) this (jr_str "getDowngradeCost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jidiv (ji ((ji (deref l_downgradeCost)) * 9:i64)) 10:i64)
# jsig BuildingLayer__m_getUpgradeCost_0 i64 -> i64
fn BuildingLayer__m_getUpgradeCost_0 (this)
    returning i64
    let this = (jI this)
    local l_upgradeCost : i64 = (jm_getCostExponential_1__hL (RTSLayerUtil__s_getInstance_0) (ji ((ji ((jm_getLevel_0 this) + 1:i64)) * (jm_getBuildingLevelCost_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji (deref l_upgradeCost))
# jsig BuildingLayer__m_downgrade_0 i64 -> i64
fn BuildingLayer__m_downgrade_0 (this)
    returning i64
    let this = (jI this)
    (AdvancedRTSGameLayer__m_downgrade_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProductivity_1__hI this (ji ((jm_getProductivity_0 this) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEfficiency_1__hI this (ji ((jm_getEfficiency_0 this) - (jm_calculateEfficiency_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxHealth_1__hI (jm_getHealthInterface_0 this) (ji ((jm_getMaxHealth_0 (jm_getHealthInterface_0 this)) - (ji ((ji ((jm_getLevel_0 this) + 1:i64)) * 100:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_upgrade_0 i64 -> i64
fn BuildingLayer__m_upgrade_0 (this)
    returning i64
    let this = (jI this)
    (AdvancedRTSGameLayer__m_upgrade_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProductivity_1__hI this (ji ((jm_getProductivity_0 this) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEfficiency_1__hI this (ji ((jm_getEfficiency_0 this) + (jm_calculateEfficiency_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxHealth_1__hI (jm_getHealthInterface_0 this) (ji ((jm_getMaxHealth_0 (jm_getHealthInterface_0 this)) + (ji ((jm_getLevel_0 this) * 100:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_getBuildingLevelCost_0 i64 -> i64
fn BuildingLayer__m_getBuildingLevelCost_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingLayer__uget_buildingLevelCost this)
# jsig BuildingLayer__m_setBuildingLevelCost_1__pI i64 i64 -> i64
fn BuildingLayer__m_setBuildingLevelCost_1__pI (this p_buildingLevelCost)
    returning i64
    let this = (jI this)
    let p_buildingLevelCost = (jI p_buildingLevelCost)
    local l_buildingLevelCost : i64 = p_buildingLevelCost
    (BuildingLayer__uset_buildingLevelCost this (deref l_buildingLevelCost))
    return 0:i64
# jsig BuildingLayer__m_getProductivity_0 i64 -> i64
fn BuildingLayer__m_getProductivity_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingLayer__uget_productivity this)
# jsig BuildingLayer__m_setProductivity_1__pI i64 i64 -> i64
fn BuildingLayer__m_setProductivity_1__pI (this p_productivity)
    returning i64
    let this = (jI this)
    let p_productivity = (jI p_productivity)
    local l_productivity : i64 = p_productivity
    (BuildingLayer__uset_productivity this (deref l_productivity))
    return 0:i64
# jsig BuildingLayer__m_getEfficiency_0 i64 -> i64
fn BuildingLayer__m_getEfficiency_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingLayer__uget_efficiency this)
# jsig BuildingLayer__m_setEfficiency_1__pI i64 i64 -> i64
fn BuildingLayer__m_setEfficiency_1__pI (this p_efficiency)
    returning i64
    let this = (jI this)
    let p_efficiency = (jI p_efficiency)
    local l_efficiency : i64 = p_efficiency
    (BuildingLayer__uset_efficiency this (deref l_efficiency))
    return 0:i64
# jsig BuildingLayer__m_generateMoveOutOfBuildAreaPaths_0 i64 -> i64
fn BuildingLayer__m_generateMoveOutOfBuildAreaPaths_0 (this)
    returning i64
    let this = (jI this)
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (BuildingLayer__uget_geographicMapCellPositionAreaBase this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_surroundList : i64 = (jm_getSurroundingGeographicMapCellPositionList_0 (BuildingLayer__uget_geographicMapCellPositionAreaBase this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_NO_DIRECTION : i64 = (jgetf_NO_DIRECTION (DirectionFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapDirectionUtil : i64 = (GeographicMapDirectionUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathsList : i64 = 0:i64
    local l_occupyGeographicMapCellPosition : i64 = 0:i64
    local l_surroundGeographicMapCellPosition : i64 = 0:i64
    local l_list : i64 = 0:i64
    local l_index2 : i64 = (ji ((jm_size_0 (deref l_occupyList)) - 1:i64))
    local jfirst_N91567 : bool = true
    loop ()
        if (not (deref jfirst_N91567))
            l_index2 = (ji ((deref l_index2) - 1:i64))
            _;
        jfirst_N91567 = false
        if (not (jt (jb ((deref l_index2) >= 0:i64))))
            break;
        l_pathsList = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        l_occupyGeographicMapCellPosition = (jm_get_1__hI (deref l_occupyList) (deref l_index2))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (ji ((jm_size_0 (deref l_surroundList)) - 1:i64))
        local jfirst_N91660 : bool = true
        loop ()
            if (not (deref jfirst_N91660))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N91660 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            l_surroundGeographicMapCellPosition = (jm_get_1__hI (deref l_surroundList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (deref l_geographicMapDirectionUtil) (deref l_surroundGeographicMapCellPosition) (deref l_occupyGeographicMapCellPosition)) != (deref l_NO_DIRECTION))))
                l_list = (BasicArrayListS__new_1 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xGeographicMapCellPosition (deref l_list) (deref l_surroundGeographicMapCellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xBasicArrayList (deref l_pathsList) (deref l_list))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hOO__xGeographicMapCellPosition_BasicArrayList (BuildingLayer__uget_pathsHashtable this) (deref l_occupyGeographicMapCellPosition) (deref l_pathsList))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BuildingLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_pathsList : i64 = (jm_get_1__hO__xGeographicMapCellPosition (BuildingLayer__uget_pathsHashtable this) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pathsList)
# jsig BuildingLayer__m_getEndGeographicMapCellPositionList_0 i64 -> i64
fn BuildingLayer__m_getEndGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSurroundingGeographicMapCellPositionList_0 (BuildingLayer__uget_geographicMapCellPositionAreaBase this))
# jsig BuildingLayer__m_shouldHandleStartSameAsEnd_0 i64 -> i64
fn BuildingLayer__m_shouldHandleStartSameAsEnd_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BuildingLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BuildingLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jm_isVisible_0 this))
        (AdvancedRTSGameLayer__m_paint_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paint_1__hO__xGraphics (BuildingLayer__uget_damageFloatersPaintableInterface this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paint_1__hO__xGraphics (BuildingLayer__uget_healthBar this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BuildingLayer__m_damage_2__pII i64 i64 i64 -> i64
fn BuildingLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    (AdvancedRTSGameLayer__m_damage_2__hII this (deref l_damage) (deref l_damageType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hI (BuildingLayer__uget_damageFloaters this) (deref l_damage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_damage) > 0:i64)))
        (jm_damage_1__hI (jm_getHealthInterface_0 this) (deref l_damage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BuildingLayer__m_getDamage_1__pI i64 i64 -> i64
fn BuildingLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig BuildingLayer__m_addVisibility_0 i64 -> i64
fn BuildingLayer__m_addVisibility_0 (this)
    returning i64
    let this = (jI this)
    local l_geographicMapCellPositionArea : i64 = (BuildingLayer__uget_geographicMapCellPositionAreaBase this)
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addStationaryCellPositions_1__hO__xBasicArrayList (VisibleCellPositionsSingleton__s_getInstance_0) (deref l_occupyList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_surroundList : i64 = (jm_getSurroundingGeographicMapCellPositionList_0 (deref l_geographicMapCellPositionArea))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addStationaryCellPositions_1__hO__xBasicArrayList (VisibleCellPositionsSingleton__s_getInstance_0) (deref l_surroundList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_removeVisibility_0 i64 -> i64
fn BuildingLayer__m_removeVisibility_0 (this)
    returning i64
    let this = (jI this)
    local l_occupyList : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (BuildingLayer__uget_geographicMapCellPositionAreaBase this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeStationaryCellPositions_1__hO__xBasicArrayList (VisibleCellPositionsSingleton__s_getInstance_0) (deref l_occupyList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_surroundList : i64 = (jm_getSurroundingGeographicMapCellPositionList_0 (BuildingLayer__uget_geographicMapCellPositionAreaBase this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeStationaryCellPositions_1__hO__xBasicArrayList (VisibleCellPositionsSingleton__s_getInstance_0) (deref l_surroundList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn BuildingLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (AdvancedRTSGameLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeAll_1__hO (DropCellPositionHistory__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (TrackingEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (BuildingLayer__uget_local this))
            (jm_removeVisibility_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
            local l_damage : i64 = (jm_getMaxHealth_0 (jm_getHealthInterface_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_damage) > 10:i64)))
                (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (ExplosionBasicSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_damage) < 100:i64)))
                    (jm_onSmallShakeEvent_0 (BuildingLayer__uget_shakeListener this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_vibrate_3__hUII (BuildingLayer__uget_vibration this) (BuildingLayer__uget_duration this) 0:i64 0:i64)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    if (jt (jb ((deref l_damage) < 1000:i64)))
                        (jm_onMediumShakeEvent_0 (BuildingLayer__uget_shakeListener this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_vibrate_3__hUII (BuildingLayer__uget_vibration this) (ji ((BuildingLayer__uget_duration this) * 2:i64)) 0:i64 0:i64)
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        if (jt (jb ((deref l_damage) < 3000:i64)))
                            (jm_onLargeShakeEvent_0 (BuildingLayer__uget_shakeListener this))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            (jm_vibrate_3__hUII (BuildingLayer__uget_vibration this) (ji ((BuildingLayer__uget_duration this) * 4:i64)) 0:i64 0:i64)
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig BuildingLayer__m_createHudPaintable_0 i64 -> i64
fn BuildingLayer__m_createHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_buildingInfoHudPaintable : i64 = (BuildingInfoHudPaintable__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (deref l_buildingInfoHudPaintable) (jm_getForegroundBasicColor_0 (BuildingLayer__uget_allBinaryGameLayerManagerP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRtsLayer_1__hO (deref l_buildingInfoHudPaintable) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_buildingInfoHudPaintable)
# jsig BuildingLayer__m_getHudPaintable_0 i64 -> i64
fn BuildingLayer__m_getHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_buildingInfoHudPaintable : i64 = (BuildingInfoHudPaintable__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_buildingInfoHudPaintable)
# jsig BuildingLayer__m_getType_0 i64 -> i64
fn BuildingLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingLayer__s_getStaticType_0)
# jsig BuildingLayer__s_getStaticType_0 -> i64
fn BuildingLayer__s_getStaticType_0 ()
    returning i64
    (BuildingLayer__clinit)
    return 2:i64
# jsig BuildingLayer__m_getRotationAnimationInterface_0 i64 -> i64
fn BuildingLayer__m_getRotationAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__m_getRotationAnimationInterface_0 this)
# jsig BuildingLayer__m_setFrame_1__pI i64 i64 -> i64
fn BuildingLayer__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (AdvancedRTSGameLayer__m_setFrame_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.game.input.form
# jclass BuildingAdvancedRTSFormInput extends BuildingRTSFormInput
# jfield BuildingAdvancedRTSFormInput atLeastOneHouseGameNotificationEvent BUILD_BUILDING_RTS_LAYER_EVENT
global BuildingAdvancedRTSFormInput__sinit = 0:i64
# jsig BuildingAdvancedRTSFormInput__clinit -> i64
fn BuildingAdvancedRTSFormInput__clinit ()
    returning i64
    if ((deref BuildingAdvancedRTSFormInput__sinit) != 0:i64)
        return 0:i64
    BuildingAdvancedRTSFormInput__sinit = 1:i64
    (BuildingRTSFormInput__clinit)
    return 0:i64
# jsig BuildingAdvancedRTSFormInput__initFields i64 -> i64
fn BuildingAdvancedRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingAdvancedRTSFormInput__uset_BUILD_BUILDING_RTS_LAYER_EVENT this (RTSLayerEvent__new_1 (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingAdvancedRTSFormInput__init_2 i64 i64 i64 -> i64
fn BuildingAdvancedRTSFormInput__init_2 (this p_groupInterface p_isUnitProducer)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    let p_isUnitProducer = (jI p_isUnitProducer)
    local l_groupInterface : i64 = p_groupInterface
    local l_isUnitProducer : i64 = p_isUnitProducer
    (BuildingRTSFormInput__init_2 this (deref l_groupInterface) (deref l_isUnitProducer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingAdvancedRTSFormInput__initFields this)
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingAdvancedRTSFormInput__uset_atLeastOneHouseGameNotificationEvent this (GameNotificationEvent__new_5 this (jr_str "Build At Least One House First") (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingAdvancedRTSFormInput__new_2 i64 i64 -> i64
fn BuildingAdvancedRTSFormInput__new_2 (p_groupInterface p_isUnitProducer)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    let p_isUnitProducer = (jI p_isUnitProducer)
    (BuildingAdvancedRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_BuildingAdvancedRTSFormInput) (deref jsize_BuildingAdvancedRTSFormInput))
    (BuildingAdvancedRTSFormInput__init_2 (deref this) p_groupInterface p_isUnitProducer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingAdvancedRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn BuildingAdvancedRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (BuildingRTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (deref l_allBinaryGameLayerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (BuildingAdvancedRTSFormInput__uget_atLeastOneHouseGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingAdvancedRTSFormInput__m_isPositionBlocked_0 i64 -> i64
fn BuildingAdvancedRTSFormInput__m_isPositionBlocked_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jm_isCellPositionWithDrop_1__hU (DropCellPositionHistory__s_getInstance_0) (jm_getSelectedGeographicCellPosition_0 this))) or (jt (jm_isCellPositionWithDrop_1__hU (WaypointCellPositionHistory__s_getInstance_0) (jm_getSelectedGeographicCellPosition_0 this))))))
        return 1:i64
    else
        return 0:i64
# jsig BuildingAdvancedRTSFormInput__m_isBuildAttemptValid_2__pOO__xRTSPlayerLayerInterface_RTSLayer i64 i64 i64 -> i64
fn BuildingAdvancedRTSFormInput__m_isBuildAttemptValid_2__pOO__xRTSPlayerLayerInterface_RTSLayer (this p_rtsPlayerLayerInterface p_layerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerInterface = (jI p_layerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerInterface : i64 = p_layerInterface
    local l_advancedRTSPlayerLayerInterface : i64 = (deref l_rtsPlayerLayerInterface)
    local l_advancedPlayerOwnedRTSLayers : i64 = (jm_getAdvancedPlayerOwnedRTSLayers_0 (deref l_advancedRTSPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalHouses : i64 = (jm_size_0 (jm_getHouseList_0 (deref l_advancedPlayerOwnedRTSLayers)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_totalHouses) < 1:i64))) and (jt (jb ((jm_indexOf_1__hS (jm_getName_0 (deref l_layerInterface)) (jr_str " House")) < 0:i64))))))
        (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
            (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (BuildingAdvancedRTSFormInput__uget_atLeastOneHouseGameNotificationEvent this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    return (BuildingRTSFormInput__m_isBuildAttemptValid_2__hOO__xRTSPlayerLayerInterface_RTSLayer this (deref l_rtsPlayerLayerInterface) (deref l_layerInterface))
# jsig BuildingAdvancedRTSFormInput__m_add_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer i64 i64 i64 i64 -> i64
fn BuildingAdvancedRTSFormInput__m_add_3__pOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer (this p_rtsPlayerLayerInterface p_layerManager p_layerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    (jm_setRtsLayer_1__hO__xRTSLayer (BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (BuildingEventHandler__s_getInstance_0) (BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isLocalPlayer_0 (deref l_rtsPlayerLayerInterface)))
        (jm_fireEvent_1__hO (LocalPlayerBuildingEventHandler__s_getInstance_0) (BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BuildingRTSFormInput__m_add_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer this (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


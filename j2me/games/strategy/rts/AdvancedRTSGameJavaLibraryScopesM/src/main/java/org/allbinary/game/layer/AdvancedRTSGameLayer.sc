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
# jpackage org.allbinary.game.layer
# jclass AdvancedRTSGameLayer extends RTSLayer implements DestroyedEventListenerInterface
# jfield AdvancedRTSGameLayer shakeListener vibration duration parentLayer waypointBehaviorBase
global AdvancedRTSGameLayer__sinit = 0:i64
# jsig AdvancedRTSGameLayer__clinit -> i64
fn AdvancedRTSGameLayer__clinit ()
    returning i64
    if ((deref AdvancedRTSGameLayer__sinit) != 0:i64)
        return 0:i64
    AdvancedRTSGameLayer__sinit = 1:i64
    (RTSLayer__clinit)
    return 0:i64
# jsig AdvancedRTSGameLayer__initFields i64 -> i64
fn AdvancedRTSGameLayer__initFields (this)
    returning i64
    let this = (jI this)
    (AdvancedRTSGameLayer__uset_parentLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__uset_waypointBehaviorBase this (NullTickable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedRTSGameLayer__s_createSimulated_0 -> i64
fn AdvancedRTSGameLayer__s_createSimulated_0 ()
    returning i64
    (AdvancedRTSGameLayer__clinit)
    local l_nullAnimationInterfaceFactoryInterface : i64 = (NullAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nullIndexedAnimationInterfaceFactoryInterface : i64 = (NullIndexedAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AdvancedRTSGameLayer__new_18 (RemoteInfo__sget_REMOTE_INFO) (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER) (AdvancedRTSProperties__s_createPropertiesSimulated_0) (jgetf_NULL_GROUP_ARRAY (GroupFactory__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Health__sget_NULL_HEALTH) (NullRTSFormInputFactory__s_getInstance_0) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (NullIndexedAnimationFactory__s_getFactoryInstance_0) (RectangleFactory__sget_SINGLETON) 0:i64 0:i64 (TileLayerPositionIntoViewPosition__new_0))
# jsig AdvancedRTSGameLayer__init_18 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AdvancedRTSGameLayer__init_18 (this p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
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
    let p_viewPosition = (jI p_viewPosition)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_parentLayer : i64 = p_parentLayer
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
    local l_viewPosition : i64 = p_viewPosition
    (RTSLayer__init_16 this (deref l_remoteInfo) (deref l_groupInterface) (deref l_rootName) (deref l_name) (deref l_healthInterface) (deref l_rtsFormInput) (deref l_animationInterfaceFactoryInterface) (deref l_emptyAnimationInterfaceFactoryInterface) (deref l_baseAnimationInterfaceFactoryInterface) (deref l_buildAnimationInterfaceFactoryInterface) (deref l_verticleBuildAnimationInterfaceFactoryInterface) (deref l_proceduralAnimationInterfaceFactoryInterface) (deref l_rectangle) (deref l_x) (deref l_y) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__initFields this)
    (jm_setVisible_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypointBehavior_1__hO__xWaypointBehaviorBase this (WaypointBehaviorBase__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__uset_shakeListener this (jgetf_shakeListener (deref l_advancedRTSProperties)))
    (AdvancedRTSGameLayer__uset_vibration this (jgetf_vibration (deref l_advancedRTSProperties)))
    (AdvancedRTSGameLayer__uset_duration this (jgetf_duration (deref l_advancedRTSProperties)))
    (jm_setParentLayer_1__hO__xPathFindingLayerInterface this (deref l_parentLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedRTSGameLayer__new_18 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AdvancedRTSGameLayer__new_18 (p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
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
    let p_viewPosition = (jI p_viewPosition)
    (AdvancedRTSGameLayer__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedRTSGameLayer) (deref jsize_AdvancedRTSGameLayer))
    (AdvancedRTSGameLayer__init_18 (deref this) p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvancedRTSGameLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap i64 i64 -> i64
fn AdvancedRTSGameLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (RTSLayer__m_updateWaypointBehavior_1__hO__xBasicGeographicMap this (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAllBinaryGameLayerManager_1__hU (jm_getWaypoint_0 (jm_getWaypointBehavior_0 this)) (AdvancedRTSGameLayer__uget_allBinaryGameLayerManagerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedRTSGameLayer__m_initVisibility_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn AdvancedRTSGameLayer__m_initVisibility_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_advancedRTSPlayerLayerInterface : i64 = (deref l_rtsPlayerLayerInterface)
    if (jt (jb ((jt (jm_isLocalPlayer_0 (deref l_advancedRTSPlayerLayerInterface))) or (jt (jb ((jm_getGameType_0 (deref l_advancedRTSPlayerLayerInterface)) == (jgetf_BOT (GameTypeFactory__s_getInstance_0))))))))
        (jm_setVisible_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setVisible_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AdvancedRTSGameLayer__m_construct_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn AdvancedRTSGameLayer__m_construct_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    (RTSLayer__m_construct_1__hO__xRTSPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initVisibility_1__hO__xRTSPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hU (BuildingEventHandler__s_getInstance_0) (jm_getWaypoint_0 (jm_getWaypointBehavior_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedRTSGameLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn AdvancedRTSGameLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (RTSLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeListener_1__hU (BuildingEventHandler__s_getInstance_0) (jm_getWaypoint_0 (jm_getWaypointBehavior_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (BuildingEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addListener_1__hO (DestroyedEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_destroyAndClear_1__hU (RTSLayerUtil__s_getInstance_0) (jm_getOwnedWaypointList_0 (jm_getWaypointBehavior_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AdvancedRTSGameLayer__m_getParentLayer_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getParentLayer_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__uget_parentLayer this)
# jsig AdvancedRTSGameLayer__m_setParentLayer_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn AdvancedRTSGameLayer__m_setParentLayer_1__pO__xPathFindingLayerInterface (this p_parentLayer)
    returning i64
    let this = (jI this)
    let p_parentLayer = (jI p_parentLayer)
    local l_parentLayer : i64 = p_parentLayer
    (AdvancedRTSGameLayer__uset_parentLayer this (deref l_parentLayer))
    return 0:i64
# jsig AdvancedRTSGameLayer__m_getWaypointBehavior_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getWaypointBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__uget_waypointBehaviorBase this)
# jsig AdvancedRTSGameLayer__m_setWaypointBehavior_1__pO__xWaypointBehaviorBase i64 i64 -> i64
fn AdvancedRTSGameLayer__m_setWaypointBehavior_1__pO__xWaypointBehaviorBase (this p_unitWaypointHelper)
    returning i64
    let this = (jI this)
    let p_unitWaypointHelper = (jI p_unitWaypointHelper)
    local l_unitWaypointHelper : i64 = p_unitWaypointHelper
    (AdvancedRTSGameLayer__uset_waypointBehaviorBase this (deref l_unitWaypointHelper))
    return 0:i64
# jsig AdvancedRTSGameLayer__m_getWaypointLogHelper_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getWaypointLogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__uget_waypointLogHelperP this)
# jsig AdvancedRTSGameLayer__m_getWaypoint2LogHelper_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getWaypoint2LogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__uget_waypoint2LogHelperP this)
# jsig AdvancedRTSGameLayer__m_getWaypointRunnableLogHelper_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getWaypointRunnableLogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedRTSGameLayer__uget_waypointRunnableLogHelperP this)
# jsig AdvancedRTSGameLayer__m_shouldAddWaypointFromBuilding_0 i64 -> i64
fn AdvancedRTSGameLayer__m_shouldAddWaypointFromBuilding_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AdvancedRTSGameLayer__uget_parentLayer this) != (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))))
        local l_parentAdvancedRTSGameLayer : i64 = (AdvancedRTSGameLayer__uget_parentLayer this)
        if (jt (jb ((jm_getType_0 (deref l_parentAdvancedRTSGameLayer)) != 1:i64)))
            return 1:i64
        _;
    return 0:i64
# jsig AdvancedRTSGameLayer__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn AdvancedRTSGameLayer__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getType_0 this) != 1:i64)))
        return 1:i64
    return 0:i64
# jsig AdvancedRTSGameLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn AdvancedRTSGameLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buildingDirection : i64 = (jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (GeographicMapDirectionUtil__s_getInstance_0) (deref l_geographicMapCellPosition) (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleInfo : i64 = (jm_getAngleInfoP_0 (jm_getRotationAnimationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (jm_adjustAngleToFrameAngle_1__hI (FrameUtil__s_getInstance_0) (ji ((jm_getAngle_0 (deref l_angleInfo)) + 90:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyEventFactory : i64 = (GameKeyEventFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_buildingDirection) == (jgetf_UP (DirectionFactory__s_getInstance_0)))))
        (jm_buildingAbove_1__hO (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((deref l_angle) > 180:i64))) and (jt (jb ((deref l_angle) < 360:i64))))))
            (jm_buildingChaseLeft_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_LEFT)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_angle) <= 190:i64)))
                return 1:i64
            _;
        else
            (jm_buildingChaseRight_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_RIGHT)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_angle) >= 170:i64)))
                return 1:i64
            _;
        _;
    else
        if (jt (jb ((deref l_buildingDirection) == (jgetf_DOWN (DirectionFactory__s_getInstance_0)))))
            (jm_buildingDown_1__hO (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_angle) > 180:i64))) and (jt (jb ((deref l_angle) < 360:i64))))))
                (jm_buildingChaseLeft_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_RIGHT)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_angle) > 315:i64)))
                    return 1:i64
                _;
            else
                (jm_buildingChaseRight_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_LEFT)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_angle) < 45:i64)))
                    return 1:i64
                _;
            _;
        else
            if (jt (jb ((deref l_buildingDirection) == (jgetf_LEFT (DirectionFactory__s_getInstance_0)))))
                (jm_buildingLeft_0 (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((jt (jb ((deref l_angle) > 90:i64))) and (jt (jb ((deref l_angle) < 270:i64))))))
                    (jm_buildingChaseDown_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_LEFT)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (jb ((deref l_angle) < 135:i64)))
                        return 1:i64
                    _;
                else
                    (jm_buildingChaseUp_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_RIGHT)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (jb ((deref l_angle) > 45:i64)))
                        return 1:i64
                    _;
                _;
            else
                if (jt (jb ((deref l_buildingDirection) == (jgetf_RIGHT (DirectionFactory__s_getInstance_0)))))
                    (jm_buildingRight_0 (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (jb ((jt (jb ((deref l_angle) > 90:i64))) and (jt (jb ((deref l_angle) < 270:i64))))))
                        (jm_buildingChaseDown_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_RIGHT)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        if (jt (jb ((deref l_angle) > 225:i64)))
                            return 1:i64
                        _;
                    else
                        (jm_buildingChaseUp_2__hOI (AdvancedRTSGameLayer__uget_rtsLayer2LogHelper this) this (deref l_angle))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_LEFT)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        if (jt (jb ((jt (jb ((deref l_angle) < 315:i64))) and (jt (jb ((deref l_angle) > 180:i64))))))
                            return 1:i64
                        _;
                    _;
                else
                    return 1:i64
                _;
            _;
        _;
    return 0:i64
# jsig AdvancedRTSGameLayer__m_getSurroundingGeographicMapCellPositionList_0 i64 -> i64
fn AdvancedRTSGameLayer__m_getSurroundingGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    local l_geographicMapCompositeInterface : i64 = (AdvancedRTSGameLayer__uget_allBinaryGameLayerManagerP this)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xBasicGeographicMap (AdvancedRTSGameLayer__uget_geographicMapCellPositionAreaBase this) (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getSurroundingGeographicMapCellPositionList_0 (AdvancedRTSGameLayer__uget_geographicMapCellPositionAreaBase this))
# jsig AdvancedRTSGameLayer__m_setSelected_1__pZ i64 i64 -> i64
fn AdvancedRTSGameLayer__m_setSelected_1__pZ (this p_selected)
    returning i64
    let this = (jI this)
    let p_selected = (jI p_selected)
    local l_selected : i64 = p_selected
    (RTSLayer__m_setSelected_1__hZ this (deref l_selected))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AdvancedRTSGameLayer__uget_debug this))
        if (jt (deref l_selected))
            (AdvancedRTSGameLayer__uset_waypointLogHelperP this (WaypointSelectedLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (AdvancedRTSGameLayer__uset_waypoint2LogHelperP this (Waypoint2SelectedLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (AdvancedRTSGameLayer__uset_waypointRunnableLogHelperP this (WaypointRunnableSelectedLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (AdvancedRTSGameLayer__uset_waypointLogHelperP this (WaypointLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (AdvancedRTSGameLayer__uset_waypoint2LogHelperP this (Waypoint2LogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (AdvancedRTSGameLayer__uset_waypointRunnableLogHelperP this (WaypointRunnableLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig AdvancedRTSGameLayer__m_onDestroyed_1__pO__xDestroyedEvent i64 i64 -> i64
fn AdvancedRTSGameLayer__m_onDestroyed_1__pO__xDestroyedEvent (this p_destroyedEvent)
    returning i64
    let this = (jI this)
    let p_destroyedEvent = (jI p_destroyedEvent)
    local l_destroyedEvent : i64 = p_destroyedEvent
    loop ()
        local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_destroyedEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_layerInterface) == this)))
            (jm_removeListener_1__hO (DestroyedEventHandler__s_getInstance_0) this)
            if ((deref jexc) != 0:i64)
                break;
            local l_waypoint : i64 = (jm_getWaypoint_0 (jm_getWaypointBehavior_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_reset_0 (deref l_waypoint))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AdvancedRTSGameLayer__uget_logUtil this) (jgetf_EXCEPTION (AdvancedRTSGameLayer__uget_commonStrings this)) this (jr_str "onDestroyed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


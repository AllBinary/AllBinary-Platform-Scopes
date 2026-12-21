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
# jpackage org.allbinary.game.layer.unit
# jclass UnitLayer extends AdvancedRTSGameLayer implements BuildingEventListenerInterface TrackingEventListenerInterface
# jfield UnitLayer basicColorFactory groupCommonFactory layerPartialCellPositionsUtil layerDistanceUtil angleFactory cellPositionFactory maxResourceLoad vehicleProperties accelerationBasicDecimal decelerationBasicDecimal trackingEvent damageFloaters damageFloatersPaintableInterface healthBar moveSoundInterface initResourceAnimation resourceAnimation initPathAnimation pathAnimation captionAnimationHelper decalAnimation waypointLayerInterfaceFactoryInterface resourceLoad weaponRange rtsLogHelper rotationAnimationInterfaceP movementAngle steeringInsideGeographicMapCellPosition sensorGeographicMapCellPositionList CAPITAL_EVENT
global UnitLayer__sinit = 0:i64
global UnitLayer__sv_partialPositionList = 0:i64
# jsig UnitLayer__sget_partialPositionList -> i64
fn UnitLayer__sget_partialPositionList ()
    returning i64
    (UnitLayer__clinit)
    return (deref UnitLayer__sv_partialPositionList)
# jsig UnitLayer__sset_partialPositionList i64 -> i64
fn UnitLayer__sset_partialPositionList (v)
    returning i64
    let v = (jI v)
    (UnitLayer__clinit)
    UnitLayer__sv_partialPositionList = v
    return v
global UnitLayer__sv_SENSOR_RANGE_MULTIPLIER = 0:i64
# jsig UnitLayer__sget_SENSOR_RANGE_MULTIPLIER -> i64
fn UnitLayer__sget_SENSOR_RANGE_MULTIPLIER ()
    returning i64
    (UnitLayer__clinit)
    return (deref UnitLayer__sv_SENSOR_RANGE_MULTIPLIER)
# jsig UnitLayer__sset_SENSOR_RANGE_MULTIPLIER i64 -> i64
fn UnitLayer__sset_SENSOR_RANGE_MULTIPLIER (v)
    returning i64
    let v = (jI v)
    (UnitLayer__clinit)
    UnitLayer__sv_SENSOR_RANGE_MULTIPLIER = v
    return v
global UnitLayer__sv_MOVE = 0:i64
# jsig UnitLayer__sget_MOVE -> i64
fn UnitLayer__sget_MOVE ()
    returning i64
    (UnitLayer__clinit)
    return (deref UnitLayer__sv_MOVE)
# jsig UnitLayer__sset_MOVE i64 -> i64
fn UnitLayer__sset_MOVE (v)
    returning i64
    let v = (jI v)
    (UnitLayer__clinit)
    UnitLayer__sv_MOVE = v
    return v
# jsig UnitLayer__clinit -> i64
fn UnitLayer__clinit ()
    returning i64
    if ((deref UnitLayer__sinit) != 0:i64)
        return 0:i64
    UnitLayer__sinit = 1:i64
    (AdvancedRTSGameLayer__clinit)
    UnitLayer__sv_partialPositionList = (BasicArrayListS__new_1 4:i64)
    UnitLayer__sv_SENSOR_RANGE_MULTIPLIER = 6:i64
    UnitLayer__sv_MOVE = (jr_str "Moving")
    return 0:i64
# jsig UnitLayer__initFields i64 -> i64
fn UnitLayer__initFields (this)
    returning i64
    let this = (jI this)
    (UnitLayer__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_groupCommonFactory this (GroupCommonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_layerPartialCellPositionsUtil this (LayerPartialCellPositionsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_layerDistanceUtil this (LayerDistanceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_angleFactory this (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_cellPositionFactory this (CellPositionFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_accelerationBasicDecimal this (BasicDecimal__new_1 1600:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_decelerationBasicDecimal this (BasicDecimal__new_1 -1000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_resourceAnimation this (jm_getInstance_1__hI (NullIndexedAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_pathAnimation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_captionAnimationHelper this (CaptionAnimationHelper__new_5 (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (LayerCaptionResources__s_getInstance_0))) 0:i64) -23:i64 -25:i64 6:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_resourceLoad this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_rtsLogHelper this (RTSLayerLogHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_movementAngle this (jgetf_NOT_ANGLE (UnitLayer__uget_angleFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_steeringInsideGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_sensorGeographicMapCellPositionList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_CAPITAL_EVENT this (CapitalEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__init_25 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn UnitLayer__init_25 (this p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_vehicleProperties p_healthInterface p_maxResourceLoad p_moveSoundInterface p_waypointLayerInterfaceFactoryInterface p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_decalAnimationInterfaceFactoryInterface p_resourceAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_direction p_x p_y p_z p_viewPosition)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_advancedRTSProperties = (jI p_advancedRTSProperties)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_vehicleProperties = (jI p_vehicleProperties)
    let p_healthInterface = (jI p_healthInterface)
    let p_maxResourceLoad = (jI p_maxResourceLoad)
    let p_moveSoundInterface = (jI p_moveSoundInterface)
    let p_waypointLayerInterfaceFactoryInterface = (jI p_waypointLayerInterfaceFactoryInterface)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_emptyAnimationInterfaceFactoryInterface = (jI p_emptyAnimationInterfaceFactoryInterface)
    let p_baseAnimationInterfaceFactoryInterface = (jI p_baseAnimationInterfaceFactoryInterface)
    let p_buildAnimationInterfaceFactoryInterface = (jI p_buildAnimationInterfaceFactoryInterface)
    let p_verticleBuildAnimationInterfaceFactoryInterface = (jI p_verticleBuildAnimationInterfaceFactoryInterface)
    let p_decalAnimationInterfaceFactoryInterface = (jI p_decalAnimationInterfaceFactoryInterface)
    let p_resourceAnimationInterfaceFactoryInterface = (jI p_resourceAnimationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_direction = (jI p_direction)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    let p_viewPosition = (jI p_viewPosition)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_parentLayer : i64 = p_parentLayer
    local l_advancedRTSProperties : i64 = p_advancedRTSProperties
    local l_groupInterface : i64 = p_groupInterface
    local l_rootName : i64 = p_rootName
    local l_name : i64 = p_name
    local l_vehicleProperties : i64 = p_vehicleProperties
    local l_healthInterface : i64 = p_healthInterface
    local l_maxResourceLoad : i64 = p_maxResourceLoad
    local l_moveSoundInterface : i64 = p_moveSoundInterface
    local l_waypointLayerInterfaceFactoryInterface : i64 = p_waypointLayerInterfaceFactoryInterface
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    local l_emptyAnimationInterfaceFactoryInterface : i64 = p_emptyAnimationInterfaceFactoryInterface
    local l_baseAnimationInterfaceFactoryInterface : i64 = p_baseAnimationInterfaceFactoryInterface
    local l_buildAnimationInterfaceFactoryInterface : i64 = p_buildAnimationInterfaceFactoryInterface
    local l_verticleBuildAnimationInterfaceFactoryInterface : i64 = p_verticleBuildAnimationInterfaceFactoryInterface
    local l_decalAnimationInterfaceFactoryInterface : i64 = p_decalAnimationInterfaceFactoryInterface
    local l_resourceAnimationInterfaceFactoryInterface : i64 = p_resourceAnimationInterfaceFactoryInterface
    local l_proceduralAnimationInterfaceFactoryInterface : i64 = p_proceduralAnimationInterfaceFactoryInterface
    local l_rectangle : i64 = p_rectangle
    local l_direction : i64 = p_direction
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_viewPosition : i64 = p_viewPosition
    (AdvancedRTSGameLayer__init_18 this (deref l_remoteInfo) (deref l_parentLayer) (deref l_advancedRTSProperties) (deref l_groupInterface) (deref l_rootName) (deref l_name) (deref l_healthInterface) (WaypointRTSFormInput__new_2 (deref l_groupInterface) 1:i64) (deref l_animationInterfaceFactoryInterface) (deref l_emptyAnimationInterfaceFactoryInterface) (deref l_baseAnimationInterfaceFactoryInterface) (deref l_buildAnimationInterfaceFactoryInterface) (deref l_verticleBuildAnimationInterfaceFactoryInterface) (deref l_proceduralAnimationInterfaceFactoryInterface) (deref l_rectangle) (deref l_x) (deref l_y) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__initFields this)
    (jm_setCollidableInferface_1__hO__xCollidableUnitBehavior this (CollidableUnitBehavior__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_waypointLayerInterfaceFactoryInterface this (deref l_waypointLayerInterfaceFactoryInterface))
    (UnitLayer__uset_maxResourceLoad this (jm_shortValue_0 (deref l_maxResourceLoad)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_moveSoundInterface this (deref l_moveSoundInterface))
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_DAMAGE_FLOATERS (GameFeatureFactory__s_getInstance_0))))
        (UnitLayer__uset_damageFloaters this (PtsDamageFloaters__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (UnitLayer__uset_damageFloatersPaintableInterface this (UnitLayer__uget_damageFloaters this))
        _;
    else
        (UnitLayer__uset_damageFloatersPaintableInterface this (NullPaintable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (UnitLayer__uset_damageFloaters this (DamageFloaters__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_HEALTH_BARS (GameFeatureFactory__s_getInstance_0))))
        (UnitLayer__uset_healthBar this (HealthBar__new_4 this (jm_getHealthInterface_0 this) (HealthBarTwodAnimation__new_2 this (jgetf_BOTTOMLEFT (BasicHudFactory__s_getInstance_0))) -1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (UnitLayer__uset_healthBar this (NullPaintable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (UnitLayer__uset_decalAnimation this (jm_getInstance_1__hI (deref l_decalAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_initResourceAnimation this (jm_getInstance_1__hI (deref l_resourceAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO__xDirection (UnitLayer__uget_initResourceAnimation this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO__xDirection (UnitLayer__uget_decalAnimation this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_rotationAnimationInterfaceP this (UnitLayer__uget_indexedButShouldBeRotationAnimationInterface this))
    (jm_setFrameByDirection_1__hO__xDirection (UnitLayer__uget_rotationAnimationInterfaceP this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxLevel_1__hI this 12:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_vehicleProperties this (deref l_vehicleProperties))
    (UnitLayer__uset_trackingEvent this (TrackingEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_initPathAnimation this (PathAnimation__new_2 this (LinePathRelativeAnimation__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__new_25 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn UnitLayer__new_25 (p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_vehicleProperties p_healthInterface p_maxResourceLoad p_moveSoundInterface p_waypointLayerInterfaceFactoryInterface p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_decalAnimationInterfaceFactoryInterface p_resourceAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_direction p_x p_y p_z p_viewPosition)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_advancedRTSProperties = (jI p_advancedRTSProperties)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_vehicleProperties = (jI p_vehicleProperties)
    let p_healthInterface = (jI p_healthInterface)
    let p_maxResourceLoad = (jI p_maxResourceLoad)
    let p_moveSoundInterface = (jI p_moveSoundInterface)
    let p_waypointLayerInterfaceFactoryInterface = (jI p_waypointLayerInterfaceFactoryInterface)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_emptyAnimationInterfaceFactoryInterface = (jI p_emptyAnimationInterfaceFactoryInterface)
    let p_baseAnimationInterfaceFactoryInterface = (jI p_baseAnimationInterfaceFactoryInterface)
    let p_buildAnimationInterfaceFactoryInterface = (jI p_buildAnimationInterfaceFactoryInterface)
    let p_verticleBuildAnimationInterfaceFactoryInterface = (jI p_verticleBuildAnimationInterfaceFactoryInterface)
    let p_decalAnimationInterfaceFactoryInterface = (jI p_decalAnimationInterfaceFactoryInterface)
    let p_resourceAnimationInterfaceFactoryInterface = (jI p_resourceAnimationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_direction = (jI p_direction)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    let p_viewPosition = (jI p_viewPosition)
    (UnitLayer__clinit)
    local this : i64 = (jnew (deref jcid_UnitLayer) (deref jsize_UnitLayer))
    (UnitLayer__init_25 (deref this) p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_vehicleProperties p_healthInterface p_maxResourceLoad p_moveSoundInterface p_waypointLayerInterfaceFactoryInterface p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_decalAnimationInterfaceFactoryInterface p_resourceAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_direction p_x p_y p_z p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn UnitLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (AdvancedRTSGameLayer__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager (UnitLayer__uget_initPathAnimation this) (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap i64 i64 -> i64
fn UnitLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (deref l_hashtable) (jgetf_ID (UnitLayer__uget_groupCommonFactory this)) (jm_getGroupInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUO (deref l_hashtable) (Layer__sget_ID) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (deref l_hashtable) (AllBinaryGameLayerManager__sget_ID) (UnitLayer__uget_allBinaryGameLayerManagerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypointBehavior_1__hO__xUnitWaypointBehavior2 this (UnitWaypointBehavior2__new_2 this (jm_getNextInstance_4__hOUUU (UnitLayer__uget_waypointLayerInterfaceFactoryInterface this) (deref l_hashtable) (UnitLayer__uget_x this) (UnitLayer__uget_y this) (UnitLayer__uget_z this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_waypoint : i64 = (do (if (jt (J2MEUtil__s_isHTML_0)) (MultipassNoCacheWaypoint__new_2 this (AttackSound__s_getInstance_0))) (else (NoCacheWaypoint__new_2 this (AttackSound__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypoint_1__hO__xWaypointBase (jm_getWaypointBehavior_0 this) (deref l_waypoint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__m_updateWaypointBehavior_1__hO__xBasicGeographicMap this (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initRangeHack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_construct_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn UnitLayer__m_construct_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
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
    (jm_addListenerInterface_1__hO (WaypointEventHandlerFactory__s_getInstance_1__hU (jr_aget (jm_getGroupInterface_0 this) 0:i64)) (jm_getUnitWaypointBehavior_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (BuildingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPathGeographicMapCellPosition_1__hO (jm_getUnitWaypointBehavior_0 this) (jm_getCurrentGeographicMapCellPosition_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateSensorGeographicMapCellPositionList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLastPathGeographicMapCellPosition_1__hU (jm_getUnitWaypointBehavior_0 this) (jm_getCurrentPathGeographicMapCellPosition_0 (jm_getUnitWaypointBehavior_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_updateSensorGeographicMapCellPositionList_0 i64 -> i64
fn UnitLayer__m_updateSensorGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_shouldProcess_0 (VisibleCellPositionsSingleton__s_getInstance_0)))
        local l_currentGeographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clear_0 (UnitLayer__uget_sensorGeographicMapCellPositionList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xGeographicMapCellPosition (UnitLayer__uget_sensorGeographicMapCellPositionList this) (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_sensorRange : i64 = (ji ((UnitLayer__uget_weaponRange this) * (UnitLayer__sget_SENSOR_RANGE_MULTIPLIER)))
        local l_geographicMapCompositeInterface : i64 = (UnitLayer__uget_allBinaryGameLayerManagerP this)
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalCells : i64 = (jidiv (jidiv (deref l_sensorRange) (jm_getCellHeight_0 (deref l_tiledLayer))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_column : i64 = (jm_getColumn_0 (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_row : i64 = (jm_getRow_0 (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lastColumn : i64 = (ji ((deref l_column) + (deref l_totalCells)))
        local l_lastRow : i64 = (ji ((deref l_row) + (deref l_totalCells)))
        if (jt (jb ((deref l_lastColumn) > (jm_getColumns_0 (deref l_tiledLayer)))))
            l_lastColumn = (jm_getColumns_0 (deref l_tiledLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((deref l_lastRow) > (jm_getRows_0 (deref l_tiledLayer)))))
            l_lastRow = (jm_getRows_0 (deref l_tiledLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_firstColumn : i64 = (ji ((deref l_column) - (deref l_totalCells)))
        local l_firstRow : i64 = (ji ((deref l_row) - (deref l_totalCells)))
        if (jt (jb ((deref l_firstColumn) < 0:i64)))
            l_firstColumn = 0:i64
            _;
        if (jt (jb ((deref l_firstRow) < 0:i64)))
            l_firstRow = 0:i64
            _;
        local l_index : i64 = (ji ((deref l_lastColumn) - 1:i64))
        local jfirst_N106241 : bool = true
        loop ()
            if (not (deref jfirst_N106241))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N106241 = false
            if (not (jt (jb ((deref l_index) >= (deref l_firstColumn)))))
                break;
            local l_index2 : i64 = (ji ((deref l_lastRow) - 1:i64))
            local jfirst_N106249 : bool = true
            loop ()
                if (not (deref jfirst_N106249))
                    l_index2 = (ji ((deref l_index2) - 1:i64))
                    _;
                jfirst_N106249 = false
                if (not (jt (jb ((deref l_index2) >= (deref l_firstRow)))))
                    break;
                local l_geographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_index) (deref l_index2))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (UnitLayer__uget_sensorGeographicMapCellPositionList this) (deref l_geographicMapCellPosition))))
                    (jm_add_1__hO__xGeographicMapCellPosition (UnitLayer__uget_sensorGeographicMapCellPositionList this) (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_getSensorGeographicMapCellPositionList_0 i64 -> i64
fn UnitLayer__m_getSensorGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_sensorGeographicMapCellPositionList this)
# jsig UnitLayer__m_select_0 i64 -> i64
fn UnitLayer__m_select_0 (this)
    returning i64
    let this = (jI this)
    (UnitLayer__uset_pathAnimation this (UnitLayer__uget_initPathAnimation this))
    (AdvancedRTSGameLayer__m_select_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_deselect_0 i64 -> i64
fn UnitLayer__m_deselect_0 (this)
    returning i64
    let this = (jI this)
    (UnitLayer__uset_pathAnimation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__m_deselect_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_setSelected_1__pZ i64 i64 -> i64
fn UnitLayer__m_setSelected_1__pZ (this p_selected)
    returning i64
    let this = (jI this)
    let p_selected = (jI p_selected)
    local l_selected : i64 = p_selected
    (AdvancedRTSGameLayer__m_setSelected_1__hZ this (deref l_selected))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_selected))
        if (jt (UnitLayer__uget_debug this))
            (UnitLayer__uset_rtsLogHelper this (RTSLayerSelectedLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (UnitLayer__uset_rtsLayer2LogHelper this (RTSLayer2SelectedLogHelper__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (UnitLayer__uget_debug this))
            (UnitLayer__uset_rtsLogHelper this (RTSLayerLogHelper__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (UnitLayer__uset_rtsLayer2LogHelper this (RTSLayer2LogHelper__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList i64 i64 -> i64
fn UnitLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList (this p_pathsList)
    returning i64
    let this = (jI this)
    let p_pathsList = (jI p_pathsList)
    local l_pathsList : i64 = p_pathsList
    (jm_setClosestGeographicMapCellHistory_2__hOO (UnitLayer__uget_rtsLogHelper this) this (deref l_pathsList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_closestIndex : i64 = -1:i64
    local l_shortestDistance : i64 = (Integer__sget_MAX_VALUE)
    local l_currentDistance : i64 = (Integer__sget_MAX_VALUE)
    local l_index : i64 = (ji ((jm_size_0 (deref l_pathsList)) - 1:i64))
    local jfirst_N107275 : bool = true
    loop ()
        if (not (deref jfirst_N107275))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N107275 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_geographicMapCellPositionBasicArrayList : i64 = (jm_get_1__hI (deref l_pathsList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = (jm_get_1__hI (deref l_geographicMapCellPositionBasicArrayList) (ji ((jm_size_0 (deref l_geographicMapCellPositionBasicArrayList)) - 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        l_currentDistance = (jm_getDistanceAt_2__hOU (UnitLayer__uget_layerDistanceUtil this) this (jm_getMidPoint_0 (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_currentDistance) < (deref l_shortestDistance))))
            l_shortestDistance = (deref l_currentDistance)
            l_closestIndex = (deref l_index)
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_closestIndex) >= 0:i64)))
        local l_geographicMapCellPositionBasicArrayList : i64 = (jm_get_1__hI (deref l_pathsList) (deref l_closestIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapCellPosition : i64 = (jm_get_1__hI (deref l_geographicMapCellPositionBasicArrayList) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_teleportTo_1__hO__xGeographicMapCellPosition this (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList i64 i64 i64 -> i64
fn UnitLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList (this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_geographicMapCellPositionBasicArrayList = (jI p_geographicMapCellPositionBasicArrayList)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_geographicMapCellPositionBasicArrayList : i64 = p_geographicMapCellPositionBasicArrayList
    (jm_trackAll_1__hO__xBasicArrayList (deref l_geographicMapCellHistory) (deref l_geographicMapCellPositionBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_onMovement_1__pO__xTrackingEvent i64 i64 -> i64
fn UnitLayer__m_onMovement_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    loop ()
        local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_trackingEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_layerInterface)) 0:i64) != (jr_aget (jm_getGroupInterface_0 this) 0:i64))))
            (jm_add_1__hO__xAdvancedRTSGameLayer (jm_getPossibleTargetList_0 (jm_getUnitWaypointBehavior_0 this)) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onMovementFound_1__hO (deref l_layerInterface) (jm_getTrackingEvent_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (UnitLayer__uget_logUtil this) (jgetf_EXCEPTION (UnitLayer__uget_commonStrings this)) this (jr_str "onMovement") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_onMovementFound_1__pO__xTrackingEvent i64 i64 -> i64
fn UnitLayer__m_onMovementFound_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    local l_layerInterface : i64 = (jm_getLayerInterface_0 (deref l_trackingEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_layerInterface)) 0:i64) != (jr_aget (jm_getGroupInterface_0 this) 0:i64))))
        (jm_add_1__hO__xAdvancedRTSGameLayer (jm_getPossibleTargetList_0 (jm_getUnitWaypointBehavior_0 this)) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_initRangeHack_0 i64 -> i64
fn UnitLayer__m_initRangeHack_0 (this)
    returning i64
    let this = (jI this)
    local l_basicWeaponPart : i64 = (jr_aget (jm_getPartInterfaceArray_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_weaponProperties : i64 = (jm_getWeaponProperties_0 (deref l_basicWeaponPart))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_weaponRange this (jm_getRange_0 (deref l_weaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitLayer__uset_initRangeAnimation this (AdjustedCircleAnimation__s_createW_4__hIIIU (UnitLayer__uget_weaponRange this) (UnitLayer__uget_weaponRange this) (jm_getWidth_0 this) (jgetf_GREEN (UnitLayer__uget_basicColorFactory this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sensorRange : i64 = (ji ((UnitLayer__uget_weaponRange this) * (UnitLayer__sget_SENSOR_RANGE_MULTIPLIER)))
    (UnitLayer__uset_initSensorRangeAnimation this (AdjustedCircleAnimation__s_createW_4__hIIIU (deref l_sensorRange) (deref l_sensorRange) (jm_getWidth_0 this) (jgetf_RED (UnitLayer__uget_basicColorFactory this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initRange_1__hI (jm_getUnitWaypointBehavior_0 this) (UnitLayer__uget_weaponRange this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_delay (UnitLayer__uget_fireTimeHelper this) (ji (jm_getReloadTime_0 (deref l_weaponProperties))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn UnitLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
        if (jt (jm_isReadyForExplosion_0 this))
            local l_currentFrame : i64 = (jm_getFrame_0 (UnitLayer__uget_destroyAnimationInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_size : i64 = (ji ((jm_getSize_0 (UnitLayer__uget_destroyAnimationInterface this)) - 1:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_currentFrame) == (deref l_size))))
                if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
                    (jm_setDestroyed_1__hZ this 1:i64)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                (jm_nextFrame_0 (UnitLayer__uget_destroyAnimationInterface this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_setAnimationInterface_1__hU this (UnitLayer__uget_destroyAnimationInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (ExplosionBasicSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_onSmallShakeEvent_0 (UnitLayer__uget_shakeListener this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_vibrate_3__hUII (UnitLayer__uget_vibration this) (UnitLayer__uget_duration this) 0:i64 0:i64)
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
    (jm_tick_0 (UnitLayer__uget_captionAnimationHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processTick_1__hO__xAllBinaryLayerManager (jm_getUnitWaypointBehavior_0 this) (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_teleportTo_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn UnitLayer__m_teleportTo_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_point : i64 = (jm_getMidPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_3__hIIU this (ji ((jm_getX_0 (deref l_point)) - (jm_getHalfWidth_0 this))) (ji ((jm_getY_0 (deref l_point)) - (jm_getHalfHeight_0 this))) (UnitLayer__uget_z this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_getCurrentGeographicMapCellPosition_0 i64 -> i64
fn UnitLayer__m_getCurrentGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    local l_geographicMapCompositeInterface : i64 = (UnitLayer__uget_allBinaryGameLayerManagerP this)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = (jm_getCellPositionAtXY_2__hUU (deref l_geographicMapInterface) (ji ((UnitLayer__uget_x this) + (jm_getHalfWidth_0 this))) (ji ((UnitLayer__uget_y this) + (jm_getHalfHeight_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMap : i64 = (deref l_geographicMapInterface)
    if (jt (jnot (jm_isValid_1__hO__xGeographicMapCellPosition (deref l_raceTrackGeographicMap) (deref l_geographicMapCellPosition))))
        (jthrow (Exception__new_1 (jr_concat (jr_str "Position is not really on the map: ") (jr_strOf (deref l_geographicMapCellPosition)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_geographicMapCellPosition)
# jsig UnitLayer__m_fire_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn UnitLayer__m_fire_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_layerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_layerManager : i64 = p_layerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    if (jt (jm_isTimeTNT_0 (UnitLayer__uget_fireTimeHelper this)))
        (jm_fireAll_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_reload_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_left_0 i64 -> i64
fn UnitLayer__m_left_0 (this)
    returning i64
    let this = (jI this)
    (jm_previousRotation_0 (UnitLayer__uget_initResourceAnimation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_previousRotation_0 (UnitLayer__uget_decalAnimation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_previousRotation_0 (UnitLayer__uget_rotationAnimationInterfaceP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_right_0 i64 -> i64
fn UnitLayer__m_right_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextRotation_0 (UnitLayer__uget_initResourceAnimation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_nextRotation_0 (UnitLayer__uget_decalAnimation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_nextRotation_0 (UnitLayer__uget_rotationAnimationInterfaceP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_down_0 i64 -> i64
fn UnitLayer__m_down_0 (this)
    returning i64
    let this = (jI this)
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isOverXYMaxForwardVelocity_0 (deref l_velocityProperties))))
        (jm_accelerate_1__hO this (UnitLayer__uget_decelerationBasicDecimal this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_up_0 i64 -> i64
fn UnitLayer__m_up_0 (this)
    returning i64
    let this = (jI this)
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isOverXYMaxForwardVelocity_0 (deref l_velocityProperties))))
        (jm_accelerate_1__hO this (UnitLayer__uget_accelerationBasicDecimal this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_initInputProcessors_0 i64 -> i64
fn UnitLayer__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_RIGHT) (SpecialRightGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_LEFT) (SpecialLeftGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM0) (SpecialFireGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_KEY_POUND) (jr_aget (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_DOWN) (SpecialDownGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (UnitLayer__uget_inputProcessorArray this) (Canvas__sget_UP) (SpecialUpGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__m_initInputProcessors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn UnitLayer__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    local l_list : i64 = (jm_getGameKeyEventList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N111740 : bool = true
    loop ()
        if (not (deref jfirst_N111740))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N111740 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = (GameKeyEventUtil__s_getKey_1__hO__xAny (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_processEvent_2__hOU (jr_aget (UnitLayer__uget_inputProcessorArray this) (deref l_key)) (deref l_layerManager) (GameKeyEvent__sget_NONE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_groundFriction_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_move_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_accelerate_1__pO__xBasicDecimal i64 i64 -> i64
fn UnitLayer__m_accelerate_1__pO__xBasicDecimal (this p_accelerate)
    returning i64
    let this = (jI this)
    let p_accelerate = (jI p_accelerate)
    local l_accelerate : i64 = p_accelerate
    (jm_addVelocityi_3__hLII (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this)) (jm_getUnscaled_0 (deref l_accelerate)) (jm_getAngle_0 (jm_getAngleInfoP_0 (UnitLayer__uget_rotationAnimationInterfaceP this))) 90:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_fireAll_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn UnitLayer__m_fireAll_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    local l_angleInfo : i64 = (jm_getAngleInfoP_0 (UnitLayer__uget_rotationAnimationInterfaceP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (ji (ji ((jm_getAngle_0 (deref l_angleInfo)) + (UnitLayer__uget_slightAngle this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (UnitLayer__uget_hashtable this) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 1:i64) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (ji (jm_getValue_0 (jm_getAt_1__hI (AngleFactory__s_getInstance_0) (deref l_angle))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_salvoInterface : i64 = (jr_aget (jm_getPartInterfaceArray_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_3__hOII__xAllBinaryLayerManager_short_short (deref l_salvoInterface) (deref l_layerManager) (jr_i16 (deref l_angle)) (jr_i16 90:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_downgrade_0 i64 -> i64
fn UnitLayer__m_downgrade_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getLevel_0 this) > 1:i64)))
        (AdvancedRTSGameLayer__m_downgrade_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_upgrade_0 i64 -> i64
fn UnitLayer__m_upgrade_0 (this)
    returning i64
    let this = (jI this)
    (AdvancedRTSGameLayer__m_upgrade_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initRangeHack_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_groundFriction_0 i64 -> i64
fn UnitLayer__m_groundFriction_0 (this)
    returning i64
    let this = (jI this)
    local l_vehicleFrictionProperties : i64 = (jm_getVehicleFrictionProperties_0 (jm_getVehicleProperties_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_friction_2__hUI (jm_getVehicleFrictionProperties_0 (jm_getVehicleProperties_0 this)) (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this)) (jm_getTireFrictionNominator_0 (deref l_vehicleFrictionProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_trackTo_1__pS i64 i64 -> i64
fn UnitLayer__m_trackTo_1__pS (this p_reason)
    returning i64
    let this = (jI this)
    let p_reason = (jI p_reason)
    local l_reason : i64 = p_reason
    local l_waypointBehaviorBase : i64 = (UnitLayer__uget_waypointBehaviorBase this)
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = (jm_getNextUnvisitedPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_getMidPoint_0 (deref l_nextUnvisitedPathGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dx : i64 = (ji ((ji ((jm_getXP_0 this) + (jm_getHalfWidth_0 this))) - (jm_getX_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (ji ((ji ((jm_getYP_0 this) + (jm_getHalfHeight_0 this))) - (jm_getY_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_trackTo_5__hOOIIS (UnitLayer__uget_rtsLogHelper this) this (deref l_nextUnvisitedPathGeographicMapCellPosition) (deref l_dx) (deref l_dy) (deref l_reason))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_trackToDXY_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_trackToDXY_2__pII i64 i64 i64 -> i64
fn UnitLayer__m_trackToDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleOfTarget : i64 = 0:i64
    (jm_trackToDXYTargetAngle_3__hIII this (deref l_dx) (deref l_dy) (deref l_angleOfTarget))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_turnTo_3__pIII i64 i64 i64 i64 -> i64
fn UnitLayer__m_turnTo_3__pIII (this p_dx p_dy p_targetAngle)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_targetAngle = (jI p_targetAngle)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_targetAngle : i64 = p_targetAngle
    local l_waypointBehaviorBase : i64 = (UnitLayer__uget_waypointBehaviorBase this)
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = (jm_getNextUnvisitedPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_evading : i64 = 0:i64
    if (jt (jb ((jm_getSensorAction_0 (jm_getUnitWaypointBehavior_0 this)) == (jgetf_EVADE (SensorActionFactory__s_getInstance_0)))))
        (jm_evade_1__hO (UnitLayer__uget_rtsLogHelper this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_evading = 1:i64
        l_targetAngle = (ji ((deref l_targetAngle) + 180:i64))
        _;
    local l_angleInfo : i64 = (jm_getAngleInfoP_0 (UnitLayer__uget_rotationAnimationInterfaceP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (jm_adjustAngleToFrameAngle_1__hI (FrameUtil__s_getInstance_0) (ji ((jm_getAngle_0 (deref l_angleInfo)) - 270:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_turnTo_8__hOIIOIOZI (UnitLayer__uget_rtsLogHelper this) this (deref l_dx) (deref l_dy) (deref l_angleInfo) (deref l_angle) (UnitLayer__uget_movementAngle this) (deref l_evading) (deref l_targetAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyEventFactory : i64 = (GameKeyEventFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_dx) == 0:i64))) and (jt (jb ((deref l_dy) == 0:i64))))))
        (jm_doneMoving_1__hO (UnitLayer__uget_rtsLogHelper this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    else
        if (jt (jb ((ji (jm_getValue_0 (UnitLayer__uget_movementAngle this))) == (deref l_angle))))
            if (jt (jb ((jt (jb ((deref l_dx) > 0:i64))) and (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_LEFT (UnitLayer__uget_angleFactory this))))))))
                (jm_movingLeft_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_dx) < 0:i64))) and (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_RIGHT (UnitLayer__uget_angleFactory this))))))))
                (jm_movingRight_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_dy) > 0:i64))) and (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_UP (UnitLayer__uget_angleFactory this))))))))
                (jm_movingUp_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_dy) < 0:i64))) and (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_DOWN (UnitLayer__uget_angleFactory this))))))))
                (jm_movingDown_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 0:i64
            (jm_currentMoveEnded_1__hO (UnitLayer__uget_rtsLogHelper this) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_LEFT (UnitLayer__uget_angleFactory this))))) or (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_RIGHT (UnitLayer__uget_angleFactory this))))))))
                (jm_handleDeltalY_2__hII this (deref l_dx) (deref l_dy))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_UP (UnitLayer__uget_angleFactory this))))) or (jt (jb ((UnitLayer__uget_movementAngle this) == (jgetf_DOWN (UnitLayer__uget_angleFactory this))))))))
                    (jm_handleDeltalX_2__hII this (deref l_dx) (deref l_dy))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            return 1:i64
        else
            if (jt (jb ((deref l_nextUnvisitedPathGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
                if (jt (jb ((UnitLayer__uget_steeringInsideGeographicMapCellPosition this) != (deref l_nextUnvisitedPathGeographicMapCellPosition))))
                    if (jt (jb ((jt (jb ((jr_iabs (deref l_dx)) > (jr_iabs (deref l_dy))))) and (jt (jb ((deref l_dy) != 0:i64))))))
                        (jm_handleDeltalY_2__hII this (deref l_dx) (deref l_dy))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        if (jt (jb ((deref l_dx) != 0:i64)))
                            (jm_handleDeltalX_2__hII this (deref l_dx) (deref l_dy))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        else
                            (jm_handleDeltalY_2__hII this (deref l_dx) (deref l_dy))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        _;
                    _;
                local l_deltaAngle2 : i64 = (ji ((jm_getValue_0 (UnitLayer__uget_movementAngle this)) - (deref l_angle)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_deltaAngle2) > 0:i64)))
                    (jm_rotateRight_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_RIGHT)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    (jm_rotateLeft_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_LEFT)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                return 1:i64
            else
                (jm_noRotation_1__hO (UnitLayer__uget_rtsLogHelper this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
# jsig UnitLayer__m_handleDeltalX_2__pII i64 i64 i64 -> i64
fn UnitLayer__m_handleDeltalX_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_waypointBehaviorBase : i64 = (UnitLayer__uget_waypointBehaviorBase this)
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = (jm_getNextUnvisitedPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_dx) > 0:i64)))
        (UnitLayer__uset_movementAngle this (jgetf_LEFT (UnitLayer__uget_angleFactory this)))
        (UnitLayer__uset_steeringInsideGeographicMapCellPosition this (deref l_nextUnvisitedPathGeographicMapCellPosition))
        _;
    else
        (UnitLayer__uset_movementAngle this (jgetf_RIGHT (UnitLayer__uget_angleFactory this)))
        (UnitLayer__uset_steeringInsideGeographicMapCellPosition this (deref l_nextUnvisitedPathGeographicMapCellPosition))
        _;
    (jm_handle_2__hOO (UnitLayer__uget_rtsLogHelper this) this (UnitLayer__uget_movementAngle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_handleDeltalY_2__pII i64 i64 i64 -> i64
fn UnitLayer__m_handleDeltalY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_waypointBehaviorBase : i64 = (UnitLayer__uget_waypointBehaviorBase this)
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = (jm_getNextUnvisitedPathGeographicMapCellPosition_0 (deref l_waypointBehaviorBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_dy) > 0:i64)))
        (UnitLayer__uset_movementAngle this (jgetf_UP (UnitLayer__uget_angleFactory this)))
        (UnitLayer__uset_steeringInsideGeographicMapCellPosition this (deref l_nextUnvisitedPathGeographicMapCellPosition))
        _;
    else
        (UnitLayer__uset_movementAngle this (jgetf_DOWN (UnitLayer__uget_angleFactory this)))
        (UnitLayer__uset_steeringInsideGeographicMapCellPosition this (deref l_nextUnvisitedPathGeographicMapCellPosition))
        _;
    (jm_handle_2__hOO (UnitLayer__uget_rtsLogHelper this) this (UnitLayer__uget_movementAngle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_trackToDXYTargetAngle_3__pIII i64 i64 i64 i64 -> i64
fn UnitLayer__m_trackToDXYTargetAngle_3__pIII (this p_dx p_dy p_targetAngle)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_targetAngle = (jI p_targetAngle)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_targetAngle : i64 = p_targetAngle
    local l_list : i64 = (jm_getSteeringVisitorList_0 (jm_getUnitWaypointBehavior_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
        local jfirst_N116705 : bool = true
        loop ()
            if (not (deref jfirst_N116705))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N116705 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            local l_steeringVisitor : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_anyType : i64 = (jm_visit_1__hO (deref l_steeringVisitor) this)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_anyType) == 0:i64)))
                (jm_removeAt_1__hI (deref l_list) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireOrMove_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jnot (jm_turnTo_3__hIII this (deref l_dx) (deref l_dy) (deref l_targetAngle))))
            (jm_fireOrMove_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitLayer__m_fireOrMove_0 i64 -> i64
fn UnitLayer__m_fireOrMove_0 (this)
    returning i64
    let this = (jI this)
    local l_gameKeyEventFactory : i64 = (GameKeyEventFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_needToMove_0 (jm_getUnitWaypointBehavior_0 this)))
        (jm_steeringUp_1__hO (UnitLayer__uget_rtsLayer2LogHelper this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (UnitLayer__uget_showMoreCaptionStates this)) and (jt (jnot (jm_isShowing_0 (UnitLayer__uget_captionAnimationHelper this)))))))
            (jm_update_2__hSU (UnitLayer__uget_captionAnimationHelper this) (UnitLayer__sget_MOVE) (jgetf_GREEN (UnitLayer__uget_basicColorFactory this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOU (deref l_gameKeyEventFactory) this (Canvas__sget_UP)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_update_2__hSU (UnitLayer__uget_captionAnimationHelper this) (jgetf_FIRE (CommonPhoneStrings__s_getInstance_0)) (jgetf_RED (UnitLayer__uget_basicColorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_steeringFireOrStop_1__hO (UnitLayer__uget_rtsLayer2LogHelper this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_allStop_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (jm_getGameKeyEventList_0 this) (jm_getInstanceForKey_2__hOI (deref l_gameKeyEventFactory) this (Canvas__sget_KEY_NUM0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO (TrackingEventHandler__s_getInstance_0) (jm_getTrackingEvent_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_move_0 i64 -> i64
fn UnitLayer__m_move_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_velocityXScaled : i64 = (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)))
        if ((deref jexc) != 0:i64)
            break;
        local l_velocityYScaled : i64 = (jm_getScaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_move_0 (jm_getUnitWaypointBehavior_0 this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_velocityXScaled) != 0:i64))) or (jt (jb ((deref l_velocityYScaled) != 0:i64))))))
            (jm_setMoving_1__hZ (jm_getUnitWaypointBehavior_0 this) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_geographicMapCompositeInterface : i64 = (UnitLayer__uget_allBinaryGameLayerManagerP this)
            local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_getAllDXY_5__hOOIIU (UnitLayer__uget_layerPartialCellPositionsUtil this) (deref l_geographicMapInterface) this (ji (deref l_velocityXScaled)) (ji (deref l_velocityYScaled)) (UnitLayer__s_getPartialpositionlist_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_cellPosition : i64 = (jm_getCellPositionWithDrop_1__hU (DropCellPositionHistory__s_getInstance_0) (UnitLayer__s_getPartialpositionlist_0))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_cellPosition) == (jgetf_NONE (UnitLayer__uget_cellPositionFactory this)))))
                local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
                if ((deref jexc) != 0:i64)
                    break;
                local l_tiledLayerUtil : i64 = (TiledLayerUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                local l_x : i64 = (ji ((UnitLayer__uget_x this) + (ji (deref l_velocityXScaled))))
                local l_y : i64 = (ji ((UnitLayer__uget_y this) + (ji (deref l_velocityYScaled))))
                l_x = (jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_x) (jm_getWidth_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                l_y = (jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_y) (jm_getHeight_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setPosition_3__hIIU this (deref l_x) (deref l_y) (UnitLayer__uget_z this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                local l_allbinaryLayer : i64 = (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (DropCellPositionHistory__s_getInstance_0) (deref l_cellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setMovingFromStopped_1__hZ (jm_getUnitWaypointBehavior_0 this) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addBuildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition (jm_getUnitWaypointBehavior_0 this) (deref l_allbinaryLayer) (deref l_cellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jm_isMoving_0 (jm_getUnitWaypointBehavior_0 this)))
            (jm_fireEvent_1__hO (TrackingEventHandler__s_getInstance_0) (jm_getTrackingEvent_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_setMovingFromStopped_1__hZ (jm_getUnitWaypointBehavior_0 this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jm_isMovingFromStopped_0 (jm_getUnitWaypointBehavior_0 this))) and (jt (jm_isVisible_0 this)))))
            (jm_add_1__hO (SecondaryPlayerQueueFactory__s_getInstance_0) (UnitLayer__uget_moveSoundInterface this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (UnitLayer__uget_logUtil this) (jgetf_EXCEPTION (UnitLayer__uget_commonStrings this)) this (jr_str "move") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_allStop_0 i64 -> i64
fn UnitLayer__m_allStop_0 (this)
    returning i64
    let this = (jI this)
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (jm_getVehicleProperties_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn UnitLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jm_isVisible_0 this))
        (AdvancedRTSGameLayer__m_paint_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewPosition : i64 = (jm_getViewPosition_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewX : i64 = (jm_getX_0 (deref l_viewPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewY : i64 = (jm_getY_0 (deref l_viewPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_decalAnimation this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_rangeAnimation this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_sensorRangeAnimation this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paint_1__hO__xGraphics (UnitLayer__uget_damageFloatersPaintableInterface this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paint_1__hO__xGraphics (UnitLayer__uget_healthBar this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_captionAnimationHelper this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_pathAnimation this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_paintXY_3__hOII__xGraphics_int_int (UnitLayer__uget_resourceAnimation this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_onBuildingEvent_1__pO__xRTSLayerEvent i64 i64 -> i64
fn UnitLayer__m_onBuildingEvent_1__pO__xRTSLayerEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    local l_buildingLayer : i64 = (jm_getRtsLayer_0 (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveAwayFromBuilding_1__hO__xBuildingLayer (jm_getUnitWaypointBehavior_0 this) (deref l_buildingLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_getVehicleProperties_0 i64 -> i64
fn UnitLayer__m_getVehicleProperties_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_vehicleProperties this)
# jsig UnitLayer__m_damage_2__pII i64 i64 i64 -> i64
fn UnitLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    (AdvancedRTSGameLayer__m_damage_2__hII this (deref l_damage) (deref l_damageType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hI (UnitLayer__uget_damageFloaters this) (deref l_damage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_damage) > 0:i64)))
        (jm_damage_1__hI (jm_getHealthInterface_0 this) (deref l_damage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_getDamage_1__pI i64 i64 -> i64
fn UnitLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig UnitLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn UnitLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (jm_putF_3__hSOS (UnitLayer__uget_logUtil this) (jgetf_START (UnitLayer__uget_commonStrings this)) this (jr_str "setDestroyed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeListener_1__hO (WaypointEventHandlerFactory__s_getInstance_1__hU (jr_aget (jm_getGroupInterface_0 this) 0:i64)) (jm_getUnitWaypointBehavior_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (TrackingEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (BuildingEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isAlive_0 (jm_getHealthInterface_0 this))))
            local l_damage : i64 = (jm_getMaxHealth_0 (jm_getHealthInterface_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_damage) > 10:i64)))
                (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (ExplosionBasicSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_damage) < 100:i64)))
                    (jm_onSmallShakeEvent_0 (UnitLayer__uget_shakeListener this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_vibrate_3__hUII (UnitLayer__uget_vibration this) (UnitLayer__uget_duration this) 0:i64 0:i64)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    if (jt (jb ((deref l_damage) < 1000:i64)))
                        (jm_onMediumShakeEvent_0 (UnitLayer__uget_shakeListener this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_vibrate_3__hUII (UnitLayer__uget_vibration this) (ji ((UnitLayer__uget_duration this) * 2:i64)) 0:i64 0:i64)
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        if (jt (jb ((deref l_damage) < 3000:i64)))
                            (jm_onLargeShakeEvent_0 (UnitLayer__uget_shakeListener this))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            (jm_vibrate_3__hUII (UnitLayer__uget_vibration this) (ji ((UnitLayer__uget_duration this) * 4:i64)) 0:i64 0:i64)
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig UnitLayer__m_getLoad_0 i64 -> i64
fn UnitLayer__m_getLoad_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_resourceLoad this)
# jsig UnitLayer__m_clearResourceAnimation_0 i64 -> i64
fn UnitLayer__m_clearResourceAnimation_0 (this)
    returning i64
    let this = (jI this)
    (UnitLayer__uset_resourceAnimation this (jm_getInstance_1__hI (NullIndexedAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitLayer__m_setLoad_1__pI i64 i64 -> i64
fn UnitLayer__m_setLoad_1__pI (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    if (jt (jb ((deref l_resource) > 0:i64)))
        (UnitLayer__uset_resourceAnimation this (UnitLayer__uget_initResourceAnimation this))
        _;
    else
        (jm_clearResourceAnimation_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (UnitLayer__uset_resourceLoad this (deref l_resource))
    return 0:i64
# jsig UnitLayer__m_addLoad_1__pI i64 i64 -> i64
fn UnitLayer__m_addLoad_1__pI (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    (UnitLayer__uset_resourceLoad this (ji ((UnitLayer__uget_resourceLoad this) + (deref l_resource))))
    return 0:i64
# jsig UnitLayer__m_handleCost_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn UnitLayer__m_handleCost_1__pO__xPathFindingLayerInterface (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    if (jt (jb ((jm_getLoad_0 this) > 0:i64)))
        (jm_setValue_1__hI (UnitLayer__uget_CAPITAL_EVENT this) (jm_getLoad_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO (CapitalEventHandlerFactory__s_getInstance_1__hU (jr_aget (jm_getGroupInterface_0 (deref l_ownerLayer)) 0:i64)) (UnitLayer__uget_CAPITAL_EVENT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setLoad_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitLayer__m_createHudPaintable_0 i64 -> i64
fn UnitLayer__m_createHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayerHudPaintable : i64 = (RTSLayerHudPaintable__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (deref l_rtsLayerHudPaintable) (jm_getForegroundBasicColor_0 (UnitLayer__uget_allBinaryGameLayerManagerP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRtsLayer_1__hO (deref l_rtsLayerHudPaintable) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rtsLayerHudPaintable)
# jsig UnitLayer__m_getHudPaintable_0 i64 -> i64
fn UnitLayer__m_getHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayerHudPaintable : i64 = (RTSLayerHudPaintable__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rtsLayerHudPaintable)
# jsig UnitLayer__m_getType_0 i64 -> i64
fn UnitLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig UnitLayer__s_getStaticType_0 -> i64
fn UnitLayer__s_getStaticType_0 ()
    returning i64
    (UnitLayer__clinit)
    return 1:i64
# jsig UnitLayer__m_getUnitWaypointBehavior_0 i64 -> i64
fn UnitLayer__m_getUnitWaypointBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWaypointBehavior_0 this)
# jsig UnitLayer__m_getTrackingEvent_0 i64 -> i64
fn UnitLayer__m_getTrackingEvent_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_trackingEvent this)
# jsig UnitLayer__m_getCaptionAnimationHelper_0 i64 -> i64
fn UnitLayer__m_getCaptionAnimationHelper_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_captionAnimationHelper this)
# jsig UnitLayer__m_isSelfUpgradeable_0 i64 -> i64
fn UnitLayer__m_isSelfUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnitLayer__m_getMaxResourceLoad_0 i64 -> i64
fn UnitLayer__m_getMaxResourceLoad_0 (this)
    returning i64
    let this = (jI this)
    return (UnitLayer__uget_maxResourceLoad this)
# jsig UnitLayer__s_getPartialpositionlist_0 -> i64
fn UnitLayer__s_getPartialpositionlist_0 ()
    returning i64
    (UnitLayer__clinit)
    return (UnitLayer__sget_partialPositionList)


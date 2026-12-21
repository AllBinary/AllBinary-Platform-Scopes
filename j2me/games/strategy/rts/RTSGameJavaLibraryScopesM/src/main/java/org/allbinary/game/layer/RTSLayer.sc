#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass RTSLayer extends MultiPlayerGameLayer implements TickableInterface GameInputInterface GameKeyEventSourceInterface RTSInterface PathFindingLayerInterface
# jfield RTSLayer debug showMoreCaptionStates inputProcessorArray rtsLayer2LogHelper waypointLogHelperP waypoint2LogHelperP waypointRunnableLogHelperP rtsFormInput verticleBuildAnimationInterface rangeAnimation initRangeAnimation sensorRangeAnimation initSensorRangeAnimation baseAnimationInterface buildFrameTimeHelper buildAnimationInterface animationInterface initAnimationInterface indexedButShouldBeRotationAnimationInterface emptyAnimationInterface destroyAnimationInterface fireTimeHelper rootName hashtable BUILD_VALUE geographicMapCellPositionAreaBase healthInterface level maxLevel hackVerticleBuild slightAngle percentCompleteP destroyed selected rtsLayerUtil layerDistanceUtil
global RTSLayer__sinit = 0:i64
global RTSLayer__sv_id = 0:i64
# jsig RTSLayer__sget_id -> i64
fn RTSLayer__sget_id ()
    returning i64
    (RTSLayer__clinit)
    return (deref RTSLayer__sv_id)
# jsig RTSLayer__sset_id i64 -> i64
fn RTSLayer__sset_id (v)
    returning i64
    let v = (jI v)
    (RTSLayer__clinit)
    RTSLayer__sv_id = v
    return v
global RTSLayer__sv_MAIN_INDEX = 0:i64
# jsig RTSLayer__sget_MAIN_INDEX -> i64
fn RTSLayer__sget_MAIN_INDEX ()
    returning i64
    (RTSLayer__clinit)
    return (deref RTSLayer__sv_MAIN_INDEX)
# jsig RTSLayer__sset_MAIN_INDEX i64 -> i64
fn RTSLayer__sset_MAIN_INDEX (v)
    returning i64
    let v = (jI v)
    (RTSLayer__clinit)
    RTSLayer__sv_MAIN_INDEX = v
    return v
global RTSLayer__sv_SECONDARY_INDEX = 0:i64
# jsig RTSLayer__sget_SECONDARY_INDEX -> i64
fn RTSLayer__sget_SECONDARY_INDEX ()
    returning i64
    (RTSLayer__clinit)
    return (deref RTSLayer__sv_SECONDARY_INDEX)
# jsig RTSLayer__sset_SECONDARY_INDEX i64 -> i64
fn RTSLayer__sset_SECONDARY_INDEX (v)
    returning i64
    let v = (jI v)
    (RTSLayer__clinit)
    RTSLayer__sv_SECONDARY_INDEX = v
    return v
# jsig RTSLayer__clinit -> i64
fn RTSLayer__clinit ()
    returning i64
    if ((deref RTSLayer__sinit) != 0:i64)
        return 0:i64
    RTSLayer__sinit = 1:i64
    (MultiPlayerGameLayer__clinit)
    RTSLayer__sv_id = 0:i64
    RTSLayer__sv_MAIN_INDEX = 0:i64
    RTSLayer__sv_SECONDARY_INDEX = 1:i64
    return 0:i64
# jsig RTSLayer__initFields i64 -> i64
fn RTSLayer__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayer__uset_debug this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_showMoreCaptionStates this (RTSLayer__uget_debug this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_inputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_rtsLayer2LogHelper this (RTSLayer2LogHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_waypointLogHelperP this (WaypointLogHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_waypoint2LogHelperP this (Waypoint2LogHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_waypointRunnableLogHelperP this (WaypointRunnableLogHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_buildFrameTimeHelper this (TimeDelayHelper__new_1 50:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_fireTimeHelper this (TimeDelayHelper__new_1 700:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_BUILD_VALUE this 63:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_healthInterface this (Health__sget_NULL_HEALTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_level this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_maxLevel this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_hackVerticleBuild this (RTSLayer__uget_BUILD_VALUE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_slightAngle this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_destroyed this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_selected this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_rtsLayerUtil this (RTSLayerUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_layerDistanceUtil this (LayerDistanceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__s_createSimulatedInstance_1__pO i64 -> i64
fn RTSLayer__s_createSimulatedInstance_1__pO (p_remoteInfo)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    (RTSLayer__clinit)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_nullAnimationInterfaceFactoryInterface : i64 = (NullAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nullIndexedAnimationInterfaceFactoryInterface : i64 = (NullIndexedAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayer__new_16 (RemoteInfo__sget_REMOTE_INFO) (jgetf_NULL_GROUP_ARRAY (GroupFactory__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Health__sget_NULL_HEALTH) (NullRTSFormInputFactory__s_getInstance_0) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullAnimationInterfaceFactoryInterface) (deref l_nullIndexedAnimationInterfaceFactoryInterface) (NullIndexedAnimationFactory__s_getFactoryInstance_0) (RectangleFactory__sget_SINGLETON) 0:i64 0:i64 (TileLayerPositionIntoViewPosition__new_0))
# jsig RTSLayer__init_16 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayer__init_16 (this p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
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
    (MultiPlayerGameLayer__init_5 this (deref l_remoteInfo) (deref l_groupInterface) (deref l_name) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__initFields this)
    (jm_initInputProcessors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_rootName this (deref l_rootName))
    (RTSLayer__uset_healthInterface this (deref l_healthInterface))
    (RTSLayer__uset_rtsFormInput this (deref l_rtsFormInput))
    (jm_setPosition_3__hIIU this (deref l_x) (deref l_y) (RTSLayer__uget_z this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_verticleBuildAnimationInterface this (jm_getInstance_1__hI (deref l_verticleBuildAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_buildAnimationInterface this (jm_getInstance_1__hI (deref l_buildAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_baseAnimationInterface this (jm_getInstance_1__hI (deref l_baseAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_emptyAnimationInterface this (jm_getInstance_1__hI (deref l_emptyAnimationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_indexedButShouldBeRotationAnimationInterface this (jm_getInstance_1__hI (deref l_animationInterfaceFactoryInterface) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_initAnimationInterface this (RTSLayer__uget_indexedButShouldBeRotationAnimationInterface this))
    (RTSLayer__uset_destroyAnimationInterface this (jm_getInstanceAnimation_1__hO (deref l_proceduralAnimationInterfaceFactoryInterface) (RTSLayer__uget_indexedButShouldBeRotationAnimationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_animation : i64 = (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_rangeAnimation this (deref l_animation))
    (RTSLayer__uset_initRangeAnimation this (deref l_animation))
    (RTSLayer__uset_sensorRangeAnimation this (deref l_animation))
    (RTSLayer__uset_initSensorRangeAnimation this (deref l_animation))
    (RTSLayer__uset_animationInterface this (RTSLayer__uget_initAnimationInterface this))
    (RTSLayer__uset_geographicMapCellPositionAreaBase this (GeographicMapCellPositionArea__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__new_16 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayer__new_16 (p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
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
    (RTSLayer__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayer) (deref jsize_RTSLayer))
    (RTSLayer__init_16 (deref this) p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn RTSLayer__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (MultiPlayerGameLayer__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (RTSLayer__uget_allBinaryGameLayerManagerP this)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewPosition2 : i64 = (jm_getViewPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTiledLayer_1__hO__xAllBinaryTiledLayer (deref l_viewPosition2) (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateWaypointBehavior_1__hO__xBasicGeographicMap this (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap i64 i64 -> i64
fn RTSLayer__m_updateWaypointBehavior_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (jm_update_1__hO__xBasicGeographicMap (RTSLayer__uget_geographicMapCellPositionAreaBase this) (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_construct_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn RTSLayer__m_construct_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    (jm_addListener_1__hO__xAllBinaryLayer (ViewPositionEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_animationInterface this (RTSLayer__uget_buildAnimationInterface this))
    (RTSLayer__uset_hackVerticleBuild this 0:i64)
    return 0:i64
# jsig RTSLayer__m_select_0 i64 -> i64
fn RTSLayer__m_select_0 (this)
    returning i64
    let this = (jI this)
    (RTSLayer__uset_rangeAnimation this (RTSLayer__uget_initRangeAnimation this))
    (RTSLayer__uset_sensorRangeAnimation this (RTSLayer__uget_initSensorRangeAnimation this))
    (jm_setSelected_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_deselect_0 i64 -> i64
fn RTSLayer__m_deselect_0 (this)
    returning i64
    let this = (jI this)
    local l_animation : i64 = (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayer__uset_rangeAnimation this (deref l_animation))
    (RTSLayer__uset_sensorRangeAnimation this (deref l_animation))
    (jm_setSelected_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_setSelected_1__pZ i64 i64 -> i64
fn RTSLayer__m_setSelected_1__pZ (this p_selected)
    returning i64
    let this = (jI this)
    let p_selected = (jI p_selected)
    local l_selected : i64 = p_selected
    (RTSLayer__uset_selected this (deref l_selected))
    return 0:i64
# jsig RTSLayer__m_isSelected_0 i64 -> i64
fn RTSLayer__m_isSelected_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_selected this)
# jsig RTSLayer__m_getPercentComplete_0 i64 -> i64
fn RTSLayer__m_getPercentComplete_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_percentCompleteP this)
# jsig RTSLayer__m_getScrollSelectionForm_0 i64 -> i64
fn RTSLayer__m_getScrollSelectionForm_0 (this)
    returning i64
    let this = (jI this)
    return (ScrollSelectionForm__s_getNullScrollSelectionForm_0)
# jsig RTSLayer__m_initInputProcessors_0 i64 -> i64
fn RTSLayer__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (GameInputProcessorUtil__s_init_1__hA (RTSLayer__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSLayer__m_processBuiltTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (RTSLayer__uset_animationInterface this (RTSLayer__uget_indexedButShouldBeRotationAnimationInterface this))
    return 0:i64
# jsig RTSLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    loop ()
        if (jt (jm_isCompleted_0 this))
            (jm_processBuiltTick_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_build_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RTSLayer__uget_logUtil this) (jgetf_EXCEPTION (RTSLayer__uget_commonStrings this)) this (jr_str "processTick") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSLayer__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig RTSLayer__m_reload_0 i64 -> i64
fn RTSLayer__m_reload_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer__m_onMovement_1__pO__xTrackingEvent i64 i64 -> i64
fn RTSLayer__m_onMovement_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    return 0:i64
# jsig RTSLayer__m_onMovementFound_1__pO__xTrackingEvent i64 i64 -> i64
fn RTSLayer__m_onMovementFound_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    return 0:i64
# jsig RTSLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RTSLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (MultiPlayerGameLayer__m_paintFirst_1__hO__xGraphics this (deref l_graphics))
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
    (jm_paintXY_3__hOII__xGraphics_int_int (jm_getAnimationInterface_0 this) (deref l_graphics) (deref l_viewX) (deref l_viewY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_damage_2__pII i64 i64 i64 -> i64
fn RTSLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig RTSLayer__m_getSourceId_0 i64 -> i64
fn RTSLayer__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__sget_id)
# jsig RTSLayer__m_downgrade_0 i64 -> i64
fn RTSLayer__m_downgrade_0 (this)
    returning i64
    let this = (jI this)
    (jm_downgrade_1__hO (RTSLayer__uget_rtsLayerUtil this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_upgrade_0 i64 -> i64
fn RTSLayer__m_upgrade_0 (this)
    returning i64
    let this = (jI this)
    (jm_upgrade_1__hO (RTSLayer__uget_rtsLayerUtil this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_isCompleted_0 i64 -> i64
fn RTSLayer__m_isCompleted_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((RTSLayer__uget_hackVerticleBuild this) < (RTSLayer__uget_BUILD_VALUE this))))
        return 0:i64
    else
        return 1:i64
# jsig RTSLayer__m_build_0 i64 -> i64
fn RTSLayer__m_build_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTimeTNT_0 (RTSLayer__uget_buildFrameTimeHelper this)))
        (RTSLayer__uset_animationInterface this (RTSLayer__uget_buildAnimationInterface this))
        (jm_nextFrame_0 (RTSLayer__uget_verticleBuildAnimationInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (RTSLayer__uset_hackVerticleBuild this (ji ((RTSLayer__uget_hackVerticleBuild this) + 1:i64)))
        _;
    (RTSLayer__uset_percentCompleteP this (jidiv (ji (100:i64 * (RTSLayer__uget_hackVerticleBuild this))) (RTSLayer__uget_BUILD_VALUE this)))
    (jm_updateInfo_0 (jm_getHudPaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_isSelfUpgradeable_0 i64 -> i64
fn RTSLayer__m_isSelfUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RTSLayer__m_getCost_0 i64 -> i64
fn RTSLayer__m_getCost_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCost_1__hO (RTSLayer__uget_rtsLayerUtil this) this)
# jsig RTSLayer__m_getDowngradeCost_0 i64 -> i64
fn RTSLayer__m_getDowngradeCost_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDowngradeCost_1__hO (RTSLayer__uget_rtsLayerUtil this) this)
# jsig RTSLayer__m_getUpgradeCost_0 i64 -> i64
fn RTSLayer__m_getUpgradeCost_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getUpgradeCost_1__hO (RTSLayer__uget_rtsLayerUtil this) this)
# jsig RTSLayer__m_isUpgradeable_0 i64 -> i64
fn RTSLayer__m_isUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getLevel_0 this) < (jm_getMaxLevel_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig RTSLayer__m_isDowngradeable_0 i64 -> i64
fn RTSLayer__m_isDowngradeable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getLevel_0 this) > 1:i64)))
        return 1:i64
    else
        return 0:i64
# jsig RTSLayer__m_getLevel_0 i64 -> i64
fn RTSLayer__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_level this)
# jsig RTSLayer__m_setLevel_1__pI i64 i64 -> i64
fn RTSLayer__m_setLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (RTSLayer__uset_level this (deref l_level))
    return 0:i64
# jsig RTSLayer__m_getVerticleBuildAnimationInterface_0 i64 -> i64
fn RTSLayer__m_getVerticleBuildAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_verticleBuildAnimationInterface this)
# jsig RTSLayer__m_getAnimationInterface_0 i64 -> i64
fn RTSLayer__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_animationInterface this)
# jsig RTSLayer__m_setAnimationInterface_1__pO__xAnimation i64 i64 -> i64
fn RTSLayer__m_setAnimationInterface_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (RTSLayer__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig RTSLayer__m_setTarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer__m_setTarget_1__pO__xPathFindingLayerInterface (this p_targetGameLayer)
    returning i64
    let this = (jI this)
    let p_targetGameLayer = (jI p_targetGameLayer)
    local l_targetGameLayer : i64 = p_targetGameLayer
    local l_anotherTargetDistance : i64 = (jm_getDistance_2__hOO__xAllBinaryLayer_AllBinaryLayer (RTSLayer__uget_layerDistanceUtil this) this (deref l_targetGameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_waypointBehaviorBase : i64 = (jm_getWaypointBehavior_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTargetWithDistance_2__hOI__xPathFindingLayerInterface_int (deref l_waypointBehaviorBase) (deref l_targetGameLayer) (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_createHudPaintable_0 i64 -> i64
fn RTSLayer__m_createHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getHudPaintable_0 i64 -> i64
fn RTSLayer__m_getHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getMaxLevel_0 i64 -> i64
fn RTSLayer__m_getMaxLevel_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_maxLevel this)
# jsig RTSLayer__m_setMaxLevel_1__pI i64 i64 -> i64
fn RTSLayer__m_setMaxLevel_1__pI (this p_maxLevel)
    returning i64
    let this = (jI this)
    let p_maxLevel = (jI p_maxLevel)
    local l_maxLevel : i64 = p_maxLevel
    (RTSLayer__uset_maxLevel this (deref l_maxLevel))
    return 0:i64
# jsig RTSLayer__m_getHealthInterface_0 i64 -> i64
fn RTSLayer__m_getHealthInterface_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_healthInterface this)
# jsig RTSLayer__m_setHealthInterface_1__pO__xHealth i64 i64 -> i64
fn RTSLayer__m_setHealthInterface_1__pO__xHealth (this p_healthInterface)
    returning i64
    let this = (jI this)
    let p_healthInterface = (jI p_healthInterface)
    local l_healthInterface : i64 = p_healthInterface
    (RTSLayer__uset_healthInterface this (deref l_healthInterface))
    return 0:i64
# jsig RTSLayer__m_getRTSFormInput_0 i64 -> i64
fn RTSLayer__m_getRTSFormInput_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_rtsFormInput this)
# jsig RTSLayer__m_isDestroyed_0 i64 -> i64
fn RTSLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_destroyed this)
# jsig RTSLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn RTSLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (RTSLayer__uset_destroyed this (deref l_destroyed))
    if (jt (jm_isDestroyed_0 this))
        (jm_add_1__hO (DestroyedLayerProcessor__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (ViewPositionEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RTSLayer__m_getEndGeographicMapCellPositionList_0 i64 -> i64
fn RTSLayer__m_getEndGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getOccupyingGeographicMapCellPositionList_0 (RTSLayer__uget_geographicMapCellPositionAreaBase this))
# jsig RTSLayer__m_getGeographicMapCellPositionArea_0 i64 -> i64
fn RTSLayer__m_getGeographicMapCellPositionArea_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_geographicMapCellPositionAreaBase this)
# jsig RTSLayer__m_shouldHandleStartSameAsEnd_0 i64 -> i64
fn RTSLayer__m_shouldHandleStartSameAsEnd_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RTSLayer__m_handleCost_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayer__m_handleCost_1__pO__xPathFindingLayerInterface (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    return 0:i64
# jsig RTSLayer__m_getWaypointBehavior_0 i64 -> i64
fn RTSLayer__m_getWaypointBehavior_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getParentLayer_0 i64 -> i64
fn RTSLayer__m_getParentLayer_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getRTSLayer2LogHelper_0 i64 -> i64
fn RTSLayer__m_getRTSLayer2LogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_rtsLayer2LogHelper this)
# jsig RTSLayer__m_getWaypointLogHelper_0 i64 -> i64
fn RTSLayer__m_getWaypointLogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_waypointLogHelperP this)
# jsig RTSLayer__m_getWaypoint2LogHelper_0 i64 -> i64
fn RTSLayer__m_getWaypoint2LogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_waypoint2LogHelperP this)
# jsig RTSLayer__m_getWaypointRunnableLogHelper_0 i64 -> i64
fn RTSLayer__m_getWaypointRunnableLogHelper_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_waypointRunnableLogHelperP this)
# jsig RTSLayer__m_shouldAddWaypointFromBuilding_0 i64 -> i64
fn RTSLayer__m_shouldAddWaypointFromBuilding_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer__m_getCaptionAnimationHelper_0 i64 -> i64
fn RTSLayer__m_getCaptionAnimationHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_isShowMoreCaptionStates_0 i64 -> i64
fn RTSLayer__m_isShowMoreCaptionStates_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_showMoreCaptionStates this)
# jsig RTSLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList i64 i64 i64 -> i64
fn RTSLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList (this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_geographicMapCellPositionBasicArrayList = (jI p_geographicMapCellPositionBasicArrayList)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_geographicMapCellPositionBasicArrayList : i64 = p_geographicMapCellPositionBasicArrayList
    return 0:i64
# jsig RTSLayer__m_getCurrentGeographicMapCellPosition_0 i64 -> i64
fn RTSLayer__m_getCurrentGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getTopLeftGeographicMapCellPosition_0 i64 -> i64
fn RTSLayer__m_getTopLeftGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RTSLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList i64 i64 -> i64
fn RTSLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList (this p_pathsList)
    returning i64
    let this = (jI this)
    let p_pathsList = (jI p_pathsList)
    local l_pathsList : i64 = p_pathsList
    return 0:i64
# jsig RTSLayer__m_teleportTo_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RTSLayer__m_teleportTo_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return 0:i64
# jsig RTSLayer__m_setLoad_1__pI i64 i64 -> i64
fn RTSLayer__m_setLoad_1__pI (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    return 0:i64
# jsig RTSLayer__m_getSurroundingGeographicMapCellPositionList_0 i64 -> i64
fn RTSLayer__m_getSurroundingGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_trackTo_1__pS i64 i64 -> i64
fn RTSLayer__m_trackTo_1__pS (this p_reason)
    returning i64
    let this = (jI this)
    let p_reason = (jI p_reason)
    local l_reason : i64 = p_reason
    return 0:i64
# jsig RTSLayer__m_trackToDXY_2__pII i64 i64 i64 -> i64
fn RTSLayer__m_trackToDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return 0:i64
# jsig RTSLayer__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn RTSLayer__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer__m_getTrackingEvent_0 i64 -> i64
fn RTSLayer__m_getTrackingEvent_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn RTSLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    return 0:i64
# jsig RTSLayer__m_allStop_0 i64 -> i64
fn RTSLayer__m_allStop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayer__s_getMinStaticType_0 -> i64
fn RTSLayer__s_getMinStaticType_0 ()
    returning i64
    (RTSLayer__clinit)
    return 1:i64
# jsig RTSLayer__s_getMaxStaticType_0 -> i64
fn RTSLayer__s_getMaxStaticType_0 ()
    returning i64
    (RTSLayer__clinit)
    return 4:i64
# jsig RTSLayer__s_isRTSLayer_1__pO i64 -> i64
fn RTSLayer__s_isRTSLayer_1__pO (p_layerInterface)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    (RTSLayer__clinit)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jb ((jt (jb ((jm_getType_0 (deref l_layerInterface)) >= (RTSLayer__s_getMinStaticType_0)))) and (jt (jb ((jm_getType_0 (deref l_layerInterface)) <= (RTSLayer__s_getMaxStaticType_0)))))))
        return 1:i64
    return 0:i64
# jsig RTSLayer__m_implmentsTickableInterface_0 i64 -> i64
fn RTSLayer__m_implmentsTickableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RTSLayer__m_implmentsGameInputInterface_0 i64 -> i64
fn RTSLayer__m_implmentsGameInputInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RTSLayer__m_getRootName_0 i64 -> i64
fn RTSLayer__m_getRootName_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_rootName this)
# jsig RTSLayer__m_getRotationAnimationInterface_0 i64 -> i64
fn RTSLayer__m_getRotationAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayer__uget_indexedButShouldBeRotationAnimationInterface this)
# jsig RTSLayer__m_setFrame_1__pI i64 i64 -> i64
fn RTSLayer__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setFrame_1__hI (jm_getRotationAnimationInterface_0 this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayer__m_setRotationAnimationInterface_1__pO__xRotationAnimation i64 i64 -> i64
fn RTSLayer__m_setRotationAnimationInterface_1__pO__xRotationAnimation (this p_rotationAnimationInterface)
    returning i64
    let this = (jI this)
    let p_rotationAnimationInterface = (jI p_rotationAnimationInterface)
    local l_rotationAnimationInterface : i64 = p_rotationAnimationInterface
    (RTSLayer__uset_indexedButShouldBeRotationAnimationInterface this (deref l_rotationAnimationInterface))
    return 0:i64


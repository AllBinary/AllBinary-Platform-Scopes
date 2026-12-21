#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.game.ag.ai.scroller
# jclass PacePatrolAI extends BasePatrolAI implements TrackingEventListenerInterface
# jfield PacePatrolAI trackingList firingDistance isFollowLimitedByTerrain
global PacePatrolAI__sinit = 0:i64
# jsig PacePatrolAI__clinit -> i64
fn PacePatrolAI__clinit ()
    returning i64
    if ((deref PacePatrolAI__sinit) != 0:i64)
        return 0:i64
    PacePatrolAI__sinit = 1:i64
    (BasePatrolAI__clinit)
    return 0:i64
# jsig PacePatrolAI__initFields i64 -> i64
fn PacePatrolAI__initFields (this)
    returning i64
    let this = (jI this)
    (PacePatrolAI__uset_isFollowLimitedByTerrain this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PacePatrolAI__init_3 i64 i64 i64 i64 -> i64
fn PacePatrolAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasePatrolAI__init_3 this (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PacePatrolAI__initFields this)
    (jm_addListenerInterface_1__hO (TrackingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PacePatrolAI__uset_trackingList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PacePatrolAI__new_3 i64 i64 i64 -> i64
fn PacePatrolAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (PacePatrolAI__clinit)
    local this : i64 = (jnew (deref jcid_PacePatrolAI) (deref jsize_PacePatrolAI))
    (PacePatrolAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PacePatrolAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn PacePatrolAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_direction : i64 = (jm_setFiringDirectionForTargetIfInRange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_direction) == (jgetf_LEFT (deref l_directionFactory)))))
        if (jt (jb ((jt (jb ((PacePatrolAI__uget_lastKeyDirection this) != (PacePatrolAI__uget_keyDirection this)))) or (jt (jnot (PacePatrolAI__uget_isFollowLimitedByTerrain this))))))
            (BasePatrolAI__m_processKeyAI_1__hU this (Canvas__sget_LEFT))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (PacePatrolAI__uset_keyDirection this (Canvas__sget_LEFT))
        (PacePatrolAI__uset_lastKeyDirection this (PacePatrolAI__uget_keyDirection this))
        (PacePatrolAI__uset_xTotalDistance this 0:i64)
        (BasePatrolAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_direction) == (jgetf_RIGHT (deref l_directionFactory)))))
            if (jt (jb ((jt (jb ((PacePatrolAI__uget_lastKeyDirection this) != (PacePatrolAI__uget_keyDirection this)))) or (jt (jnot (PacePatrolAI__uget_isFollowLimitedByTerrain this))))))
                (BasePatrolAI__m_processKeyAI_1__hU this (Canvas__sget_RIGHT))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (PacePatrolAI__uset_keyDirection this (Canvas__sget_RIGHT))
            (PacePatrolAI__uset_lastKeyDirection this (PacePatrolAI__uget_keyDirection this))
            (PacePatrolAI__uset_xTotalDistance this 0:i64)
            (BasePatrolAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (BasePatrolAI__m_processKeyAI_1__hU this (PacePatrolAI__uget_keyDirection this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig PacePatrolAI__m_setFiringDirectionForTargetIfInRange_0 i64 -> i64
fn PacePatrolAI__m_setFiringDirectionForTargetIfInRange_0 (this)
    returning i64
    let this = (jI this)
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_direction : i64 = (jgetf_NOT_BORDERED_WITH (deref l_directionFactory))
    local l_lastTrackingEvent : i64 = 0:i64
    local l_lastTrackingLayerInterface : i64 = 0:i64
    local l_directionCompositeInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (PacePatrolAI__uget_trackingList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79418 : bool = true
    loop ()
        if (not (deref jfirst_N79418))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79418 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_lastTrackingEvent = (jm_get_1__hI (PacePatrolAI__uget_trackingList this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_lastTrackingLayerInterface = (jm_getLayerInterface_0 (deref l_lastTrackingEvent))
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (jm_getXP_0 (deref l_lastTrackingLayerInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (jm_getYP_0 (deref l_lastTrackingLayerInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_yDistance : i64 = (ji ((ji ((jm_getYP_0 (deref l_ownerLayerInterface)) - (deref l_y))) - (jm_getHeight_0 (deref l_ownerLayerInterface))))
        if ((deref jexc) != 0:i64)
            break;
        local l_xDistance : i64 = (ji ((ji ((jm_getXP_0 (deref l_ownerLayerInterface)) - (deref l_x))) - (jm_getWidth_0 (deref l_ownerLayerInterface))))
        if ((deref jexc) != 0:i64)
            break;
        local l_absXDistance : i64 = (jr_iabs (deref l_xDistance))
        if ((deref jexc) != 0:i64)
            break;
        local l_absYDistance : i64 = (jr_iabs (deref l_yDistance))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_absYDistance) <= 100:i64)))
            if (jt (jb ((deref l_absXDistance) < (jidiv (PacePatrolAI__u_getFiringDistance_0 this) 2:i64))))
                l_directionCompositeInterface = (jm_getOwnerLayerInterface_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((deref l_xDistance) < 0:i64))) and (jt (jb ((jm_getDirection_0 (deref l_directionCompositeInterface)) == (jgetf_RIGHT (deref l_directionFactory))))))))
                    l_direction = (jgetf_RIGHT (deref l_directionFactory))
                    _;
                else
                    if (jt (jb ((jt (jb ((deref l_xDistance) > 0:i64))) and (jt (jb ((jm_getDirection_0 (deref l_directionCompositeInterface)) == (jgetf_LEFT (deref l_directionFactory))))))))
                        l_direction = (jgetf_LEFT (deref l_directionFactory))
                        _;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_direction)
# jsig PacePatrolAI__m_disable_0 i64 -> i64
fn PacePatrolAI__m_disable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PacePatrolAI__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn PacePatrolAI__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PacePatrolAI__m_onMovement_1__pO__xTrackingEvent i64 i64 -> i64
fn PacePatrolAI__m_onMovement_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    (jm_clear_0 (PacePatrolAI__uget_trackingList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xTrackingEvent (PacePatrolAI__uget_trackingList this) (deref l_trackingEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PacePatrolAI__m_getFiringDistance_0 i64 -> i64
fn PacePatrolAI__m_getFiringDistance_0 (this)
    returning i64
    let this = (jI this)
    return (PacePatrolAI__uget_firingDistance this)
# jsig PacePatrolAI__m_setFiringDistance_1__pI i64 i64 -> i64
fn PacePatrolAI__m_setFiringDistance_1__pI (this p_firingDistance)
    returning i64
    let this = (jI this)
    let p_firingDistance = (jI p_firingDistance)
    local l_firingDistance : i64 = p_firingDistance
    (PacePatrolAI__uset_firingDistance this (deref l_firingDistance))
    return 0:i64


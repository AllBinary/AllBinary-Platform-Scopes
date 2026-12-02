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
# jclass BasePatrolAI extends BasicAI
# jfield BasePatrolAI maxDistance currentDistance xTotalDistance lastKeyDirection keyDirection
global BasePatrolAI__sinit = 0:i64
global BasePatrolAI__sv_MAX_DISTANCE = 0:i64
# jsig BasePatrolAI__sget_MAX_DISTANCE -> i64
fn BasePatrolAI__sget_MAX_DISTANCE ()
    returning i64
    (BasePatrolAI__clinit)
    return (deref BasePatrolAI__sv_MAX_DISTANCE)
# jsig BasePatrolAI__sset_MAX_DISTANCE i64 -> i64
fn BasePatrolAI__sset_MAX_DISTANCE (v)
    returning i64
    let v = (jI v)
    (BasePatrolAI__clinit)
    BasePatrolAI__sv_MAX_DISTANCE = v
    return v
global BasePatrolAI__sv_DIRECTION_ARRAY = 0:i64
# jsig BasePatrolAI__sget_DIRECTION_ARRAY -> i64
fn BasePatrolAI__sget_DIRECTION_ARRAY ()
    returning i64
    (BasePatrolAI__clinit)
    return (deref BasePatrolAI__sv_DIRECTION_ARRAY)
# jsig BasePatrolAI__sset_DIRECTION_ARRAY i64 -> i64
fn BasePatrolAI__sset_DIRECTION_ARRAY (v)
    returning i64
    let v = (jI v)
    (BasePatrolAI__clinit)
    BasePatrolAI__sv_DIRECTION_ARRAY = v
    return v
global BasePatrolAI__sv_FIRING_DISTANCE = 0:i64
# jsig BasePatrolAI__sget_FIRING_DISTANCE -> i64
fn BasePatrolAI__sget_FIRING_DISTANCE ()
    returning i64
    (BasePatrolAI__clinit)
    return (deref BasePatrolAI__sv_FIRING_DISTANCE)
# jsig BasePatrolAI__sset_FIRING_DISTANCE i64 -> i64
fn BasePatrolAI__sset_FIRING_DISTANCE (v)
    returning i64
    let v = (jI v)
    (BasePatrolAI__clinit)
    BasePatrolAI__sv_FIRING_DISTANCE = v
    return v
global BasePatrolAI__sv_SPEED = 0:i64
# jsig BasePatrolAI__sget_SPEED -> i64
fn BasePatrolAI__sget_SPEED ()
    returning i64
    (BasePatrolAI__clinit)
    return (deref BasePatrolAI__sv_SPEED)
# jsig BasePatrolAI__sset_SPEED i64 -> i64
fn BasePatrolAI__sset_SPEED (v)
    returning i64
    let v = (jI v)
    (BasePatrolAI__clinit)
    BasePatrolAI__sv_SPEED = v
    return v
# jsig BasePatrolAI__clinit -> i64
fn BasePatrolAI__clinit ()
    returning i64
    if ((deref BasePatrolAI__sinit) != 0:i64)
        return 0:i64
    BasePatrolAI__sinit = 1:i64
    (BasicAI__clinit)
    BasePatrolAI__sv_MAX_DISTANCE = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64)
    BasePatrolAI__sv_DIRECTION_ARRAY = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 3:i64)
    BasePatrolAI__sv_FIRING_DISTANCE = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 4:i64)
    BasePatrolAI__sv_SPEED = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 5:i64)
    return 0:i64
# jsig BasePatrolAI__initFields i64 -> i64
fn BasePatrolAI__initFields (this)
    returning i64
    let this = (jI this)
    (BasePatrolAI__uset_lastKeyDirection this (Canvas__sget_RIGHT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePatrolAI__uset_keyDirection this (Canvas__sget_RIGHT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePatrolAI__init_3 i64 i64 i64 i64 -> i64
fn BasePatrolAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePatrolAI__initFields this)
    (BasePatrolAI__uset_maxDistance this (jm_get_1__hO (deref l_hashtable) (BasePatrolAI__sget_MAX_DISTANCE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePatrolAI__uset_currentDistance this (jm_intValue_0 (BasePatrolAI__uget_maxDistance this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePatrolAI__new_3 i64 i64 i64 -> i64
fn BasePatrolAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (BasePatrolAI__clinit)
    local this : i64 = (jnew (deref jcid_BasePatrolAI) (deref jsize_BasePatrolAI))
    (BasePatrolAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasePatrolAI__m_update_0 i64 -> i64
fn BasePatrolAI__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateTotalDistance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_changeDirectionIfReachedPacingAreaMax_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePatrolAI__m_updateTotalDistance_0 i64 -> i64
fn BasePatrolAI__m_updateTotalDistance_0 (this)
    returning i64
    let this = (jI this)
    local l_velocityInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePatrolAI__uset_xTotalDistance this (ji ((BasePatrolAI__uget_xTotalDistance this) + (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePatrolAI__m_changeDirectionIfReachedPacingAreaMax_0 i64 -> i64
fn BasePatrolAI__m_changeDirectionIfReachedPacingAreaMax_0 (this)
    returning i64
    let this = (jI this)
    local l_mathUtil : i64 = (MathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalDistance : i64 = (jm_abs_1__hI (deref l_mathUtil) (BasePatrolAI__uget_xTotalDistance this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_totalDistance) > (BasePatrolAI__uget_currentDistance this))))
        (jm_nextDirection_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasePatrolAI__m_nextDirection_0 i64 -> i64
fn BasePatrolAI__m_nextDirection_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((BasePatrolAI__uget_lastKeyDirection this) == (Canvas__sget_LEFT))))
        (BasePatrolAI__uset_keyDirection this (Canvas__sget_RIGHT))
        (BasePatrolAI__uset_lastKeyDirection this (BasePatrolAI__uget_keyDirection this))
        (BasePatrolAI__uset_xTotalDistance this 0:i64)
        _;
    else
        if (jt (jb ((BasePatrolAI__uget_lastKeyDirection this) == (Canvas__sget_RIGHT))))
            (BasePatrolAI__uset_keyDirection this (Canvas__sget_LEFT))
            (BasePatrolAI__uset_lastKeyDirection this (BasePatrolAI__uget_keyDirection this))
            (BasePatrolAI__uset_xTotalDistance this 0:i64)
            _;
        _;
    return 0:i64
# jsig BasePatrolAI__m_disable_0 i64 -> i64
fn BasePatrolAI__m_disable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


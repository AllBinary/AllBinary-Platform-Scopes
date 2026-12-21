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
# jclass TimedFireAI extends BasicAI
# jfield TimedFireAI maxFireDelayTimeHelper delay
global TimedFireAI__sinit = 0:i64
global TimedFireAI__sv_TIME = 0:i64
# jsig TimedFireAI__sget_TIME -> i64
fn TimedFireAI__sget_TIME ()
    returning i64
    (TimedFireAI__clinit)
    return (deref TimedFireAI__sv_TIME)
# jsig TimedFireAI__sset_TIME i64 -> i64
fn TimedFireAI__sset_TIME (v)
    returning i64
    let v = (jI v)
    (TimedFireAI__clinit)
    TimedFireAI__sv_TIME = v
    return v
# jsig TimedFireAI__clinit -> i64
fn TimedFireAI__clinit ()
    returning i64
    if ((deref TimedFireAI__sinit) != 0:i64)
        return 0:i64
    TimedFireAI__sinit = 1:i64
    (BasicAI__clinit)
    TimedFireAI__sv_TIME = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 1:i64)
    return 0:i64
# jsig TimedFireAI__initFields i64 -> i64
fn TimedFireAI__initFields (this)
    returning i64
    let this = (jI this)
    (TimedFireAI__uset_maxFireDelayTimeHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimedFireAI__init_3 i64 i64 i64 i64 -> i64
fn TimedFireAI__init_3 (this p_delay p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_delay : i64 = p_delay
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimedFireAI__initFields this)
    (TimedFireAI__uset_delay this (deref l_delay))
    return 0:i64
# jsig TimedFireAI__new_3 i64 i64 i64 -> i64
fn TimedFireAI__new_3 (p_delay p_ownerLayerInterface p_gameInput)
    returning i64
    let p_delay = (jI p_delay)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (TimedFireAI__clinit)
    local this : i64 = (jnew (deref jcid_TimedFireAI) (deref jsize_TimedFireAI))
    (TimedFireAI__init_3 (deref this) p_delay p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimedFireAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn TimedFireAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_timeFiredInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isTime_1__hL (TimedFireAI__uget_maxFireDelayTimeHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0)))) and (jt (jb ((jladd (jm_getLastFireTime_0 (deref l_timeFiredInterface)) (jgetf_delay (TimedFireAI__uget_maxFireDelayTimeHelper this))) < (jm_getStartTime_0 (TimedFireAI__uget_maxFireDelayTimeHelper this))))))))
        (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jsetf_delay (TimedFireAI__uget_maxFireDelayTimeHelper this) (TimedFireAI__uget_delay this))
        _;
    return 0:i64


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
# jpackage org.allbinary.game.tracking
# jclass TrackingEventCircularStaticPool extends Object
# jfield TrackingEventCircularStaticPool lockObject EVENT_POOL
global TrackingEventCircularStaticPool__sinit = 0:i64
global TrackingEventCircularStaticPool__sv_instance = 0:i64
# jsig TrackingEventCircularStaticPool__sget_instance -> i64
fn TrackingEventCircularStaticPool__sget_instance ()
    returning i64
    (TrackingEventCircularStaticPool__clinit)
    return (deref TrackingEventCircularStaticPool__sv_instance)
# jsig TrackingEventCircularStaticPool__sset_instance i64 -> i64
fn TrackingEventCircularStaticPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrackingEventCircularStaticPool__clinit)
    TrackingEventCircularStaticPool__sv_instance = v
    return v
# jsig TrackingEventCircularStaticPool__clinit -> i64
fn TrackingEventCircularStaticPool__clinit ()
    returning i64
    if ((deref TrackingEventCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    TrackingEventCircularStaticPool__sinit = 1:i64
    (Object__clinit)
    TrackingEventCircularStaticPool__sv_instance = (TrackingEventCircularStaticPool__new_0)
    return 0:i64
# jsig TrackingEventCircularStaticPool__initFields i64 -> i64
fn TrackingEventCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    (TrackingEventCircularStaticPool__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackingEventCircularStaticPool__uset_EVENT_POOL this (AllBinaryEventCircularPool__new_1 20:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackingEventCircularStaticPool__init_0 i64 -> i64
fn TrackingEventCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TrackingEventCircularStaticPool__initFields this)
# jsig TrackingEventCircularStaticPool__new_0 -> i64
fn TrackingEventCircularStaticPool__new_0 ()
    returning i64
    (TrackingEventCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_TrackingEventCircularStaticPool) (deref jsize_TrackingEventCircularStaticPool))
    (TrackingEventCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrackingEventCircularStaticPool__s_getInstance_0 -> i64
fn TrackingEventCircularStaticPool__s_getInstance_0 ()
    returning i64
    (TrackingEventCircularStaticPool__clinit)
    return (TrackingEventCircularStaticPool__sget_instance)
# jsig TrackingEventCircularStaticPool__m_init_0 i64 -> i64
fn TrackingEventCircularStaticPool__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_initAllBinaryEventCircularPool_1__hO__xTrackingEventFactory (TrackingEventCircularStaticPool__uget_EVENT_POOL this) (TrackingEventFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackingEventCircularStaticPool__m_getNextInstance_1__pO__xAllBinaryLayer i64 i64 -> i64
fn TrackingEventCircularStaticPool__m_getNextInstance_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_trackingEvent : i64 = (jm_getNextInstance_0 (TrackingEventCircularStaticPool__uget_EVENT_POOL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerInterfaceForCircularStaticPool_1__hO__xAllBinaryLayer (deref l_trackingEvent) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_trackingEvent)


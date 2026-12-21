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
# jpackage org.allbinary.game.terrain
# jclass TerrainEventCircularStaticPool extends Object
# jfield TerrainEventCircularStaticPool EVENT_POOL
global TerrainEventCircularStaticPool__sinit = 0:i64
global TerrainEventCircularStaticPool__sv_instance = 0:i64
# jsig TerrainEventCircularStaticPool__sget_instance -> i64
fn TerrainEventCircularStaticPool__sget_instance ()
    returning i64
    (TerrainEventCircularStaticPool__clinit)
    return (deref TerrainEventCircularStaticPool__sv_instance)
# jsig TerrainEventCircularStaticPool__sset_instance i64 -> i64
fn TerrainEventCircularStaticPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (TerrainEventCircularStaticPool__clinit)
    TerrainEventCircularStaticPool__sv_instance = v
    return v
# jsig TerrainEventCircularStaticPool__clinit -> i64
fn TerrainEventCircularStaticPool__clinit ()
    returning i64
    if ((deref TerrainEventCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    TerrainEventCircularStaticPool__sinit = 1:i64
    (Object__clinit)
    TerrainEventCircularStaticPool__sv_instance = (TerrainEventCircularStaticPool__new_0)
    return 0:i64
# jsig TerrainEventCircularStaticPool__initFields i64 -> i64
fn TerrainEventCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    (TerrainEventCircularStaticPool__uset_EVENT_POOL this (AllBinaryEventCircularPool__new_1 20:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventCircularStaticPool__init_0 i64 -> i64
fn TerrainEventCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TerrainEventCircularStaticPool__initFields this)
# jsig TerrainEventCircularStaticPool__new_0 -> i64
fn TerrainEventCircularStaticPool__new_0 ()
    returning i64
    (TerrainEventCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_TerrainEventCircularStaticPool) (deref jsize_TerrainEventCircularStaticPool))
    (TerrainEventCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainEventCircularStaticPool__s_getInstance_0 -> i64
fn TerrainEventCircularStaticPool__s_getInstance_0 ()
    returning i64
    (TerrainEventCircularStaticPool__clinit)
    return (TerrainEventCircularStaticPool__sget_instance)
# jsig TerrainEventCircularStaticPool__m_init_0 i64 -> i64
fn TerrainEventCircularStaticPool__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_initAllBinaryEventCircularPool_1__hO__xTerrainEventFactory (TerrainEventCircularStaticPool__uget_EVENT_POOL this) (TerrainEventFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventCircularStaticPool__m_getNext_1__pO__xBasicTerrainInfo i64 i64 -> i64
fn TerrainEventCircularStaticPool__m_getNext_1__pO__xBasicTerrainInfo (this p_basicTerrainInfo)
    returning i64
    let this = (jI this)
    let p_basicTerrainInfo = (jI p_basicTerrainInfo)
    local l_basicTerrainInfo : i64 = p_basicTerrainInfo
    local l_trackingEvent : i64 = (jm_getNextInstance_0 (TerrainEventCircularStaticPool__uget_EVENT_POOL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicTerrainInfoForCircularStaticPool_1__hO__xBasicTerrainInfo (deref l_trackingEvent) (deref l_basicTerrainInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_trackingEvent)


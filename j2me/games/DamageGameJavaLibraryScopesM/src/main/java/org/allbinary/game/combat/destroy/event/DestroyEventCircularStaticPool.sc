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
# jpackage org.allbinary.game.combat.destroy.event
# jclass DestroyEventCircularStaticPool extends Object
# jfield DestroyEventCircularStaticPool EVENT_POOL
global DestroyEventCircularStaticPool__sinit = 0:i64
global DestroyEventCircularStaticPool__sv_instance = 0:i64
# jsig DestroyEventCircularStaticPool__sget_instance -> i64
fn DestroyEventCircularStaticPool__sget_instance ()
    returning i64
    (DestroyEventCircularStaticPool__clinit)
    return (deref DestroyEventCircularStaticPool__sv_instance)
# jsig DestroyEventCircularStaticPool__sset_instance i64 -> i64
fn DestroyEventCircularStaticPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (DestroyEventCircularStaticPool__clinit)
    DestroyEventCircularStaticPool__sv_instance = v
    return v
# jsig DestroyEventCircularStaticPool__clinit -> i64
fn DestroyEventCircularStaticPool__clinit ()
    returning i64
    if ((deref DestroyEventCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    DestroyEventCircularStaticPool__sinit = 1:i64
    (Object__clinit)
    DestroyEventCircularStaticPool__sv_instance = (DestroyEventCircularStaticPool__new_0)
    return 0:i64
# jsig DestroyEventCircularStaticPool__initFields i64 -> i64
fn DestroyEventCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    (DestroyEventCircularStaticPool__uset_EVENT_POOL this (AllBinaryEventCircularPool__new_1 20:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyEventCircularStaticPool__s_getInstance_0 -> i64
fn DestroyEventCircularStaticPool__s_getInstance_0 ()
    returning i64
    (DestroyEventCircularStaticPool__clinit)
    return (DestroyEventCircularStaticPool__sget_instance)
# jsig DestroyEventCircularStaticPool__init_0 i64 -> i64
fn DestroyEventCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyEventCircularStaticPool__initFields this)
    return 0:i64
# jsig DestroyEventCircularStaticPool__new_0 -> i64
fn DestroyEventCircularStaticPool__new_0 ()
    returning i64
    (DestroyEventCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_DestroyEventCircularStaticPool) (deref jsize_DestroyEventCircularStaticPool))
    (DestroyEventCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyEventCircularStaticPool__m_init_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DestroyEventCircularStaticPool__m_init_1__pO__xAllBinaryGameCanvas (this p_combatGameCanvas)
    returning i64
    let this = (jI this)
    let p_combatGameCanvas = (jI p_combatGameCanvas)
    local l_combatGameCanvas : i64 = p_combatGameCanvas
    (jm_initAllBinaryEventCircularPool_1__hO__xDestroyEventFactory (DestroyEventCircularStaticPool__uget_EVENT_POOL this) (DestroyEventFactory__new_1 (deref l_combatGameCanvas)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyEventCircularStaticPool__m_getInstanceForLayer_1__pO__xAllBinaryLayer i64 i64 -> i64
fn DestroyEventCircularStaticPool__m_getInstanceForLayer_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_destroyedEvent : i64 = (jm_getNextInstance_0 (DestroyEventCircularStaticPool__uget_EVENT_POOL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerInterfaceForCircularStaticPool_1__hO__xAllBinaryLayer (deref l_destroyedEvent) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_destroyedEvent)


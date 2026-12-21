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
# jpackage org.allbinary.game.ag.layer.pickup.health
# jclass HealLayerCircularStaticPool extends AllBinaryLayerCircularPool
global HealLayerCircularStaticPool__sinit = 0:i64
# jsig HealLayerCircularStaticPool__clinit -> i64
fn HealLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref HealLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    HealLayerCircularStaticPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    return 0:i64
# jsig HealLayerCircularStaticPool__initFields i64 -> i64
fn HealLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealLayerCircularStaticPool__init_2 i64 i64 i64 -> i64
fn HealLayerCircularStaticPool__init_2 (this p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    local l_allbinaryLayerFactoryInterface : i64 = p_allbinaryLayerFactoryInterface
    local l_total : i64 = p_total
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealLayerCircularStaticPool__initFields this)
    (AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int this (deref l_allbinaryLayerFactoryInterface) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealLayerCircularStaticPool__new_2 i64 i64 -> i64
fn HealLayerCircularStaticPool__new_2 (p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    (HealLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_HealLayerCircularStaticPool) (deref jsize_HealLayerCircularStaticPool))
    (HealLayerCircularStaticPool__init_2 (deref this) p_allbinaryLayerFactoryInterface p_total)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer i64 i64 -> i64
fn HealLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_healLayer : i64 = (jm_getNextInstance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_healthInterfaceCompositeInterface : i64 = (deref l_sourceLayerInterface)
    local l_healthInterface : i64 = (jm_getHealthInterface_0 (deref l_healthInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO__xHealthInterface (deref l_healLayer) (deref l_healthInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


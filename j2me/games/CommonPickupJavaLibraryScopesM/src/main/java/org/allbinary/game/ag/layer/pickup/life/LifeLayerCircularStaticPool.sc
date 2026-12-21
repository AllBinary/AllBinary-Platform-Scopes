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
# jpackage org.allbinary.game.ag.layer.pickup.life
# jclass LifeLayerCircularStaticPool extends AllBinaryLayerCircularPool
global LifeLayerCircularStaticPool__sinit = 0:i64
# jsig LifeLayerCircularStaticPool__clinit -> i64
fn LifeLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref LifeLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    LifeLayerCircularStaticPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    return 0:i64
# jsig LifeLayerCircularStaticPool__initFields i64 -> i64
fn LifeLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LifeLayerCircularStaticPool__init_2 i64 i64 i64 -> i64
fn LifeLayerCircularStaticPool__init_2 (this p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    local l_allbinaryLayerFactoryInterface : i64 = p_allbinaryLayerFactoryInterface
    local l_total : i64 = p_total
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LifeLayerCircularStaticPool__initFields this)
    (AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int this (deref l_allbinaryLayerFactoryInterface) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LifeLayerCircularStaticPool__new_2 i64 i64 -> i64
fn LifeLayerCircularStaticPool__new_2 (p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    (LifeLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_LifeLayerCircularStaticPool) (deref jsize_LifeLayerCircularStaticPool))
    (LifeLayerCircularStaticPool__init_2 (deref this) p_allbinaryLayerFactoryInterface p_total)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LifeLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LifeLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_lifeLayer : i64 = (jm_getNextInstance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lifeInterfaceCompositeInterface : i64 = (deref l_sourceLayerInterface)
    local l_lifeInterface : i64 = (jm_getLifeInterface_0 (deref l_lifeInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO__xLife (deref l_lifeLayer) (deref l_lifeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


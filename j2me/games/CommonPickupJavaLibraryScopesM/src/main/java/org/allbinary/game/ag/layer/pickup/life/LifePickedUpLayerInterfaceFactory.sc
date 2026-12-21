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
# jclass LifePickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
# jfield LifePickedUpLayerInterfaceFactory pool
global LifePickedUpLayerInterfaceFactory__sinit = 0:i64
global LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = 0:i64
# jsig LifePickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface -> i64
fn LifePickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface ()
    returning i64
    (LifePickedUpLayerInterfaceFactory__clinit)
    return (deref LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface)
# jsig LifePickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface i64 -> i64
fn LifePickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (v)
    returning i64
    let v = (jI v)
    (LifePickedUpLayerInterfaceFactory__clinit)
    LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    return v
# jsig LifePickedUpLayerInterfaceFactory__clinit -> i64
fn LifePickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref LifePickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    LifePickedUpLayerInterfaceFactory__sinit = 1:i64
    (PickedUpLayerInterfaceFactory__clinit)
    LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY)
    return 0:i64
# jsig LifePickedUpLayerInterfaceFactory__initFields i64 -> i64
fn LifePickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LifePickedUpLayerInterfaceFactory__uset_pool this (LifeLayerCircularStaticPool__new_2 (LifeLayerFactory__new_0) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LifePickedUpLayerInterfaceFactory__s_init_0 -> i64
fn LifePickedUpLayerInterfaceFactory__s_init_0 ()
    returning i64
    (LifePickedUpLayerInterfaceFactory__clinit)
    (LifePickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (LifePickedUpLayerInterfaceFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LifePickedUpLayerInterfaceFactory__init_0 i64 -> i64
fn LifePickedUpLayerInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (PickedUpLayerInterfaceFactory__init_3 this (jgetf_LIFE (PickedUpLayerTypeFactory__s_getInstance_0)) (IconLayerFactory__s_getInstance_3__hUII (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (LifeResources__s_getInstance_0))) 0:i64) 10:i64 10:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (LifeResources__s_getInstance_0))) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LifePickedUpLayerInterfaceFactory__initFields this)
    return 0:i64
# jsig LifePickedUpLayerInterfaceFactory__new_0 -> i64
fn LifePickedUpLayerInterfaceFactory__new_0 ()
    returning i64
    (LifePickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_LifePickedUpLayerInterfaceFactory) (deref jsize_LifePickedUpLayerInterfaceFactory))
    (LifePickedUpLayerInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LifePickedUpLayerInterfaceFactory__m_getTotal_0 i64 -> i64
fn LifePickedUpLayerInterfaceFactory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig LifePickedUpLayerInterfaceFactory__s_getInstance_0 -> i64
fn LifePickedUpLayerInterfaceFactory__s_getInstance_0 ()
    returning i64
    (LifePickedUpLayerInterfaceFactory__clinit)
    return (LifePickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface)
# jsig LifePickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LifePickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (jm_visit_1__hO__xAllBinaryLayer (LifePickedUpLayerInterfaceFactory__uget_pool this) (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


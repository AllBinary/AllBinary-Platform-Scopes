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
# jclass HealPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
# jfield HealPickedUpLayerInterfaceFactory pool
global HealPickedUpLayerInterfaceFactory__sinit = 0:i64
global HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = 0:i64
# jsig HealPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface -> i64
fn HealPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface ()
    returning i64
    (HealPickedUpLayerInterfaceFactory__clinit)
    return (deref HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface)
# jsig HealPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface i64 -> i64
fn HealPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (v)
    returning i64
    let v = (jI v)
    (HealPickedUpLayerInterfaceFactory__clinit)
    HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    return v
# jsig HealPickedUpLayerInterfaceFactory__clinit -> i64
fn HealPickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref HealPickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    HealPickedUpLayerInterfaceFactory__sinit = 1:i64
    (PickedUpLayerInterfaceFactory__clinit)
    HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY)
    return 0:i64
# jsig HealPickedUpLayerInterfaceFactory__initFields i64 -> i64
fn HealPickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (HealPickedUpLayerInterfaceFactory__uset_pool this (HealLayerCircularStaticPool__new_2 (HealLayerFactory__new_0) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealPickedUpLayerInterfaceFactory__s_init_0 -> i64
fn HealPickedUpLayerInterfaceFactory__s_init_0 ()
    returning i64
    (HealPickedUpLayerInterfaceFactory__clinit)
    (HealPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (HealPickedUpLayerInterfaceFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealPickedUpLayerInterfaceFactory__init_0 i64 -> i64
fn HealPickedUpLayerInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (PickedUpLayerInterfaceFactory__init_3 this (jgetf_HEAL (PickedUpLayerTypeFactory__s_getInstance_0)) (IconLayerFactory__s_getInstance_3__hUII (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (HealthResources__s_getInstance_0))) 0:i64) 10:i64 10:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (HealthResources__s_getInstance_0))) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealPickedUpLayerInterfaceFactory__initFields this)
    return 0:i64
# jsig HealPickedUpLayerInterfaceFactory__new_0 -> i64
fn HealPickedUpLayerInterfaceFactory__new_0 ()
    returning i64
    (HealPickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_HealPickedUpLayerInterfaceFactory) (deref jsize_HealPickedUpLayerInterfaceFactory))
    (HealPickedUpLayerInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealPickedUpLayerInterfaceFactory__m_getTotal_0 i64 -> i64
fn HealPickedUpLayerInterfaceFactory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig HealPickedUpLayerInterfaceFactory__s_getInstance_0 -> i64
fn HealPickedUpLayerInterfaceFactory__s_getInstance_0 ()
    returning i64
    (HealPickedUpLayerInterfaceFactory__clinit)
    return (HealPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface)
# jsig HealPickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer i64 i64 -> i64
fn HealPickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (jm_visit_1__hO__xAllBinaryLayer (HealPickedUpLayerInterfaceFactory__uget_pool this) (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


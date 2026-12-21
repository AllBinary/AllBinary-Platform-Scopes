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
# jpackage org.allbinary.game.ag.layer.pickup.points
# jclass Points20kPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
# jfield Points20kPickedUpLayerInterfaceFactory pool
global Points20kPickedUpLayerInterfaceFactory__sinit = 0:i64
global Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = 0:i64
# jsig Points20kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface -> i64
fn Points20kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface ()
    returning i64
    (Points20kPickedUpLayerInterfaceFactory__clinit)
    return (deref Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface)
# jsig Points20kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface i64 -> i64
fn Points20kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (v)
    returning i64
    let v = (jI v)
    (Points20kPickedUpLayerInterfaceFactory__clinit)
    Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    return v
# jsig Points20kPickedUpLayerInterfaceFactory__clinit -> i64
fn Points20kPickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref Points20kPickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    Points20kPickedUpLayerInterfaceFactory__sinit = 1:i64
    (PickedUpLayerInterfaceFactory__clinit)
    Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY)
    return 0:i64
# jsig Points20kPickedUpLayerInterfaceFactory__initFields i64 -> i64
fn Points20kPickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (Points20kPickedUpLayerInterfaceFactory__uset_pool this (PointsLayerCircularStaticPool__new_2 (PointsLayerFactory__new_1 (ji ((jm_getCompetitionValue_0 (GameConfigurationUtil__s_getInstance_0)) * 20000:i64))) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Points20kPickedUpLayerInterfaceFactory__s_init_0 -> i64
fn Points20kPickedUpLayerInterfaceFactory__s_init_0 ()
    returning i64
    (Points20kPickedUpLayerInterfaceFactory__clinit)
    (Points20kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (Points20kPickedUpLayerInterfaceFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Points20kPickedUpLayerInterfaceFactory__init_0 i64 -> i64
fn Points20kPickedUpLayerInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (PickedUpLayerInterfaceFactory__init_3 this (jgetf_POINTS (PickedUpLayerTypeFactory__s_getInstance_0)) (IconLayerFactory__s_getInstance_3__hUII (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE_2 (PointsResources__s_getInstance_0))) 0:i64) 10:i64 10:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE_2 (PointsResources__s_getInstance_0))) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Points20kPickedUpLayerInterfaceFactory__initFields this)
    return 0:i64
# jsig Points20kPickedUpLayerInterfaceFactory__new_0 -> i64
fn Points20kPickedUpLayerInterfaceFactory__new_0 ()
    returning i64
    (Points20kPickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_Points20kPickedUpLayerInterfaceFactory) (deref jsize_Points20kPickedUpLayerInterfaceFactory))
    (Points20kPickedUpLayerInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Points20kPickedUpLayerInterfaceFactory__m_getTotal_0 i64 -> i64
fn Points20kPickedUpLayerInterfaceFactory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig Points20kPickedUpLayerInterfaceFactory__s_getInstance_0 -> i64
fn Points20kPickedUpLayerInterfaceFactory__s_getInstance_0 ()
    returning i64
    (Points20kPickedUpLayerInterfaceFactory__clinit)
    return (Points20kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface)
# jsig Points20kPickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer i64 i64 -> i64
fn Points20kPickedUpLayerInterfaceFactory__m_process_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (jm_visit_1__hO__xAllBinaryLayer (Points20kPickedUpLayerInterfaceFactory__uget_pool this) (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


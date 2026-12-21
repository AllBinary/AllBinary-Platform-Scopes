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
# jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
# jclass RaceTrackAdjacentDropLayerFactory extends Object
# jfield RaceTrackAdjacentDropLayerFactory list basicArrayListUtil
global RaceTrackAdjacentDropLayerFactory__sinit = 0:i64
global RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY = 0:i64
# jsig RaceTrackAdjacentDropLayerFactory__sget_DROP_LAYER_FACTORY -> i64
fn RaceTrackAdjacentDropLayerFactory__sget_DROP_LAYER_FACTORY ()
    returning i64
    (RaceTrackAdjacentDropLayerFactory__clinit)
    return (deref RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY)
# jsig RaceTrackAdjacentDropLayerFactory__sset_DROP_LAYER_FACTORY i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__sset_DROP_LAYER_FACTORY (v)
    returning i64
    let v = (jI v)
    (RaceTrackAdjacentDropLayerFactory__clinit)
    RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY = v
    return v
# jsig RaceTrackAdjacentDropLayerFactory__clinit -> i64
fn RaceTrackAdjacentDropLayerFactory__clinit ()
    returning i64
    if ((deref RaceTrackAdjacentDropLayerFactory__sinit) != 0:i64)
        return 0:i64
    RaceTrackAdjacentDropLayerFactory__sinit = 1:i64
    (Object__clinit)
    RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY = (RaceTrackAdjacentDropLayerFactory__new_0)
    return 0:i64
# jsig RaceTrackAdjacentDropLayerFactory__initFields i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackAdjacentDropLayerFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropLayerFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackAdjacentDropLayerFactory__init_0 i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropLayerFactory__initFields this)
    return 0:i64
# jsig RaceTrackAdjacentDropLayerFactory__new_0 -> i64
fn RaceTrackAdjacentDropLayerFactory__new_0 ()
    returning i64
    (RaceTrackAdjacentDropLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackAdjacentDropLayerFactory) (deref jsize_RaceTrackAdjacentDropLayerFactory))
    (RaceTrackAdjacentDropLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackAdjacentDropLayerFactory__m_clear_0 i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (RaceTrackAdjacentDropLayerFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackAdjacentDropLayerFactory__s_getInstance_0 -> i64
fn RaceTrackAdjacentDropLayerFactory__s_getInstance_0 ()
    returning i64
    (RaceTrackAdjacentDropLayerFactory__clinit)
    return (RaceTrackAdjacentDropLayerFactory__sget_DROP_LAYER_FACTORY)
# jsig RaceTrackAdjacentDropLayerFactory__m_getSize_0 i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (RaceTrackAdjacentDropLayerFactory__uget_list this))
# jsig RaceTrackAdjacentDropLayerFactory__m_getRandomInstance_0 i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__m_getRandomInstance_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRandom_1__hO (RaceTrackAdjacentDropLayerFactory__uget_basicArrayListUtil this) (RaceTrackAdjacentDropLayerFactory__uget_list this))
# jsig RaceTrackAdjacentDropLayerFactory__m_add_1__pO__xLayerInterfaceFactoryInterface i64 i64 -> i64
fn RaceTrackAdjacentDropLayerFactory__m_add_1__pO__xLayerInterfaceFactoryInterface (this p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (jm_add_1__hO__xLayerInterfaceFactoryInterface (RaceTrackAdjacentDropLayerFactory__uget_list this) (deref l_layerInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


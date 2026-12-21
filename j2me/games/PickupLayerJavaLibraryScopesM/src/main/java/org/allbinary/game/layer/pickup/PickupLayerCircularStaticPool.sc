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
# jpackage org.allbinary.game.layer.pickup
# jclass PickupLayerCircularStaticPool extends AllBinaryLayerCircularPool
global PickupLayerCircularStaticPool__sinit = 0:i64
global PickupLayerCircularStaticPool__sv_SINGLETON = 0:i64
# jsig PickupLayerCircularStaticPool__sget_SINGLETON -> i64
fn PickupLayerCircularStaticPool__sget_SINGLETON ()
    returning i64
    (PickupLayerCircularStaticPool__clinit)
    return (deref PickupLayerCircularStaticPool__sv_SINGLETON)
# jsig PickupLayerCircularStaticPool__sset_SINGLETON i64 -> i64
fn PickupLayerCircularStaticPool__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PickupLayerCircularStaticPool__clinit)
    PickupLayerCircularStaticPool__sv_SINGLETON = v
    return v
# jsig PickupLayerCircularStaticPool__clinit -> i64
fn PickupLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref PickupLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    PickupLayerCircularStaticPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    PickupLayerCircularStaticPool__sv_SINGLETON = (PickupLayerCircularStaticPool__new_0)
    return 0:i64
# jsig PickupLayerCircularStaticPool__initFields i64 -> i64
fn PickupLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PickupLayerCircularStaticPool__init_0 i64 -> i64
fn PickupLayerCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickupLayerCircularStaticPool__initFields this)
    return 0:i64
# jsig PickupLayerCircularStaticPool__new_0 -> i64
fn PickupLayerCircularStaticPool__new_0 ()
    returning i64
    (PickupLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_PickupLayerCircularStaticPool) (deref jsize_PickupLayerCircularStaticPool))
    (PickupLayerCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickupLayerCircularStaticPool__s_getInstance_0 -> i64
fn PickupLayerCircularStaticPool__s_getInstance_0 ()
    returning i64
    (PickupLayerCircularStaticPool__clinit)
    return (PickupLayerCircularStaticPool__sget_SINGLETON)
# jsig PickupLayerCircularStaticPool__m_getInstanceXYZ_4__pOIII__xPickedUpLayerInterfaceFactoryInterface_int_int_int i64 i64 i64 i64 i64 -> i64
fn PickupLayerCircularStaticPool__m_getInstanceXYZ_4__pOIII__xPickedUpLayerInterfaceFactoryInterface_int_int_int (this p_pickedUpLayerInterfaceFactoryInterface p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_pickedUpLayerInterfaceFactoryInterface = (jI p_pickedUpLayerInterfaceFactoryInterface)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_pickedUpLayerInterfaceFactoryInterface : i64 = p_pickedUpLayerInterfaceFactoryInterface
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_pickupLayer : i64 = (jm_getNextInstance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initXYZ_3__hIII (deref l_pickupLayer) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOU (deref l_pickupLayer) (deref l_pickedUpLayerInterfaceFactoryInterface) (jm_getAnimationInterface_0 (deref l_pickedUpLayerInterfaceFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pickupLayer)


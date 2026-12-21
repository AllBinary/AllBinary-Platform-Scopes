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
# jpackage org.allbinary.game.ag.layer.weapon.mine
# jclass MineCountedPickedUpLayerInterfaceFactory extends CountedPickedUpLayerInterfaceFactory
# jfield MineCountedPickedUpLayerInterfaceFactory weaponLayerCircularStaticPool weaponProperties smallIntegerSingletonFactory
global MineCountedPickedUpLayerInterfaceFactory__sinit = 0:i64
global MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = 0:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface -> i64
fn MineCountedPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface ()
    returning i64
    (MineCountedPickedUpLayerInterfaceFactory__clinit)
    return (deref MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface)
# jsig MineCountedPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface i64 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (v)
    returning i64
    let v = (jI v)
    (MineCountedPickedUpLayerInterfaceFactory__clinit)
    MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    return v
# jsig MineCountedPickedUpLayerInterfaceFactory__clinit -> i64
fn MineCountedPickedUpLayerInterfaceFactory__clinit ()
    returning i64
    if ((deref MineCountedPickedUpLayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    MineCountedPickedUpLayerInterfaceFactory__sinit = 1:i64
    (CountedPickedUpLayerInterfaceFactory__clinit)
    MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = (CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY)
    return 0:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__initFields i64 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MineCountedPickedUpLayerInterfaceFactory__uset_weaponLayerCircularStaticPool this (MineLayerCircularStaticPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineCountedPickedUpLayerInterfaceFactory__uset_weaponProperties this (WeaponProperties__new_5 -1:i64 -1:i64 0:i64 8000:i64 (jr_i16 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineCountedPickedUpLayerInterfaceFactory__uset_smallIntegerSingletonFactory this (SmallIntegerSingletonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__s_init_0 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__s_init_0 ()
    returning i64
    (MineCountedPickedUpLayerInterfaceFactory__clinit)
    (MineCountedPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface (MineCountedPickedUpLayerInterfaceFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__init_0 i64 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (CountedPickedUpLayerInterfaceFactory__init_3 this (jgetf_MINE (PickedUpLayerTypeFactory__s_getInstance_0)) (IconLayerFactory__s_getInstance_3__hUII (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_DROP_ICON_RESOURCE (MineWeaponResources__s_getInstance_0))) 0:i64) 10:i64 10:i64) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_DROP_RESOURCE (MineWeaponResources__s_getInstance_0))) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineCountedPickedUpLayerInterfaceFactory__initFields this)
    return 0:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__new_0 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__new_0 ()
    returning i64
    (MineCountedPickedUpLayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_MineCountedPickedUpLayerInterfaceFactory) (deref jsize_MineCountedPickedUpLayerInterfaceFactory))
    (MineCountedPickedUpLayerInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MineCountedPickedUpLayerInterfaceFactory__s_getInstance_0 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__s_getInstance_0 ()
    returning i64
    (MineCountedPickedUpLayerInterfaceFactory__clinit)
    return (MineCountedPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface)
# jsig MineCountedPickedUpLayerInterfaceFactory__m_getTotal_0 i64 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return 3:i64
# jsig MineCountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII__xABHashtable_int_int_int i64 i64 i64 i64 i64 -> i64
fn MineCountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII__xABHashtable_int_int_int (this p_hashtable p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_hashtable : i64 = p_hashtable
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_sourceLayerInterface : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (jm_getAt_1__hI (MineCountedPickedUpLayerInterfaceFactory__uget_smallIntegerSingletonFactory this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (jm_getAt_1__hI (MineCountedPickedUpLayerInterfaceFactory__uget_smallIntegerSingletonFactory this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scoreableInterface : i64 = (deref l_sourceLayerInterface)
    return (jm_getInstanceWeaponLayer_8__hOIIIIIOO (MineCountedPickedUpLayerInterfaceFactory__uget_weaponLayerCircularStaticPool this) (deref l_sourceLayerInterface) (deref l_x) (deref l_y) (deref l_z) (jm_intValue_0 (deref l_angle)) 0:i64 (MineCountedPickedUpLayerInterfaceFactory__uget_weaponProperties this) (deref l_scoreableInterface))


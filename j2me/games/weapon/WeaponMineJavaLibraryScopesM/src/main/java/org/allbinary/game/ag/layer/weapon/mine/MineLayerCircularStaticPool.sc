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
# jclass MineLayerCircularStaticPool extends Object
global MineLayerCircularStaticPool__sinit = 0:i64
global MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL = 0:i64
# jsig MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL -> i64
fn MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL ()
    returning i64
    (MineLayerCircularStaticPool__clinit)
    return (deref MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL)
# jsig MineLayerCircularStaticPool__sset_WEAPON_LAYER_CIRCULAR_STATIC_POOL i64 -> i64
fn MineLayerCircularStaticPool__sset_WEAPON_LAYER_CIRCULAR_STATIC_POOL (v)
    returning i64
    let v = (jI v)
    (MineLayerCircularStaticPool__clinit)
    MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL = v
    return v
# jsig MineLayerCircularStaticPool__clinit -> i64
fn MineLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref MineLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    MineLayerCircularStaticPool__sinit = 1:i64
    (Object__clinit)
    MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL = (WeaponLayerCircularPool__new_0)
    return 0:i64
# jsig MineLayerCircularStaticPool__initFields i64 -> i64
fn MineLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MineLayerCircularStaticPool__init_0 i64 -> i64
fn MineLayerCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MineLayerCircularStaticPool__initFields this)
# jsig MineLayerCircularStaticPool__new_0 -> i64
fn MineLayerCircularStaticPool__new_0 ()
    returning i64
    (MineLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_MineLayerCircularStaticPool) (deref jsize_MineLayerCircularStaticPool))
    (MineLayerCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MineLayerCircularStaticPool__s_init_1__pO i64 -> i64
fn MineLayerCircularStaticPool__s_init_1__pO (p_viewPositionFactoryInterface)
    returning i64
    let p_viewPositionFactoryInterface = (jI p_viewPositionFactoryInterface)
    (MineLayerCircularStaticPool__clinit)
    local l_viewPositionFactoryInterface : i64 = p_viewPositionFactoryInterface
    (MineCountedPickedUpLayerInterfaceFactory__s_init_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initAllBinaryLayerCircularPool_2__hOI__xMineLayerFactory_int (MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL) (MineLayerFactory__new_1 (deref l_viewPositionFactoryInterface)) 20:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineLayerCircularStaticPool__s_getInstance_0 -> i64
fn MineLayerCircularStaticPool__s_getInstance_0 ()
    returning i64
    (MineLayerCircularStaticPool__clinit)
    return (MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL)


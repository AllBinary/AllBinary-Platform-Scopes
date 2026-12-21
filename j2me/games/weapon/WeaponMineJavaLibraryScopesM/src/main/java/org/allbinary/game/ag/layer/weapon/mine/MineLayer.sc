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
# jclass MineLayer extends SimpleWeaponLayer
# jfield MineLayer viewPositionEventHandler
global MineLayer__sinit = 0:i64
global MineLayer__sv_NAME = 0:i64
# jsig MineLayer__sget_NAME -> i64
fn MineLayer__sget_NAME ()
    returning i64
    (MineLayer__clinit)
    return (deref MineLayer__sv_NAME)
# jsig MineLayer__sset_NAME i64 -> i64
fn MineLayer__sset_NAME (v)
    returning i64
    let v = (jI v)
    (MineLayer__clinit)
    MineLayer__sv_NAME = v
    return v
# jsig MineLayer__clinit -> i64
fn MineLayer__clinit ()
    returning i64
    if ((deref MineLayer__sinit) != 0:i64)
        return 0:i64
    MineLayer__sinit = 1:i64
    (SimpleWeaponLayer__clinit)
    MineLayer__sv_NAME = (jr_str "MineLayer")
    return 0:i64
# jsig MineLayer__initFields i64 -> i64
fn MineLayer__initFields (this)
    returning i64
    let this = (jI this)
    (MineLayer__uset_viewPositionEventHandler this (ViewPositionEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineLayer__init_1 i64 i64 -> i64
fn MineLayer__init_1 (this p_viewPosition)
    returning i64
    let this = (jI this)
    let p_viewPosition = (jI p_viewPosition)
    local l_viewPosition : i64 = p_viewPosition
    (SimpleWeaponLayer__init_8 this (MineLayer__sget_NAME) (RemoteInfo__sget_REMOTE_INFO) -1:i64 (jm_getMovmentInstance_0 (NoMovementFactory__s_getInstance_0)) (jm_getInstance_1__hI (jm_get_1__hS (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0) (jgetf_RESOURCE (MineWeaponResources__s_getInstance_0))) 0:i64) (SimpleWeaponLayer__s_createDestroyed_0) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 10:i64 10:i64) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineLayer__initFields this)
    return 0:i64
# jsig MineLayer__new_1 i64 -> i64
fn MineLayer__new_1 (p_viewPosition)
    returning i64
    let p_viewPosition = (jI p_viewPosition)
    (MineLayer__clinit)
    local this : i64 = (jnew (deref jcid_MineLayer) (deref jsize_MineLayer))
    (MineLayer__init_1 (deref this) p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MineLayer__m_initXYZ_3__pIII i64 i64 i64 i64 -> i64
fn MineLayer__m_initXYZ_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jm_setPosition_3__hIII this (ji ((deref l_x) + 5:i64)) (ji ((deref l_y) + 5:i64)) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO__xAllBinaryLayer (MineLayer__uget_viewPositionEventHandler this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (DropWeaponSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineLayer__m_damage_2__pII i64 i64 i64 -> i64
fn MineLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    (MineLayer__uset_totalDamage this (ji ((jm_getInitDamage_0 this) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineLayer__m_getDamage_1__pI i64 i64 -> i64
fn MineLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    (SimpleWeaponLayer__m_getDamage_1__hI this (deref l_damageType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getInitDamage_0 this)
# jsig MineLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn MineLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (SimpleWeaponLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeListener_1__hO (MineLayer__uget_viewPositionEventHandler this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


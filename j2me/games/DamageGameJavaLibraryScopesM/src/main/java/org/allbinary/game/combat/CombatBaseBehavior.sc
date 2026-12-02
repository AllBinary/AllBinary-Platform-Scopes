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
# jpackage org.allbinary.game.combat
# jclass CombatBaseBehavior extends Object
# jfield CombatBaseBehavior damageableBaseBehavior destroyableBaseBehavior readyForExplosion
global CombatBaseBehavior__sinit = 0:i64
global CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR = 0:i64
# jsig CombatBaseBehavior__sget_NULL_COMBAT_BEHAVIOR -> i64
fn CombatBaseBehavior__sget_NULL_COMBAT_BEHAVIOR ()
    returning i64
    (CombatBaseBehavior__clinit)
    return (deref CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR)
# jsig CombatBaseBehavior__sset_NULL_COMBAT_BEHAVIOR i64 -> i64
fn CombatBaseBehavior__sset_NULL_COMBAT_BEHAVIOR (v)
    returning i64
    let v = (jI v)
    (CombatBaseBehavior__clinit)
    CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR = v
    return v
# jsig CombatBaseBehavior__clinit -> i64
fn CombatBaseBehavior__clinit ()
    returning i64
    if ((deref CombatBaseBehavior__sinit) != 0:i64)
        return 0:i64
    CombatBaseBehavior__sinit = 1:i64
    (Object__clinit)
    CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR = (CombatBaseBehavior__new_2 (DamageableBaseBehavior__s_getInstance_0) (DestroyableBaseBehavior__s_getInstance_0))
    return 0:i64
# jsig CombatBaseBehavior__initFields i64 -> i64
fn CombatBaseBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CombatBaseBehavior__init_2 i64 i64 i64 -> i64
fn CombatBaseBehavior__init_2 (this p_damageableBaseBehavior p_destroyableBaseBehavior)
    returning i64
    let this = (jI this)
    let p_damageableBaseBehavior = (jI p_damageableBaseBehavior)
    let p_destroyableBaseBehavior = (jI p_destroyableBaseBehavior)
    local l_damageableBaseBehavior : i64 = p_damageableBaseBehavior
    local l_destroyableBaseBehavior : i64 = p_destroyableBaseBehavior
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CombatBaseBehavior__initFields this)
    (CombatBaseBehavior__uset_damageableBaseBehavior this (deref l_damageableBaseBehavior))
    (CombatBaseBehavior__uset_destroyableBaseBehavior this (deref l_destroyableBaseBehavior))
    return 0:i64
# jsig CombatBaseBehavior__new_2 i64 i64 -> i64
fn CombatBaseBehavior__new_2 (p_damageableBaseBehavior p_destroyableBaseBehavior)
    returning i64
    let p_damageableBaseBehavior = (jI p_damageableBaseBehavior)
    let p_destroyableBaseBehavior = (jI p_destroyableBaseBehavior)
    (CombatBaseBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CombatBaseBehavior) (deref jsize_CombatBaseBehavior))
    (CombatBaseBehavior__init_2 (deref this) p_damageableBaseBehavior p_destroyableBaseBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CombatBaseBehavior__m_getDamageableBaseBehavior_0 i64 -> i64
fn CombatBaseBehavior__m_getDamageableBaseBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (CombatBaseBehavior__uget_damageableBaseBehavior this)
# jsig CombatBaseBehavior__m_getDestroyableBaseBehavior_0 i64 -> i64
fn CombatBaseBehavior__m_getDestroyableBaseBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (CombatBaseBehavior__uget_destroyableBaseBehavior this)
# jsig CombatBaseBehavior__m_isReadyForExplosion_0 i64 -> i64
fn CombatBaseBehavior__m_isReadyForExplosion_0 (this)
    returning i64
    let this = (jI this)
    return (CombatBaseBehavior__uget_readyForExplosion this)
# jsig CombatBaseBehavior__m_setReadyForExplosion_1__pZ i64 i64 -> i64
fn CombatBaseBehavior__m_setReadyForExplosion_1__pZ (this p_readyForExplosion)
    returning i64
    let this = (jI this)
    let p_readyForExplosion = (jI p_readyForExplosion)
    local l_readyForExplosion : i64 = p_readyForExplosion
    (CombatBaseBehavior__uset_readyForExplosion this (deref l_readyForExplosion))
    return 0:i64


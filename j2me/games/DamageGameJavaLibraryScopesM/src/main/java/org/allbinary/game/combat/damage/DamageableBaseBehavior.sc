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
# jpackage org.allbinary.game.combat.damage
# jclass DamageableBaseBehavior extends Object implements DamageableInterface
global DamageableBaseBehavior__sinit = 0:i64
global DamageableBaseBehavior__sv_instance = 0:i64
# jsig DamageableBaseBehavior__sget_instance -> i64
fn DamageableBaseBehavior__sget_instance ()
    returning i64
    (DamageableBaseBehavior__clinit)
    return (deref DamageableBaseBehavior__sv_instance)
# jsig DamageableBaseBehavior__sset_instance i64 -> i64
fn DamageableBaseBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (DamageableBaseBehavior__clinit)
    DamageableBaseBehavior__sv_instance = v
    return v
# jsig DamageableBaseBehavior__clinit -> i64
fn DamageableBaseBehavior__clinit ()
    returning i64
    if ((deref DamageableBaseBehavior__sinit) != 0:i64)
        return 0:i64
    DamageableBaseBehavior__sinit = 1:i64
    (Object__clinit)
    DamageableBaseBehavior__sv_instance = (DamageableBaseBehavior__new_0)
    return 0:i64
# jsig DamageableBaseBehavior__initFields i64 -> i64
fn DamageableBaseBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DamageableBaseBehavior__init_0 i64 -> i64
fn DamageableBaseBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DamageableBaseBehavior__initFields this)
# jsig DamageableBaseBehavior__new_0 -> i64
fn DamageableBaseBehavior__new_0 ()
    returning i64
    (DamageableBaseBehavior__clinit)
    local this : i64 = (jnew (deref jcid_DamageableBaseBehavior) (deref jsize_DamageableBaseBehavior))
    (DamageableBaseBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DamageableBaseBehavior__s_getInstance_0 -> i64
fn DamageableBaseBehavior__s_getInstance_0 ()
    returning i64
    (DamageableBaseBehavior__clinit)
    return (DamageableBaseBehavior__sget_instance)
# jsig DamageableBaseBehavior__m_getName_0 i64 -> i64
fn DamageableBaseBehavior__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig DamageableBaseBehavior__m_damage_2__pII i64 i64 i64 -> i64
fn DamageableBaseBehavior__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig DamageableBaseBehavior__m_getDamage_1__pI i64 i64 -> i64
fn DamageableBaseBehavior__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    return 6000:i64


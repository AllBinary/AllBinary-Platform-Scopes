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
# jclass DamageFloaters extends Paintable
global DamageFloaters__sinit = 0:i64
global DamageFloaters__sv_SINGLETON = 0:i64
# jsig DamageFloaters__sget_SINGLETON -> i64
fn DamageFloaters__sget_SINGLETON ()
    returning i64
    (DamageFloaters__clinit)
    return (deref DamageFloaters__sv_SINGLETON)
# jsig DamageFloaters__sset_SINGLETON i64 -> i64
fn DamageFloaters__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (DamageFloaters__clinit)
    DamageFloaters__sv_SINGLETON = v
    return v
# jsig DamageFloaters__clinit -> i64
fn DamageFloaters__clinit ()
    returning i64
    if ((deref DamageFloaters__sinit) != 0:i64)
        return 0:i64
    DamageFloaters__sinit = 1:i64
    (Paintable__clinit)
    DamageFloaters__sv_SINGLETON = (DamageFloaters__new_0)
    return 0:i64
# jsig DamageFloaters__initFields i64 -> i64
fn DamageFloaters__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DamageFloaters__init_0 i64 -> i64
fn DamageFloaters__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DamageFloaters__initFields this)
# jsig DamageFloaters__new_0 -> i64
fn DamageFloaters__new_0 ()
    returning i64
    (DamageFloaters__clinit)
    local this : i64 = (jnew (deref jcid_DamageFloaters) (deref jsize_DamageFloaters))
    (DamageFloaters__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DamageFloaters__s_getInstance_0 -> i64
fn DamageFloaters__s_getInstance_0 ()
    returning i64
    (DamageFloaters__clinit)
    return (DamageFloaters__sget_SINGLETON)
# jsig DamageFloaters__m_add_1__pI i64 i64 -> i64
fn DamageFloaters__m_add_1__pI (this p_damage)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    local l_damage : i64 = p_damage
    return 0:i64


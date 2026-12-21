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
# jpackage org.allbinary.game.layer
# jclass Aggression extends Object
# jfield Aggression ram projectile drops
global Aggression__sinit = 0:i64
# jsig Aggression__clinit -> i64
fn Aggression__clinit ()
    returning i64
    if ((deref Aggression__sinit) != 0:i64)
        return 0:i64
    Aggression__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Aggression__initFields i64 -> i64
fn Aggression__initFields (this)
    returning i64
    let this = (jI this)
    (Aggression__uset_ram this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Aggression__uset_projectile this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Aggression__uset_drops this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Aggression__init_3 i64 i64 i64 i64 -> i64
fn Aggression__init_3 (this p_ram p_projectile p_drops)
    returning i64
    let this = (jI this)
    let p_ram = (jI p_ram)
    let p_projectile = (jI p_projectile)
    let p_drops = (jI p_drops)
    local l_ram : i64 = p_ram
    local l_projectile : i64 = p_projectile
    local l_drops : i64 = p_drops
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Aggression__initFields this)
    (jm_setRam_1__hO__xInteger this (deref l_ram))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProjectile_1__hO__xInteger this (deref l_projectile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDrops_1__hO__xInteger this (deref l_drops))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Aggression__new_3 i64 i64 i64 -> i64
fn Aggression__new_3 (p_ram p_projectile p_drops)
    returning i64
    let p_ram = (jI p_ram)
    let p_projectile = (jI p_projectile)
    let p_drops = (jI p_drops)
    (Aggression__clinit)
    local this : i64 = (jnew (deref jcid_Aggression) (deref jsize_Aggression))
    (Aggression__init_3 (deref this) p_ram p_projectile p_drops)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Aggression__m_getRam_0 i64 -> i64
fn Aggression__m_getRam_0 (this)
    returning i64
    let this = (jI this)
    return (Aggression__uget_ram this)
# jsig Aggression__m_setRam_1__pO__xInteger i64 i64 -> i64
fn Aggression__m_setRam_1__pO__xInteger (this p_ram)
    returning i64
    let this = (jI this)
    let p_ram = (jI p_ram)
    local l_ram : i64 = p_ram
    (Aggression__uset_ram this (deref l_ram))
    return 0:i64
# jsig Aggression__m_getProjectile_0 i64 -> i64
fn Aggression__m_getProjectile_0 (this)
    returning i64
    let this = (jI this)
    return (Aggression__uget_projectile this)
# jsig Aggression__m_setProjectile_1__pO__xInteger i64 i64 -> i64
fn Aggression__m_setProjectile_1__pO__xInteger (this p_projectile)
    returning i64
    let this = (jI this)
    let p_projectile = (jI p_projectile)
    local l_projectile : i64 = p_projectile
    (Aggression__uset_projectile this (deref l_projectile))
    return 0:i64
# jsig Aggression__m_getDrops_0 i64 -> i64
fn Aggression__m_getDrops_0 (this)
    returning i64
    let this = (jI this)
    return (Aggression__uget_drops this)
# jsig Aggression__m_setDrops_1__pO__xInteger i64 i64 -> i64
fn Aggression__m_setDrops_1__pO__xInteger (this p_drops)
    returning i64
    let this = (jI this)
    let p_drops = (jI p_drops)
    local l_drops : i64 = p_drops
    (Aggression__uset_drops this (deref l_drops))
    return 0:i64


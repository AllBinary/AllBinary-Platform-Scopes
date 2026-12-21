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
# jpackage org.allbinary.game.combat.weapon
# jclass SimpleWeaponProperties extends Object
# jfield SimpleWeaponProperties damage dissipation range
global SimpleWeaponProperties__sinit = 0:i64
# jsig SimpleWeaponProperties__clinit -> i64
fn SimpleWeaponProperties__clinit ()
    returning i64
    if ((deref SimpleWeaponProperties__sinit) != 0:i64)
        return 0:i64
    SimpleWeaponProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SimpleWeaponProperties__initFields i64 -> i64
fn SimpleWeaponProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleWeaponProperties__init_0 i64 -> i64
fn SimpleWeaponProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleWeaponProperties__initFields this)
# jsig SimpleWeaponProperties__new_0 -> i64
fn SimpleWeaponProperties__new_0 ()
    returning i64
    (SimpleWeaponProperties__clinit)
    local this : i64 = (jnew (deref jcid_SimpleWeaponProperties) (deref jsize_SimpleWeaponProperties))
    (SimpleWeaponProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleWeaponProperties__m_set_1__pO__xSimpleWeaponProperties i64 i64 -> i64
fn SimpleWeaponProperties__m_set_1__pO__xSimpleWeaponProperties (this p_simpleWeaponProperties)
    returning i64
    let this = (jI this)
    let p_simpleWeaponProperties = (jI p_simpleWeaponProperties)
    local l_simpleWeaponProperties : i64 = p_simpleWeaponProperties
    (jm_setDamage_1__hI this (jm_getDamage_0 (deref l_simpleWeaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDissipation_1__hI this (jm_getDissipation_0 (deref l_simpleWeaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRange_1__hI this (jm_getRange_0 (deref l_simpleWeaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleWeaponProperties__m_setDamage_1__pI i64 i64 -> i64
fn SimpleWeaponProperties__m_setDamage_1__pI (this p_damage)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    local l_damage : i64 = p_damage
    (SimpleWeaponProperties__uset_damage this (deref l_damage))
    return 0:i64
# jsig SimpleWeaponProperties__m_getDamage_0 i64 -> i64
fn SimpleWeaponProperties__m_getDamage_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleWeaponProperties__uget_damage this)
# jsig SimpleWeaponProperties__m_setDissipation_1__pI i64 i64 -> i64
fn SimpleWeaponProperties__m_setDissipation_1__pI (this p_dissipation)
    returning i64
    let this = (jI this)
    let p_dissipation = (jI p_dissipation)
    local l_dissipation : i64 = p_dissipation
    (SimpleWeaponProperties__uset_dissipation this (deref l_dissipation))
    return 0:i64
# jsig SimpleWeaponProperties__m_getDissipation_0 i64 -> i64
fn SimpleWeaponProperties__m_getDissipation_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleWeaponProperties__uget_dissipation this)
# jsig SimpleWeaponProperties__m_getRange_0 i64 -> i64
fn SimpleWeaponProperties__m_getRange_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleWeaponProperties__uget_range this)
# jsig SimpleWeaponProperties__m_setRange_1__pI i64 i64 -> i64
fn SimpleWeaponProperties__m_setRange_1__pI (this p_range)
    returning i64
    let this = (jI this)
    let p_range = (jI p_range)
    local l_range : i64 = p_range
    (SimpleWeaponProperties__uset_range this (deref l_range))
    return 0:i64


#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.rts.technology
# jclass UnitTechnologySingletonFactory extends Object
# jfield UnitTechnologySingletonFactory damage health reload repair speed
global UnitTechnologySingletonFactory__sinit = 0:i64
global UnitTechnologySingletonFactory__sv_instance = 0:i64
# jsig UnitTechnologySingletonFactory__sget_instance -> i64
fn UnitTechnologySingletonFactory__sget_instance ()
    returning i64
    (UnitTechnologySingletonFactory__clinit)
    return (deref UnitTechnologySingletonFactory__sv_instance)
# jsig UnitTechnologySingletonFactory__sset_instance i64 -> i64
fn UnitTechnologySingletonFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (UnitTechnologySingletonFactory__clinit)
    UnitTechnologySingletonFactory__sv_instance = v
    return v
# jsig UnitTechnologySingletonFactory__clinit -> i64
fn UnitTechnologySingletonFactory__clinit ()
    returning i64
    if ((deref UnitTechnologySingletonFactory__sinit) != 0:i64)
        return 0:i64
    UnitTechnologySingletonFactory__sinit = 1:i64
    (Object__clinit)
    UnitTechnologySingletonFactory__sv_instance = (UnitTechnologySingletonFactory__new_0)
    return 0:i64
# jsig UnitTechnologySingletonFactory__initFields i64 -> i64
fn UnitTechnologySingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnitTechnologySingletonFactory__s_getInstance_0 -> i64
fn UnitTechnologySingletonFactory__s_getInstance_0 ()
    returning i64
    (UnitTechnologySingletonFactory__clinit)
    return (UnitTechnologySingletonFactory__sget_instance)
# jsig UnitTechnologySingletonFactory__init_0 i64 -> i64
fn UnitTechnologySingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitTechnologySingletonFactory__initFields this)
    return 0:i64
# jsig UnitTechnologySingletonFactory__new_0 -> i64
fn UnitTechnologySingletonFactory__new_0 ()
    returning i64
    (UnitTechnologySingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_UnitTechnologySingletonFactory) (deref jsize_UnitTechnologySingletonFactory))
    (UnitTechnologySingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitTechnologySingletonFactory__m_init_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setDamage_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHealth_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setReload_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRepair_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSpeed_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitTechnologySingletonFactory__m_getDamage_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_getDamage_0 (this)
    returning i64
    let this = (jI this)
    return (UnitTechnologySingletonFactory__uget_damage this)
# jsig UnitTechnologySingletonFactory__m_setDamage_1__pI i64 i64 -> i64
fn UnitTechnologySingletonFactory__m_setDamage_1__pI (this p_damage)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    local l_damage : i64 = p_damage
    (UnitTechnologySingletonFactory__uset_damage this (deref l_damage))
    return 0:i64
# jsig UnitTechnologySingletonFactory__m_getHealth_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_getHealth_0 (this)
    returning i64
    let this = (jI this)
    return (UnitTechnologySingletonFactory__uget_health this)
# jsig UnitTechnologySingletonFactory__m_setHealth_1__pI i64 i64 -> i64
fn UnitTechnologySingletonFactory__m_setHealth_1__pI (this p_health)
    returning i64
    let this = (jI this)
    let p_health = (jI p_health)
    local l_health : i64 = p_health
    (UnitTechnologySingletonFactory__uset_health this (deref l_health))
    return 0:i64
# jsig UnitTechnologySingletonFactory__m_getReload_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_getReload_0 (this)
    returning i64
    let this = (jI this)
    return (UnitTechnologySingletonFactory__uget_reload this)
# jsig UnitTechnologySingletonFactory__m_setReload_1__pI i64 i64 -> i64
fn UnitTechnologySingletonFactory__m_setReload_1__pI (this p_reload)
    returning i64
    let this = (jI this)
    let p_reload = (jI p_reload)
    local l_reload : i64 = p_reload
    (UnitTechnologySingletonFactory__uset_reload this (deref l_reload))
    return 0:i64
# jsig UnitTechnologySingletonFactory__m_getRepair_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_getRepair_0 (this)
    returning i64
    let this = (jI this)
    return (UnitTechnologySingletonFactory__uget_repair this)
# jsig UnitTechnologySingletonFactory__m_setRepair_1__pI i64 i64 -> i64
fn UnitTechnologySingletonFactory__m_setRepair_1__pI (this p_repair)
    returning i64
    let this = (jI this)
    let p_repair = (jI p_repair)
    local l_repair : i64 = p_repair
    (UnitTechnologySingletonFactory__uset_repair this (deref l_repair))
    return 0:i64
# jsig UnitTechnologySingletonFactory__m_getSpeed_0 i64 -> i64
fn UnitTechnologySingletonFactory__m_getSpeed_0 (this)
    returning i64
    let this = (jI this)
    return (UnitTechnologySingletonFactory__uget_speed this)
# jsig UnitTechnologySingletonFactory__m_setSpeed_1__pI i64 i64 -> i64
fn UnitTechnologySingletonFactory__m_setSpeed_1__pI (this p_speed)
    returning i64
    let this = (jI this)
    let p_speed = (jI p_speed)
    local l_speed : i64 = p_speed
    (UnitTechnologySingletonFactory__uset_speed this (deref l_speed))
    return 0:i64


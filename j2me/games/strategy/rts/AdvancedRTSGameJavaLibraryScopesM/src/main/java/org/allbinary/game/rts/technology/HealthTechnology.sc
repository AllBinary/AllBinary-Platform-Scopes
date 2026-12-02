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
# jclass HealthTechnology extends Object implements RTSInterface
# jfield HealthTechnology level maxLevel
global HealthTechnology__sinit = 0:i64
# jsig HealthTechnology__clinit -> i64
fn HealthTechnology__clinit ()
    returning i64
    if ((deref HealthTechnology__sinit) != 0:i64)
        return 0:i64
    HealthTechnology__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HealthTechnology__initFields i64 -> i64
fn HealthTechnology__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__init_1 i64 i64 -> i64
fn HealthTechnology__init_1 (this p_maxLevel)
    returning i64
    let this = (jI this)
    let p_maxLevel = (jI p_maxLevel)
    local l_maxLevel : i64 = p_maxLevel
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthTechnology__initFields this)
    (HealthTechnology__uset_maxLevel this (deref l_maxLevel))
    return 0:i64
# jsig HealthTechnology__new_1 i64 -> i64
fn HealthTechnology__new_1 (p_maxLevel)
    returning i64
    let p_maxLevel = (jI p_maxLevel)
    (HealthTechnology__clinit)
    local this : i64 = (jnew (deref jcid_HealthTechnology) (deref jsize_HealthTechnology))
    (HealthTechnology__init_1 (deref this) p_maxLevel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthTechnology__m_isCompleted_0 i64 -> i64
fn HealthTechnology__m_isCompleted_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_getPercentComplete_0 i64 -> i64
fn HealthTechnology__m_getPercentComplete_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_getLevel_0 i64 -> i64
fn HealthTechnology__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (HealthTechnology__uget_level this)
# jsig HealthTechnology__m_getMaxLevel_0 i64 -> i64
fn HealthTechnology__m_getMaxLevel_0 (this)
    returning i64
    let this = (jI this)
    return (HealthTechnology__uget_maxLevel this)
# jsig HealthTechnology__m_getCost_0 i64 -> i64
fn HealthTechnology__m_getCost_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_downgrade_0 i64 -> i64
fn HealthTechnology__m_downgrade_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_getDowngradeCost_0 i64 -> i64
fn HealthTechnology__m_getDowngradeCost_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_isDowngradeable_0 i64 -> i64
fn HealthTechnology__m_isDowngradeable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthTechnology__m_getUpgradeCost_0 i64 -> i64
fn HealthTechnology__m_getUpgradeCost_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ji ((jm_getLevel_0 this) * (jm_getLevel_0 this))) * 1000:i64))
# jsig HealthTechnology__m_isUpgradeable_0 i64 -> i64
fn HealthTechnology__m_isUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getLevel_0 this) < (jm_getMaxLevel_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig HealthTechnology__m_upgrade_0 i64 -> i64
fn HealthTechnology__m_upgrade_0 (this)
    returning i64
    let this = (jI this)
    (HealthTechnology__uset_level this (ji ((HealthTechnology__uget_level this) + 1:i64)))
    local l_unitTechnologySingletonFactory : i64 = (UnitTechnologySingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHealth_1__hI (deref l_unitTechnologySingletonFactory) (ji ((jm_getHealth_0 (deref l_unitTechnologySingletonFactory)) + (ji ((jm_getLevel_0 this) * 100:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthTechnology__m_isSelfUpgradeable_0 i64 -> i64
fn HealthTechnology__m_isSelfUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


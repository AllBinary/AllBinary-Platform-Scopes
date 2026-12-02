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
# jpackage org.allbinary.game.midlet
# jclass LicenseLevelUtil extends Object
global LicenseLevelUtil__sinit = 0:i64
global LicenseLevelUtil__sv_instance = 0:i64
# jsig LicenseLevelUtil__sget_instance -> i64
fn LicenseLevelUtil__sget_instance ()
    returning i64
    (LicenseLevelUtil__clinit)
    return (deref LicenseLevelUtil__sv_instance)
# jsig LicenseLevelUtil__sset_instance i64 -> i64
fn LicenseLevelUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseLevelUtil__clinit)
    LicenseLevelUtil__sv_instance = v
    return v
# jsig LicenseLevelUtil__clinit -> i64
fn LicenseLevelUtil__clinit ()
    returning i64
    if ((deref LicenseLevelUtil__sinit) != 0:i64)
        return 0:i64
    LicenseLevelUtil__sinit = 1:i64
    (Object__clinit)
    LicenseLevelUtil__sv_instance = (LicenseLevelUtil__new_0)
    return 0:i64
# jsig LicenseLevelUtil__initFields i64 -> i64
fn LicenseLevelUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseLevelUtil__init_0 i64 -> i64
fn LicenseLevelUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseLevelUtil__initFields this)
# jsig LicenseLevelUtil__new_0 -> i64
fn LicenseLevelUtil__new_0 ()
    returning i64
    (LicenseLevelUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseLevelUtil) (deref jsize_LicenseLevelUtil))
    (LicenseLevelUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseLevelUtil__s_getInstance_0 -> i64
fn LicenseLevelUtil__s_getInstance_0 ()
    returning i64
    (LicenseLevelUtil__clinit)
    return (LicenseLevelUtil__sget_instance)
# jsig LicenseLevelUtil__m_getMaxLevel_2__pII i64 i64 i64 -> i64
fn LicenseLevelUtil__m_getMaxLevel_2__pII (this p_maxLevel p_demoLevel)
    returning i64
    let this = (jI this)
    let p_maxLevel = (jI p_maxLevel)
    let p_demoLevel = (jI p_demoLevel)
    local l_maxLevel : i64 = p_maxLevel
    local l_demoLevel : i64 = p_demoLevel
    return (deref l_demoLevel)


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
# jpackage org.allbinary.game.configuration
# jclass GameSpeed extends Object
global GameSpeed__sinit = 0:i64
global GameSpeed__sv_instance = 0:i64
# jsig GameSpeed__sget_instance -> i64
fn GameSpeed__sget_instance ()
    returning i64
    (GameSpeed__clinit)
    return (deref GameSpeed__sv_instance)
# jsig GameSpeed__sset_instance i64 -> i64
fn GameSpeed__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameSpeed__clinit)
    GameSpeed__sv_instance = v
    return v
# jsig GameSpeed__clinit -> i64
fn GameSpeed__clinit ()
    returning i64
    if ((deref GameSpeed__sinit) != 0:i64)
        return 0:i64
    GameSpeed__sinit = 1:i64
    (Object__clinit)
    GameSpeed__sv_instance = (GameSpeed__new_0)
    return 0:i64
# jsig GameSpeed__initFields i64 -> i64
fn GameSpeed__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameSpeed__init_0 i64 -> i64
fn GameSpeed__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameSpeed__initFields this)
# jsig GameSpeed__new_0 -> i64
fn GameSpeed__new_0 ()
    returning i64
    (GameSpeed__clinit)
    local this : i64 = (jnew (deref jcid_GameSpeed) (deref jsize_GameSpeed))
    (GameSpeed__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameSpeed__m_getSpeed_0 i64 -> i64
fn GameSpeed__m_getSpeed_0 (this)
    returning i64
    let this = (jI this)
    local l_speedGameConfiguration : i64 = (jgetf_SPEED (GameConfigurationCentral__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji ((ji ((jm_intValue_0 (jm_getMaxValue_0 (deref l_speedGameConfiguration))) - (jm_intValue_0 (jm_getValue_0 (deref l_speedGameConfiguration))))) + 1:i64))
# jsig GameSpeed__m_getDelay_0 i64 -> i64
fn GameSpeed__m_getDelay_0 (this)
    returning i64
    let this = (jI this)
    local l_speedGameConfiguration : i64 = (jgetf_SPEED (GameConfigurationCentral__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji (19:i64 * (ji ((jm_intValue_0 (jm_getMaxValue_0 (deref l_speedGameConfiguration))) - (jm_intValue_0 (jm_getValue_0 (deref l_speedGameConfiguration)))))))
# jsig GameSpeed__s_getInstance_0 -> i64
fn GameSpeed__s_getInstance_0 ()
    returning i64
    (GameSpeed__clinit)
    return (GameSpeed__sget_instance)


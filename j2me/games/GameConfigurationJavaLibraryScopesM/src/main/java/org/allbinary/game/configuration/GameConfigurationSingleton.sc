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
# jclass GameConfigurationSingleton extends Object
# jfield GameConfigurationSingleton list hashtable
global GameConfigurationSingleton__sinit = 0:i64
global GameConfigurationSingleton__sv_SINGLETON = 0:i64
# jsig GameConfigurationSingleton__sget_SINGLETON -> i64
fn GameConfigurationSingleton__sget_SINGLETON ()
    returning i64
    (GameConfigurationSingleton__clinit)
    return (deref GameConfigurationSingleton__sv_SINGLETON)
# jsig GameConfigurationSingleton__sset_SINGLETON i64 -> i64
fn GameConfigurationSingleton__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GameConfigurationSingleton__clinit)
    GameConfigurationSingleton__sv_SINGLETON = v
    return v
# jsig GameConfigurationSingleton__clinit -> i64
fn GameConfigurationSingleton__clinit ()
    returning i64
    if ((deref GameConfigurationSingleton__sinit) != 0:i64)
        return 0:i64
    GameConfigurationSingleton__sinit = 1:i64
    (Object__clinit)
    GameConfigurationSingleton__sv_SINGLETON = (GameConfigurationSingleton__new_0)
    return 0:i64
# jsig GameConfigurationSingleton__initFields i64 -> i64
fn GameConfigurationSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameConfigurationSingleton__s_getInstance_0 -> i64
fn GameConfigurationSingleton__s_getInstance_0 ()
    returning i64
    (GameConfigurationSingleton__clinit)
    return (GameConfigurationSingleton__sget_SINGLETON)
# jsig GameConfigurationSingleton__init_0 i64 -> i64
fn GameConfigurationSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationSingleton__initFields this)
    (GameConfigurationSingleton__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationSingleton__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationSingleton__new_0 -> i64
fn GameConfigurationSingleton__new_0 ()
    returning i64
    (GameConfigurationSingleton__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationSingleton) (deref jsize_GameConfigurationSingleton))
    (GameConfigurationSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameConfigurationSingleton__m_getInstanceByName_1__pS i64 i64 -> i64
fn GameConfigurationSingleton__m_getInstanceByName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    return (jm_get_1__hS (GameConfigurationSingleton__uget_hashtable this) (deref l_name))
# jsig GameConfigurationSingleton__m_getOptionsBasicArrayList_0 i64 -> i64
fn GameConfigurationSingleton__m_getOptionsBasicArrayList_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationSingleton__uget_list this)
# jsig GameConfigurationSingleton__m_add_1__pO__xGameConfiguration i64 i64 -> i64
fn GameConfigurationSingleton__m_add_1__pO__xGameConfiguration (this p_gameConfiguration)
    returning i64
    let this = (jI this)
    let p_gameConfiguration = (jI p_gameConfiguration)
    local l_gameConfiguration : i64 = p_gameConfiguration
    (jm_add_1__hO__xGameConfiguration (GameConfigurationSingleton__uget_list this) (deref l_gameConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationSingleton__m_getHashtable_0 i64 -> i64
fn GameConfigurationSingleton__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationSingleton__uget_hashtable this)


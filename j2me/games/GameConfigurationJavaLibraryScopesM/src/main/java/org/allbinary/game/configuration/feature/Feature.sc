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
# jpackage org.allbinary.game.configuration.feature
# jclass Feature extends Object
# jfield Feature name
global Feature__sinit = 0:i64
global Feature__sv_hashtable = 0:i64
# jsig Feature__sget_hashtable -> i64
fn Feature__sget_hashtable ()
    returning i64
    (Feature__clinit)
    return (deref Feature__sv_hashtable)
# jsig Feature__sset_hashtable i64 -> i64
fn Feature__sset_hashtable (v)
    returning i64
    let v = (jI v)
    (Feature__clinit)
    Feature__sv_hashtable = v
    return v
# jsig Feature__clinit -> i64
fn Feature__clinit ()
    returning i64
    if ((deref Feature__sinit) != 0:i64)
        return 0:i64
    Feature__sinit = 1:i64
    (Object__clinit)
    Feature__sv_hashtable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig Feature__initFields i64 -> i64
fn Feature__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Feature__init_1 i64 i64 -> i64
fn Feature__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Feature__initFields this)
    (Feature__uset_name this (deref l_name))
    (Feature__s_add_2__hSO (deref l_name) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (ChangedGameFeatureListener__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Feature__new_1 i64 -> i64
fn Feature__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (Feature__clinit)
    local this : i64 = (jnew (deref jcid_Feature) (deref jsize_Feature))
    (Feature__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Feature__s_getInstance_1__pS i64 -> i64
fn Feature__s_getInstance_1__pS (p_name)
    returning i64
    let p_name = (jI p_name)
    (Feature__clinit)
    local l_name : i64 = p_name
    return (jm_get_1__hS (Feature__sget_hashtable) (deref l_name))
# jsig Feature__s_add_2__pSO i64 i64 -> i64
fn Feature__s_add_2__pSO (p_name p_gameFeature)
    returning i64
    let p_name = (jI p_name)
    let p_gameFeature = (jI p_gameFeature)
    (Feature__clinit)
    local l_name : i64 = p_name
    local l_gameFeature : i64 = p_gameFeature
    (jm_put_2__hSO__xString_Feature (Feature__sget_hashtable) (deref l_name) (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Feature__m_toString_0 i64 -> i64
fn Feature__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig Feature__m_getName_0 i64 -> i64
fn Feature__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (Feature__uget_name this)


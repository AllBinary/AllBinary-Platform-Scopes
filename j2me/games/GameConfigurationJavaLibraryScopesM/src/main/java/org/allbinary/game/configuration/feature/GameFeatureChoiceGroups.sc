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
# jclass GameFeatureChoiceGroups extends Object
# jfield GameFeatureChoiceGroups hashtable
global GameFeatureChoiceGroups__sinit = 0:i64
global GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = 0:i64
# jsig GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive -> i64
fn GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive ()
    returning i64
    (GameFeatureChoiceGroups__clinit)
    return (deref GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive)
# jsig GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive i64 -> i64
fn GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive (v)
    returning i64
    let v = (jI v)
    (GameFeatureChoiceGroups__clinit)
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = v
    return v
global GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = 0:i64
# jsig GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple -> i64
fn GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple ()
    returning i64
    (GameFeatureChoiceGroups__clinit)
    return (deref GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple)
# jsig GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple i64 -> i64
fn GameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple (v)
    returning i64
    let v = (jI v)
    (GameFeatureChoiceGroups__clinit)
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = v
    return v
# jsig GameFeatureChoiceGroups__clinit -> i64
fn GameFeatureChoiceGroups__clinit ()
    returning i64
    if ((deref GameFeatureChoiceGroups__sinit) != 0:i64)
        return 0:i64
    GameFeatureChoiceGroups__sinit = 1:i64
    (Object__clinit)
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = (GameFeatureChoiceGroups__new_0)
    GameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = (GameFeatureChoiceGroups__new_0)
    return 0:i64
# jsig GameFeatureChoiceGroups__initFields i64 -> i64
fn GameFeatureChoiceGroups__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureChoiceGroups__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureChoiceGroups__init_0 i64 -> i64
fn GameFeatureChoiceGroups__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureChoiceGroups__initFields this)
    return 0:i64
# jsig GameFeatureChoiceGroups__new_0 -> i64
fn GameFeatureChoiceGroups__new_0 ()
    returning i64
    (GameFeatureChoiceGroups__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureChoiceGroups) (deref jsize_GameFeatureChoiceGroups))
    (GameFeatureChoiceGroups__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureChoiceGroups__s_getExclusiveInstance_0 -> i64
fn GameFeatureChoiceGroups__s_getExclusiveInstance_0 ()
    returning i64
    (GameFeatureChoiceGroups__clinit)
    return (GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive)
# jsig GameFeatureChoiceGroups__s_getMultipleInstance_0 -> i64
fn GameFeatureChoiceGroups__s_getMultipleInstance_0 ()
    returning i64
    (GameFeatureChoiceGroups__clinit)
    return (GameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple)
# jsig GameFeatureChoiceGroups__m_get_0 i64 -> i64
fn GameFeatureChoiceGroups__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (GameFeatureChoiceGroups__uget_hashtable this)
# jsig GameFeatureChoiceGroups__m_add_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn GameFeatureChoiceGroups__m_add_2__pSO__xString_BasicArrayList (this p_name p_list)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_list = (jI p_list)
    local l_name : i64 = p_name
    local l_list : i64 = p_list
    (jm_put_2__hSO__xString_BasicArrayList (GameFeatureChoiceGroups__uget_hashtable this) (deref l_name) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


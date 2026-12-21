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
# jclass InGameFeatureChoiceGroups extends Object
# jfield InGameFeatureChoiceGroups hashtable
global InGameFeatureChoiceGroups__sinit = 0:i64
global InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = 0:i64
# jsig InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive -> i64
fn InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive ()
    returning i64
    (InGameFeatureChoiceGroups__clinit)
    return (deref InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive)
# jsig InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive i64 -> i64
fn InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsExclusive (v)
    returning i64
    let v = (jI v)
    (InGameFeatureChoiceGroups__clinit)
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = v
    return v
global InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = 0:i64
# jsig InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple -> i64
fn InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple ()
    returning i64
    (InGameFeatureChoiceGroups__clinit)
    return (deref InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple)
# jsig InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple i64 -> i64
fn InGameFeatureChoiceGroups__sset_gameFeatureChoiceGroupsMultiple (v)
    returning i64
    let v = (jI v)
    (InGameFeatureChoiceGroups__clinit)
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = v
    return v
# jsig InGameFeatureChoiceGroups__clinit -> i64
fn InGameFeatureChoiceGroups__clinit ()
    returning i64
    if ((deref InGameFeatureChoiceGroups__sinit) != 0:i64)
        return 0:i64
    InGameFeatureChoiceGroups__sinit = 1:i64
    (Object__clinit)
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsExclusive = (InGameFeatureChoiceGroups__new_0)
    InGameFeatureChoiceGroups__sv_gameFeatureChoiceGroupsMultiple = (InGameFeatureChoiceGroups__new_0)
    return 0:i64
# jsig InGameFeatureChoiceGroups__initFields i64 -> i64
fn InGameFeatureChoiceGroups__initFields (this)
    returning i64
    let this = (jI this)
    (InGameFeatureChoiceGroups__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameFeatureChoiceGroups__init_0 i64 -> i64
fn InGameFeatureChoiceGroups__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InGameFeatureChoiceGroups__initFields this)
    return 0:i64
# jsig InGameFeatureChoiceGroups__new_0 -> i64
fn InGameFeatureChoiceGroups__new_0 ()
    returning i64
    (InGameFeatureChoiceGroups__clinit)
    local this : i64 = (jnew (deref jcid_InGameFeatureChoiceGroups) (deref jsize_InGameFeatureChoiceGroups))
    (InGameFeatureChoiceGroups__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InGameFeatureChoiceGroups__s_getExclusiveInstance_0 -> i64
fn InGameFeatureChoiceGroups__s_getExclusiveInstance_0 ()
    returning i64
    (InGameFeatureChoiceGroups__clinit)
    return (InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsExclusive)
# jsig InGameFeatureChoiceGroups__s_getMultipleInstance_0 -> i64
fn InGameFeatureChoiceGroups__s_getMultipleInstance_0 ()
    returning i64
    (InGameFeatureChoiceGroups__clinit)
    return (InGameFeatureChoiceGroups__sget_gameFeatureChoiceGroupsMultiple)
# jsig InGameFeatureChoiceGroups__m_get_0 i64 -> i64
fn InGameFeatureChoiceGroups__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (InGameFeatureChoiceGroups__uget_hashtable this)
# jsig InGameFeatureChoiceGroups__m_add_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn InGameFeatureChoiceGroups__m_add_2__pSO__xString_BasicArrayList (this p_name p_list)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_list = (jI p_list)
    local l_name : i64 = p_name
    local l_list : i64 = p_list
    (jm_put_2__hSO__xString_BasicArrayList (InGameFeatureChoiceGroups__uget_hashtable this) (deref l_name) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


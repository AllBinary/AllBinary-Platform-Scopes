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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathCacheFactory extends Object
# jfield PathCacheFactory basicArrayListUtil hashtable
global PathCacheFactory__sinit = 0:i64
global PathCacheFactory__sv_pathFactory = 0:i64
# jsig PathCacheFactory__sget_pathFactory -> i64
fn PathCacheFactory__sget_pathFactory ()
    returning i64
    (PathCacheFactory__clinit)
    return (deref PathCacheFactory__sv_pathFactory)
# jsig PathCacheFactory__sset_pathFactory i64 -> i64
fn PathCacheFactory__sset_pathFactory (v)
    returning i64
    let v = (jI v)
    (PathCacheFactory__clinit)
    PathCacheFactory__sv_pathFactory = v
    return v
# jsig PathCacheFactory__clinit -> i64
fn PathCacheFactory__clinit ()
    returning i64
    if ((deref PathCacheFactory__sinit) != 0:i64)
        return 0:i64
    PathCacheFactory__sinit = 1:i64
    (Object__clinit)
    PathCacheFactory__sv_pathFactory = (PathCacheFactory__new_0)
    return 0:i64
# jsig PathCacheFactory__initFields i64 -> i64
fn PathCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PathCacheFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathCacheFactory__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathCacheFactory__init_0 i64 -> i64
fn PathCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathCacheFactory__initFields this)
    return 0:i64
# jsig PathCacheFactory__new_0 -> i64
fn PathCacheFactory__new_0 ()
    returning i64
    (PathCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_PathCacheFactory) (deref jsize_PathCacheFactory))
    (PathCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathCacheFactory__s_getInstance_0 -> i64
fn PathCacheFactory__s_getInstance_0 ()
    returning i64
    (PathCacheFactory__clinit)
    return (PathCacheFactory__sget_pathFactory)
# jsig PathCacheFactory__m_getSize_0 i64 -> i64
fn PathCacheFactory__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (PathCacheFactory__uget_hashtable this))
# jsig PathCacheFactory__m_add_2__pOO__xInteger_BasicArrayList i64 i64 i64 -> i64
fn PathCacheFactory__m_add_2__pOO__xInteger_BasicArrayList (this p_pathId p_list)
    returning i64
    let this = (jI this)
    let p_pathId = (jI p_pathId)
    let p_list = (jI p_list)
    local l_pathId : i64 = p_pathId
    local l_list : i64 = p_list
    (jm_put_2__hOO__xInteger_BasicArrayList (PathCacheFactory__uget_hashtable this) (deref l_pathId) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathCacheFactory__m_remove_1__pO__xInteger i64 i64 -> i64
fn PathCacheFactory__m_remove_1__pO__xInteger (this p_pathId)
    returning i64
    let this = (jI this)
    let p_pathId = (jI p_pathId)
    local l_pathId : i64 = p_pathId
    (jm_remove_1__hO__xInteger (PathCacheFactory__uget_hashtable this) (deref l_pathId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathCacheFactory__m_removeAll_0 i64 -> i64
fn PathCacheFactory__m_removeAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (PathCacheFactory__uget_hashtable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (PathCacheFactory__uget_hashtable this)) > 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Did not clear")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PathCacheFactory__m_getOrCreate_1__pO__xInteger i64 i64 -> i64
fn PathCacheFactory__m_getOrCreate_1__pO__xInteger (this p_pathIdInteger)
    returning i64
    let this = (jI this)
    let p_pathIdInteger = (jI p_pathIdInteger)
    local l_pathIdInteger : i64 = p_pathIdInteger
    local l_listCanBeNull : i64 = (jm_get_1__hO__xInteger (PathCacheFactory__uget_hashtable this) (deref l_pathIdInteger))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_listCanBeNull) == 0:i64)))
        l_listCanBeNull = (jm_getImmutableInstance_0 (PathCacheFactory__uget_basicArrayListUtil this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_listCanBeNull)


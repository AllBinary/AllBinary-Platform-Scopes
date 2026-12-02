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
# jpackage admin.taghelpers
# jclass StoreFrontHelper extends TagHelper
# jfield StoreFrontHelper storeFrontInterface currentLocation currentHomeLocation
global StoreFrontHelper__sinit = 0:i64
# jsig StoreFrontHelper__clinit -> i64
fn StoreFrontHelper__clinit ()
    returning i64
    if ((deref StoreFrontHelper__sinit) != 0:i64)
        return 0:i64
    StoreFrontHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig StoreFrontHelper__initFields i64 -> i64
fn StoreFrontHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontHelper__init_2 i64 i64 i64 -> i64
fn StoreFrontHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontHelper__initFields this)
    local l_storeName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (StoreFrontHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (StoreFrontHelper__uset_currentLocation this (jm_all_1__hS (Replace__new_2 (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jr_str "%20")) (jr_concat (jm_getCurrentHostName_0 (StoreFrontHelper__uget_storeFrontInterface this)) (jm_getCurrentHostNamePath_0 (StoreFrontHelper__uget_storeFrontInterface this)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (StoreFrontHelper__uset_currentHomeLocation this (jm_all_1__hS (Replace__new_2 (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jr_str "%20")) (jr_concat (jm_getCurrentHomeHostName_0 (StoreFrontHelper__uget_storeFrontInterface this)) (jm_getCurrentHomeHostNamePath_0 (StoreFrontHelper__uget_storeFrontInterface this)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (StoreFrontHelper__uset_storeFrontInterface this (StoreFront__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (StoreFrontHelper__uset_currentLocation this (jgetf_EMPTY_STRING (deref l_stringUtil)))
        (StoreFrontHelper__uset_currentHomeLocation this (jgetf_EMPTY_STRING (deref l_stringUtil)))
        _;
    return 0:i64
# jsig StoreFrontHelper__new_2 i64 i64 -> i64
fn StoreFrontHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (StoreFrontHelper__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontHelper) (deref jsize_StoreFrontHelper))
    (StoreFrontHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontHelper__m_getCurrentLocation_0 i64 -> i64
fn StoreFrontHelper__m_getCurrentLocation_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontHelper__uget_currentLocation this)
# jsig StoreFrontHelper__m_getCurrentHomeLocation_0 i64 -> i64
fn StoreFrontHelper__m_getCurrentHomeLocation_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontHelper__uget_currentHomeLocation this)


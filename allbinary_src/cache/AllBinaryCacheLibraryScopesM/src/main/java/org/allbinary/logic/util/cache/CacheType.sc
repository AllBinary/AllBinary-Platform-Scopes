#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2007 AllBinary 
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
# jpackage org.allbinary.logic.util.cache
# jclass CacheType extends Object
# jfield CacheType vendor type
global CacheType__sinit = 0:i64
# jsig CacheType__clinit -> i64
fn CacheType__clinit ()
    returning i64
    if ((deref CacheType__sinit) != 0:i64)
        return 0:i64
    CacheType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CacheType__initFields i64 -> i64
fn CacheType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CacheType__init_2 i64 i64 i64 -> i64
fn CacheType__init_2 (this p_vendor p_type)
    returning i64
    let this = (jI this)
    let p_vendor = (jI p_vendor)
    let p_type = (jI p_type)
    local l_vendor : i64 = p_vendor
    local l_type : i64 = p_type
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CacheType__initFields this)
    (CacheType__uset_vendor this (deref l_vendor))
    (CacheType__uset_type this (deref l_type))
    return 0:i64
# jsig CacheType__new_2 i64 i64 -> i64
fn CacheType__new_2 (p_vendor p_type)
    returning i64
    let p_vendor = (jI p_vendor)
    let p_type = (jI p_type)
    (CacheType__clinit)
    local this : i64 = (jnew (deref jcid_CacheType) (deref jsize_CacheType))
    (CacheType__init_2 (deref this) p_vendor p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CacheType__m_getVendor_0 i64 -> i64
fn CacheType__m_getVendor_0 (this)
    returning i64
    let this = (jI this)
    return (CacheType__uget_vendor this)
# jsig CacheType__m_getType_0 i64 -> i64
fn CacheType__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (CacheType__uget_type this)
# jsig CacheType__m_toString_0 i64 -> i64
fn CacheType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CacheType: Vendor: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getVendor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


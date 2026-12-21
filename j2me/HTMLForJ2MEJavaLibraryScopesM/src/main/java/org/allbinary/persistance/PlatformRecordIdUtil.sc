#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.persistance
# jclass PlatformRecordIdUtil extends Object
# jfield PlatformRecordIdUtil PLATFORM_SHORT_NAME
global PlatformRecordIdUtil__sinit = 0:i64
global PlatformRecordIdUtil__sv_instance = 0:i64
# jsig PlatformRecordIdUtil__sget_instance -> i64
fn PlatformRecordIdUtil__sget_instance ()
    returning i64
    (PlatformRecordIdUtil__clinit)
    return (deref PlatformRecordIdUtil__sv_instance)
# jsig PlatformRecordIdUtil__sset_instance i64 -> i64
fn PlatformRecordIdUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlatformRecordIdUtil__clinit)
    PlatformRecordIdUtil__sv_instance = v
    return v
# jsig PlatformRecordIdUtil__clinit -> i64
fn PlatformRecordIdUtil__clinit ()
    returning i64
    if ((deref PlatformRecordIdUtil__sinit) != 0:i64)
        return 0:i64
    PlatformRecordIdUtil__sinit = 1:i64
    (Object__clinit)
    PlatformRecordIdUtil__sv_instance = (PlatformRecordIdUtil__new_0)
    return 0:i64
# jsig PlatformRecordIdUtil__initFields i64 -> i64
fn PlatformRecordIdUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PlatformRecordIdUtil__uset_PLATFORM_SHORT_NAME this (jr_str "HTML"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlatformRecordIdUtil__init_0 i64 -> i64
fn PlatformRecordIdUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformRecordIdUtil__initFields this)
# jsig PlatformRecordIdUtil__new_0 -> i64
fn PlatformRecordIdUtil__new_0 ()
    returning i64
    (PlatformRecordIdUtil__clinit)
    local this : i64 = (jnew (deref jcid_PlatformRecordIdUtil) (deref jsize_PlatformRecordIdUtil))
    (PlatformRecordIdUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformRecordIdUtil__s_getInstance_0 -> i64
fn PlatformRecordIdUtil__s_getInstance_0 ()
    returning i64
    (PlatformRecordIdUtil__clinit)
    return (PlatformRecordIdUtil__sget_instance)
# jsig PlatformRecordIdUtil__m_getRecordId_2__pOS__xAbeClientInformationInterface_String i64 i64 i64 -> i64
fn PlatformRecordIdUtil__m_getRecordId_2__pOS__xAbeClientInformationInterface_String (this p_abeClientInformation p_baseRecordId)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_baseRecordId = (jI p_baseRecordId)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_baseRecordId : i64 = p_baseRecordId
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_toShortString_0 (deref l_abeClientInformation))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (PlatformRecordIdUtil__uget_PLATFORM_SHORT_NAME this)) (deref l_baseRecordId)))


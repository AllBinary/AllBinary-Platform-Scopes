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
# jpackage org.allbinary.logic.system
# jclass SoftwareInformation extends Object
# jfield SoftwareInformation name shortName version
global SoftwareInformation__sinit = 0:i64
# jsig SoftwareInformation__clinit -> i64
fn SoftwareInformation__clinit ()
    returning i64
    if ((deref SoftwareInformation__sinit) != 0:i64)
        return 0:i64
    SoftwareInformation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SoftwareInformation__initFields i64 -> i64
fn SoftwareInformation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SoftwareInformation__init_3 i64 i64 i64 i64 -> i64
fn SoftwareInformation__init_3 (this p_name p_version p_shortName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_shortName = (jI p_shortName)
    local l_name : i64 = p_name
    local l_version : i64 = p_version
    local l_shortName : i64 = p_shortName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoftwareInformation__initFields this)
    (SoftwareInformation__uset_name this (deref l_name))
    (SoftwareInformation__uset_version this (deref l_version))
    (SoftwareInformation__uset_shortName this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_shortName)) (KotlinUtil__s_getShortName_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SoftwareInformation__new_3 i64 i64 i64 -> i64
fn SoftwareInformation__new_3 (p_name p_version p_shortName)
    returning i64
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_shortName = (jI p_shortName)
    (SoftwareInformation__clinit)
    local this : i64 = (jnew (deref jcid_SoftwareInformation) (deref jsize_SoftwareInformation))
    (SoftwareInformation__init_3 (deref this) p_name p_version p_shortName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SoftwareInformation__m_getName_0 i64 -> i64
fn SoftwareInformation__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SoftwareInformation__uget_name this)
# jsig SoftwareInformation__m_getVersion_0 i64 -> i64
fn SoftwareInformation__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (SoftwareInformation__uget_version this)
# jsig SoftwareInformation__m_toShortString_0 i64 -> i64
fn SoftwareInformation__m_toShortString_0 (this)
    returning i64
    let this = (jI this)
    return (SoftwareInformation__uget_shortName this)
# jsig SoftwareInformation__m_toString_0 i64 -> i64
fn SoftwareInformation__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_NAME : i64 = (jr_str "Name: ")
    local l_VERSION : i64 = (jr_str "Version: ")
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_VERSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getVersion_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


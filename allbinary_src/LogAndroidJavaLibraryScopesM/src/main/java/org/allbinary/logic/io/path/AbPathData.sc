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
# jpackage org.allbinary.logic.io.path
# jclass AbPathData extends Object
# jfield AbPathData EXTENSION_SEP SEPARATORCHAR SEPARATOR
global AbPathData__sinit = 0:i64
global AbPathData__sv_instance = 0:i64
# jsig AbPathData__sget_instance -> i64
fn AbPathData__sget_instance ()
    returning i64
    (AbPathData__clinit)
    return (deref AbPathData__sv_instance)
# jsig AbPathData__sset_instance i64 -> i64
fn AbPathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbPathData__clinit)
    AbPathData__sv_instance = v
    return v
# jsig AbPathData__clinit -> i64
fn AbPathData__clinit ()
    returning i64
    if ((deref AbPathData__sinit) != 0:i64)
        return 0:i64
    AbPathData__sinit = 1:i64
    (Object__clinit)
    AbPathData__sv_instance = (AbPathData__new_0)
    return 0:i64
# jsig AbPathData__initFields i64 -> i64
fn AbPathData__initFields (this)
    returning i64
    let this = (jI this)
    (AbPathData__uset_EXTENSION_SEP this (jgetf_PERIOD (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__uset_SEPARATORCHAR this 47:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__uset_SEPARATOR this (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPathData__s_getInstance_0 -> i64
fn AbPathData__s_getInstance_0 ()
    returning i64
    (AbPathData__clinit)
    return (AbPathData__sget_instance)
# jsig AbPathData__init_0 i64 -> i64
fn AbPathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__initFields this)
    return 0:i64
# jsig AbPathData__new_0 -> i64
fn AbPathData__new_0 ()
    returning i64
    (AbPathData__clinit)
    local this : i64 = (jnew (deref jcid_AbPathData) (deref jsize_AbPathData))
    (AbPathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbPathData__m_getExtensionIndex_1__pS i64 i64 -> i64
fn AbPathData__m_getExtensionIndex_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_indexOfFileExtensionDelmiter : i64 = (jm_lastIndexOf_1__hS (deref l_filePath) (AbPathData__uget_EXTENSION_SEP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexOfLatDelimiter : i64 = (String__m_lastIndexOfChar_1 (deref l_filePath) (AbPathData__uget_SEPARATORCHAR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_indexOfFileExtensionDelmiter) < 0:i64)))
        return -1:i64
    if (jt (jb ((deref l_indexOfFileExtensionDelmiter) < (deref l_indexOfLatDelimiter))))
        return -1:i64
    return (deref l_indexOfFileExtensionDelmiter)
# jsig AbPathData__m_getExtensionWithDot_1__pS i64 i64 -> i64
fn AbPathData__m_getExtensionWithDot_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_indexOfFileExtensionDelmiter : i64 = (jm_getExtensionIndex_1__hS this (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_extension : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_indexOfFileExtensionDelmiter) >= 0:i64)))
        l_extension = (jm_substring_1__hI (deref l_filePath) (deref l_indexOfFileExtensionDelmiter))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_extension)
# jsig AbPathData__m_getExtension_1__pS i64 i64 -> i64
fn AbPathData__m_getExtension_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_indexOfFileExtensionDelmiter : i64 = (jm_getExtensionIndex_1__hS this (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_extension : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_indexOfFileExtensionDelmiter) >= 0:i64)))
        l_extension = (jm_substring_1__hI (deref l_filePath) (ji ((deref l_indexOfFileExtensionDelmiter) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_extension)
# jsig AbPathData__m_getNameFromPath_1__pS i64 i64 -> i64
fn AbPathData__m_getNameFromPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_endIndex : i64 = (String__m_lastIndexOfChar_1 (deref l_path) (AbPathData__uget_SEPARATORCHAR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        l_endIndex = (jm_lastIndexOf_1__hU (deref l_path) (jgetf_SEPARATORCHAR (FilePathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        return (deref l_path)
    if (jt (jb ((jm_length_0 (deref l_path)) == (ji ((deref l_endIndex) + 1:i64)))))
        local l_categoryName : i64 = (jm_substring_2__hII (deref l_path) 0:i64 (deref l_endIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getNameFromPath_1__hS this (deref l_categoryName))
    else
        local l_categoryName : i64 = (jm_substring_1__hI (deref l_path) (ji ((deref l_endIndex) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_categoryName)
# jsig AbPathData__m_removeNameFromPath_1__pS i64 i64 -> i64
fn AbPathData__m_removeNameFromPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_endIndex : i64 = (String__m_lastIndexOfChar_1 (deref l_path) (AbPathData__uget_SEPARATORCHAR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        l_endIndex = (jm_lastIndexOf_1__hU (deref l_path) (jgetf_SEPARATORCHAR (FilePathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if (jt (jb ((jm_length_0 (deref l_path)) == (ji ((deref l_endIndex) + 1:i64)))))
        return (jm_removeNameFromPath_1__hS this (jm_substring_2__hII (deref l_path) 0:i64 (ji ((deref l_endIndex) - 1:i64))))
    else
        local l_pathWithoutName : i64 = (jm_substring_2__hII (deref l_path) 0:i64 (deref l_endIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_pathWithoutName)


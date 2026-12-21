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
# jclass PathUtil extends Object
# jfield PathUtil abPathData filePathData
global PathUtil__sinit = 0:i64
global PathUtil__sv_instance = 0:i64
# jsig PathUtil__sget_instance -> i64
fn PathUtil__sget_instance ()
    returning i64
    (PathUtil__clinit)
    return (deref PathUtil__sv_instance)
# jsig PathUtil__sset_instance i64 -> i64
fn PathUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathUtil__clinit)
    PathUtil__sv_instance = v
    return v
# jsig PathUtil__clinit -> i64
fn PathUtil__clinit ()
    returning i64
    if ((deref PathUtil__sinit) != 0:i64)
        return 0:i64
    PathUtil__sinit = 1:i64
    (Object__clinit)
    PathUtil__sv_instance = (PathUtil__new_0)
    return 0:i64
# jsig PathUtil__initFields i64 -> i64
fn PathUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PathUtil__uset_abPathData this (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathUtil__uset_filePathData this (FilePathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathUtil__s_getInstance_0 -> i64
fn PathUtil__s_getInstance_0 ()
    returning i64
    (PathUtil__clinit)
    return (PathUtil__sget_instance)
# jsig PathUtil__init_0 i64 -> i64
fn PathUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathUtil__initFields this)
    return 0:i64
# jsig PathUtil__new_0 -> i64
fn PathUtil__new_0 ()
    returning i64
    (PathUtil__clinit)
    local this : i64 = (jnew (deref jcid_PathUtil) (deref jsize_PathUtil))
    (PathUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathUtil__m_getExtensionWithAbFilePath_1__pO__xAbFilePath i64 i64 -> i64
fn PathUtil__m_getExtensionWithAbFilePath_1__pO__xAbFilePath (this p_abFilePath)
    returning i64
    let this = (jI this)
    let p_abFilePath = (jI p_abFilePath)
    local l_abFilePath : i64 = p_abFilePath
    return (jm_getExtension_1__hS (PathUtil__uget_abPathData this) (jm_toString_0 (deref l_abFilePath)))
# jsig PathUtil__m_getExtensionWithAbPath_1__pO__xAbPath i64 i64 -> i64
fn PathUtil__m_getExtensionWithAbPath_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return (jm_getExtension_1__hS (PathUtil__uget_abPathData this) (jm_toString_0 (deref l_abPath)))
# jsig PathUtil__m_getWithoutExtensionWithAbFilePath_1__pO__xAbFilePath i64 i64 -> i64
fn PathUtil__m_getWithoutExtensionWithAbFilePath_1__pO__xAbFilePath (this p_abFilePath)
    returning i64
    let this = (jI this)
    let p_abFilePath = (jI p_abFilePath)
    local l_abFilePath : i64 = p_abFilePath
    return (jm_getWithoutExtension_1__hS this (jm_toString_0 (deref l_abFilePath)))
# jsig PathUtil__m_getWithoutExtensionWithAbPath_1__pO__xAbPath i64 i64 -> i64
fn PathUtil__m_getWithoutExtensionWithAbPath_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return (jm_getWithoutExtension_1__hS this (jm_toString_0 (deref l_abPath)))
# jsig PathUtil__m_getWithoutExtension_1__pS i64 i64 -> i64
fn PathUtil__m_getWithoutExtension_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_indexOfFileExtensionDelmiter : i64 = (jm_getExtensionIndex_1__hS (PathUtil__uget_abPathData this) (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathWithoutExtension : i64 = (deref l_filePath)
    if (jt (jb ((deref l_indexOfFileExtensionDelmiter) >= 0:i64)))
        l_pathWithoutExtension = (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_indexOfFileExtensionDelmiter))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_pathWithoutExtension)
# jsig PathUtil__m_isValid_1__pS i64 i64 -> i64
fn PathUtil__m_isValid_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jm_isValidStart_1__hS this (deref l_path)))
        if (jt (jm_isValidEnd_1__hS this (deref l_path)))
            return 1:i64
        _;
    return 0:i64
# jsig PathUtil__m_isValidStart_1__pS i64 i64 -> i64
fn PathUtil__m_isValidStart_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jb ((jt (jb ((jm_charAt_1__hI (deref l_path) 0:i64) == (jgetf_SEPARATORCHAR (PathUtil__uget_abPathData this))))) or (jt (jb ((jm_charAt_1__hI (deref l_path) 0:i64) == 46:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig PathUtil__m_isValidEnd_1__pS i64 i64 -> i64
fn PathUtil__m_isValidEnd_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_path)))
        return 0:i64
    if (jt (jb ((jm_charAt_1__hI (deref l_path) (ji ((jm_length_0 (deref l_path)) - 1:i64))) == (jgetf_SEPARATORCHAR (PathUtil__uget_abPathData this)))))
        return 1:i64
    else
        return 0:i64
# jsig PathUtil__m_adjustStart_1__pS i64 i64 -> i64
fn PathUtil__m_adjustStart_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jnot (jm_isValidStart_1__hS this (deref l_path))))
        l_path = (jr_concat (jgetf_SEPARATOR (PathUtil__uget_abPathData this)) (deref l_path))
        _;
    return (deref l_path)
# jsig PathUtil__m_adjustEnd_1__pS i64 i64 -> i64
fn PathUtil__m_adjustEnd_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jnot (jm_isValidEnd_1__hS this (deref l_path))))
        l_path = (jr_concat (deref l_path) (jgetf_SEPARATOR (PathUtil__uget_abPathData this)))
        _;
    return (deref l_path)
# jsig PathUtil__m_adjust_1__pS i64 i64 -> i64
fn PathUtil__m_adjust_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_path)))
        return (jgetf_SEPARATOR (PathUtil__uget_abPathData this))
    if (jt (jb ((jm_indexOf_1__hS (deref l_path) (jr_str "\\")) >= 0:i64)))
        l_path = (String__m_replaceChar_2 (deref l_path) 92:i64 (jgetf_SEPARATORCHAR (PathUtil__uget_abPathData this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_path)
# jsig PathUtil__m_removeNameFromPath_1__pS i64 i64 -> i64
fn PathUtil__m_removeNameFromPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_endIndex : i64 = (jm_lastIndexOf_1__hS (deref l_path) (jgetf_SEPARATOR (PathUtil__uget_abPathData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        l_endIndex = (String__m_lastIndexOfChar_1 (deref l_path) (jgetf_SEPARATORCHAR (PathUtil__uget_filePathData this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        return (AbPath__s_createAbPath_0)
    if (jt (jb ((jm_length_0 (deref l_path)) == (ji ((deref l_endIndex) + 1:i64)))))
        return (jm_removeNameFromPath_1__hS this (jm_substring_2__hII (deref l_path) 0:i64 (ji ((deref l_endIndex) - 1:i64))))
    else
        local l_pathWithoutName : i64 = (jm_substring_2__hII (deref l_path) 0:i64 (deref l_endIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AbPath__new_2 (deref l_pathWithoutName) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))


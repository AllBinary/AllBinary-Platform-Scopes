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
# jpackage org.allbinary.logic.io.file.path
# jclass AbPathUtilOld extends Object
# jfield AbPathUtilOld logUtil abPathData filePathData
global AbPathUtilOld__sinit = 0:i64
global AbPathUtilOld__sv_instance = 0:i64
# jsig AbPathUtilOld__sget_instance -> i64
fn AbPathUtilOld__sget_instance ()
    returning i64
    (AbPathUtilOld__clinit)
    return (deref AbPathUtilOld__sv_instance)
# jsig AbPathUtilOld__sset_instance i64 -> i64
fn AbPathUtilOld__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbPathUtilOld__clinit)
    AbPathUtilOld__sv_instance = v
    return v
global AbPathUtilOld__sv_MIN = 0:i64
# jsig AbPathUtilOld__sget_MIN -> i64
fn AbPathUtilOld__sget_MIN ()
    returning i64
    (AbPathUtilOld__clinit)
    return (deref AbPathUtilOld__sv_MIN)
# jsig AbPathUtilOld__sset_MIN i64 -> i64
fn AbPathUtilOld__sset_MIN (v)
    returning i64
    let v = (jI v)
    (AbPathUtilOld__clinit)
    AbPathUtilOld__sv_MIN = v
    return v
# jsig AbPathUtilOld__clinit -> i64
fn AbPathUtilOld__clinit ()
    returning i64
    if ((deref AbPathUtilOld__sinit) != 0:i64)
        return 0:i64
    AbPathUtilOld__sinit = 1:i64
    (Object__clinit)
    AbPathUtilOld__sv_instance = (AbPathUtilOld__new_0)
    AbPathUtilOld__sv_MIN = 4:i64
    return 0:i64
# jsig AbPathUtilOld__initFields i64 -> i64
fn AbPathUtilOld__initFields (this)
    returning i64
    let this = (jI this)
    (AbPathUtilOld__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathUtilOld__uset_abPathData this (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathUtilOld__uset_filePathData this (FilePathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPathUtilOld__s_getInstance_0 -> i64
fn AbPathUtilOld__s_getInstance_0 ()
    returning i64
    (AbPathUtilOld__clinit)
    return (AbPathUtilOld__sget_instance)
# jsig AbPathUtilOld__init_0 i64 -> i64
fn AbPathUtilOld__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathUtilOld__initFields this)
    return 0:i64
# jsig AbPathUtilOld__new_0 -> i64
fn AbPathUtilOld__new_0 ()
    returning i64
    (AbPathUtilOld__clinit)
    local this : i64 = (jnew (deref jcid_AbPathUtilOld) (deref jsize_AbPathUtilOld))
    (AbPathUtilOld__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbPathUtilOld__m_getExtension_1__pO__xAbFilePath i64 i64 -> i64
fn AbPathUtilOld__m_getExtension_1__pO__xAbFilePath (this p_abFilePath)
    returning i64
    let this = (jI this)
    let p_abFilePath = (jI p_abFilePath)
    local l_abFilePath : i64 = p_abFilePath
    return (jm_getExtension_1__hS this (jm_toString_0 (deref l_abFilePath)))
# jsig AbPathUtilOld__m_getExtension_1__pO__xAbPath i64 i64 -> i64
fn AbPathUtilOld__m_getExtension_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return (jm_getExtension_1__hS this (jm_toString_0 (deref l_abPath)))
# jsig AbPathUtilOld__m_getExtension_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_getExtension_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    if (jt (jb ((jm_length_0 (deref l_filePath)) < (AbPathUtilOld__sget_MIN))))
        (jthrow (Exception__new_1 (jr_str "Could not be a file path since its less that 4 characters")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_beginIndex : i64 = (ji ((jm_length_0 (deref l_filePath)) - (AbPathUtilOld__sget_MIN)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_extension : i64 = (jm_substring_1__hI (deref l_filePath) (ji ((deref l_beginIndex) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AbPathUtilOld__uget_logUtil this) (jr_concat (jr_str "FileExtension: ") (deref l_extension)) this (jr_str "getExtension()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_extension)
# jsig AbPathUtilOld__m_getWithoutExtension_1__pO__xAbFilePath i64 i64 -> i64
fn AbPathUtilOld__m_getWithoutExtension_1__pO__xAbFilePath (this p_abFilePath)
    returning i64
    let this = (jI this)
    let p_abFilePath = (jI p_abFilePath)
    local l_abFilePath : i64 = p_abFilePath
    return (jm_getWithoutExtension_1__hS this (jm_toString_0 (deref l_abFilePath)))
# jsig AbPathUtilOld__m_getWithoutExtension_1__pO__xAbPath i64 i64 -> i64
fn AbPathUtilOld__m_getWithoutExtension_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return (jm_getWithoutExtension_1__hS this (jm_toString_0 (deref l_abPath)))
# jsig AbPathUtilOld__m_getWithoutExtension_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_getWithoutExtension_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    if (jt (jb ((jm_length_0 (deref l_filePath)) < (AbPathUtilOld__sget_MIN))))
        (jthrow (Exception__new_1 (jr_str "Could not be a file path since its less that 4 characters")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_endIndex : i64 = (ji ((jm_length_0 (deref l_filePath)) - (AbPathUtilOld__sget_MIN)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathWithoutExtension : i64 = (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_endIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AbPathUtilOld__uget_logUtil this) (jr_concat (jr_str "FileWithoutExtension: ") (deref l_pathWithoutExtension)) this (jr_str "getWithoutExtension()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_pathWithoutExtension)
# jsig AbPathUtilOld__m_isValid_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_isValid_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jm_isValidStart_1__hS this (deref l_path)))
        if (jt (jm_isValidEnd_1__hS this (deref l_path)))
            return 1:i64
        _;
    return 0:i64
# jsig AbPathUtilOld__m_isValidStart_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_isValidStart_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jb ((jm_charAt_1__hI (deref l_path) 0:i64) == (jgetf_SEPARATORCHAR (AbPathUtilOld__uget_abPathData this)))))
        return 1:i64
    else
        return 0:i64
# jsig AbPathUtilOld__m_isValidEnd_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_isValidEnd_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_path)))
        return 0:i64
    if (jt (jb ((jm_charAt_1__hI (deref l_path) (ji ((jm_length_0 (deref l_path)) - 1:i64))) == (jgetf_SEPARATORCHAR (AbPathUtilOld__uget_abPathData this)))))
        return 1:i64
    else
        return 0:i64
# jsig AbPathUtilOld__m_adjustStart_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_adjustStart_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jnot (jm_isValidStart_1__hS this (deref l_path))))
        l_path = (jr_concat (jgetf_SEPARATOR (AbPathUtilOld__uget_abPathData this)) (deref l_path))
        _;
    return (deref l_path)
# jsig AbPathUtilOld__m_adjustEnd_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_adjustEnd_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jnot (jm_isValidEnd_1__hS this (deref l_path))))
        l_path = (jr_concat (deref l_path) (jgetf_SEPARATOR (AbPathUtilOld__uget_abPathData this)))
        _;
    return (deref l_path)
# jsig AbPathUtilOld__m_adjust_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_adjust_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_path)))
        return (jgetf_SEPARATOR (AbPathUtilOld__uget_abPathData this))
    if (jt (jb ((jm_indexOf_1__hS (deref l_path) (jr_str "\\")) >= 0:i64)))
        l_path = (String__m_replaceChar_2 (deref l_path) 92:i64 (jgetf_SEPARATORCHAR (AbPathUtilOld__uget_abPathData this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_path)
# jsig AbPathUtilOld__m_getNameFromPath_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_getNameFromPath_1__pS (this p_categoryPath)
    returning i64
    let this = (jI this)
    let p_categoryPath = (jI p_categoryPath)
    local l_categoryPath : i64 = p_categoryPath
    local l_endIndex : i64 = (jm_lastIndexOf_1__hS (deref l_categoryPath) (jgetf_SEPARATOR (AbPathUtilOld__uget_abPathData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        l_endIndex = (String__m_lastIndexOfChar_1 (deref l_categoryPath) (jgetf_SEPARATORCHAR (AbPathUtilOld__uget_filePathData this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        return (deref l_categoryPath)
    if (jt (jb ((jm_length_0 (deref l_categoryPath)) == (ji ((deref l_endIndex) + 1:i64)))))
        local l_categoryName : i64 = (jm_substring_2__hII (deref l_categoryPath) 0:i64 (deref l_endIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getNameFromPath_1__hS this (deref l_categoryName))
    else
        local l_categoryName : i64 = (jm_substring_1__hI (deref l_categoryPath) (ji ((deref l_endIndex) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_categoryName)
# jsig AbPathUtilOld__m_removeNameFromPath_1__pS i64 i64 -> i64
fn AbPathUtilOld__m_removeNameFromPath_1__pS (this p_categoryPath)
    returning i64
    let this = (jI this)
    let p_categoryPath = (jI p_categoryPath)
    local l_categoryPath : i64 = p_categoryPath
    local l_endIndex : i64 = (jm_lastIndexOf_1__hS (deref l_categoryPath) (jgetf_SEPARATOR (AbPathUtilOld__uget_abPathData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        l_endIndex = (String__m_lastIndexOfChar_1 (deref l_categoryPath) (jgetf_SEPARATORCHAR (AbPathUtilOld__uget_filePathData this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_endIndex) < 0:i64)))
        return (AbPath__s_createAbPath_0)
    if (jt (jb ((jm_length_0 (deref l_categoryPath)) == (ji ((deref l_endIndex) + 1:i64)))))
        return (jm_removeNameFromPath_1__hS this (jm_substring_2__hII (deref l_categoryPath) 0:i64 (ji ((deref l_endIndex) - 1:i64))))
    else
        local l_categoryName : i64 = (jm_substring_2__hII (deref l_categoryPath) 0:i64 (deref l_endIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AbPath__new_2 (deref l_categoryName) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))


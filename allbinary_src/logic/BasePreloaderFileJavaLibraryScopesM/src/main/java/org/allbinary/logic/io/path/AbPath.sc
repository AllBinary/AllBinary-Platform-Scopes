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
# jclass AbPath extends Object
# jfield AbPath commonSeps abPathData abPathUtil EMPTY_STRING schema path nameP hasSchemaP numberOfSeps
global AbPath__sinit = 0:i64
global AbPath__sv_NETWORK_SEP = 0:i64
# jsig AbPath__sget_NETWORK_SEP -> i64
fn AbPath__sget_NETWORK_SEP ()
    returning i64
    (AbPath__clinit)
    return (deref AbPath__sv_NETWORK_SEP)
# jsig AbPath__sset_NETWORK_SEP i64 -> i64
fn AbPath__sset_NETWORK_SEP (v)
    returning i64
    let v = (jI v)
    (AbPath__clinit)
    AbPath__sv_NETWORK_SEP = v
    return v
# jsig AbPath__clinit -> i64
fn AbPath__clinit ()
    returning i64
    if ((deref AbPath__sinit) != 0:i64)
        return 0:i64
    AbPath__sinit = 1:i64
    (Object__clinit)
    AbPath__sv_NETWORK_SEP = (jr_str ":/")
    return 0:i64
# jsig AbPath__initFields i64 -> i64
fn AbPath__initFields (this)
    returning i64
    let this = (jI this)
    (AbPath__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_abPathData this (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_abPathUtil this (PathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_schema this (AbPath__uget_EMPTY_STRING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_path this (AbPath__uget_EMPTY_STRING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_nameP this (AbPath__uget_EMPTY_STRING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_hasSchemaP this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_numberOfSeps this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPath__s_createAbPath_0 -> i64
fn AbPath__s_createAbPath_0 ()
    returning i64
    (AbPath__clinit)
    loop ()
        local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        return (AbPath__new_2 (deref l_EMPTY_STRING) (deref l_EMPTY_STRING))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_ex : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPath__init_2 i64 i64 i64 -> i64
fn AbPath__init_2 (this p_aPath p_name)
    returning i64
    let this = (jI this)
    let p_aPath = (jI p_aPath)
    let p_name = (jI p_name)
    local l_aPath : i64 = p_aPath
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__initFields this)
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_aPath))))
        (AbPath__uset_schema this (jm_getSchema_1__hS this (deref l_aPath)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AbPath__uset_nameP this (deref l_name))
        (AbPath__uset_path this (jm_adjustEnd_1__hS (AbPath__uget_abPathUtil this) (jm_adjust_1__hO (AbPath__uget_abPathUtil this) (jm_getPathFromPath_1__hS this (deref l_aPath)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_name))))
            (AbPath__uset_nameP this (deref l_name))
            _;
        _;
    return 0:i64
# jsig AbPath__new_2 i64 i64 -> i64
fn AbPath__new_2 (p_aPath p_name)
    returning i64
    let p_aPath = (jI p_aPath)
    let p_name = (jI p_name)
    (AbPath__clinit)
    local this : i64 = (jnew (deref jcid_AbPath) (deref jsize_AbPath))
    (AbPath__init_2 (deref this) p_aPath p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbPath__m_init_0 i64 -> i64
fn AbPath__m_init_0 (this)
    returning i64
    let this = (jI this)
    (AbPath__uset_schema this (AbPath__uget_EMPTY_STRING this))
    (jm_setPath_1__hS this (jgetf_SEPARATOR (AbPath__uget_abPathData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPath__uset_nameP this (AbPath__uget_EMPTY_STRING this))
    return 0:i64
# jsig AbPath__m_getSchema_1__pS i64 i64 -> i64
fn AbPath__m_getSchema_1__pS (this p_aPath)
    returning i64
    let this = (jI this)
    let p_aPath = (jI p_aPath)
    local l_aPath : i64 = p_aPath
    local l_beginIndex : i64 = (jm_indexOf_1__hS (deref l_aPath) (jgetf_COLON (AbPath__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_beginIndex) >= 0:i64)))
        (AbPath__uset_hasSchemaP this 1:i64)
        return (jm_substring_2__hII (deref l_aPath) 0:i64 (deref l_beginIndex))
    (AbPath__uset_hasSchemaP this 0:i64)
    return (AbPath__uget_EMPTY_STRING this)
# jsig AbPath__m_hasSchema_0 i64 -> i64
fn AbPath__m_hasSchema_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__uget_hasSchemaP this)
# jsig AbPath__m_getPathFromPath_1__pS i64 i64 -> i64
fn AbPath__m_getPathFromPath_1__pS (this p_aPath)
    returning i64
    let this = (jI this)
    let p_aPath = (jI p_aPath)
    local l_aPath : i64 = p_aPath
    local l_filePathData : i64 = (FilePathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tempPath : i64 = (deref l_aPath)
    if (jt (jnot (jm_hasSchema_0 this)))
        l_tempPath = (jm_adjustStart_1__hS (AbPath__uget_abPathUtil this) (deref l_tempPath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_beginIndex : i64 = (jm_indexOf_1__hS (deref l_tempPath) (jgetf_COLON (AbPath__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_beginIndex) >= 0:i64)))
            l_beginIndex = (ji ((deref l_beginIndex) + 1:i64))
            loop ()
                if (jt (jb ((jt (jb ((jm_charAt_1__hI (deref l_tempPath) (deref l_beginIndex)) == (jgetf_SEPARATORCHAR (AbPath__uget_abPathData this))))) or (jt (jb ((jm_charAt_1__hI (deref l_tempPath) (deref l_beginIndex)) == (jgetf_SEPARATORCHAR (deref l_filePathData))))))))
                    l_beginIndex = (ji ((deref l_beginIndex) + 1:i64))
                    (AbPath__uset_numberOfSeps this (ji ((AbPath__uget_numberOfSeps this) + 1:i64)))
                    if (jt (jb ((AbPath__uget_numberOfSeps this) > 2:i64)))
                        (jthrow (Exception__new_1 (jr_str "Should Not Have More Than Two Seps")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_tempPath = (jm_substring_2__hII (deref l_tempPath) (deref l_beginIndex) (jm_length_0 (deref l_tempPath)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_tempPath)
# jsig AbPath__m_setName_1__pS i64 i64 -> i64
fn AbPath__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (AbPath__uset_nameP this (deref l_name))
    return 0:i64
# jsig AbPath__m_getName_0 i64 -> i64
fn AbPath__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__uget_nameP this)
# jsig AbPath__m_toString_0 i64 -> i64
fn AbPath__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_hasSchema_0 this))
        (jm_append_1__hS (deref l_stringBuffer) (AbPath__uget_schema this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (AbPath__sget_NETWORK_SEP))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getPath_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbPath__uget_nameP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AbPath__m_toFileSystemString_0 i64 -> i64
fn AbPath__m_toFileSystemString_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_hasSchema_0 this))
        local l_filePathData : i64 = (FilePathData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (AbPath__uget_schema this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON (AbPath__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_PATH_START (deref l_filePathData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (FilePathUtil__s_adjust_1__hO (jm_getPath_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (AbPath__uget_nameP this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (jr_concat (FilePathUtil__s_adjust_1__hO (jm_getPath_0 this)) (AbPath__uget_nameP this))
# jsig AbPath__m_getPath_0 i64 -> i64
fn AbPath__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__uget_path this)
# jsig AbPath__m_setPath_1__pS i64 i64 -> i64
fn AbPath__m_setPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    (AbPath__uset_path this (deref l_path))
    return 0:i64


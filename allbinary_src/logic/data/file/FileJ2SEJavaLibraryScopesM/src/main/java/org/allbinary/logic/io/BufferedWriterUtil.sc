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
# jpackage org.allbinary.logic.io
# jclass BufferedWriterUtil extends Object
# jfield BufferedWriterUtil logUtil commonStrings commonLabels REMOVING_OLD
global BufferedWriterUtil__sinit = 0:i64
global BufferedWriterUtil__sv_instance = 0:i64
# jsig BufferedWriterUtil__sget_instance -> i64
fn BufferedWriterUtil__sget_instance ()
    returning i64
    (BufferedWriterUtil__clinit)
    return (deref BufferedWriterUtil__sv_instance)
# jsig BufferedWriterUtil__sset_instance i64 -> i64
fn BufferedWriterUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BufferedWriterUtil__clinit)
    BufferedWriterUtil__sv_instance = v
    return v
# jsig BufferedWriterUtil__clinit -> i64
fn BufferedWriterUtil__clinit ()
    returning i64
    if ((deref BufferedWriterUtil__sinit) != 0:i64)
        return 0:i64
    BufferedWriterUtil__sinit = 1:i64
    (Object__clinit)
    BufferedWriterUtil__sv_instance = (BufferedWriterUtil__new_0)
    return 0:i64
# jsig BufferedWriterUtil__initFields i64 -> i64
fn BufferedWriterUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BufferedWriterUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedWriterUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedWriterUtil__uset_commonLabels this (CommonLabels__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedWriterUtil__uset_REMOVING_OLD this (jr_str "Remove old for overwriting: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedWriterUtil__init_0 i64 -> i64
fn BufferedWriterUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BufferedWriterUtil__initFields this)
# jsig BufferedWriterUtil__new_0 -> i64
fn BufferedWriterUtil__new_0 ()
    returning i64
    (BufferedWriterUtil__clinit)
    local this : i64 = (jnew (deref jcid_BufferedWriterUtil) (deref jsize_BufferedWriterUtil))
    (BufferedWriterUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedWriterUtil__s_getInstance_0 -> i64
fn BufferedWriterUtil__s_getInstance_0 ()
    returning i64
    (BufferedWriterUtil__clinit)
    return (BufferedWriterUtil__sget_instance)
# jsig BufferedWriterUtil__m_overwrite_2__pSS i64 i64 i64 -> i64
fn BufferedWriterUtil__m_overwrite_2__pSS (this p_path p_data)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_data = (jI p_data)
    local l_path : i64 = p_path
    local l_data : i64 = p_data
    local l_abFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_abFile)))
        (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jr_concat (BufferedWriterUtil__uget_REMOVING_OLD this) (deref l_path)) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_0 (deref l_abFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_name : i64 = (jm_removeNameFromPath_1__hS (AbPathData__s_getInstance_0) (deref l_path))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_abFileDirectory : i64 = (AbFile__s_createAbFile_1__hS (deref l_name))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_exists_0 (deref l_abFileDirectory)))
            _;
        else
            local l_stringBuilder : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuilder) (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this))) (jgetf_COLON_SEP (BufferedWriterUtil__uget_commonLabels this))) (deref l_name))) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_result : i64 = (jm_mkdirs_0 (deref l_abFileDirectory))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_delete_2__hII (deref l_stringBuilder) 0:i64 (jm_length_0 (deref l_stringBuilder)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (deref l_stringBuilder) (jgetf_RESULT_ (BufferedWriterUtil__uget_commonLabels this))) (deref l_result))) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_write_2__hOS__xAbFile_String this (deref l_abFile) (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedWriterUtil__m_overwrite_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn BufferedWriterUtil__m_overwrite_2__pOS__xAbFile_String (this p_abFile p_data)
    returning i64
    let this = (jI this)
    let p_abFile = (jI p_abFile)
    let p_data = (jI p_data)
    local l_abFile : i64 = p_abFile
    local l_data : i64 = p_data
    if (jt (jm_exists_0 (deref l_abFile)))
        (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jr_concat (BufferedWriterUtil__uget_REMOVING_OLD this) (jm_getPath_0 (deref l_abFile))) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_0 (deref l_abFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_name : i64 = (jm_removeNameFromPath_1__hS (AbPathData__s_getInstance_0) (jm_getAbsolutePath_0 (deref l_abFile)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_abFileDirectory : i64 = (AbFile__s_createAbFile_1__hS (deref l_name))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_exists_0 (deref l_abFileDirectory)))
            _;
        else
            local l_stringBuilder : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuilder) (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this))) (jgetf_COLON_SEP (BufferedWriterUtil__uget_commonLabels this))) (deref l_name))) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_result : i64 = (jm_mkdirs_0 (deref l_abFileDirectory))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_delete_2__hII (deref l_stringBuilder) 0:i64 (jm_length_0 (deref l_stringBuilder)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (BufferedWriterUtil__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (deref l_stringBuilder) (jgetf_RESULT_ (BufferedWriterUtil__uget_commonLabels this))) (deref l_result))) this (jgetf_CREATE (BufferedWriterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_write_2__hOS__xAbFile_String this (deref l_abFile) (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedWriterUtil__m_write_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn BufferedWriterUtil__m_write_2__pOS__xAbFile_String (this p_abFile p_data)
    returning i64
    let this = (jI this)
    let p_abFile = (jI p_abFile)
    let p_data = (jI p_data)
    local l_abFile : i64 = p_abFile
    local l_data : i64 = p_data
    local l_fileOut : i64 = (BufferedWriter__new_1 (FileWriter__new_1 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_abFile))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_3__hSII (deref l_fileOut) (deref l_data) 0:i64 (jm_length_0 (deref l_data)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_newLine_0 (deref l_fileOut))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_flush_0 (deref l_fileOut))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


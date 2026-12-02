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
# jpackage org.allbinary.logic.io.file
# jclass FilePathUtil extends Object
global FilePathUtil__sinit = 0:i64
# jsig FilePathUtil__clinit -> i64
fn FilePathUtil__clinit ()
    returning i64
    if ((deref FilePathUtil__sinit) != 0:i64)
        return 0:i64
    FilePathUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FilePathUtil__initFields i64 -> i64
fn FilePathUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FilePathUtil__init_0 i64 -> i64
fn FilePathUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FilePathUtil__initFields this)
    return 0:i64
# jsig FilePathUtil__new_0 -> i64
fn FilePathUtil__new_0 ()
    returning i64
    (FilePathUtil__clinit)
    local this : i64 = (jnew (deref jcid_FilePathUtil) (deref jsize_FilePathUtil))
    (FilePathUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FilePathUtil__s_adjust_1__pS i64 -> i64
fn FilePathUtil__s_adjust_1__pS (p_path)
    returning i64
    let p_path = (jI p_path)
    (FilePathUtil__clinit)
    local l_path : i64 = p_path
    local l_abPathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathData : i64 = (FilePathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_path)))
        return (jgetf_PATH_START (deref l_filePathData))
    l_path = (String__m_replaceChar_2 (deref l_path) (jgetf_SEPARATORCHAR (deref l_abPathData)) (jgetf_SEPARATORCHAR (deref l_filePathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_path)


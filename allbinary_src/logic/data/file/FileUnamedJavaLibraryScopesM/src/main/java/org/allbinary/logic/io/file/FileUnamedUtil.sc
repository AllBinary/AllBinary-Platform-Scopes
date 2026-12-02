#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass FileUnamedUtil extends Object
# jfield FileUnamedUtil commonSeps
global FileUnamedUtil__sinit = 0:i64
global FileUnamedUtil__sv_instance = 0:i64
# jsig FileUnamedUtil__sget_instance -> i64
fn FileUnamedUtil__sget_instance ()
    returning i64
    (FileUnamedUtil__clinit)
    return (deref FileUnamedUtil__sv_instance)
# jsig FileUnamedUtil__sset_instance i64 -> i64
fn FileUnamedUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileUnamedUtil__clinit)
    FileUnamedUtil__sv_instance = v
    return v
# jsig FileUnamedUtil__clinit -> i64
fn FileUnamedUtil__clinit ()
    returning i64
    if ((deref FileUnamedUtil__sinit) != 0:i64)
        return 0:i64
    FileUnamedUtil__sinit = 1:i64
    (Object__clinit)
    FileUnamedUtil__sv_instance = (FileUnamedUtil__new_0)
    return 0:i64
# jsig FileUnamedUtil__initFields i64 -> i64
fn FileUnamedUtil__initFields (this)
    returning i64
    let this = (jI this)
    (FileUnamedUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUnamedUtil__init_0 i64 -> i64
fn FileUnamedUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileUnamedUtil__initFields this)
# jsig FileUnamedUtil__new_0 -> i64
fn FileUnamedUtil__new_0 ()
    returning i64
    (FileUnamedUtil__clinit)
    local this : i64 = (jnew (deref jcid_FileUnamedUtil) (deref jsize_FileUnamedUtil))
    (FileUnamedUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileUnamedUtil__s_getInstance_0 -> i64
fn FileUnamedUtil__s_getInstance_0 ()
    returning i64
    (FileUnamedUtil__clinit)
    return (FileUnamedUtil__sget_instance)
# jsig FileUnamedUtil__m_process_1__pS i64 i64 -> i64
fn FileUnamedUtil__m_process_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    local l_simplifiedString : i64 = (jm_toLowerCase_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_simplifiedString = (jm_replace_2__hSS (deref l_simplifiedString) (jgetf_SPACE (FileUnamedUtil__uget_commonSeps this)) (jgetf_UNDERSCORE (FileUnamedUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_simplifiedString = (jm_replace_2__hSS (deref l_simplifiedString) (jgetf_DASH (FileUnamedUtil__uget_commonSeps this)) (jgetf_UNDERSCORE (FileUnamedUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_simplifiedString)


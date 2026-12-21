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
# jclass FileFactory extends Object
global FileFactory__sinit = 0:i64
global FileFactory__sv_instance = 0:i64
# jsig FileFactory__sget_instance -> i64
fn FileFactory__sget_instance ()
    returning i64
    (FileFactory__clinit)
    return (deref FileFactory__sv_instance)
# jsig FileFactory__sset_instance i64 -> i64
fn FileFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileFactory__clinit)
    FileFactory__sv_instance = v
    return v
# jsig FileFactory__clinit -> i64
fn FileFactory__clinit ()
    returning i64
    if ((deref FileFactory__sinit) != 0:i64)
        return 0:i64
    FileFactory__sinit = 1:i64
    (Object__clinit)
    FileFactory__sv_instance = (FileFactory__new_0)
    return 0:i64
# jsig FileFactory__initFields i64 -> i64
fn FileFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileFactory__init_0 i64 -> i64
fn FileFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileFactory__initFields this)
# jsig FileFactory__new_0 -> i64
fn FileFactory__new_0 ()
    returning i64
    (FileFactory__clinit)
    local this : i64 = (jnew (deref jcid_FileFactory) (deref jsize_FileFactory))
    (FileFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileFactory__s_getInstance_0 -> i64
fn FileFactory__s_getInstance_0 ()
    returning i64
    (FileFactory__clinit)
    return (FileFactory__sget_instance)
# jsig FileFactory__m_getInstance_1__pS i64 i64 -> i64
fn FileFactory__m_getInstance_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    return (AbFile__s_createAbFileFromRawPath_1__hS (deref l_filePath))
# jsig FileFactory__m_getInstance_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn FileFactory__m_getInstance_2__pOS__xAbFile_String (this p_file p_childFilePath)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_childFilePath = (jI p_childFilePath)
    local l_file : i64 = p_file
    local l_childFilePath : i64 = p_childFilePath
    return (AbFile__s_createAbFileWithChild_2__hOS__xAbFile_String (deref l_file) (deref l_childFilePath))
# jsig FileFactory__m_isFile_1__pS i64 i64 -> i64
fn FileFactory__m_isFile_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_file : i64 = (AbFile__s_createAbFile_1__hS (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_file)))
        return 1:i64
    else
        return 0:i64


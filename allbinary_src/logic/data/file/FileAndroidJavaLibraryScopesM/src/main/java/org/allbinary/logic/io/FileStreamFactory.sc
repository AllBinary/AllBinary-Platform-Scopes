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
# jclass FileStreamFactory extends Object
# jfield FileStreamFactory context
global FileStreamFactory__sinit = 0:i64
global FileStreamFactory__sv_SINGLETON = 0:i64
# jsig FileStreamFactory__sget_SINGLETON -> i64
fn FileStreamFactory__sget_SINGLETON ()
    returning i64
    (FileStreamFactory__clinit)
    return (deref FileStreamFactory__sv_SINGLETON)
# jsig FileStreamFactory__sset_SINGLETON i64 -> i64
fn FileStreamFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (FileStreamFactory__clinit)
    FileStreamFactory__sv_SINGLETON = v
    return v
# jsig FileStreamFactory__clinit -> i64
fn FileStreamFactory__clinit ()
    returning i64
    if ((deref FileStreamFactory__sinit) != 0:i64)
        return 0:i64
    FileStreamFactory__sinit = 1:i64
    (Object__clinit)
    FileStreamFactory__sv_SINGLETON = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig FileStreamFactory__initFields i64 -> i64
fn FileStreamFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileStreamFactory__s_getInstance_0 -> i64
fn FileStreamFactory__s_getInstance_0 ()
    returning i64
    (FileStreamFactory__clinit)
    if (jt (jb ((FileStreamFactory__sget_SINGLETON) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (FileStreamFactory__sset_SINGLETON (FileStreamFactory__new_1 (jm_getContext_0 (ResourceUtil__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (FileStreamFactory__sget_SINGLETON)
# jsig FileStreamFactory__init_1 i64 i64 -> i64
fn FileStreamFactory__init_1 (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileStreamFactory__initFields this)
    (FileStreamFactory__uset_context this (deref l_context))
    return 0:i64
# jsig FileStreamFactory__new_1 i64 -> i64
fn FileStreamFactory__new_1 (p_context)
    returning i64
    let p_context = (jI p_context)
    (FileStreamFactory__clinit)
    local this : i64 = (jnew (deref jcid_FileStreamFactory) (deref jsize_FileStreamFactory))
    (FileStreamFactory__init_1 (deref this) p_context)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileStreamFactory__m_getFileInputStreamInstance_2__pSS i64 i64 i64 -> i64
fn FileStreamFactory__m_getFileInputStreamInstance_2__pSS (this p_path p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_fileName : i64 = p_fileName
    return (AbFileInputStream__new_1 (jm_openFileInput_1__hS (jm_getContext_0 this) (deref l_fileName)))
# jsig FileStreamFactory__m_getFileOutputStreamInstance_2__pSS i64 i64 i64 -> i64
fn FileStreamFactory__m_getFileOutputStreamInstance_2__pSS (this p_path p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_fileName : i64 = p_fileName
    local l_context : i64 = (jm_getContext_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_deleteFile_1__hS (deref l_context) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbFileOutputStream__new_1 (jm_openFileOutput_2__hSI (deref l_context) (deref l_fileName) 0:i64))
# jsig FileStreamFactory__m_delete_2__pSS i64 i64 i64 -> i64
fn FileStreamFactory__m_delete_2__pSS (this p_path p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_fileName : i64 = p_fileName
    (jm_deleteFile_1__hS (jm_getContext_0 this) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileStreamFactory__m_getContext_0 i64 -> i64
fn FileStreamFactory__m_getContext_0 (this)
    returning i64
    let this = (jI this)
    return (FileStreamFactory__uget_context this)


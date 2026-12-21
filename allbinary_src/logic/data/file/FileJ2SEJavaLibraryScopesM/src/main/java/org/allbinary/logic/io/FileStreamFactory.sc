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
        (FileStreamFactory__sset_SINGLETON (FileStreamFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (FileStreamFactory__sget_SINGLETON)
# jsig FileStreamFactory__init_0 i64 -> i64
fn FileStreamFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileStreamFactory__initFields this)
    return 0:i64
# jsig FileStreamFactory__new_0 -> i64
fn FileStreamFactory__new_0 ()
    returning i64
    (FileStreamFactory__clinit)
    local this : i64 = (jnew (deref jcid_FileStreamFactory) (deref jsize_FileStreamFactory))
    (FileStreamFactory__init_0 (deref this))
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
    local l_FILEABPATH : i64 = (AbPath__new_2 (deref l_path) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
# jsig FileStreamFactory__m_getFileOutputStreamInstance_2__pSS i64 i64 i64 -> i64
fn FileStreamFactory__m_getFileOutputStreamInstance_2__pSS (this p_path p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_fileName : i64 = p_fileName
    local l_FILEABPATH : i64 = (AbPath__new_2 (deref l_path) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_file)))
        (jm_delete_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_createNewFile_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
# jsig FileStreamFactory__m_delete_2__pSS i64 i64 i64 -> i64
fn FileStreamFactory__m_delete_2__pSS (this p_path p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_fileName : i64 = p_fileName
    local l_FILEABPATH : i64 = (AbPath__new_2 (deref l_path) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_0 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


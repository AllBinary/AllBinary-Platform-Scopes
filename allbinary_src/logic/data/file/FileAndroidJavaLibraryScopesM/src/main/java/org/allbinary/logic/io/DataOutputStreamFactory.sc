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
# jclass DataOutputStreamFactory extends Object
global DataOutputStreamFactory__sinit = 0:i64
global DataOutputStreamFactory__sv_instance = 0:i64
# jsig DataOutputStreamFactory__sget_instance -> i64
fn DataOutputStreamFactory__sget_instance ()
    returning i64
    (DataOutputStreamFactory__clinit)
    return (deref DataOutputStreamFactory__sv_instance)
# jsig DataOutputStreamFactory__sset_instance i64 -> i64
fn DataOutputStreamFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DataOutputStreamFactory__clinit)
    DataOutputStreamFactory__sv_instance = v
    return v
# jsig DataOutputStreamFactory__clinit -> i64
fn DataOutputStreamFactory__clinit ()
    returning i64
    if ((deref DataOutputStreamFactory__sinit) != 0:i64)
        return 0:i64
    DataOutputStreamFactory__sinit = 1:i64
    (Object__clinit)
    DataOutputStreamFactory__sv_instance = (DataOutputStreamFactory__new_0)
    return 0:i64
# jsig DataOutputStreamFactory__initFields i64 -> i64
fn DataOutputStreamFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DataOutputStreamFactory__init_0 i64 -> i64
fn DataOutputStreamFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DataOutputStreamFactory__initFields this)
# jsig DataOutputStreamFactory__new_0 -> i64
fn DataOutputStreamFactory__new_0 ()
    returning i64
    (DataOutputStreamFactory__clinit)
    local this : i64 = (jnew (deref jcid_DataOutputStreamFactory) (deref jsize_DataOutputStreamFactory))
    (DataOutputStreamFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DataOutputStreamFactory__s_getInstance_0 -> i64
fn DataOutputStreamFactory__s_getInstance_0 ()
    returning i64
    (DataOutputStreamFactory__clinit)
    return (DataOutputStreamFactory__sget_instance)
# jsig DataOutputStreamFactory__m_getInstanceForAbFile_1__pO__xAbFile i64 i64 -> i64
fn DataOutputStreamFactory__m_getInstanceForAbFile_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_idFileOutputStream : i64 = (AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idOutData : i64 = (AbDataOutputStream__new_1 (deref l_idFileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_idOutData)
# jsig DataOutputStreamFactory__m_getInstance_2__pSS i64 i64 i64 -> i64
fn DataOutputStreamFactory__m_getInstance_2__pSS (this p_filePath p_fileName)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    let p_fileName = (jI p_fileName)
    local l_filePath : i64 = p_filePath
    local l_fileName : i64 = p_fileName
    local l_fileStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileOutputStream : i64 = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileStreamFactory) (deref l_filePath) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idOutData : i64 = (AbDataOutputStream__new_1 (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_idOutData)


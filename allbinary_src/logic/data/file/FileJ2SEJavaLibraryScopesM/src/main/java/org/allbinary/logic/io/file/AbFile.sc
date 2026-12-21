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
# jclass AbFile extends Object implements AbFileInterface
# jfield AbFile file
global AbFile__sinit = 0:i64
global AbFile__sv_NULL_FILE = 0:i64
# jsig AbFile__sget_NULL_FILE -> i64
fn AbFile__sget_NULL_FILE ()
    returning i64
    (AbFile__clinit)
    return (deref AbFile__sv_NULL_FILE)
# jsig AbFile__sset_NULL_FILE i64 -> i64
fn AbFile__sset_NULL_FILE (v)
    returning i64
    let v = (jI v)
    (AbFile__clinit)
    AbFile__sv_NULL_FILE = v
    return v
# jsig AbFile__clinit -> i64
fn AbFile__clinit ()
    returning i64
    if ((deref AbFile__sinit) != 0:i64)
        return 0:i64
    AbFile__sinit = 1:i64
    (Object__clinit)
    AbFile__sv_NULL_FILE = (AbFile__s_createAbFileFromRawPath_1__hS (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    return 0:i64
# jsig AbFile__initFields i64 -> i64
fn AbFile__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFile__s_createAbFileWithChild_2__pOS i64 i64 -> i64
fn AbFile__s_createAbFileWithChild_2__pOS (p_file p_childPathName)
    returning i64
    let p_file = (jI p_file)
    let p_childPathName = (jI p_childPathName)
    (AbFile__clinit)
    local l_file : i64 = p_file
    local l_childPathName : i64 = p_childPathName
    return (AbFile__new_1 (File__new_2 (jm_getFile_0 (deref l_file)) (deref l_childPathName)))
# jsig AbFile__s_createAbFile_1__pS i64 -> i64
fn AbFile__s_createAbFile_1__pS (p_filePath)
    returning i64
    let p_filePath = (jI p_filePath)
    (AbFile__clinit)
    local l_filePath : i64 = p_filePath
    return (AbFile__new_1 (File__new_1 (jm_toFileSystemString_0 (AbPath__new_2 (deref l_filePath) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))))
# jsig AbFile__s_createAbFilePathAndName_2__pSS i64 i64 -> i64
fn AbFile__s_createAbFilePathAndName_2__pSS (p_filePath p_fileName)
    returning i64
    let p_filePath = (jI p_filePath)
    let p_fileName = (jI p_fileName)
    (AbFile__clinit)
    local l_filePath : i64 = p_filePath
    local l_fileName : i64 = p_fileName
    return (AbFile__new_1 (File__new_2 (jm_toFileSystemString_0 (AbPath__new_2 (deref l_filePath) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))) (deref l_fileName)))
# jsig AbFile__s_createAbFileFromAbPath_1__pO i64 -> i64
fn AbFile__s_createAbFileFromAbPath_1__pO (p_abPath)
    returning i64
    let p_abPath = (jI p_abPath)
    (AbFile__clinit)
    local l_abPath : i64 = p_abPath
    return (AbFile__new_1 (File__new_1 (jm_toFileSystemString_0 (deref l_abPath))))
# jsig AbFile__s_createAbFileFromRawPath_1__pS i64 -> i64
fn AbFile__s_createAbFileFromRawPath_1__pS (p_filePath)
    returning i64
    let p_filePath = (jI p_filePath)
    (AbFile__clinit)
    local l_filePath : i64 = p_filePath
    return (AbFile__new_1 (File__new_1 (deref l_filePath)))
# jsig AbFile__init_1 i64 i64 -> i64
fn AbFile__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFile__initFields this)
    (AbFile__uset_file this (deref l_file))
    return 0:i64
# jsig AbFile__new_1 i64 -> i64
fn AbFile__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFile__clinit)
    local this : i64 = (jnew (deref jcid_AbFile) (deref jsize_AbFile))
    (AbFile__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFile__m_getFile_0 i64 -> i64
fn AbFile__m_getFile_0 (this)
    returning i64
    let this = (jI this)
    return (AbFile__uget_file this)
# jsig AbFile__m_getName_0 i64 -> i64
fn AbFile__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 (AbFile__uget_file this))
# jsig AbFile__m_getParent_0 i64 -> i64
fn AbFile__m_getParent_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getParent_0 (AbFile__uget_file this))
# jsig AbFile__m_getParentFile_0 i64 -> i64
fn AbFile__m_getParentFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getParentFile_0 (AbFile__uget_file this))
# jsig AbFile__m_getPath_0 i64 -> i64
fn AbFile__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPath_0 (AbFile__uget_file this))
# jsig AbFile__m_isAbsolute_0 i64 -> i64
fn AbFile__m_isAbsolute_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isAbsolute_0 (AbFile__uget_file this))
# jsig AbFile__m_getAbsolutePath_0 i64 -> i64
fn AbFile__m_getAbsolutePath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAbsolutePath_0 (AbFile__uget_file this))
# jsig AbFile__m_getAbsoluteFile_0 i64 -> i64
fn AbFile__m_getAbsoluteFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAbsoluteFile_0 (AbFile__uget_file this))
# jsig AbFile__m_getCanonicalPath_0 i64 -> i64
fn AbFile__m_getCanonicalPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCanonicalPath_0 (AbFile__uget_file this))
# jsig AbFile__m_getCanonicalFile_0 i64 -> i64
fn AbFile__m_getCanonicalFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCanonicalFile_0 (AbFile__uget_file this))
# jsig AbFile__m_toURI_0 i64 -> i64
fn AbFile__m_toURI_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toURI_0 (AbFile__uget_file this))
# jsig AbFile__m_canRead_0 i64 -> i64
fn AbFile__m_canRead_0 (this)
    returning i64
    let this = (jI this)
    return (jm_canRead_0 (AbFile__uget_file this))
# jsig AbFile__m_canWrite_0 i64 -> i64
fn AbFile__m_canWrite_0 (this)
    returning i64
    let this = (jI this)
    return (jm_canWrite_0 (AbFile__uget_file this))
# jsig AbFile__m_exists_0 i64 -> i64
fn AbFile__m_exists_0 (this)
    returning i64
    let this = (jI this)
    return (jm_exists_0 (AbFile__uget_file this))
# jsig AbFile__m_isDirectory_0 i64 -> i64
fn AbFile__m_isDirectory_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isDirectory_0 (AbFile__uget_file this))
# jsig AbFile__m_isFile_0 i64 -> i64
fn AbFile__m_isFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isFile_0 (AbFile__uget_file this))
# jsig AbFile__m_isHidden_0 i64 -> i64
fn AbFile__m_isHidden_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isHidden_0 (AbFile__uget_file this))
# jsig AbFile__m_lastModified_0 i64 -> i64
fn AbFile__m_lastModified_0 (this)
    returning i64
    let this = (jI this)
    return (jm_lastModified_0 (AbFile__uget_file this))
# jsig AbFile__m_length_0 i64 -> i64
fn AbFile__m_length_0 (this)
    returning i64
    let this = (jI this)
    return (jm_length_0 (AbFile__uget_file this))
# jsig AbFile__m_createNewFile_0 i64 -> i64
fn AbFile__m_createNewFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_createNewFile_0 (AbFile__uget_file this))
# jsig AbFile__m_delete_0 i64 -> i64
fn AbFile__m_delete_0 (this)
    returning i64
    let this = (jI this)
    return (jm_delete_0 (AbFile__uget_file this))
# jsig AbFile__m_deleteOnExit_0 i64 -> i64
fn AbFile__m_deleteOnExit_0 (this)
    returning i64
    let this = (jI this)
    (jm_deleteOnExit_0 (AbFile__uget_file this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFile__m_list_0 i64 -> i64
fn AbFile__m_list_0 (this)
    returning i64
    let this = (jI this)
    return (jm_list_0 (AbFile__uget_file this))
# jsig AbFile__m_listWithFilter_1__pO__xFilenameFilter i64 i64 -> i64
fn AbFile__m_listWithFilter_1__pO__xFilenameFilter (this p_filter)
    returning i64
    let this = (jI this)
    let p_filter = (jI p_filter)
    local l_filter : i64 = p_filter
    return (jm_list_1__hO__xFilenameFilter (AbFile__uget_file this) (deref l_filter))
# jsig AbFile__m_listFiles_0 i64 -> i64
fn AbFile__m_listFiles_0 (this)
    returning i64
    let this = (jI this)
    return (jm_listFiles_0 (AbFile__uget_file this))
# jsig AbFile__m_listFilesFileNameFilter_1__pO__xFilenameFilter i64 i64 -> i64
fn AbFile__m_listFilesFileNameFilter_1__pO__xFilenameFilter (this p_filter)
    returning i64
    let this = (jI this)
    let p_filter = (jI p_filter)
    local l_filter : i64 = p_filter
    return (jm_listFiles_1__hO__xFilenameFilter (AbFile__uget_file this) (deref l_filter))
# jsig AbFile__m_listFilesFileFilter_1__pO__xFileFilter i64 i64 -> i64
fn AbFile__m_listFilesFileFilter_1__pO__xFileFilter (this p_filter)
    returning i64
    let this = (jI this)
    let p_filter = (jI p_filter)
    local l_filter : i64 = p_filter
    return (jm_listFiles_1__hO__xFileFilter (AbFile__uget_file this) (deref l_filter))
# jsig AbFile__m_mkdir_0 i64 -> i64
fn AbFile__m_mkdir_0 (this)
    returning i64
    let this = (jI this)
    return (jm_mkdir_0 (AbFile__uget_file this))
# jsig AbFile__m_mkdirs_0 i64 -> i64
fn AbFile__m_mkdirs_0 (this)
    returning i64
    let this = (jI this)
    return (jm_mkdirs_0 (AbFile__uget_file this))
# jsig AbFile__m_renameTo_1__pO__xAbFile i64 i64 -> i64
fn AbFile__m_renameTo_1__pO__xAbFile (this p_dest)
    returning i64
    let this = (jI this)
    let p_dest = (jI p_dest)
    local l_dest : i64 = p_dest
    return (jm_renameTo_1__hO (AbFile__uget_file this) (jm_getFile_0 (deref l_dest)))
# jsig AbFile__m_setLastModified_1__pL i64 i64 -> i64
fn AbFile__m_setLastModified_1__pL (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    return (jm_setLastModified_1__hL (AbFile__uget_file this) (deref l_time))
# jsig AbFile__m_setReadOnly_0 i64 -> i64
fn AbFile__m_setReadOnly_0 (this)
    returning i64
    let this = (jI this)
    return (jm_setReadOnly_0 (AbFile__uget_file this))
# jsig AbFile__m_setWritable_2__pZZ i64 i64 i64 -> i64
fn AbFile__m_setWritable_2__pZZ (this p_writable p_ownerOnly)
    returning i64
    let this = (jI this)
    let p_writable = (jI p_writable)
    let p_ownerOnly = (jI p_ownerOnly)
    local l_writable : i64 = p_writable
    local l_ownerOnly : i64 = p_ownerOnly
    return (jm_setExecutable_2__hZZ (AbFile__uget_file this) (deref l_writable) (deref l_ownerOnly))
# jsig AbFile__m_setWritable_1__pZ i64 i64 -> i64
fn AbFile__m_setWritable_1__pZ (this p_writable)
    returning i64
    let this = (jI this)
    let p_writable = (jI p_writable)
    local l_writable : i64 = p_writable
    return (jm_setWritable_1__hZ (AbFile__uget_file this) (deref l_writable))
# jsig AbFile__m_setReadable_2__pZZ i64 i64 i64 -> i64
fn AbFile__m_setReadable_2__pZZ (this p_readable p_ownerOnly)
    returning i64
    let this = (jI this)
    let p_readable = (jI p_readable)
    let p_ownerOnly = (jI p_ownerOnly)
    local l_readable : i64 = p_readable
    local l_ownerOnly : i64 = p_ownerOnly
    return (jm_setReadable_2__hZZ (AbFile__uget_file this) (deref l_readable) (deref l_ownerOnly))
# jsig AbFile__m_setReadable_1__pZ i64 i64 -> i64
fn AbFile__m_setReadable_1__pZ (this p_readable)
    returning i64
    let this = (jI this)
    let p_readable = (jI p_readable)
    local l_readable : i64 = p_readable
    return (jm_setReadable_1__hZ (AbFile__uget_file this) (deref l_readable))
# jsig AbFile__m_setExecutable_2__pZZ i64 i64 i64 -> i64
fn AbFile__m_setExecutable_2__pZZ (this p_executable p_ownerOnly)
    returning i64
    let this = (jI this)
    let p_executable = (jI p_executable)
    let p_ownerOnly = (jI p_ownerOnly)
    local l_executable : i64 = p_executable
    local l_ownerOnly : i64 = p_ownerOnly
    return (jm_setExecutable_2__hZZ (AbFile__uget_file this) (deref l_executable) (deref l_ownerOnly))
# jsig AbFile__m_setExecutable_1__pZ i64 i64 -> i64
fn AbFile__m_setExecutable_1__pZ (this p_executable)
    returning i64
    let this = (jI this)
    let p_executable = (jI p_executable)
    local l_executable : i64 = p_executable
    return (jm_setExecutable_1__hZ (AbFile__uget_file this) (deref l_executable))
# jsig AbFile__m_canExecute_0 i64 -> i64
fn AbFile__m_canExecute_0 (this)
    returning i64
    let this = (jI this)
    return (jm_canExecute_0 (AbFile__uget_file this))
# jsig AbFile__m_getTotalSpace_0 i64 -> i64
fn AbFile__m_getTotalSpace_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTotalSpace_0 (AbFile__uget_file this))
# jsig AbFile__m_getFreeSpace_0 i64 -> i64
fn AbFile__m_getFreeSpace_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFreeSpace_0 (AbFile__uget_file this))
# jsig AbFile__m_getUsableSpace_0 i64 -> i64
fn AbFile__m_getUsableSpace_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getUsableSpace_0 (AbFile__uget_file this))
# jsig AbFile__m_compareTo_1__pO__xFile i64 i64 -> i64
fn AbFile__m_compareTo_1__pO__xFile (this p_pathname)
    returning i64
    let this = (jI this)
    let p_pathname = (jI p_pathname)
    local l_pathname : i64 = p_pathname
    return (jm_compareTo_1__hO__xFile (AbFile__uget_file this) (deref l_pathname))
# jsig AbFile__m_equals_1__pO__xAny i64 i64 -> i64
fn AbFile__m_equals_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (jm_equalsNotstring_2__hOO (TsUtil__s_getInstance_0) (AbFile__uget_file this) (deref l_obj))
# jsig AbFile__m_hashCode_0 i64 -> i64
fn AbFile__m_hashCode_0 (this)
    returning i64
    let this = (jI this)
    return (jm_hashCode_0 (AbFile__uget_file this))
# jsig AbFile__m_toString_0 i64 -> i64
fn AbFile__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (AbFile__uget_file this))


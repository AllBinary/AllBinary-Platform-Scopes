#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jclass AbFileSystem extends Object
# jfield AbFileSystem logUtil commonStrings
global AbFileSystem__sinit = 0:i64
global AbFileSystem__sv_instance = 0:i64
# jsig AbFileSystem__sget_instance -> i64
fn AbFileSystem__sget_instance ()
    returning i64
    (AbFileSystem__clinit)
    return (deref AbFileSystem__sv_instance)
# jsig AbFileSystem__sset_instance i64 -> i64
fn AbFileSystem__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbFileSystem__clinit)
    AbFileSystem__sv_instance = v
    return v
# jsig AbFileSystem__clinit -> i64
fn AbFileSystem__clinit ()
    returning i64
    if ((deref AbFileSystem__sinit) != 0:i64)
        return 0:i64
    AbFileSystem__sinit = 1:i64
    (Object__clinit)
    AbFileSystem__sv_instance = (AbFileSystem__new_0)
    return 0:i64
# jsig AbFileSystem__initFields i64 -> i64
fn AbFileSystem__initFields (this)
    returning i64
    let this = (jI this)
    (AbFileSystem__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileSystem__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileSystem__init_0 i64 -> i64
fn AbFileSystem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbFileSystem__initFields this)
# jsig AbFileSystem__new_0 -> i64
fn AbFileSystem__new_0 ()
    returning i64
    (AbFileSystem__clinit)
    local this : i64 = (jnew (deref jcid_AbFileSystem) (deref jsize_AbFileSystem))
    (AbFileSystem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileSystem__s_getInstance_0 -> i64
fn AbFileSystem__s_getInstance_0 ()
    returning i64
    (AbFileSystem__clinit)
    return (AbFileSystem__sget_instance)
# jsig AbFileSystem__m_isDirectoryOrFile_1__pS i64 i64 -> i64
fn AbFileSystem__m_isDirectoryOrFile_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_file : i64 = (File__new_1 (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((jt (jm_isDirectory_0 (deref l_file))) or (jt (jm_isFile_0 (deref l_file)))))
# jsig AbFileSystem__m_isDirectory_1__pS i64 i64 -> i64
fn AbFileSystem__m_isDirectory_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    return (jm_isDirectory_0 (File__new_1 (deref l_path)))
# jsig AbFileSystem__m_getFilesAsStringArrayForPath_1__pS i64 i64 -> i64
fn AbFileSystem__m_getFilesAsStringArrayForPath_1__pS (this p_currentDirPath)
    returning i64
    let this = (jI this)
    let p_currentDirPath = (jI p_currentDirPath)
    local l_currentDirPath : i64 = p_currentDirPath
    local l_file : i64 = (File__new_1 (deref l_currentDirPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_exists_0 (deref l_file)))
        return (jm_list_0 (deref l_file))
    else
        return (jm_getArrayInstance_0 (StringUtil__s_getInstance_0))
# jsig AbFileSystem__m_readAsString_1__pS i64 i64 -> i64
fn AbFileSystem__m_readAsString_1__pS (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    local l_bytes : i64 = (jr_newArray 1000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_readAsString_2__hSA__xString_byteA this (deref l_fileName) (deref l_bytes))
# jsig AbFileSystem__m_readAsString_2__pSA__xString_byteA i64 i64 i64 -> i64
fn AbFileSystem__m_readAsString_2__pSA__xString_byteA (this p_fileName p_bytes)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    let p_bytes = (jI p_bytes)
    local l_fileName : i64 = p_fileName
    local l_bytes : i64 = p_bytes
    local l_closeable : i64 = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_idFile : i64 = (FileInputStream__new_1 (deref l_fileName))
        if ((deref jexc) != 0:i64)
            break;
        l_closeable = (deref l_idFile)
        local l_size : i64 = (jm_read_1__hA__xbyteA (deref l_idFile) (deref l_bytes))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_size) > 0:i64)))
            return (jr_newString3 (deref l_bytes) 0:i64 (deref l_size))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbFileSystem__uget_logUtil this) (jgetf_EXCEPTION (AbFileSystem__uget_commonStrings this)) this (jr_str "readAsString") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N70581 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAny this (deref l_closeable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N70581)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AbFileSystem__m_close_1__pO__xAny i64 i64 -> i64
fn AbFileSystem__m_close_1__pO__xAny (this p_closeable)
    returning i64
    let this = (jI this)
    let p_closeable = (jI p_closeable)
    local l_closeable : i64 = p_closeable
    loop ()
        if (jt (jb ((deref l_closeable) != 0:i64)))
            local l_inputStream : i64 = (deref l_closeable)
            (jm_close_0 (deref l_inputStream))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbFileSystem__uget_logUtil this) (jgetf_EXCEPTION (AbFileSystem__uget_commonStrings this)) this (jgetf_CLOSE (AbFileSystem__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileSystem__s_main_1__pA i64 -> i64
fn AbFileSystem__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (AbFileSystem__clinit)
    local l_args : i64 = p_args
    local l_isDirectory : i64 = (jm_isDirectory_1__hS (AbFileSystem__s_getInstance_0) (jr_str "c:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jr_concat (jr_str "isDirectory: ") (jr_strOfBool (deref l_isDirectory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


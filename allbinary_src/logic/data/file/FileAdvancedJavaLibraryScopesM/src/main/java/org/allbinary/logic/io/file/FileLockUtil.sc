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
# jclass FileLockUtil extends Object
# jfield FileLockUtil logUtil
global FileLockUtil__sinit = 0:i64
global FileLockUtil__sv_instance = 0:i64
# jsig FileLockUtil__sget_instance -> i64
fn FileLockUtil__sget_instance ()
    returning i64
    (FileLockUtil__clinit)
    return (deref FileLockUtil__sv_instance)
# jsig FileLockUtil__sset_instance i64 -> i64
fn FileLockUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileLockUtil__clinit)
    FileLockUtil__sv_instance = v
    return v
# jsig FileLockUtil__clinit -> i64
fn FileLockUtil__clinit ()
    returning i64
    if ((deref FileLockUtil__sinit) != 0:i64)
        return 0:i64
    FileLockUtil__sinit = 1:i64
    (Object__clinit)
    FileLockUtil__sv_instance = (FileLockUtil__new_0)
    return 0:i64
# jsig FileLockUtil__initFields i64 -> i64
fn FileLockUtil__initFields (this)
    returning i64
    let this = (jI this)
    (FileLockUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLockUtil__s_getInstance_0 -> i64
fn FileLockUtil__s_getInstance_0 ()
    returning i64
    (FileLockUtil__clinit)
    return (FileLockUtil__sget_instance)
# jsig FileLockUtil__init_0 i64 -> i64
fn FileLockUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileLockUtil__initFields this)
    return 0:i64
# jsig FileLockUtil__new_0 -> i64
fn FileLockUtil__new_0 ()
    returning i64
    (FileLockUtil__clinit)
    local this : i64 = (jnew (deref jcid_FileLockUtil) (deref jsize_FileLockUtil))
    (FileLockUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileLockUtil__m_getAll_2__pOZ__xBasicArrayList_boolean i64 i64 i64 -> i64
fn FileLockUtil__m_getAll_2__pOZ__xBasicArrayList_boolean (this p_vector p_isReturnOnFailure)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    let p_isReturnOnFailure = (jI p_isReturnOnFailure)
    local l_vector : i64 = p_vector
    local l_isReturnOnFailure : i64 = p_isReturnOnFailure
    local l_fileLockVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69532 : bool = true
    loop ()
        if (not (deref jfirst_N69532))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69532 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_file : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileLock : i64 = (jm_getLock_1__hO__xAbFile this (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_fileLock) != 0:i64)))
            (jm_putF_3__hSOS (FileLockUtil__uget_logUtil this) (jr_concat (jr_str "File Lock Obtained: ") (jm_getAbsolutePath_0 (deref l_file))) this (jr_str "getAll"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xFileLock (deref l_fileLockVector) (deref l_fileLock))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (deref l_isReturnOnFailure))
                (jm_putF_3__hSOS (FileLockUtil__uget_logUtil this) (jr_concat (jr_str "Total Locks Obtained: ") (jr_strOfLong (jm_size_0 (deref l_fileLockVector)))) this (jr_str "getAll"))
                if ((deref jexc) != 0:i64)
                    break;
                return (deref l_fileLockVector)
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (FileLockUtil__uget_logUtil this) (jr_concat (jr_str "Total Locks Obtained: ") (jr_strOfLong (jm_size_0 (deref l_fileLockVector)))) this (jr_str "getAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_fileLockVector)
# jsig FileLockUtil__m_getAllPossible_1__pO__xBasicArrayList i64 i64 -> i64
fn FileLockUtil__m_getAllPossible_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    return (jm_getAll_2__hOZ__xBasicArrayList_boolean this (deref l_vector) 0:i64)
# jsig FileLockUtil__m_getAllOrNone_1__pO__xBasicArrayList i64 i64 -> i64
fn FileLockUtil__m_getAllOrNone_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    local l_fileLockVector : i64 = (jm_getAll_2__hOZ__xBasicArrayList_boolean this (deref l_vector) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_vector)) != (jm_size_0 (deref l_fileLockVector)))))
        return (BasicArrayListD__new_0)
    else
        return (deref l_fileLockVector)
# jsig FileLockUtil__m_getLock_1__pO__xAbFile i64 i64 -> i64
fn FileLockUtil__m_getLock_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    loop ()
        return (jm_getLock_1__hU this (AbFileOutputStream__s_createFromAbFileAppend_2__hOZ__xAbFile_boolean (deref l_file) 1:i64))
# jsig FileLockUtil__m_getLock_1__pO__xAbFileOutputStream i64 i64 -> i64
fn FileLockUtil__m_getLock_1__pO__xAbFileOutputStream (this p_fileOutputStream)
    returning i64
    let this = (jI this)
    let p_fileOutputStream = (jI p_fileOutputStream)
    local l_fileOutputStream : i64 = p_fileOutputStream
    loop ()
        local l_fileLock : i64 = (jm_getLock_1__hU this (jm_getChannel_0 (deref l_fileOutputStream)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_fileLock)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FileLockUtil__uget_logUtil this) (jr_str "Exception returns null") this (jr_str "getLock") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local jsave_N70565 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_putF_3__hSOS (FileLockUtil__uget_logUtil this) (jr_str "Finally - Closing FileOutputStream") this (jr_str "getLock"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xAbFileOutputStream (StreamUtil__s_getInstance_0) (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N70565)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLockUtil__m_getLock_1__pO__xFileChannel i64 i64 -> i64
fn FileLockUtil__m_getLock_1__pO__xFileChannel (this p_fileChannel)
    returning i64
    let this = (jI this)
    let p_fileChannel = (jI p_fileChannel)
    local l_fileChannel : i64 = p_fileChannel
    loop ()
        local l_fileLock : i64 = (jm_tryLock_0 (deref l_fileChannel))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_fileLock)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FileLockUtil__uget_logUtil this) (jr_str "Exception returns null") this (jr_str "getLock") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local jsave_N70872 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_putF_3__hSOS (FileLockUtil__uget_logUtil this) (jr_str "Finally - Closing FileChannel") this (jr_str "getLock"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 (deref l_fileChannel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N70872)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


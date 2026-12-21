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
# jclass AbFileOutputStream extends OutputStream
# jfield AbFileOutputStream fileOutputStream
global AbFileOutputStream__sinit = 0:i64
# jsig AbFileOutputStream__clinit -> i64
fn AbFileOutputStream__clinit ()
    returning i64
    if ((deref AbFileOutputStream__sinit) != 0:i64)
        return 0:i64
    AbFileOutputStream__sinit = 1:i64
    (OutputStream__clinit)
    return 0:i64
# jsig AbFileOutputStream__initFields i64 -> i64
fn AbFileOutputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileOutputStream__s_createFromAbFile_1__pO i64 -> i64
fn AbFileOutputStream__s_createFromAbFile_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileOutputStream__clinit)
    local l_file : i64 = p_file
    return (AbFileOutputStream__new_1 (FileOutputStream__new_1 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file))))
# jsig AbFileOutputStream__s_createFromAbFileAppend_2__pOZ i64 i64 -> i64
fn AbFileOutputStream__s_createFromAbFileAppend_2__pOZ (p_file p_append)
    returning i64
    let p_file = (jI p_file)
    let p_append = (jI p_append)
    (AbFileOutputStream__clinit)
    local l_file : i64 = p_file
    local l_append : i64 = p_append
    return (AbFileOutputStream__new_1 (FileOutputStream__new_1 (jm_getPath_0 (deref l_file))))
# jsig AbFileOutputStream__s_createFromFilePath_1__pS i64 -> i64
fn AbFileOutputStream__s_createFromFilePath_1__pS (p_name)
    returning i64
    let p_name = (jI p_name)
    (AbFileOutputStream__clinit)
    local l_name : i64 = p_name
    return (AbFileOutputStream__new_1 (FileOutputStream__new_1 (deref l_name)))
# jsig AbFileOutputStream__s_createFromFilePathAppend_2__pSZ i64 i64 -> i64
fn AbFileOutputStream__s_createFromFilePathAppend_2__pSZ (p_name p_append)
    returning i64
    let p_name = (jI p_name)
    let p_append = (jI p_append)
    (AbFileOutputStream__clinit)
    local l_name : i64 = p_name
    local l_append : i64 = p_append
    return (AbFileOutputStream__new_1 (FileOutputStream__new_1 (deref l_name)))
# jsig AbFileOutputStream__init_1 i64 i64 -> i64
fn AbFileOutputStream__init_1 (this p_fileOutputStream)
    returning i64
    let this = (jI this)
    let p_fileOutputStream = (jI p_fileOutputStream)
    local l_fileOutputStream : i64 = p_fileOutputStream
    (OutputStream__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileOutputStream__initFields this)
    (AbFileOutputStream__uset_fileOutputStream this (deref l_fileOutputStream))
    return 0:i64
# jsig AbFileOutputStream__new_1 i64 -> i64
fn AbFileOutputStream__new_1 (p_fileOutputStream)
    returning i64
    let p_fileOutputStream = (jI p_fileOutputStream)
    (AbFileOutputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbFileOutputStream) (deref jsize_AbFileOutputStream))
    (AbFileOutputStream__init_1 (deref this) p_fileOutputStream)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileOutputStream__m_close_0 i64 -> i64
fn AbFileOutputStream__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 (AbFileOutputStream__uget_fileOutputStream this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileOutputStream__m_getChannel_0 i64 -> i64
fn AbFileOutputStream__m_getChannel_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getChannel_0 (AbFileOutputStream__uget_fileOutputStream this))
# jsig AbFileOutputStream__m_write_1__pA__xbyteA i64 i64 -> i64
fn AbFileOutputStream__m_write_1__pA__xbyteA (this p_buffer)
    returning i64
    let this = (jI this)
    let p_buffer = (jI p_buffer)
    local l_buffer : i64 = p_buffer
    (jm_write_1__hA__xbyteA (AbFileOutputStream__uget_fileOutputStream this) (deref l_buffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileOutputStream__m_write_3__pAII__xbyteA_int_int i64 i64 i64 i64 -> i64
fn AbFileOutputStream__m_write_3__pAII__xbyteA_int_int (this p_buffer p_offset p_count)
    returning i64
    let this = (jI this)
    let p_buffer = (jI p_buffer)
    let p_offset = (jI p_offset)
    let p_count = (jI p_count)
    local l_buffer : i64 = p_buffer
    local l_offset : i64 = p_offset
    local l_count : i64 = p_count
    (jm_write_3__hAII__xbyteA_int_int (AbFileOutputStream__uget_fileOutputStream this) (deref l_buffer) (deref l_offset) (deref l_count))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileOutputStream__m_write_1__pI i64 i64 -> i64
fn AbFileOutputStream__m_write_1__pI (this p_b)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    local l_b : i64 = p_b
    (jm_write_1__hI (AbFileOutputStream__uget_fileOutputStream this) (deref l_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


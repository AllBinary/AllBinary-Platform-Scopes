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
# jclass AbFileInputStream extends InputStream
# jfield AbFileInputStream fileInputStream
global AbFileInputStream__sinit = 0:i64
# jsig AbFileInputStream__clinit -> i64
fn AbFileInputStream__clinit ()
    returning i64
    if ((deref AbFileInputStream__sinit) != 0:i64)
        return 0:i64
    AbFileInputStream__sinit = 1:i64
    (InputStream__clinit)
    return 0:i64
# jsig AbFileInputStream__initFields i64 -> i64
fn AbFileInputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileInputStream__init_1 i64 i64 -> i64
fn AbFileInputStream__init_1 (this p_fileInputStream)
    returning i64
    let this = (jI this)
    let p_fileInputStream = (jI p_fileInputStream)
    local l_fileInputStream : i64 = p_fileInputStream
    (InputStream__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileInputStream__initFields this)
    (AbFileInputStream__uset_fileInputStream this (deref l_fileInputStream))
    return 0:i64
# jsig AbFileInputStream__new_1 i64 -> i64
fn AbFileInputStream__new_1 (p_fileInputStream)
    returning i64
    let p_fileInputStream = (jI p_fileInputStream)
    (AbFileInputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbFileInputStream) (deref jsize_AbFileInputStream))
    (AbFileInputStream__init_1 (deref this) p_fileInputStream)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileInputStream__m_mark_1__pI i64 i64 -> i64
fn AbFileInputStream__m_mark_1__pI (this p_readlimit)
    returning i64
    let this = (jI this)
    let p_readlimit = (jI p_readlimit)
    local l_readlimit : i64 = p_readlimit
    (jm_mark_1__hI (AbFileInputStream__uget_fileInputStream this) (deref l_readlimit))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileInputStream__m_markSupported_0 i64 -> i64
fn AbFileInputStream__m_markSupported_0 (this)
    returning i64
    let this = (jI this)
    return (jm_markSupported_0 (AbFileInputStream__uget_fileInputStream this))
# jsig AbFileInputStream__m_reset_0 i64 -> i64
fn AbFileInputStream__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_reset_0 (AbFileInputStream__uget_fileInputStream this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileInputStream__m_available_0 i64 -> i64
fn AbFileInputStream__m_available_0 (this)
    returning i64
    let this = (jI this)
    return (jm_available_0 (AbFileInputStream__uget_fileInputStream this))
# jsig AbFileInputStream__m_close_0 i64 -> i64
fn AbFileInputStream__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 (AbFileInputStream__uget_fileInputStream this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileInputStream__m_getChannel_0 i64 -> i64
fn AbFileInputStream__m_getChannel_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getChannel_0 (AbFileInputStream__uget_fileInputStream this))
# jsig AbFileInputStream__m_read_0 i64 -> i64
fn AbFileInputStream__m_read_0 (this)
    returning i64
    let this = (jI this)
    return (jm_read_0 (AbFileInputStream__uget_fileInputStream this))
# jsig AbFileInputStream__m_read_1__pA__xbyteA i64 i64 -> i64
fn AbFileInputStream__m_read_1__pA__xbyteA (this p_b)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    local l_b : i64 = p_b
    return (jm_read_1__hA__xbyteA (AbFileInputStream__uget_fileInputStream this) (deref l_b))
# jsig AbFileInputStream__m_read_3__pAII__xbyteA_int_int i64 i64 i64 i64 -> i64
fn AbFileInputStream__m_read_3__pAII__xbyteA_int_int (this p_buffer p_offset p_count)
    returning i64
    let this = (jI this)
    let p_buffer = (jI p_buffer)
    let p_offset = (jI p_offset)
    let p_count = (jI p_count)
    local l_buffer : i64 = p_buffer
    local l_offset : i64 = p_offset
    local l_count : i64 = p_count
    return (jm_read_3__hAII__xbyteA_int_int (AbFileInputStream__uget_fileInputStream this) (deref l_buffer) (deref l_offset) (deref l_count))
# jsig AbFileInputStream__m_skip_1__pL i64 i64 -> i64
fn AbFileInputStream__m_skip_1__pL (this p_n)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    local l_n : i64 = p_n
    return (jm_skip_1__hL (AbFileInputStream__uget_fileInputStream this) (deref l_n))


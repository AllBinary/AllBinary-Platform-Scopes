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
# jclass StreamUtil extends Object
# jfield StreamUtil logUtil
global StreamUtil__sinit = 0:i64
global StreamUtil__sv_instance = 0:i64
# jsig StreamUtil__sget_instance -> i64
fn StreamUtil__sget_instance ()
    returning i64
    (StreamUtil__clinit)
    return (deref StreamUtil__sv_instance)
# jsig StreamUtil__sset_instance i64 -> i64
fn StreamUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (StreamUtil__clinit)
    StreamUtil__sv_instance = v
    return v
# jsig StreamUtil__clinit -> i64
fn StreamUtil__clinit ()
    returning i64
    if ((deref StreamUtil__sinit) != 0:i64)
        return 0:i64
    StreamUtil__sinit = 1:i64
    (Object__clinit)
    StreamUtil__sv_instance = (StreamUtil__new_0)
    return 0:i64
# jsig StreamUtil__initFields i64 -> i64
fn StreamUtil__initFields (this)
    returning i64
    let this = (jI this)
    (StreamUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreamUtil__s_getInstance_0 -> i64
fn StreamUtil__s_getInstance_0 ()
    returning i64
    (StreamUtil__clinit)
    return (StreamUtil__sget_instance)
# jsig StreamUtil__init_0 i64 -> i64
fn StreamUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreamUtil__initFields this)
    return 0:i64
# jsig StreamUtil__new_0 -> i64
fn StreamUtil__new_0 ()
    returning i64
    (StreamUtil__clinit)
    local this : i64 = (jnew (deref jcid_StreamUtil) (deref jsize_StreamUtil))
    (StreamUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreamUtil__m_get_3__pOOA__xInputStream_OutputStream_byteA i64 i64 i64 i64 -> i64
fn StreamUtil__m_get_3__pOOA__xInputStream_OutputStream_byteA (this p_inputStream p_outputStream p_buffer)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_outputStream = (jI p_outputStream)
    let p_buffer = (jI p_buffer)
    local l_inputStream : i64 = p_inputStream
    local l_outputStream : i64 = p_outputStream
    local l_buffer : i64 = p_buffer
    local l_len : i64 = 0:i64
    loop ()
        if (jt 1:i64)
            l_len = (jm_read_3__hAII__xbyteA_int_int (deref l_inputStream) (deref l_buffer) 0:i64 (jr_alen (deref l_buffer)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_len) != -1:i64)))
                _;
            else
                break;
            (jm_write_3__hAII__xbyteA_int_int (deref l_outputStream) (deref l_buffer) 0:i64 (deref l_len))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_outputStream)
# jsig StreamUtil__m_getByteArray_3__pOOA__xInputStream_ByteArrayOutputStream_byteA i64 i64 i64 i64 -> i64
fn StreamUtil__m_getByteArray_3__pOOA__xInputStream_ByteArrayOutputStream_byteA (this p_inputStream p_outputStream2 p_byteArray)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_outputStream2 = (jI p_outputStream2)
    let p_byteArray = (jI p_byteArray)
    local l_inputStream : i64 = p_inputStream
    local l_outputStream2 : i64 = p_outputStream2
    local l_byteArray : i64 = p_byteArray
    local l_outputStream : i64 = (deref l_outputStream2)
    loop ()
        (jm_get_3__hOOA__xInputStream_ByteArrayOutputStream_byteA this (deref l_inputStream) (deref l_outputStream) (deref l_byteArray))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toByteArray_0 (deref l_outputStream))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N69233 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream this (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N69233)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreamUtil__m_close_1__pO__xCloseable i64 i64 -> i64
fn StreamUtil__m_close_1__pO__xCloseable (this p_closeable)
    returning i64
    let this = (jI this)
    let p_closeable = (jI p_closeable)
    local l_closeable : i64 = p_closeable
    loop ()
        if (jt (jb ((deref l_closeable) != 0:i64)))
            (jm_close_0 (deref l_closeable))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (StreamUtil__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CLOSE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


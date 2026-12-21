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
# jpackage org.allbinary.init.crypt.jcehelper
# jclass BasicCryptUtil extends Object
# jfield BasicCryptUtil logUtil tsUtil XML_START
global BasicCryptUtil__sinit = 0:i64
global BasicCryptUtil__sv_instance = 0:i64
# jsig BasicCryptUtil__sget_instance -> i64
fn BasicCryptUtil__sget_instance ()
    returning i64
    (BasicCryptUtil__clinit)
    return (deref BasicCryptUtil__sv_instance)
# jsig BasicCryptUtil__sset_instance i64 -> i64
fn BasicCryptUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicCryptUtil__clinit)
    BasicCryptUtil__sv_instance = v
    return v
# jsig BasicCryptUtil__clinit -> i64
fn BasicCryptUtil__clinit ()
    returning i64
    if ((deref BasicCryptUtil__sinit) != 0:i64)
        return 0:i64
    BasicCryptUtil__sinit = 1:i64
    (Object__clinit)
    BasicCryptUtil__sv_instance = (BasicCryptUtil__new_0)
    return 0:i64
# jsig BasicCryptUtil__initFields i64 -> i64
fn BasicCryptUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BasicCryptUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicCryptUtil__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicCryptUtil__uset_XML_START this (jr_str "<?xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicCryptUtil__init_0 i64 -> i64
fn BasicCryptUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicCryptUtil__initFields this)
# jsig BasicCryptUtil__new_0 -> i64
fn BasicCryptUtil__new_0 ()
    returning i64
    (BasicCryptUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicCryptUtil) (deref jsize_BasicCryptUtil))
    (BasicCryptUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicCryptUtil__s_getInstance_0 -> i64
fn BasicCryptUtil__s_getInstance_0 ()
    returning i64
    (BasicCryptUtil__clinit)
    return (BasicCryptUtil__sget_instance)
# jsig BasicCryptUtil__m_getDecryptedInputStream_2__pOO__xInputStream_CryptInterface i64 i64 i64 -> i64
fn BasicCryptUtil__m_getDecryptedInputStream_2__pOO__xInputStream_CryptInterface (this p_inputStream p_cryptInterface)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_cryptInterface = (jI p_cryptInterface)
    local l_inputStream : i64 = p_inputStream
    local l_cryptInterface : i64 = p_cryptInterface
    local l_buffer : i64 = (ByteArrayOutputStream__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ch : i64 = 0:i64
    loop ()
        if (jt 1:i64)
            l_ch = (jm_read_0 (deref l_inputStream))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_ch) == -1:i64)))
                break;
            (jm_write_1__hI (deref l_buffer) (deref l_ch))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_decrypted : i64 = (jm_decrypt_1__hU (deref l_cryptInterface) (jm_toByteArray_0 (deref l_buffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_decryptedString : i64 = (jr_newString1 (deref l_decrypted))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_indexOf_1__hS (deref l_decryptedString) (BasicCryptUtil__uget_XML_START this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) > 0:i64)))
        l_decryptedString = (jm_substring_1__hI (deref l_decryptedString) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ByteArrayInputStream__new_1 (jm_getByteArray_1__hS (BasicCryptUtil__uget_tsUtil this) (deref l_decryptedString)))


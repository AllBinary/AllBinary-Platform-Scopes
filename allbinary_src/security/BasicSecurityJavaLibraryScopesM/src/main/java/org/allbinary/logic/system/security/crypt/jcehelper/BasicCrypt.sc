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
# jpackage org.allbinary.logic.system.security.crypt.jcehelper
# jclass BasicCrypt extends Object implements CryptInterface
# jfield BasicCrypt byteUtil key
global BasicCrypt__sinit = 0:i64
# jsig BasicCrypt__clinit -> i64
fn BasicCrypt__clinit ()
    returning i64
    if ((deref BasicCrypt__sinit) != 0:i64)
        return 0:i64
    BasicCrypt__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicCrypt__initFields i64 -> i64
fn BasicCrypt__initFields (this)
    returning i64
    let this = (jI this)
    (BasicCrypt__uset_byteUtil this (ByteUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicCrypt__init_1 i64 i64 -> i64
fn BasicCrypt__init_1 (this p_keyAsString)
    returning i64
    let this = (jI this)
    let p_keyAsString = (jI p_keyAsString)
    local l_keyAsString : i64 = p_keyAsString
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicCrypt__initFields this)
    local l_key : i64 = (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        l_key = (jm_getByteArray_1__hS (TsUtil__s_getInstance_0) (deref l_keyAsString))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "AbCrypt(alg,key)") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicCrypt__uset_key this (deref l_key))
    return 0:i64
# jsig BasicCrypt__new_1 i64 -> i64
fn BasicCrypt__new_1 (p_keyAsString)
    returning i64
    let p_keyAsString = (jI p_keyAsString)
    (BasicCrypt__clinit)
    local this : i64 = (jnew (deref jcid_BasicCrypt) (deref jsize_BasicCrypt))
    (BasicCrypt__init_1 (deref this) p_keyAsString)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicCrypt__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn BasicCrypt__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        return (jm_mutilate_1__hA__xbyteA this (deref l_array))
# jsig BasicCrypt__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn BasicCrypt__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        return (jm_mutilate_1__hA__xbyteA this (deref l_array))
# jsig BasicCrypt__m_mutilate_1__pA__xbyteA i64 i64 -> i64
fn BasicCrypt__m_mutilate_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    local l_value : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67760 : bool = true
    loop ()
        if (not (deref jfirst_N67760))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67760 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (BasicCrypt__uget_key this))))))
            break;
        l_value = (jr_aget (BasicCrypt__uget_key this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_array = (jm_xor_2__hAI__xbyteA_byte (BasicCrypt__uget_byteUtil this) (deref l_array) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_array)


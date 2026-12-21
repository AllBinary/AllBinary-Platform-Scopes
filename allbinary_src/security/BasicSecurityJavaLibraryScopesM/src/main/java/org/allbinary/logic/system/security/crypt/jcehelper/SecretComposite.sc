#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass SecretComposite extends BaseSecretComposite
# jfield SecretComposite byteUtil cipher secretKey key
global SecretComposite__sinit = 0:i64
# jsig SecretComposite__clinit -> i64
fn SecretComposite__clinit ()
    returning i64
    if ((deref SecretComposite__sinit) != 0:i64)
        return 0:i64
    SecretComposite__sinit = 1:i64
    (BaseSecretComposite__clinit)
    return 0:i64
# jsig SecretComposite__initFields i64 -> i64
fn SecretComposite__initFields (this)
    returning i64
    let this = (jI this)
    (SecretComposite__uset_byteUtil this (ByteUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SecretComposite__init_3 i64 i64 i64 i64 -> i64
fn SecretComposite__init_3 (this p_secretKey p_cipher p_key)
    returning i64
    let this = (jI this)
    let p_secretKey = (jI p_secretKey)
    let p_cipher = (jI p_cipher)
    let p_key = (jI p_key)
    local l_secretKey : i64 = p_secretKey
    local l_cipher : i64 = p_cipher
    local l_key : i64 = p_key
    (BaseSecretComposite__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SecretComposite__initFields this)
    (SecretComposite__uset_secretKey this (deref l_secretKey))
    (SecretComposite__uset_cipher this (deref l_cipher))
    (SecretComposite__uset_key this (deref l_key))
    return 0:i64
# jsig SecretComposite__new_3 i64 i64 i64 -> i64
fn SecretComposite__new_3 (p_secretKey p_cipher p_key)
    returning i64
    let p_secretKey = (jI p_secretKey)
    let p_cipher = (jI p_cipher)
    let p_key = (jI p_key)
    (SecretComposite__clinit)
    local this : i64 = (jnew (deref jcid_SecretComposite) (deref jsize_SecretComposite))
    (SecretComposite__init_3 (deref this) p_secretKey p_cipher p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SecretComposite__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn SecretComposite__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    l_array = (jm_mutilate_1__hA__xbyteA this (deref l_array))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hUO (SecretComposite__uget_cipher this) (Cipher__sget_ENCRYPT_MODE) (SecretComposite__uget_secretKey this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_doFinal_1__hA__xbyteA (SecretComposite__uget_cipher this) (deref l_array))
# jsig SecretComposite__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn SecretComposite__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    (jm_init_2__hUO (SecretComposite__uget_cipher this) (Cipher__sget_DECRYPT_MODE) (SecretComposite__uget_secretKey this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_mutilate_1__hU this (jm_doFinal_1__hA__xbyteA (SecretComposite__uget_cipher this) (deref l_array)))
# jsig SecretComposite__m_mutilate_1__pA__xbyteA i64 i64 -> i64
fn SecretComposite__m_mutilate_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    local l_index : i64 = 0:i64
    local jfirst_N66844 : bool = true
    loop ()
        if (not (deref jfirst_N66844))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66844 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (SecretComposite__uget_key this))))))
            break;
        local l_value : i64 = (jr_aget (SecretComposite__uget_key this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_value) < 8:i64))) and (jt (jb ((deref l_value) > 0:i64))))))
            l_array = (jm_xorByte_2__hAI__xbyteA_int (SecretComposite__uget_byteUtil this) (deref l_array) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_array)


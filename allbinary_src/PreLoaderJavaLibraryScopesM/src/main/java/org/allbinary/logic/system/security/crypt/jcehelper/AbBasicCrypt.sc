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
# jclass AbBasicCrypt extends Object implements CryptInterface
# jfield AbBasicCrypt cipher secretKey algorithm key
global AbBasicCrypt__sinit = 0:i64
# jsig AbBasicCrypt__clinit -> i64
fn AbBasicCrypt__clinit ()
    returning i64
    if ((deref AbBasicCrypt__sinit) != 0:i64)
        return 0:i64
    AbBasicCrypt__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbBasicCrypt__initFields i64 -> i64
fn AbBasicCrypt__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbBasicCrypt__init_2 i64 i64 i64 -> i64
fn AbBasicCrypt__init_2 (this p_algorithm p_key)
    returning i64
    let this = (jI this)
    let p_algorithm = (jI p_algorithm)
    let p_key = (jI p_key)
    local l_algorithm : i64 = p_algorithm
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbBasicCrypt__initFields this)
    loop ()
        (AbBasicCrypt__uset_algorithm this (deref l_algorithm))
        (AbBasicCrypt__uset_key this (jm_getBytes_0 (deref l_key)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 this)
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
    return 0:i64
# jsig AbBasicCrypt__new_2 i64 i64 -> i64
fn AbBasicCrypt__new_2 (p_algorithm p_key)
    returning i64
    let p_algorithm = (jI p_algorithm)
    let p_key = (jI p_key)
    (AbBasicCrypt__clinit)
    local this : i64 = (jnew (deref jcid_AbBasicCrypt) (deref jsize_AbBasicCrypt))
    (AbBasicCrypt__init_2 (deref this) p_algorithm p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbBasicCrypt__m_init_0 i64 -> i64
fn AbBasicCrypt__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_sunJce : i64 = (SunJCE__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (Security__s_addProvider_1__hO__xProvider (deref l_sunJce))
        if ((deref jexc) != 0:i64)
            break;
        local l_keySpec : i64 = (jm_getInstance_2__hSA (KeySpecFactory__s_getInstance_0) (AbBasicCrypt__uget_algorithm this) (AbBasicCrypt__uget_key this))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyFactory : i64 = (SecretKeyFactory__s_getInstance_1__hS (AbBasicCrypt__uget_algorithm this))
        if ((deref jexc) != 0:i64)
            break;
        (AbBasicCrypt__uset_secretKey this (jm_generateSecret_1__hO__xKeySpec (deref l_keyFactory) (deref l_keySpec)))
        if ((deref jexc) != 0:i64)
            break;
        (AbBasicCrypt__uset_cipher this (Cipher__s_getInstance_1__hS (AbBasicCrypt__uget_algorithm this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "init Failed") this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbBasicCrypt__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn AbBasicCrypt__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        (jm_init_2__hUO (AbBasicCrypt__uget_cipher this) (Cipher__sget_ENCRYPT_MODE) (AbBasicCrypt__uget_secretKey this))
        if ((deref jexc) != 0:i64)
            break;
        local l_ivArray : i64 = (jm_getEncoded_0 (AbBasicCrypt__uget_secretKey this))
        if ((deref jexc) != 0:i64)
            break;
        local l_encrypted : i64 = (jm_doFinal_1__hA__xbyteA (AbBasicCrypt__uget_cipher this) (deref l_array))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jr_newArray (ji ((jr_alen (deref l_ivArray)) + (jr_alen (deref l_encrypted)))))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "ivArray Length: ") (jr_strOfLong (jr_alen (deref l_ivArray)))) this (jr_str "encrypt"))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N67833 : bool = true
        loop ()
            if (not (deref jfirst_N67833))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67833 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_ivArray))))))
                break;
            (jr_aset (deref l_result) (deref l_index) (jr_aget (deref l_ivArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N67968 : bool = true
        loop ()
            if (not (deref jfirst_N67968))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67968 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_encrypted))))))
                break;
            (jr_aset (deref l_result) (ji ((deref l_index) + (jr_alen (deref l_ivArray)))) (jr_aget (deref l_encrypted) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "Encrypt Failed") this (jr_str "encrypt") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbBasicCrypt__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn AbBasicCrypt__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        (jm_init_2__hUO (AbBasicCrypt__uget_cipher this) (Cipher__sget_DECRYPT_MODE) (AbBasicCrypt__uget_secretKey this))
        if ((deref jexc) != 0:i64)
            break;
        local l_ivArray : i64 = (jr_newArray 8:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N68380 : bool = true
        loop ()
            if (not (deref jfirst_N68380))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68380 = false
            if (not (jt (jb ((deref l_index) < 8:i64))))
                break;
            (jr_aset (deref l_ivArray) (deref l_index) (jr_aget (deref l_array) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "ivArray Length: ") (jr_strOfLong (jr_alen (deref l_ivArray)))) this (jr_str "encrypt"))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jr_newArray (ji ((jr_alen (deref l_array)) - (jr_alen (deref l_ivArray)))))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (jr_alen (deref l_ivArray))
        local jfirst_N68642 : bool = true
        loop ()
            if (not (deref jfirst_N68642))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68642 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_array))))))
                break;
            (jr_aset (deref l_result) (ji ((deref l_index) - (jr_alen (deref l_ivArray)))) (jr_aget (deref l_array) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_decrypted : i64 = (jm_doFinal_1__hA__xbyteA (AbBasicCrypt__uget_cipher this) (deref l_result))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "decrypt Failed") this (jr_str "decrypt") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


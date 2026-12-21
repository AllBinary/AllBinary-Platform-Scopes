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
# jclass AbCrypt extends Object implements CryptInterface
# jfield AbCrypt tsUtil secretComposite algorithm
global AbCrypt__sinit = 0:i64
# jsig AbCrypt__clinit -> i64
fn AbCrypt__clinit ()
    returning i64
    if ((deref AbCrypt__sinit) != 0:i64)
        return 0:i64
    AbCrypt__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbCrypt__initFields i64 -> i64
fn AbCrypt__initFields (this)
    returning i64
    let this = (jI this)
    (AbCrypt__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbCrypt__uset_secretComposite this (BaseSecretComposite__sget_NULL_SECRET_COMPOSITE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbCrypt__init_1 i64 i64 -> i64
fn AbCrypt__init_1 (this p_algorithm)
    returning i64
    let this = (jI this)
    let p_algorithm = (jI p_algorithm)
    local l_algorithm : i64 = p_algorithm
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbCrypt__initFields this)
    (AbCrypt__uset_algorithm this (deref l_algorithm))
    return 0:i64
# jsig AbCrypt__new_1 i64 -> i64
fn AbCrypt__new_1 (p_algorithm)
    returning i64
    let p_algorithm = (jI p_algorithm)
    (AbCrypt__clinit)
    local this : i64 = (jnew (deref jcid_AbCrypt) (deref jsize_AbCrypt))
    (AbCrypt__init_1 (deref this) p_algorithm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbCrypt__m_init_1__pS i64 i64 -> i64
fn AbCrypt__m_init_1__pS (this p_keyAsString)
    returning i64
    let this = (jI this)
    let p_keyAsString = (jI p_keyAsString)
    local l_keyAsString : i64 = p_keyAsString
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        loop ()
            (Security__s_addProvider_1__hO__xBouncyCastleProvider (BouncyCastleProvider__new_0))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = (jm_getByteArray_1__hS (AbCrypt__uget_tsUtil this) (deref l_keyAsString))
        if ((deref jexc) != 0:i64)
            break;
        local l_keySpec : i64 = (jm_getInstance_2__hSA__xString_byteA (KeySpecFactory__s_getInstance_0) (AbCrypt__uget_algorithm this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyFactory : i64 = (SecretKeyFactory__s_getInstance_1__hS (AbCrypt__uget_algorithm this))
        if ((deref jexc) != 0:i64)
            break;
        local l_secretKey : i64 = (jm_generateSecret_1__hO__xKeySpec (deref l_keyFactory) (deref l_keySpec))
        if ((deref jexc) != 0:i64)
            break;
        local l_cipher : i64 = (Cipher__s_getInstance_1__hS (AbCrypt__uget_algorithm this))
        if ((deref jexc) != 0:i64)
            break;
        (AbCrypt__uset_secretComposite this (SecretComposite__new_3 (deref l_secretKey) (deref l_cipher) (deref l_key)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "init Failed") this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbCrypt__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn AbCrypt__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        return (jm_encrypt_1__hA__xbyteA (AbCrypt__uget_secretComposite this) (deref l_array))
# jsig AbCrypt__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn AbCrypt__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    loop ()
        return (jm_decrypt_1__hA__xbyteA (AbCrypt__uget_secretComposite this) (deref l_array))


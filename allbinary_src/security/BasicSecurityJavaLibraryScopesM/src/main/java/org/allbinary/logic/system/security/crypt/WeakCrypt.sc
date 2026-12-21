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
# jpackage org.allbinary.logic.system.security.crypt
# jclass WeakCrypt extends Object
# jfield WeakCrypt tsUtil abCrypt
global WeakCrypt__sinit = 0:i64
global WeakCrypt__sv_keys = 0:i64
# jsig WeakCrypt__sget_keys -> i64
fn WeakCrypt__sget_keys ()
    returning i64
    (WeakCrypt__clinit)
    return (deref WeakCrypt__sv_keys)
# jsig WeakCrypt__sset_keys i64 -> i64
fn WeakCrypt__sset_keys (v)
    returning i64
    let v = (jI v)
    (WeakCrypt__clinit)
    WeakCrypt__sv_keys = v
    return v
global WeakCrypt__sv_KEYMAX = 0:i64
# jsig WeakCrypt__sget_KEYMAX -> i64
fn WeakCrypt__sget_KEYMAX ()
    returning i64
    (WeakCrypt__clinit)
    return (deref WeakCrypt__sv_KEYMAX)
# jsig WeakCrypt__sset_KEYMAX i64 -> i64
fn WeakCrypt__sset_KEYMAX (v)
    returning i64
    let v = (jI v)
    (WeakCrypt__clinit)
    WeakCrypt__sv_KEYMAX = v
    return v
# jsig WeakCrypt__clinit -> i64
fn WeakCrypt__clinit ()
    returning i64
    if ((deref WeakCrypt__sinit) != 0:i64)
        return 0:i64
    WeakCrypt__sinit = 1:i64
    (Object__clinit)
    WeakCrypt__sv_keys = (do (let ja1 = (jr_newArray 23:i64)) (jr_aput ja1 0:i64 (jr_str "qwres6qewrupoi1132790jfahleavi89398")) (jr_aput ja1 1:i64 (jr_str "143uk32lngf8675gt1tv9214uvt924ut9u9")) (jr_aput ja1 2:i64 (jr_str "12kvjlvlkv11445v12951v512v9m51295v1")) (jr_aput ja1 3:i64 (jr_str "gampipoiupg4g43y5u238tu2485u20u0932")) (jr_aput ja1 4:i64 (jr_str "a93u5uu02s2d2g3259u4395u409u093u9vu")) (jr_aput ja1 5:i64 (jr_str "nlkxzj90je3mln9l8l89qjf0j3v50j23r9j")) (jr_aput ja1 6:i64 (jr_str "2lk5fn5j23nr8f0233vq35n23jn58vhy843")) (jr_aput ja1 7:i64 (jr_str "9q24334m598t092tkn2iv0982456n425j9g")) (jr_aput ja1 8:i64 (jr_str "5m9uvmt9436243m5v34g09d43i52ki35g99")) (jr_aput ja1 9:i64 (jr_str "n123lr1iubiu2br32lv32rbu23b32ub2rlb")) (jr_aput ja1 10:i64 (jr_str "va0u0iovji2ojpvj2oij22poiu4ov2uv28v")) (jr_aput ja1 11:i64 (jr_str "bkk80gn2v9uc902340ut209pcup0u09utc9")) (jr_aput ja1 12:i64 (jr_str "mn32m32neee23c42fn32nf3mf2n3fn2m3fm")) (jr_aput ja1 13:i64 (jr_str "zcxpozo3423voizupovsijevnv3n33o33n3")) (jr_aput ja1 14:i64 (jr_str "v0345324thv93h03893893vh893v8h3vhzz")) (jr_aput ja1 15:i64 (jr_str "v8na898v8wyef9ty39yv98yaw39yeeyf8ye")) (jr_aput ja1 16:i64 (jr_str "45zd36d34jg09434hfshp8uj9sy8s7cyr78")) (jr_aput ja1 17:i64 (jr_str "b098yy0908vdvh983b2lb327980a76s5e5e")) (jr_aput ja1 18:i64 (jr_str "v90y9v9p8y3r98pagsdgsagyr6y3985yhfh")) (jr_aput ja1 19:i64 (jr_str "vblkzhhzp8yvzi8u4t9856456zy3rv8a388")) (jr_aput ja1 20:i64 (jr_str "da7696023rgf28dssfa98asd879hg32hewe")) (jr_aput ja1 21:i64 (jr_str "afo7d6ffkjb3jr3i34gb24ytuvu3jr3uryf")) (jr_aput ja1 22:i64 (jr_str "4gijvqo8vq984hv984hj5j3511h832hf833")) ja1)
    WeakCrypt__sv_KEYMAX = (jr_alen (WeakCrypt__sget_keys))
    return 0:i64
# jsig WeakCrypt__initFields i64 -> i64
fn WeakCrypt__initFields (this)
    returning i64
    let this = (jI this)
    (WeakCrypt__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeakCrypt__uset_abCrypt this (AbCrypt__new_1 (jgetf_DES (KeySpecFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeakCrypt__init_1 i64 i64 -> i64
fn WeakCrypt__init_1 (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeakCrypt__initFields this)
    loop ()
        (jm_init_1__hU (WeakCrypt__uget_abCrypt this) (jr_aget (WeakCrypt__sget_keys) (deref l_key)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "SuperCrypt(key)") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeakCrypt__new_1 i64 -> i64
fn WeakCrypt__new_1 (p_key)
    returning i64
    let p_key = (jI p_key)
    (WeakCrypt__clinit)
    local this : i64 = (jnew (deref jcid_WeakCrypt) (deref jsize_WeakCrypt))
    (WeakCrypt__init_1 (deref this) p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeakCrypt__m_encrypt_1__pS i64 i64 -> i64
fn WeakCrypt__m_encrypt_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        local l_crypted : i64 = (jm_encrypt_1__hU (WeakCrypt__uget_abCrypt this) (jm_getByteArray_1__hS (WeakCrypt__uget_tsUtil this) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        return (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_crypted))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "Encrypt Failed") this (jr_str "encrypt") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeakCrypt__m_decrypt_1__pS i64 i64 -> i64
fn WeakCrypt__m_decrypt_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        local l_decrypted : i64 = (jm_decrypt_1__hU (WeakCrypt__uget_abCrypt this) (DatabaseEncoder__s_decode_1__hS (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        return (jr_newString1 (deref l_decrypted))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jr_str "decrypt Failed") this (jr_str "decrypt") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


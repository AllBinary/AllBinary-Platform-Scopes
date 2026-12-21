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
# jclass KeySpecFactory extends Object
# jfield KeySpecFactory DES DESEDE BLOWFISH
global KeySpecFactory__sinit = 0:i64
global KeySpecFactory__sv_instance = 0:i64
# jsig KeySpecFactory__sget_instance -> i64
fn KeySpecFactory__sget_instance ()
    returning i64
    (KeySpecFactory__clinit)
    return (deref KeySpecFactory__sv_instance)
# jsig KeySpecFactory__sset_instance i64 -> i64
fn KeySpecFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (KeySpecFactory__clinit)
    KeySpecFactory__sv_instance = v
    return v
# jsig KeySpecFactory__clinit -> i64
fn KeySpecFactory__clinit ()
    returning i64
    if ((deref KeySpecFactory__sinit) != 0:i64)
        return 0:i64
    KeySpecFactory__sinit = 1:i64
    (Object__clinit)
    KeySpecFactory__sv_instance = (KeySpecFactory__new_0)
    return 0:i64
# jsig KeySpecFactory__initFields i64 -> i64
fn KeySpecFactory__initFields (this)
    returning i64
    let this = (jI this)
    (KeySpecFactory__uset_DES this (jr_str "DES"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeySpecFactory__uset_DESEDE this (jr_str "DESede"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeySpecFactory__uset_BLOWFISH this (jr_str "Blowfish"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeySpecFactory__s_getInstance_0 -> i64
fn KeySpecFactory__s_getInstance_0 ()
    returning i64
    (KeySpecFactory__clinit)
    return (KeySpecFactory__sget_instance)
# jsig KeySpecFactory__init_0 i64 -> i64
fn KeySpecFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeySpecFactory__initFields this)
    return 0:i64
# jsig KeySpecFactory__new_0 -> i64
fn KeySpecFactory__new_0 ()
    returning i64
    (KeySpecFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeySpecFactory) (deref jsize_KeySpecFactory))
    (KeySpecFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeySpecFactory__m_getInstance_2__pSA__xString_byteA i64 i64 i64 -> i64
fn KeySpecFactory__m_getInstance_2__pSA__xString_byteA (this p_algorithm p_keyData)
    returning i64
    let this = (jI this)
    let p_algorithm = (jI p_algorithm)
    let p_keyData = (jI p_keyData)
    local l_algorithm : i64 = p_algorithm
    local l_keyData : i64 = p_keyData
    loop ()
        local l_tsUtil : i64 = (TsUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_2__hSS (deref l_tsUtil) (deref l_algorithm) (KeySpecFactory__uget_DES this)) == 0:i64)))
            return (DESKeySpec__new_1 (deref l_keyData))
        else
            if (jt (jb ((jm_compareTo_2__hSS (deref l_tsUtil) (deref l_algorithm) (KeySpecFactory__uget_DESEDE this)) == 0:i64)))
                return (DESedeKeySpec__new_1 (deref l_keyData))
            else
                (jthrow (RuntimeException__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


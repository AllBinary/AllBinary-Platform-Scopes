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
# jpackage org.allbinary.bundle.logic.preloader
# jclass AllBinaryPreloaderActivator extends Object implements BundleActivator
# jfield AllBinaryPreloaderActivator logUtil commonStrings
global AllBinaryPreloaderActivator__sinit = 0:i64
global AllBinaryPreloaderActivator__sv_context = 0:i64
# jsig AllBinaryPreloaderActivator__sget_context -> i64
fn AllBinaryPreloaderActivator__sget_context ()
    returning i64
    (AllBinaryPreloaderActivator__clinit)
    return (deref AllBinaryPreloaderActivator__sv_context)
# jsig AllBinaryPreloaderActivator__sset_context i64 -> i64
fn AllBinaryPreloaderActivator__sset_context (v)
    returning i64
    let v = (jI v)
    (AllBinaryPreloaderActivator__clinit)
    AllBinaryPreloaderActivator__sv_context = v
    return v
global AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME = 0:i64
# jsig AllBinaryPreloaderActivator__sget_CRYPT_REGISTRY_NAME -> i64
fn AllBinaryPreloaderActivator__sget_CRYPT_REGISTRY_NAME ()
    returning i64
    (AllBinaryPreloaderActivator__clinit)
    return (deref AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME)
# jsig AllBinaryPreloaderActivator__sset_CRYPT_REGISTRY_NAME i64 -> i64
fn AllBinaryPreloaderActivator__sset_CRYPT_REGISTRY_NAME (v)
    returning i64
    let v = (jI v)
    (AllBinaryPreloaderActivator__clinit)
    AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME = v
    return v
# jsig AllBinaryPreloaderActivator__clinit -> i64
fn AllBinaryPreloaderActivator__clinit ()
    returning i64
    if ((deref AllBinaryPreloaderActivator__sinit) != 0:i64)
        return 0:i64
    AllBinaryPreloaderActivator__sinit = 1:i64
    (Object__clinit)
    AllBinaryPreloaderActivator__sv_CRYPT_REGISTRY_NAME = (jr_str "bundle.abcs.logic.system.loader.CryptService")
    return 0:i64
# jsig AllBinaryPreloaderActivator__initFields i64 -> i64
fn AllBinaryPreloaderActivator__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryPreloaderActivator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryPreloaderActivator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryPreloaderActivator__init_0 i64 -> i64
fn AllBinaryPreloaderActivator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryPreloaderActivator__initFields this)
    return 0:i64
# jsig AllBinaryPreloaderActivator__new_0 -> i64
fn AllBinaryPreloaderActivator__new_0 ()
    returning i64
    (AllBinaryPreloaderActivator__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryPreloaderActivator) (deref jsize_AllBinaryPreloaderActivator))
    (AllBinaryPreloaderActivator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryPreloaderActivator__s_getBundleContext_0 -> i64
fn AllBinaryPreloaderActivator__s_getBundleContext_0 ()
    returning i64
    (AllBinaryPreloaderActivator__clinit)
    return (AllBinaryPreloaderActivator__sget_context)
# jsig AllBinaryPreloaderActivator__m_start_1__pO__xBundleContext i64 i64 -> i64
fn AllBinaryPreloaderActivator__m_start_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    loop ()
        (jm_putF_3__hSOS (AllBinaryPreloaderActivator__uget_logUtil this) (jgetf_START (AllBinaryPreloaderActivator__uget_commonStrings this)) this (jr_str "start"))
        if ((deref jexc) != 0:i64)
            break;
        (AllBinaryPreloaderActivator__sset_context (deref l_context))
        (jm_registerAsService_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryPreloaderActivator__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryPreloaderActivator__uget_commonStrings this)) this (jr_str "start") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryPreloaderActivator__m_registerAsService_0 i64 -> i64
fn AllBinaryPreloaderActivator__m_registerAsService_0 (this)
    returning i64
    let this = (jI this)
    local l_properties : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_serviceRegistration : i64 = (jm_registerService_3__hSOO__xString_CryptServiceFactory_ABHashtable (AllBinaryPreloaderActivator__sget_context) (AllBinaryPreloaderActivator__uget_CRYPT_REGISTRY_NAME this) (CryptServiceFactory__new_0) (deref l_properties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_serviceReference : i64 = (jm_getReference_0 (deref l_serviceRegistration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_serviceReference = (jm_getServiceReference_1__hS (AllBinaryPreloaderActivator__sget_context) (AllBinaryPreloaderActivator__uget_CRYPT_REGISTRY_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_serviceReference) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No Such Service Reference")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryPreloaderActivator__m_stop_1__pO__xBundleContext i64 i64 -> i64
fn AllBinaryPreloaderActivator__m_stop_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (jm_putF_3__hSOS (AllBinaryPreloaderActivator__uget_logUtil this) (jgetf_START (AllBinaryPreloaderActivator__uget_commonStrings this)) this (jr_str "stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.logic.system.os.android
# jclass AndroidSystemProperties extends Object
# jfield AndroidSystemProperties commonStrings
global AndroidSystemProperties__sinit = 0:i64
global AndroidSystemProperties__sv_SINGLETON = 0:i64
# jsig AndroidSystemProperties__sget_SINGLETON -> i64
fn AndroidSystemProperties__sget_SINGLETON ()
    returning i64
    (AndroidSystemProperties__clinit)
    return (deref AndroidSystemProperties__sv_SINGLETON)
# jsig AndroidSystemProperties__sset_SINGLETON i64 -> i64
fn AndroidSystemProperties__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (AndroidSystemProperties__clinit)
    AndroidSystemProperties__sv_SINGLETON = v
    return v
# jsig AndroidSystemProperties__clinit -> i64
fn AndroidSystemProperties__clinit ()
    returning i64
    if ((deref AndroidSystemProperties__sinit) != 0:i64)
        return 0:i64
    AndroidSystemProperties__sinit = 1:i64
    (Object__clinit)
    AndroidSystemProperties__sv_SINGLETON = (AndroidSystemProperties__new_1 (jm_getContext_0 (ResourceUtil__s_getInstance_0)))
    return 0:i64
# jsig AndroidSystemProperties__initFields i64 -> i64
fn AndroidSystemProperties__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidSystemProperties__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidSystemProperties__s_getInstance_0 -> i64
fn AndroidSystemProperties__s_getInstance_0 ()
    returning i64
    (AndroidSystemProperties__clinit)
    return (AndroidSystemProperties__sget_SINGLETON)
# jsig AndroidSystemProperties__init_1 i64 i64 -> i64
fn AndroidSystemProperties__init_1 (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidSystemProperties__initFields this)
    return 0:i64
# jsig AndroidSystemProperties__new_1 i64 -> i64
fn AndroidSystemProperties__new_1 (p_context)
    returning i64
    let p_context = (jI p_context)
    (AndroidSystemProperties__clinit)
    local this : i64 = (jnew (deref jcid_AndroidSystemProperties) (deref jsize_AndroidSystemProperties))
    (AndroidSystemProperties__init_1 (deref this) p_context)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidSystemProperties__m_getDeviceId_0 i64 -> i64
fn AndroidSystemProperties__m_getDeviceId_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AndroidSystemProperties__m_getDeviceSoftwareVersion_0 i64 -> i64
fn AndroidSystemProperties__m_getDeviceSoftwareVersion_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getLine1Number_0 i64 -> i64
fn AndroidSystemProperties__m_getLine1Number_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getNetworkCountryIso_0 i64 -> i64
fn AndroidSystemProperties__m_getNetworkCountryIso_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getNetworkOperator_0 i64 -> i64
fn AndroidSystemProperties__m_getNetworkOperator_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getNetworkOperatorName_0 i64 -> i64
fn AndroidSystemProperties__m_getNetworkOperatorName_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getSimCountryIso_0 i64 -> i64
fn AndroidSystemProperties__m_getSimCountryIso_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getSimOperator_0 i64 -> i64
fn AndroidSystemProperties__m_getSimOperator_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getSimOperatorName_0 i64 -> i64
fn AndroidSystemProperties__m_getSimOperatorName_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getSimSerialNumber_0 i64 -> i64
fn AndroidSystemProperties__m_getSimSerialNumber_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getSubscriberId_0 i64 -> i64
fn AndroidSystemProperties__m_getSubscriberId_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getVoiceMailAlphaTag_0 i64 -> i64
fn AndroidSystemProperties__m_getVoiceMailAlphaTag_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getVoiceMailNumber_0 i64 -> i64
fn AndroidSystemProperties__m_getVoiceMailNumber_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_DISABLE (AndroidSystemProperties__uget_commonStrings this))
# jsig AndroidSystemProperties__m_getNetworkType_0 i64 -> i64
fn AndroidSystemProperties__m_getNetworkType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AndroidSystemProperties__m_getPhoneType_0 i64 -> i64
fn AndroidSystemProperties__m_getPhoneType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AndroidSystemProperties__m_getBoard_0 i64 -> i64
fn AndroidSystemProperties__m_getBoard_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_BOARD)
# jsig AndroidSystemProperties__m_getBrand_0 i64 -> i64
fn AndroidSystemProperties__m_getBrand_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_BRAND)
# jsig AndroidSystemProperties__m_getDevice_0 i64 -> i64
fn AndroidSystemProperties__m_getDevice_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_DEVICE)
# jsig AndroidSystemProperties__m_getFingerprint_0 i64 -> i64
fn AndroidSystemProperties__m_getFingerprint_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_FINGERPRINT)
# jsig AndroidSystemProperties__m_getHost_0 i64 -> i64
fn AndroidSystemProperties__m_getHost_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_HOST)
# jsig AndroidSystemProperties__m_getId_0 i64 -> i64
fn AndroidSystemProperties__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_ID)
# jsig AndroidSystemProperties__m_getModel_0 i64 -> i64
fn AndroidSystemProperties__m_getModel_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_MODEL)
# jsig AndroidSystemProperties__m_getProduct_0 i64 -> i64
fn AndroidSystemProperties__m_getProduct_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_PRODUCT)
# jsig AndroidSystemProperties__m_getTags_0 i64 -> i64
fn AndroidSystemProperties__m_getTags_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_TAGS)
# jsig AndroidSystemProperties__m_getTime_0 i64 -> i64
fn AndroidSystemProperties__m_getTime_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_TIME)
# jsig AndroidSystemProperties__m_getType_0 i64 -> i64
fn AndroidSystemProperties__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_TYPE)
# jsig AndroidSystemProperties__m_getUser_0 i64 -> i64
fn AndroidSystemProperties__m_getUser_0 (this)
    returning i64
    let this = (jI this)
    return (Build__sget_USER)


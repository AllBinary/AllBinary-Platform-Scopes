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
# jclass AndroidOS extends GenericOperatingSystem
# jfield AndroidOS stringBuffer DEVICE_ID DEVICE_SOFTWARE_VERSION LINE_1_NUMBER OUYA
global AndroidOS__sinit = 0:i64
# jsig AndroidOS__clinit -> i64
fn AndroidOS__clinit ()
    returning i64
    if ((deref AndroidOS__sinit) != 0:i64)
        return 0:i64
    AndroidOS__sinit = 1:i64
    (GenericOperatingSystem__clinit)
    return 0:i64
# jsig AndroidOS__initFields i64 -> i64
fn AndroidOS__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidOS__uset_stringBuffer this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOS__uset_DEVICE_ID this (jr_str "DeviceId"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOS__uset_DEVICE_SOFTWARE_VERSION this (jr_str "DeviceSoftwareVersion"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOS__uset_LINE_1_NUMBER this (jr_str "Line1Number"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOS__uset_OUYA this (jr_str "ouya"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidOS__init_0 i64 -> i64
fn AndroidOS__init_0 (this)
    returning i64
    let this = (jI this)
    (GenericOperatingSystem__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidOS__initFields this)
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) > 10:i64)))
        (AndroidOS__uset_scalable this 1:i64)
        _;
    local l_properties : i64 = (AndroidSystemProperties__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (AndroidOS__uget_DEVICE_ID this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getDeviceId_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (AndroidOS__uget_DEVICE_SOFTWARE_VERSION this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getDeviceSoftwareVersion_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (AndroidOS__uget_LINE_1_NUMBER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getLine1Number_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "NetworkCountryIso"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getNetworkCountryIso_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "NetworkOperator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getNetworkOperator_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "NetworkOperatorName"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getNetworkOperatorName_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "NetworkType"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (AndroidOS__uget_stringBuffer this) (jm_getNetworkType_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "PhoneType"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (AndroidOS__uget_stringBuffer this) (jm_getPhoneType_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "SimCountryIso"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getSimCountryIso_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "SimOperator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getSimOperator_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "SimOperatorName"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getSimOperatorName_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "SimSerialNumber"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getSimSerialNumber_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "SubscriberId"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getSubscriberId_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "VoiceMailAlphaTag"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getVoiceMailAlphaTag_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jr_str "VoiceMailNumber"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jm_getVoiceMailNumber_0 (deref l_properties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AndroidOS__uget_stringBuffer this) (jgetf_SPACE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidOS__new_0 -> i64
fn AndroidOS__new_0 ()
    returning i64
    (AndroidOS__clinit)
    local this : i64 = (jnew (deref jcid_AndroidOS) (deref jsize_AndroidOS))
    (AndroidOS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidOS__m_isOverScan_0 i64 -> i64
fn AndroidOS__m_isOverScan_0 (this)
    returning i64
    let this = (jI this)
    local l_properties : i64 = (AndroidSystemProperties__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_indexOf_1__hS (jm_toLowerCase_0 (jm_getDevice_0 (deref l_properties))) (AndroidOS__uget_OUYA this)) >= 0:i64)))
        return 1:i64
    return 0:i64
# jsig AndroidOS__m_getOverScanXPercent_0 i64 -> i64
fn AndroidOS__m_getOverScanXPercent_0 (this)
    returning i64
    let this = (jI this)
    return 90:i64
# jsig AndroidOS__m_getOverScanYPercent_0 i64 -> i64
fn AndroidOS__m_getOverScanYPercent_0 (this)
    returning i64
    let this = (jI this)
    return 90:i64
# jsig AndroidOS__m_toString_0 i64 -> i64
fn AndroidOS__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_osBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (GenericOperatingSystem__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jr_str "Other System Info: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jm_toString_0 (AndroidOS__uget_stringBuffer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_osBuffer))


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
# jpackage org.allbinary
# jclass AllBinaryAndroidGameInitializationUtil extends Object
global AllBinaryAndroidGameInitializationUtil__sinit = 0:i64
# jsig AllBinaryAndroidGameInitializationUtil__clinit -> i64
fn AllBinaryAndroidGameInitializationUtil__clinit ()
    returning i64
    if ((deref AllBinaryAndroidGameInitializationUtil__sinit) != 0:i64)
        return 0:i64
    AllBinaryAndroidGameInitializationUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryAndroidGameInitializationUtil__initFields i64 -> i64
fn AllBinaryAndroidGameInitializationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryAndroidGameInitializationUtil__init_0 i64 -> i64
fn AllBinaryAndroidGameInitializationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryAndroidGameInitializationUtil__initFields this)
# jsig AllBinaryAndroidGameInitializationUtil__new_0 -> i64
fn AllBinaryAndroidGameInitializationUtil__new_0 ()
    returning i64
    (AllBinaryAndroidGameInitializationUtil__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryAndroidGameInitializationUtil) (deref jsize_AllBinaryAndroidGameInitializationUtil))
    (AllBinaryAndroidGameInitializationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryAndroidGameInitializationUtil__s_init_0 -> i64
fn AllBinaryAndroidGameInitializationUtil__s_init_0 ()
    returning i64
    (AllBinaryAndroidGameInitializationUtil__clinit)
    local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_androidResources : i64 = (AndroidResources__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_licenseInitInfoUtil : i64 = (LicenseInitInfoUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addResource_2__hSU (deref l_resourceUtil) (jgetf_INITFILENAME (deref l_licenseInitInfoUtil)) (Integer__s_valueOf_1__hI (jgetf_licenseinitdata (jgetf_raw (deref l_androidResources)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addResource_2__hSU (deref l_resourceUtil) (jgetf_FILE_NAME (PartnerIdentifierFileUtil__s_getInstance_0)) (Integer__s_valueOf_1__hI (jgetf_partner (jgetf_raw (deref l_androidResources)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addResource_2__hSU (deref l_resourceUtil) (jgetf_ABOUT (deref l_licenseInitInfoUtil)) (Integer__s_valueOf_1__hI (jgetf_about (jgetf_raw (deref l_androidResources)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


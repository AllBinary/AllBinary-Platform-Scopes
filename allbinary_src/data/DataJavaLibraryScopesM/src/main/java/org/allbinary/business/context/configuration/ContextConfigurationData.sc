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
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfigurationData extends Object
# jfield ContextConfigurationData NAME UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global ContextConfigurationData__sinit = 0:i64
global ContextConfigurationData__sv_instance = 0:i64
# jsig ContextConfigurationData__sget_instance -> i64
fn ContextConfigurationData__sget_instance ()
    returning i64
    (ContextConfigurationData__clinit)
    return (deref ContextConfigurationData__sv_instance)
# jsig ContextConfigurationData__sset_instance i64 -> i64
fn ContextConfigurationData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ContextConfigurationData__clinit)
    ContextConfigurationData__sv_instance = v
    return v
# jsig ContextConfigurationData__clinit -> i64
fn ContextConfigurationData__clinit ()
    returning i64
    if ((deref ContextConfigurationData__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationData__sinit = 1:i64
    (Object__clinit)
    ContextConfigurationData__sv_instance = (ContextConfigurationData__new_0)
    return 0:i64
# jsig ContextConfigurationData__initFields i64 -> i64
fn ContextConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    (ContextConfigurationData__uset_NAME this (jr_str "CONTEXT_CONFIGURATION_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationData__uset_UNCRYPTED_EXTENSION this (jgetf_UNCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationData__uset_ENCRYPTED_EXTENSION this (jgetf_ENCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextConfigurationData__s_getInstance_0 -> i64
fn ContextConfigurationData__s_getInstance_0 ()
    returning i64
    (ContextConfigurationData__clinit)
    return (ContextConfigurationData__sget_instance)
# jsig ContextConfigurationData__init_0 i64 -> i64
fn ContextConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationData__initFields this)
    return 0:i64
# jsig ContextConfigurationData__new_0 -> i64
fn ContextConfigurationData__new_0 ()
    returning i64
    (ContextConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationData) (deref jsize_ContextConfigurationData))
    (ContextConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


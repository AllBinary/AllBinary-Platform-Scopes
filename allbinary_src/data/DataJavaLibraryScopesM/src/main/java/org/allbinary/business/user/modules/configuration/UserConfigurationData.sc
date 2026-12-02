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
# jpackage org.allbinary.business.user.modules.configuration
# jclass UserConfigurationData extends Object
global UserConfigurationData__sinit = 0:i64
global UserConfigurationData__sv_NAME = 0:i64
# jsig UserConfigurationData__sget_NAME -> i64
fn UserConfigurationData__sget_NAME ()
    returning i64
    (UserConfigurationData__clinit)
    return (deref UserConfigurationData__sv_NAME)
# jsig UserConfigurationData__sset_NAME i64 -> i64
fn UserConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UserConfigurationData__clinit)
    UserConfigurationData__sv_NAME = v
    return v
global UserConfigurationData__sv_UNCRYPTED_EXTENSION = 0:i64
# jsig UserConfigurationData__sget_UNCRYPTED_EXTENSION -> i64
fn UserConfigurationData__sget_UNCRYPTED_EXTENSION ()
    returning i64
    (UserConfigurationData__clinit)
    return (deref UserConfigurationData__sv_UNCRYPTED_EXTENSION)
# jsig UserConfigurationData__sset_UNCRYPTED_EXTENSION i64 -> i64
fn UserConfigurationData__sset_UNCRYPTED_EXTENSION (v)
    returning i64
    let v = (jI v)
    (UserConfigurationData__clinit)
    UserConfigurationData__sv_UNCRYPTED_EXTENSION = v
    return v
global UserConfigurationData__sv_ENCRYPTED_EXTENSION = 0:i64
# jsig UserConfigurationData__sget_ENCRYPTED_EXTENSION -> i64
fn UserConfigurationData__sget_ENCRYPTED_EXTENSION ()
    returning i64
    (UserConfigurationData__clinit)
    return (deref UserConfigurationData__sv_ENCRYPTED_EXTENSION)
# jsig UserConfigurationData__sset_ENCRYPTED_EXTENSION i64 -> i64
fn UserConfigurationData__sset_ENCRYPTED_EXTENSION (v)
    returning i64
    let v = (jI v)
    (UserConfigurationData__clinit)
    UserConfigurationData__sv_ENCRYPTED_EXTENSION = v
    return v
# jsig UserConfigurationData__clinit -> i64
fn UserConfigurationData__clinit ()
    returning i64
    if ((deref UserConfigurationData__sinit) != 0:i64)
        return 0:i64
    UserConfigurationData__sinit = 1:i64
    (Object__clinit)
    UserConfigurationData__sv_NAME = (jr_str "USER_CONFIGURATION_NAME")
    UserConfigurationData__sv_UNCRYPTED_EXTENSION = (jgetf_UNCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0))
    UserConfigurationData__sv_ENCRYPTED_EXTENSION = (jgetf_ENCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0))
    return 0:i64
# jsig UserConfigurationData__initFields i64 -> i64
fn UserConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserConfigurationData__init_0 i64 -> i64
fn UserConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfigurationData__initFields this)
    return 0:i64
# jsig UserConfigurationData__new_0 -> i64
fn UserConfigurationData__new_0 ()
    returning i64
    (UserConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_UserConfigurationData) (deref jsize_UserConfigurationData))
    (UserConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


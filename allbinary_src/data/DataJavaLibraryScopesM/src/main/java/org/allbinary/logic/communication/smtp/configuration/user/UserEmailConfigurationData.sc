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
# jpackage org.allbinary.logic.communication.smtp.configuration.user
# jclass UserEmailConfigurationData extends Object
global UserEmailConfigurationData__sinit = 0:i64
global UserEmailConfigurationData__sv_NAME = 0:i64
# jsig UserEmailConfigurationData__sget_NAME -> i64
fn UserEmailConfigurationData__sget_NAME ()
    returning i64
    (UserEmailConfigurationData__clinit)
    return (deref UserEmailConfigurationData__sv_NAME)
# jsig UserEmailConfigurationData__sset_NAME i64 -> i64
fn UserEmailConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UserEmailConfigurationData__clinit)
    UserEmailConfigurationData__sv_NAME = v
    return v
# jsig UserEmailConfigurationData__clinit -> i64
fn UserEmailConfigurationData__clinit ()
    returning i64
    if ((deref UserEmailConfigurationData__sinit) != 0:i64)
        return 0:i64
    UserEmailConfigurationData__sinit = 1:i64
    (Object__clinit)
    UserEmailConfigurationData__sv_NAME = (jr_str "USER_EMAIL_CONFIGURATION_NAME")
    return 0:i64
# jsig UserEmailConfigurationData__initFields i64 -> i64
fn UserEmailConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailConfigurationData__init_0 i64 -> i64
fn UserEmailConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfigurationData__initFields this)
    return 0:i64
# jsig UserEmailConfigurationData__new_0 -> i64
fn UserEmailConfigurationData__new_0 ()
    returning i64
    (UserEmailConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfigurationData) (deref jsize_UserEmailConfigurationData))
    (UserEmailConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


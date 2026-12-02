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
# jpackage org.allbinary.logic.communication.smtp.configuration.user.event
# jclass UserEmailEventConfigurationData extends Object
global UserEmailEventConfigurationData__sinit = 0:i64
global UserEmailEventConfigurationData__sv_NAME = 0:i64
# jsig UserEmailEventConfigurationData__sget_NAME -> i64
fn UserEmailEventConfigurationData__sget_NAME ()
    returning i64
    (UserEmailEventConfigurationData__clinit)
    return (deref UserEmailEventConfigurationData__sv_NAME)
# jsig UserEmailEventConfigurationData__sset_NAME i64 -> i64
fn UserEmailEventConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UserEmailEventConfigurationData__clinit)
    UserEmailEventConfigurationData__sv_NAME = v
    return v
global UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH = 0:i64
# jsig UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH -> i64
fn UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH ()
    returning i64
    (UserEmailEventConfigurationData__clinit)
    return (deref UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH)
# jsig UserEmailEventConfigurationData__sset_LISTENER_CLASSPATH i64 -> i64
fn UserEmailEventConfigurationData__sset_LISTENER_CLASSPATH (v)
    returning i64
    let v = (jI v)
    (UserEmailEventConfigurationData__clinit)
    UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH = v
    return v
# jsig UserEmailEventConfigurationData__clinit -> i64
fn UserEmailEventConfigurationData__clinit ()
    returning i64
    if ((deref UserEmailEventConfigurationData__sinit) != 0:i64)
        return 0:i64
    UserEmailEventConfigurationData__sinit = 1:i64
    (Object__clinit)
    UserEmailEventConfigurationData__sv_NAME = (jr_str "EMAIL_EVENT_CONFIGURATION_NAME")
    UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH = (jr_str "EMAIL_EVENT_CONFIGURATION_LISTENER_CLASSPATH")
    return 0:i64
# jsig UserEmailEventConfigurationData__initFields i64 -> i64
fn UserEmailEventConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventConfigurationData__init_0 i64 -> i64
fn UserEmailEventConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfigurationData__initFields this)
    return 0:i64
# jsig UserEmailEventConfigurationData__new_0 -> i64
fn UserEmailEventConfigurationData__new_0 ()
    returning i64
    (UserEmailEventConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfigurationData) (deref jsize_UserEmailEventConfigurationData))
    (UserEmailEventConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jclass UserEmailEventsConfigurationData extends Object
global UserEmailEventsConfigurationData__sinit = 0:i64
global UserEmailEventsConfigurationData__sv_NAME = 0:i64
# jsig UserEmailEventsConfigurationData__sget_NAME -> i64
fn UserEmailEventsConfigurationData__sget_NAME ()
    returning i64
    (UserEmailEventsConfigurationData__clinit)
    return (deref UserEmailEventsConfigurationData__sv_NAME)
# jsig UserEmailEventsConfigurationData__sset_NAME i64 -> i64
fn UserEmailEventsConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UserEmailEventsConfigurationData__clinit)
    UserEmailEventsConfigurationData__sv_NAME = v
    return v
# jsig UserEmailEventsConfigurationData__clinit -> i64
fn UserEmailEventsConfigurationData__clinit ()
    returning i64
    if ((deref UserEmailEventsConfigurationData__sinit) != 0:i64)
        return 0:i64
    UserEmailEventsConfigurationData__sinit = 1:i64
    (Object__clinit)
    UserEmailEventsConfigurationData__sv_NAME = (jr_str "EMAIL_EVENTS_CONFIGURATION_NAME")
    return 0:i64
# jsig UserEmailEventsConfigurationData__initFields i64 -> i64
fn UserEmailEventsConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventsConfigurationData__init_0 i64 -> i64
fn UserEmailEventsConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfigurationData__initFields this)
    return 0:i64
# jsig UserEmailEventsConfigurationData__new_0 -> i64
fn UserEmailEventsConfigurationData__new_0 ()
    returning i64
    (UserEmailEventsConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfigurationData) (deref jsize_UserEmailEventsConfigurationData))
    (UserEmailEventsConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


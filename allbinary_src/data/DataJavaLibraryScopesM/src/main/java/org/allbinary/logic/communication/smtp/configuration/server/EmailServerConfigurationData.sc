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
# jpackage org.allbinary.logic.communication.smtp.configuration.server
# jclass EmailServerConfigurationData extends Object
global EmailServerConfigurationData__sinit = 0:i64
global EmailServerConfigurationData__sv_NAME = 0:i64
# jsig EmailServerConfigurationData__sget_NAME -> i64
fn EmailServerConfigurationData__sget_NAME ()
    returning i64
    (EmailServerConfigurationData__clinit)
    return (deref EmailServerConfigurationData__sv_NAME)
# jsig EmailServerConfigurationData__sset_NAME i64 -> i64
fn EmailServerConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (EmailServerConfigurationData__clinit)
    EmailServerConfigurationData__sv_NAME = v
    return v
global EmailServerConfigurationData__sv_SERVER = 0:i64
# jsig EmailServerConfigurationData__sget_SERVER -> i64
fn EmailServerConfigurationData__sget_SERVER ()
    returning i64
    (EmailServerConfigurationData__clinit)
    return (deref EmailServerConfigurationData__sv_SERVER)
# jsig EmailServerConfigurationData__sset_SERVER i64 -> i64
fn EmailServerConfigurationData__sset_SERVER (v)
    returning i64
    let v = (jI v)
    (EmailServerConfigurationData__clinit)
    EmailServerConfigurationData__sv_SERVER = v
    return v
global EmailServerConfigurationData__sv_ACCOUNT = 0:i64
# jsig EmailServerConfigurationData__sget_ACCOUNT -> i64
fn EmailServerConfigurationData__sget_ACCOUNT ()
    returning i64
    (EmailServerConfigurationData__clinit)
    return (deref EmailServerConfigurationData__sv_ACCOUNT)
# jsig EmailServerConfigurationData__sset_ACCOUNT i64 -> i64
fn EmailServerConfigurationData__sset_ACCOUNT (v)
    returning i64
    let v = (jI v)
    (EmailServerConfigurationData__clinit)
    EmailServerConfigurationData__sv_ACCOUNT = v
    return v
global EmailServerConfigurationData__sv_PASSWORD = 0:i64
# jsig EmailServerConfigurationData__sget_PASSWORD -> i64
fn EmailServerConfigurationData__sget_PASSWORD ()
    returning i64
    (EmailServerConfigurationData__clinit)
    return (deref EmailServerConfigurationData__sv_PASSWORD)
# jsig EmailServerConfigurationData__sset_PASSWORD i64 -> i64
fn EmailServerConfigurationData__sset_PASSWORD (v)
    returning i64
    let v = (jI v)
    (EmailServerConfigurationData__clinit)
    EmailServerConfigurationData__sv_PASSWORD = v
    return v
# jsig EmailServerConfigurationData__clinit -> i64
fn EmailServerConfigurationData__clinit ()
    returning i64
    if ((deref EmailServerConfigurationData__sinit) != 0:i64)
        return 0:i64
    EmailServerConfigurationData__sinit = 1:i64
    (Object__clinit)
    EmailServerConfigurationData__sv_NAME = (jr_str "EMAIL_SERVER_CONFIGURATION_NAME")
    EmailServerConfigurationData__sv_SERVER = (jr_str "EMAIL_SERVER_CONFIGURATION_SERVER")
    EmailServerConfigurationData__sv_ACCOUNT = (jr_str "EMAIL_SERVER_CONFIGURATION_ACCOUNT")
    EmailServerConfigurationData__sv_PASSWORD = (jr_str "EMAIL_SERVER_CONFIGURATION_PASSWORD")
    return 0:i64
# jsig EmailServerConfigurationData__initFields i64 -> i64
fn EmailServerConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailServerConfigurationData__init_0 i64 -> i64
fn EmailServerConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfigurationData__initFields this)
    return 0:i64
# jsig EmailServerConfigurationData__new_0 -> i64
fn EmailServerConfigurationData__new_0 ()
    returning i64
    (EmailServerConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfigurationData) (deref jsize_EmailServerConfigurationData))
    (EmailServerConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


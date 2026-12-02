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
# jpackage org.allbinary.logic.communication.ftp.configuration
# jclass FtpConfigurationData extends Object
global FtpConfigurationData__sinit = 0:i64
global FtpConfigurationData__sv_NAME = 0:i64
# jsig FtpConfigurationData__sget_NAME -> i64
fn FtpConfigurationData__sget_NAME ()
    returning i64
    (FtpConfigurationData__clinit)
    return (deref FtpConfigurationData__sv_NAME)
# jsig FtpConfigurationData__sset_NAME i64 -> i64
fn FtpConfigurationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (FtpConfigurationData__clinit)
    FtpConfigurationData__sv_NAME = v
    return v
global FtpConfigurationData__sv_SERVER = 0:i64
# jsig FtpConfigurationData__sget_SERVER -> i64
fn FtpConfigurationData__sget_SERVER ()
    returning i64
    (FtpConfigurationData__clinit)
    return (deref FtpConfigurationData__sv_SERVER)
# jsig FtpConfigurationData__sset_SERVER i64 -> i64
fn FtpConfigurationData__sset_SERVER (v)
    returning i64
    let v = (jI v)
    (FtpConfigurationData__clinit)
    FtpConfigurationData__sv_SERVER = v
    return v
global FtpConfigurationData__sv_PATH = 0:i64
# jsig FtpConfigurationData__sget_PATH -> i64
fn FtpConfigurationData__sget_PATH ()
    returning i64
    (FtpConfigurationData__clinit)
    return (deref FtpConfigurationData__sv_PATH)
# jsig FtpConfigurationData__sset_PATH i64 -> i64
fn FtpConfigurationData__sset_PATH (v)
    returning i64
    let v = (jI v)
    (FtpConfigurationData__clinit)
    FtpConfigurationData__sv_PATH = v
    return v
global FtpConfigurationData__sv_USERNAME = 0:i64
# jsig FtpConfigurationData__sget_USERNAME -> i64
fn FtpConfigurationData__sget_USERNAME ()
    returning i64
    (FtpConfigurationData__clinit)
    return (deref FtpConfigurationData__sv_USERNAME)
# jsig FtpConfigurationData__sset_USERNAME i64 -> i64
fn FtpConfigurationData__sset_USERNAME (v)
    returning i64
    let v = (jI v)
    (FtpConfigurationData__clinit)
    FtpConfigurationData__sv_USERNAME = v
    return v
global FtpConfigurationData__sv_PASSWORD = 0:i64
# jsig FtpConfigurationData__sget_PASSWORD -> i64
fn FtpConfigurationData__sget_PASSWORD ()
    returning i64
    (FtpConfigurationData__clinit)
    return (deref FtpConfigurationData__sv_PASSWORD)
# jsig FtpConfigurationData__sset_PASSWORD i64 -> i64
fn FtpConfigurationData__sset_PASSWORD (v)
    returning i64
    let v = (jI v)
    (FtpConfigurationData__clinit)
    FtpConfigurationData__sv_PASSWORD = v
    return v
# jsig FtpConfigurationData__clinit -> i64
fn FtpConfigurationData__clinit ()
    returning i64
    if ((deref FtpConfigurationData__sinit) != 0:i64)
        return 0:i64
    FtpConfigurationData__sinit = 1:i64
    (Object__clinit)
    FtpConfigurationData__sv_NAME = (jr_str "FTP_NAME")
    FtpConfigurationData__sv_SERVER = (jr_str "FTP_SERVER")
    FtpConfigurationData__sv_PATH = (jr_str "FTP_PATH")
    FtpConfigurationData__sv_USERNAME = (jr_str "FTP_USERNAME")
    FtpConfigurationData__sv_PASSWORD = (jr_str "FTP_PASSWORD")
    return 0:i64
# jsig FtpConfigurationData__initFields i64 -> i64
fn FtpConfigurationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FtpConfigurationData__init_0 i64 -> i64
fn FtpConfigurationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfigurationData__initFields this)
    return 0:i64
# jsig FtpConfigurationData__new_0 -> i64
fn FtpConfigurationData__new_0 ()
    returning i64
    (FtpConfigurationData__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfigurationData) (deref jsize_FtpConfigurationData))
    (FtpConfigurationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


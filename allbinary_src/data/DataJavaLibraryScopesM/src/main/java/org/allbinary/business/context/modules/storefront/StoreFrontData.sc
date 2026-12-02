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
# jpackage org.allbinary.business.context.modules.storefront
# jclass StoreFrontData extends Object
# jfield StoreFrontData CANCEL SELECT INSTALL INSTALL_COMPLETE NAME CURRENTHOSTNAME CURRENTHOSTNAMEPATH CURRENTHOMEHOSTNAME CURRENTHOMEHOSTNAMEPATH HOMEHOSTNAME HOMEHOSTNAMEPATH HOSTNAME HOSTNAMEPATH TESTHOMEHOSTNAME TESTHOMEHOSTNAMEPATH TESTHOSTNAME TESTHOSTNAMEPATH IMAGEPATH STATICPATH CATEGORYPATH INVENTORYCONTROL CONFIGURATION SUBSTORES TAGLOCATION PACKAGELOCATION FTP FTPPATH FTPUSERNAME FTPPASSWORD TESTFTP TESTFTPPATH TESTFTPUSERNAME TESTFTPPASSWORD SELECTSTORENAME
global StoreFrontData__sinit = 0:i64
global StoreFrontData__sv_instance = 0:i64
# jsig StoreFrontData__sget_instance -> i64
fn StoreFrontData__sget_instance ()
    returning i64
    (StoreFrontData__clinit)
    return (deref StoreFrontData__sv_instance)
# jsig StoreFrontData__sset_instance i64 -> i64
fn StoreFrontData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontData__clinit)
    StoreFrontData__sv_instance = v
    return v
# jsig StoreFrontData__clinit -> i64
fn StoreFrontData__clinit ()
    returning i64
    if ((deref StoreFrontData__sinit) != 0:i64)
        return 0:i64
    StoreFrontData__sinit = 1:i64
    (Object__clinit)
    StoreFrontData__sv_instance = (StoreFrontData__new_0)
    return 0:i64
# jsig StoreFrontData__initFields i64 -> i64
fn StoreFrontData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontData__uset_CANCEL this (jr_str "Cancel Store Front"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_SELECT this (jr_str "Select Store Front"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_INSTALL this (jr_str "Install Store Front"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_INSTALL_COMPLETE this (jr_str "Install Store Front Complete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_NAME this (jr_str "STOREFRONT_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CURRENTHOSTNAME this (jr_str "STOREFRONT_CURRENTHOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CURRENTHOSTNAMEPATH this (jr_str "STOREFRONT_CURRENTHOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CURRENTHOMEHOSTNAME this (jr_str "STOREFRONT_CURRENTHOMEHOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CURRENTHOMEHOSTNAMEPATH this (jr_str "STOREFRONT_CURRENTHOMEHOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_HOMEHOSTNAME this (jr_str "STOREFRONT_HOMEHOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_HOMEHOSTNAMEPATH this (jr_str "STOREFRONT_HOMEHOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_HOSTNAME this (jr_str "STOREFRONT_HOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_HOSTNAMEPATH this (jr_str "STOREFRONT_HOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTHOMEHOSTNAME this (jr_str "STOREFRONT_TESTHOMEHOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTHOMEHOSTNAMEPATH this (jr_str "STOREFRONT_TESTHOMEHOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTHOSTNAME this (jr_str "STOREFRONT_TESTHOSTNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTHOSTNAMEPATH this (jr_str "STOREFRONT_TESTHOSTNAMEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_IMAGEPATH this (jr_str "STOREFRONT_IMAGEPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_STATICPATH this (jr_str "STOREFRONT_STATICPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CATEGORYPATH this (jr_str "STOREFRONT_CATEGORYPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_INVENTORYCONTROL this (jr_str "STOREFRONT_INVENTORYCONTROL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_CONFIGURATION this (jr_str "STOREFRONT_CONFIGURATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_SUBSTORES this (jr_str "STOREFRONT_SUBSTORES"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TAGLOCATION this (jr_str "STOREFRONT_TAGLOCATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_PACKAGELOCATION this (jr_str "STOREFRONT_PACKAGELOCATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_FTP this (jr_str "STOREFRONT_FTP"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_FTPPATH this (jr_str "STOREFRONT_FTPPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_FTPUSERNAME this (jr_str "STOREFRONT_FTPUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_FTPPASSWORD this (jr_str "STOREFRONT_FTPPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTFTP this (jr_str "STOREFRONT_TESTFTP"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTFTPPATH this (jr_str "STOREFRONT_TESTFTPPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTFTPUSERNAME this (jr_str "STOREFRONT_TESTFTPUSERNAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_TESTFTPPASSWORD this (jr_str "STOREFRONT_TESTFTPPASSWORD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontData__uset_SELECTSTORENAME this (jr_str "STOREFRONT_SELECTSTORENAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontData__init_0 i64 -> i64
fn StoreFrontData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StoreFrontData__initFields this)
# jsig StoreFrontData__new_0 -> i64
fn StoreFrontData__new_0 ()
    returning i64
    (StoreFrontData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontData) (deref jsize_StoreFrontData))
    (StoreFrontData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontData__s_getInstance_0 -> i64
fn StoreFrontData__s_getInstance_0 ()
    returning i64
    (StoreFrontData__clinit)
    return (StoreFrontData__sget_instance)


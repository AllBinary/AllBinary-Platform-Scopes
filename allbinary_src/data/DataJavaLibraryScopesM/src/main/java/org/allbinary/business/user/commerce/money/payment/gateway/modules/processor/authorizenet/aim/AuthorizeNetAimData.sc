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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.authorizenet.aim
# jclass AuthorizeNetAimData extends Object
global AuthorizeNetAimData__sinit = 0:i64
global AuthorizeNetAimData__sv_X_DELIM_DATA = 0:i64
# jsig AuthorizeNetAimData__sget_X_DELIM_DATA -> i64
fn AuthorizeNetAimData__sget_X_DELIM_DATA ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_DELIM_DATA)
# jsig AuthorizeNetAimData__sset_X_DELIM_DATA i64 -> i64
fn AuthorizeNetAimData__sset_X_DELIM_DATA (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_DELIM_DATA = v
    return v
global AuthorizeNetAimData__sv_X_DELIM_CHAR = 0:i64
# jsig AuthorizeNetAimData__sget_X_DELIM_CHAR -> i64
fn AuthorizeNetAimData__sget_X_DELIM_CHAR ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_DELIM_CHAR)
# jsig AuthorizeNetAimData__sset_X_DELIM_CHAR i64 -> i64
fn AuthorizeNetAimData__sset_X_DELIM_CHAR (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_DELIM_CHAR = v
    return v
global AuthorizeNetAimData__sv_X_ENCAP_CHAR = 0:i64
# jsig AuthorizeNetAimData__sget_X_ENCAP_CHAR -> i64
fn AuthorizeNetAimData__sget_X_ENCAP_CHAR ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_ENCAP_CHAR)
# jsig AuthorizeNetAimData__sset_X_ENCAP_CHAR i64 -> i64
fn AuthorizeNetAimData__sset_X_ENCAP_CHAR (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_ENCAP_CHAR = v
    return v
global AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR = 0:i64
# jsig AuthorizeNetAimData__sget_X_AUTHENTICATION_INDICATOR -> i64
fn AuthorizeNetAimData__sget_X_AUTHENTICATION_INDICATOR ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR)
# jsig AuthorizeNetAimData__sset_X_AUTHENTICATION_INDICATOR i64 -> i64
fn AuthorizeNetAimData__sset_X_AUTHENTICATION_INDICATOR (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR = v
    return v
global AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE = 0:i64
# jsig AuthorizeNetAimData__sget_X_CARDHOLDER_AUTHENTICATION_VALUE -> i64
fn AuthorizeNetAimData__sget_X_CARDHOLDER_AUTHENTICATION_VALUE ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE)
# jsig AuthorizeNetAimData__sset_X_CARDHOLDER_AUTHENTICATION_VALUE i64 -> i64
fn AuthorizeNetAimData__sset_X_CARDHOLDER_AUTHENTICATION_VALUE (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE = v
    return v
global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM = 0:i64
# jsig AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_NUM -> i64
fn AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_NUM ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM)
# jsig AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_NUM i64 -> i64
fn AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_NUM (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM = v
    return v
global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE = 0:i64
# jsig AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_STATE -> i64
fn AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_STATE ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE)
# jsig AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_STATE i64 -> i64
fn AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_STATE (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE = v
    return v
global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB = 0:i64
# jsig AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_DOB -> i64
fn AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_DOB ()
    returning i64
    (AuthorizeNetAimData__clinit)
    return (deref AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB)
# jsig AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_DOB i64 -> i64
fn AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_DOB (v)
    returning i64
    let v = (jI v)
    (AuthorizeNetAimData__clinit)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB = v
    return v
# jsig AuthorizeNetAimData__clinit -> i64
fn AuthorizeNetAimData__clinit ()
    returning i64
    if ((deref AuthorizeNetAimData__sinit) != 0:i64)
        return 0:i64
    AuthorizeNetAimData__sinit = 1:i64
    (Object__clinit)
    AuthorizeNetAimData__sv_X_DELIM_DATA = (jr_str "x_delim_data")
    AuthorizeNetAimData__sv_X_DELIM_CHAR = (jr_str "x_delim_char")
    AuthorizeNetAimData__sv_X_ENCAP_CHAR = (jr_str "x_encap_char")
    AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR = (jr_str "x_authentication_indicator")
    AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE = (jr_str "x_cardholder_authentication_value")
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM = (jr_str "x_drivers_license_num")
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE = (jr_str "x_drivers_license_state")
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB = (jr_str "x_drivers_license_dob")
    return 0:i64
# jsig AuthorizeNetAimData__initFields i64 -> i64
fn AuthorizeNetAimData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AuthorizeNetAimData__init_0 i64 -> i64
fn AuthorizeNetAimData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthorizeNetAimData__initFields this)
    return 0:i64
# jsig AuthorizeNetAimData__new_0 -> i64
fn AuthorizeNetAimData__new_0 ()
    returning i64
    (AuthorizeNetAimData__clinit)
    local this : i64 = (jnew (deref jcid_AuthorizeNetAimData) (deref jsize_AuthorizeNetAimData))
    (AuthorizeNetAimData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


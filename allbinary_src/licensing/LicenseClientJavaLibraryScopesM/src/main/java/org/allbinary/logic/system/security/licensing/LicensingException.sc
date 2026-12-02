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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LicensingException extends Exception
global LicensingException__sinit = 0:i64
global LicensingException__sv_serialVersionUID = 0:i64
# jsig LicensingException__sget_serialVersionUID -> i64
fn LicensingException__sget_serialVersionUID ()
    returning i64
    (LicensingException__clinit)
    return (deref LicensingException__sv_serialVersionUID)
# jsig LicensingException__sset_serialVersionUID i64 -> i64
fn LicensingException__sset_serialVersionUID (v)
    returning i64
    let v = (jI v)
    (LicensingException__clinit)
    LicensingException__sv_serialVersionUID = v
    return v
# jsig LicensingException__clinit -> i64
fn LicensingException__clinit ()
    returning i64
    if ((deref LicensingException__sinit) != 0:i64)
        return 0:i64
    LicensingException__sinit = 1:i64
    (Exception__clinit)
    LicensingException__sv_serialVersionUID = 1:i64
    return 0:i64
# jsig LicensingException__initFields i64 -> i64
fn LicensingException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicensingException__init_0 i64 -> i64
fn LicensingException__init_0 (this)
    returning i64
    let this = (jI this)
    (Exception__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicensingException__initFields this)
    return 0:i64
# jsig LicensingException__new_0 -> i64
fn LicensingException__new_0 ()
    returning i64
    (LicensingException__clinit)
    local this : i64 = (jnew (deref jcid_LicensingException) (deref jsize_LicensingException))
    (LicensingException__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicensingException__init_1 i64 i64 -> i64
fn LicensingException__init_1 (this p_msg)
    returning i64
    let this = (jI this)
    let p_msg = (jI p_msg)
    local l_msg : i64 = p_msg
    (Exception__init_1 this (deref l_msg))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicensingException__initFields this)
    return 0:i64
# jsig LicensingException__new_1 i64 -> i64
fn LicensingException__new_1 (p_msg)
    returning i64
    let p_msg = (jI p_msg)
    (LicensingException__clinit)
    local this : i64 = (jnew (deref jcid_LicensingException) (deref jsize_LicensingException))
    (LicensingException__init_1 (deref this) p_msg)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


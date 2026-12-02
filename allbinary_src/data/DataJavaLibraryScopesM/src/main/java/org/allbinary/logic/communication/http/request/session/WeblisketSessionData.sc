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
# jpackage org.allbinary.logic.communication.http.request.session
# jclass WeblisketSessionData extends Object
global WeblisketSessionData__sinit = 0:i64
global WeblisketSessionData__sv_INVALIDATESESSION = 0:i64
# jsig WeblisketSessionData__sget_INVALIDATESESSION -> i64
fn WeblisketSessionData__sget_INVALIDATESESSION ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_INVALIDATESESSION)
# jsig WeblisketSessionData__sset_INVALIDATESESSION i64 -> i64
fn WeblisketSessionData__sset_INVALIDATESESSION (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_INVALIDATESESSION = v
    return v
global WeblisketSessionData__sv_ATTEMPTS = 0:i64
# jsig WeblisketSessionData__sget_ATTEMPTS -> i64
fn WeblisketSessionData__sget_ATTEMPTS ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_ATTEMPTS)
# jsig WeblisketSessionData__sset_ATTEMPTS i64 -> i64
fn WeblisketSessionData__sset_ATTEMPTS (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_ATTEMPTS = v
    return v
global WeblisketSessionData__sv_TIMEOUT = 0:i64
# jsig WeblisketSessionData__sget_TIMEOUT -> i64
fn WeblisketSessionData__sget_TIMEOUT ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_TIMEOUT)
# jsig WeblisketSessionData__sset_TIMEOUT i64 -> i64
fn WeblisketSessionData__sset_TIMEOUT (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_TIMEOUT = v
    return v
global WeblisketSessionData__sv_REMOVABLEUSERNAME = 0:i64
# jsig WeblisketSessionData__sget_REMOVABLEUSERNAME -> i64
fn WeblisketSessionData__sget_REMOVABLEUSERNAME ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_REMOVABLEUSERNAME)
# jsig WeblisketSessionData__sset_REMOVABLEUSERNAME i64 -> i64
fn WeblisketSessionData__sset_REMOVABLEUSERNAME (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_REMOVABLEUSERNAME = v
    return v
global WeblisketSessionData__sv_REMOVABLEPASSWORD = 0:i64
# jsig WeblisketSessionData__sget_REMOVABLEPASSWORD -> i64
fn WeblisketSessionData__sget_REMOVABLEPASSWORD ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_REMOVABLEPASSWORD)
# jsig WeblisketSessionData__sset_REMOVABLEPASSWORD i64 -> i64
fn WeblisketSessionData__sset_REMOVABLEPASSWORD (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_REMOVABLEPASSWORD = v
    return v
global WeblisketSessionData__sv_REMOVABLENEWPASSWORD = 0:i64
# jsig WeblisketSessionData__sget_REMOVABLENEWPASSWORD -> i64
fn WeblisketSessionData__sget_REMOVABLENEWPASSWORD ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_REMOVABLENEWPASSWORD)
# jsig WeblisketSessionData__sset_REMOVABLENEWPASSWORD i64 -> i64
fn WeblisketSessionData__sset_REMOVABLENEWPASSWORD (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_REMOVABLENEWPASSWORD = v
    return v
global WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD = 0:i64
# jsig WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD -> i64
fn WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD)
# jsig WeblisketSessionData__sset_REMOVABLEREENTERNEWPASSWORD i64 -> i64
fn WeblisketSessionData__sset_REMOVABLEREENTERNEWPASSWORD (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD = v
    return v
global WeblisketSessionData__sv_AUTHENTICATED = 0:i64
# jsig WeblisketSessionData__sget_AUTHENTICATED -> i64
fn WeblisketSessionData__sget_AUTHENTICATED ()
    returning i64
    (WeblisketSessionData__clinit)
    return (deref WeblisketSessionData__sv_AUTHENTICATED)
# jsig WeblisketSessionData__sset_AUTHENTICATED i64 -> i64
fn WeblisketSessionData__sset_AUTHENTICATED (v)
    returning i64
    let v = (jI v)
    (WeblisketSessionData__clinit)
    WeblisketSessionData__sv_AUTHENTICATED = v
    return v
# jsig WeblisketSessionData__clinit -> i64
fn WeblisketSessionData__clinit ()
    returning i64
    if ((deref WeblisketSessionData__sinit) != 0:i64)
        return 0:i64
    WeblisketSessionData__sinit = 1:i64
    (Object__clinit)
    WeblisketSessionData__sv_INVALIDATESESSION = (jr_str "SESSION_INVALIDATE_SESSION")
    WeblisketSessionData__sv_ATTEMPTS = (jr_str "SESSION_ATTEMPTS")
    WeblisketSessionData__sv_TIMEOUT = (jr_str "SESSION_TIMEOUT")
    WeblisketSessionData__sv_REMOVABLEUSERNAME = (jr_str "SESSION_REMOVABLE_USER_NAME")
    WeblisketSessionData__sv_REMOVABLEPASSWORD = (jr_str "SESSION_REMOVABLE_PASSWORD")
    WeblisketSessionData__sv_REMOVABLENEWPASSWORD = (jr_str "SESSION_REMOVABLE_NEW_PASSWORD")
    WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD = (jr_str "SESSION_REMOVABLE_REENTER_NEW_PASSWORD")
    WeblisketSessionData__sv_AUTHENTICATED = (jr_str "SESSION_AUTHENTICATED")
    return 0:i64
# jsig WeblisketSessionData__initFields i64 -> i64
fn WeblisketSessionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WeblisketSessionData__init_0 i64 -> i64
fn WeblisketSessionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeblisketSessionData__initFields this)
    return 0:i64
# jsig WeblisketSessionData__new_0 -> i64
fn WeblisketSessionData__new_0 ()
    returning i64
    (WeblisketSessionData__clinit)
    local this : i64 = (jnew (deref jcid_WeblisketSessionData) (deref jsize_WeblisketSessionData))
    (WeblisketSessionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


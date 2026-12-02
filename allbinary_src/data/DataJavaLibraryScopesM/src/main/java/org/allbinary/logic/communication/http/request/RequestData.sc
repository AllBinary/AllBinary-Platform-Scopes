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
# jpackage org.allbinary.logic.communication.http.request
# jclass RequestData extends Object
global RequestData__sinit = 0:i64
global RequestData__sv_REQUEST = 0:i64
# jsig RequestData__sget_REQUEST -> i64
fn RequestData__sget_REQUEST ()
    returning i64
    (RequestData__clinit)
    return (deref RequestData__sv_REQUEST)
# jsig RequestData__sset_REQUEST i64 -> i64
fn RequestData__sset_REQUEST (v)
    returning i64
    let v = (jI v)
    (RequestData__clinit)
    RequestData__sv_REQUEST = v
    return v
global RequestData__sv_PARAMETER = 0:i64
# jsig RequestData__sget_PARAMETER -> i64
fn RequestData__sget_PARAMETER ()
    returning i64
    (RequestData__clinit)
    return (deref RequestData__sv_PARAMETER)
# jsig RequestData__sset_PARAMETER i64 -> i64
fn RequestData__sset_PARAMETER (v)
    returning i64
    let v = (jI v)
    (RequestData__clinit)
    RequestData__sv_PARAMETER = v
    return v
global RequestData__sv_VIEWS = 0:i64
# jsig RequestData__sget_VIEWS -> i64
fn RequestData__sget_VIEWS ()
    returning i64
    (RequestData__clinit)
    return (deref RequestData__sv_VIEWS)
# jsig RequestData__sset_VIEWS i64 -> i64
fn RequestData__sset_VIEWS (v)
    returning i64
    let v = (jI v)
    (RequestData__clinit)
    RequestData__sv_VIEWS = v
    return v
global RequestData__sv_VISITORS = 0:i64
# jsig RequestData__sget_VISITORS -> i64
fn RequestData__sget_VISITORS ()
    returning i64
    (RequestData__clinit)
    return (deref RequestData__sv_VISITORS)
# jsig RequestData__sset_VISITORS i64 -> i64
fn RequestData__sset_VISITORS (v)
    returning i64
    let v = (jI v)
    (RequestData__clinit)
    RequestData__sv_VISITORS = v
    return v
# jsig RequestData__clinit -> i64
fn RequestData__clinit ()
    returning i64
    if ((deref RequestData__sinit) != 0:i64)
        return 0:i64
    RequestData__sinit = 1:i64
    (Object__clinit)
    RequestData__sv_REQUEST = (jr_str "REQUESTDATA_REQUEST")
    RequestData__sv_PARAMETER = (jr_str "REQUESTDATA_PARAMETER")
    RequestData__sv_VIEWS = (jr_str "REQUESTDATA_VIEWS")
    RequestData__sv_VISITORS = (jr_str "REQUESTDATA_VISITORS")
    return 0:i64
# jsig RequestData__initFields i64 -> i64
fn RequestData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RequestData__init_0 i64 -> i64
fn RequestData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestData__initFields this)
    return 0:i64
# jsig RequestData__new_0 -> i64
fn RequestData__new_0 ()
    returning i64
    (RequestData__clinit)
    local this : i64 = (jnew (deref jcid_RequestData) (deref jsize_RequestData))
    (RequestData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


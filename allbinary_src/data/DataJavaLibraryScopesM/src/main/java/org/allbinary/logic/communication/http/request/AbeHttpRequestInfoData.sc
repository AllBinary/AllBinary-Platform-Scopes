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
# jclass AbeHttpRequestInfoData extends Object
# jfield AbeHttpRequestInfoData HTTP_USER_AGENT REMOTE_ADDRESS REMOTE_HOST REMOTE_HOST_BY_ADDRESS REMOTE_PORT REQUEST_FILE_PATH
global AbeHttpRequestInfoData__sinit = 0:i64
global AbeHttpRequestInfoData__sv_instance = 0:i64
# jsig AbeHttpRequestInfoData__sget_instance -> i64
fn AbeHttpRequestInfoData__sget_instance ()
    returning i64
    (AbeHttpRequestInfoData__clinit)
    return (deref AbeHttpRequestInfoData__sv_instance)
# jsig AbeHttpRequestInfoData__sset_instance i64 -> i64
fn AbeHttpRequestInfoData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbeHttpRequestInfoData__clinit)
    AbeHttpRequestInfoData__sv_instance = v
    return v
# jsig AbeHttpRequestInfoData__clinit -> i64
fn AbeHttpRequestInfoData__clinit ()
    returning i64
    if ((deref AbeHttpRequestInfoData__sinit) != 0:i64)
        return 0:i64
    AbeHttpRequestInfoData__sinit = 1:i64
    (Object__clinit)
    AbeHttpRequestInfoData__sv_instance = (AbeHttpRequestInfoData__new_0)
    return 0:i64
# jsig AbeHttpRequestInfoData__initFields i64 -> i64
fn AbeHttpRequestInfoData__initFields (this)
    returning i64
    let this = (jI this)
    (AbeHttpRequestInfoData__uset_HTTP_USER_AGENT this (jr_str "HTTP_USER_AGENT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__uset_REMOTE_ADDRESS this (jr_str "REMOTE_ADDRESS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__uset_REMOTE_HOST this (jr_str "REMOTE_HOST"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__uset_REMOTE_HOST_BY_ADDRESS this (jr_str "REMOTE_HOST_BY_ADDRESS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__uset_REMOTE_PORT this (jr_str "REMOTE_PORT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__uset_REQUEST_FILE_PATH this (jr_str "REQUEST_FILE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeHttpRequestInfoData__s_getInstance_0 -> i64
fn AbeHttpRequestInfoData__s_getInstance_0 ()
    returning i64
    (AbeHttpRequestInfoData__clinit)
    return (AbeHttpRequestInfoData__sget_instance)
# jsig AbeHttpRequestInfoData__init_0 i64 -> i64
fn AbeHttpRequestInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfoData__initFields this)
    return 0:i64
# jsig AbeHttpRequestInfoData__new_0 -> i64
fn AbeHttpRequestInfoData__new_0 ()
    returning i64
    (AbeHttpRequestInfoData__clinit)
    local this : i64 = (jnew (deref jcid_AbeHttpRequestInfoData) (deref jsize_AbeHttpRequestInfoData))
    (AbeHttpRequestInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


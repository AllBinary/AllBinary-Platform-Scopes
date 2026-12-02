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
# jpackage org.allbinary.logic.communication.http
# jclass AcceptableResponseFactory extends Object
# jfield AcceptableResponseFactory HTML WML VXML
global AcceptableResponseFactory__sinit = 0:i64
global AcceptableResponseFactory__sv_instance = 0:i64
# jsig AcceptableResponseFactory__sget_instance -> i64
fn AcceptableResponseFactory__sget_instance ()
    returning i64
    (AcceptableResponseFactory__clinit)
    return (deref AcceptableResponseFactory__sv_instance)
# jsig AcceptableResponseFactory__sset_instance i64 -> i64
fn AcceptableResponseFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AcceptableResponseFactory__clinit)
    AcceptableResponseFactory__sv_instance = v
    return v
# jsig AcceptableResponseFactory__clinit -> i64
fn AcceptableResponseFactory__clinit ()
    returning i64
    if ((deref AcceptableResponseFactory__sinit) != 0:i64)
        return 0:i64
    AcceptableResponseFactory__sinit = 1:i64
    (Object__clinit)
    AcceptableResponseFactory__sv_instance = (AcceptableResponseFactory__new_0)
    return 0:i64
# jsig AcceptableResponseFactory__initFields i64 -> i64
fn AcceptableResponseFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AcceptableResponseFactory__uset_HTML this (AcceptableResponse__new_3 (jr_str "text/html") (jr_str "html") 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponseFactory__uset_WML this (AcceptableResponse__new_3 (jr_str "text/wml") (jr_str "wml") 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponseFactory__uset_VXML this (AcceptableResponse__new_3 (jr_str "text/vxml") (jr_str "vxml") 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponseFactory__init_0 i64 -> i64
fn AcceptableResponseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AcceptableResponseFactory__initFields this)
# jsig AcceptableResponseFactory__new_0 -> i64
fn AcceptableResponseFactory__new_0 ()
    returning i64
    (AcceptableResponseFactory__clinit)
    local this : i64 = (jnew (deref jcid_AcceptableResponseFactory) (deref jsize_AcceptableResponseFactory))
    (AcceptableResponseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AcceptableResponseFactory__s_getInstance_0 -> i64
fn AcceptableResponseFactory__s_getInstance_0 ()
    returning i64
    (AcceptableResponseFactory__clinit)
    return (AcceptableResponseFactory__sget_instance)


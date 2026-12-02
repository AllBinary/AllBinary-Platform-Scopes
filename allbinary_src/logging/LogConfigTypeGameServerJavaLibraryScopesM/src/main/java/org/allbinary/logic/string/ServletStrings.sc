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
# jpackage org.allbinary.logic.string
# jclass ServletStrings extends Object
# jfield ServletStrings DOPOST DOGET REQUEST_EXCEPTION
global ServletStrings__sinit = 0:i64
global ServletStrings__sv_instance = 0:i64
# jsig ServletStrings__sget_instance -> i64
fn ServletStrings__sget_instance ()
    returning i64
    (ServletStrings__clinit)
    return (deref ServletStrings__sv_instance)
# jsig ServletStrings__sset_instance i64 -> i64
fn ServletStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (ServletStrings__clinit)
    ServletStrings__sv_instance = v
    return v
# jsig ServletStrings__clinit -> i64
fn ServletStrings__clinit ()
    returning i64
    if ((deref ServletStrings__sinit) != 0:i64)
        return 0:i64
    ServletStrings__sinit = 1:i64
    (Object__clinit)
    ServletStrings__sv_instance = (ServletStrings__new_0)
    return 0:i64
# jsig ServletStrings__initFields i64 -> i64
fn ServletStrings__initFields (this)
    returning i64
    let this = (jI this)
    (ServletStrings__uset_DOPOST this (jr_str "doPost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ServletStrings__uset_DOGET this (jr_str "doGet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ServletStrings__uset_REQUEST_EXCEPTION this (jr_str "Request Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ServletStrings__init_0 i64 -> i64
fn ServletStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ServletStrings__initFields this)
# jsig ServletStrings__new_0 -> i64
fn ServletStrings__new_0 ()
    returning i64
    (ServletStrings__clinit)
    local this : i64 = (jnew (deref jcid_ServletStrings) (deref jsize_ServletStrings))
    (ServletStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ServletStrings__s_getInstance_0 -> i64
fn ServletStrings__s_getInstance_0 ()
    returning i64
    (ServletStrings__clinit)
    return (ServletStrings__sget_instance)


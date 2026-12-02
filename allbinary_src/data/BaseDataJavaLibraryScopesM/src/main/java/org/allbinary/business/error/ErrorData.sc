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
# jpackage org.allbinary.business.error
# jclass ErrorData extends Object
# jfield ErrorData NAME TEXT
global ErrorData__sinit = 0:i64
global ErrorData__sv_instance = 0:i64
# jsig ErrorData__sget_instance -> i64
fn ErrorData__sget_instance ()
    returning i64
    (ErrorData__clinit)
    return (deref ErrorData__sv_instance)
# jsig ErrorData__sset_instance i64 -> i64
fn ErrorData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ErrorData__clinit)
    ErrorData__sv_instance = v
    return v
# jsig ErrorData__clinit -> i64
fn ErrorData__clinit ()
    returning i64
    if ((deref ErrorData__sinit) != 0:i64)
        return 0:i64
    ErrorData__sinit = 1:i64
    (Object__clinit)
    ErrorData__sv_instance = (ErrorData__new_0)
    return 0:i64
# jsig ErrorData__initFields i64 -> i64
fn ErrorData__initFields (this)
    returning i64
    let this = (jI this)
    (ErrorData__uset_NAME this (jr_str "ERROR_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ErrorData__uset_TEXT this (jr_str "ERROR_TEXT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ErrorData__s_getInstance_0 -> i64
fn ErrorData__s_getInstance_0 ()
    returning i64
    (ErrorData__clinit)
    return (ErrorData__sget_instance)
# jsig ErrorData__init_0 i64 -> i64
fn ErrorData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ErrorData__initFields this)
    return 0:i64
# jsig ErrorData__new_0 -> i64
fn ErrorData__new_0 ()
    returning i64
    (ErrorData__clinit)
    local this : i64 = (jnew (deref jcid_ErrorData) (deref jsize_ErrorData))
    (ErrorData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


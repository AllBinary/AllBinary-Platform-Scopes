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
# jpackage org.allbinary.logic.io
# jclass InputTypeData extends Object
# jfield InputTypeData NAME
global InputTypeData__sinit = 0:i64
global InputTypeData__sv_instance = 0:i64
# jsig InputTypeData__sget_instance -> i64
fn InputTypeData__sget_instance ()
    returning i64
    (InputTypeData__clinit)
    return (deref InputTypeData__sv_instance)
# jsig InputTypeData__sset_instance i64 -> i64
fn InputTypeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputTypeData__clinit)
    InputTypeData__sv_instance = v
    return v
# jsig InputTypeData__clinit -> i64
fn InputTypeData__clinit ()
    returning i64
    if ((deref InputTypeData__sinit) != 0:i64)
        return 0:i64
    InputTypeData__sinit = 1:i64
    (Object__clinit)
    InputTypeData__sv_instance = (InputTypeData__new_0)
    return 0:i64
# jsig InputTypeData__initFields i64 -> i64
fn InputTypeData__initFields (this)
    returning i64
    let this = (jI this)
    (InputTypeData__uset_NAME this (jr_str "INPUT_TYPE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputTypeData__s_getInstance_0 -> i64
fn InputTypeData__s_getInstance_0 ()
    returning i64
    (InputTypeData__clinit)
    return (InputTypeData__sget_instance)
# jsig InputTypeData__init_0 i64 -> i64
fn InputTypeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputTypeData__initFields this)
    return 0:i64
# jsig InputTypeData__new_0 -> i64
fn InputTypeData__new_0 ()
    returning i64
    (InputTypeData__clinit)
    local this : i64 = (jnew (deref jcid_InputTypeData) (deref jsize_InputTypeData))
    (InputTypeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


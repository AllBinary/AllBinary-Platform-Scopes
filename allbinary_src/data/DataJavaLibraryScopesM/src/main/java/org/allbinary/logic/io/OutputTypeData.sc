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
# jclass OutputTypeData extends Object
# jfield OutputTypeData NAME
global OutputTypeData__sinit = 0:i64
global OutputTypeData__sv_instance = 0:i64
# jsig OutputTypeData__sget_instance -> i64
fn OutputTypeData__sget_instance ()
    returning i64
    (OutputTypeData__clinit)
    return (deref OutputTypeData__sv_instance)
# jsig OutputTypeData__sset_instance i64 -> i64
fn OutputTypeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (OutputTypeData__clinit)
    OutputTypeData__sv_instance = v
    return v
# jsig OutputTypeData__clinit -> i64
fn OutputTypeData__clinit ()
    returning i64
    if ((deref OutputTypeData__sinit) != 0:i64)
        return 0:i64
    OutputTypeData__sinit = 1:i64
    (Object__clinit)
    OutputTypeData__sv_instance = (OutputTypeData__new_0)
    return 0:i64
# jsig OutputTypeData__initFields i64 -> i64
fn OutputTypeData__initFields (this)
    returning i64
    let this = (jI this)
    (OutputTypeData__uset_NAME this (jr_str "OUTPUT_TYPE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OutputTypeData__init_0 i64 -> i64
fn OutputTypeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OutputTypeData__initFields this)
    return 0:i64
# jsig OutputTypeData__new_0 -> i64
fn OutputTypeData__new_0 ()
    returning i64
    (OutputTypeData__clinit)
    local this : i64 = (jnew (deref jcid_OutputTypeData) (deref jsize_OutputTypeData))
    (OutputTypeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OutputTypeData__s_getInstance_0 -> i64
fn OutputTypeData__s_getInstance_0 ()
    returning i64
    (OutputTypeData__clinit)
    return (OutputTypeData__sget_instance)


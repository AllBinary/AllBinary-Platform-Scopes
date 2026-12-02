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
# jpackage org.allbinary.data.tables
# jclass TableDataFactory extends Object
# jfield TableDataFactory INTEGER_MAX_VALUE_STRING ZERO_STRING
global TableDataFactory__sinit = 0:i64
global TableDataFactory__sv_instance = 0:i64
# jsig TableDataFactory__sget_instance -> i64
fn TableDataFactory__sget_instance ()
    returning i64
    (TableDataFactory__clinit)
    return (deref TableDataFactory__sv_instance)
# jsig TableDataFactory__sset_instance i64 -> i64
fn TableDataFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TableDataFactory__clinit)
    TableDataFactory__sv_instance = v
    return v
# jsig TableDataFactory__clinit -> i64
fn TableDataFactory__clinit ()
    returning i64
    if ((deref TableDataFactory__sinit) != 0:i64)
        return 0:i64
    TableDataFactory__sinit = 1:i64
    (Object__clinit)
    TableDataFactory__sv_instance = (TableDataFactory__new_0)
    return 0:i64
# jsig TableDataFactory__initFields i64 -> i64
fn TableDataFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TableDataFactory__uset_INTEGER_MAX_VALUE_STRING this (jr_strOfLong (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TableDataFactory__uset_ZERO_STRING this (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableDataFactory__init_0 i64 -> i64
fn TableDataFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TableDataFactory__initFields this)
# jsig TableDataFactory__new_0 -> i64
fn TableDataFactory__new_0 ()
    returning i64
    (TableDataFactory__clinit)
    local this : i64 = (jnew (deref jcid_TableDataFactory) (deref jsize_TableDataFactory))
    (TableDataFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TableDataFactory__s_getInstance_0 -> i64
fn TableDataFactory__s_getInstance_0 ()
    returning i64
    (TableDataFactory__clinit)
    return (TableDataFactory__sget_instance)


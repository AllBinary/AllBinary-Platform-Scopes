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
# jpackage org.allbinary.logic.io.path
# jclass AbPathData extends Object
# jfield AbPathData EXTENSION_SEP SEPARATORCHAR SEPARATOR
global AbPathData__sinit = 0:i64
global AbPathData__sv_instance = 0:i64
# jsig AbPathData__sget_instance -> i64
fn AbPathData__sget_instance ()
    returning i64
    (AbPathData__clinit)
    return (deref AbPathData__sv_instance)
# jsig AbPathData__sset_instance i64 -> i64
fn AbPathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbPathData__clinit)
    AbPathData__sv_instance = v
    return v
# jsig AbPathData__clinit -> i64
fn AbPathData__clinit ()
    returning i64
    if ((deref AbPathData__sinit) != 0:i64)
        return 0:i64
    AbPathData__sinit = 1:i64
    (Object__clinit)
    AbPathData__sv_instance = (AbPathData__new_0)
    return 0:i64
# jsig AbPathData__initFields i64 -> i64
fn AbPathData__initFields (this)
    returning i64
    let this = (jI this)
    (AbPathData__uset_EXTENSION_SEP this (jgetf_PERIOD (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__uset_SEPARATORCHAR this 47:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__uset_SEPARATOR this (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPathData__s_getInstance_0 -> i64
fn AbPathData__s_getInstance_0 ()
    returning i64
    (AbPathData__clinit)
    return (AbPathData__sget_instance)
# jsig AbPathData__init_0 i64 -> i64
fn AbPathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbPathData__initFields this)
    return 0:i64
# jsig AbPathData__new_0 -> i64
fn AbPathData__new_0 ()
    returning i64
    (AbPathData__clinit)
    local this : i64 = (jnew (deref jcid_AbPathData) (deref jsize_AbPathData))
    (AbPathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


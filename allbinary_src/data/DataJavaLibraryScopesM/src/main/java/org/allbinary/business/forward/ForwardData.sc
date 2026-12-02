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
# jpackage org.allbinary.business.forward
# jclass ForwardData extends Object
# jfield ForwardData PAGE NAME VALUE
global ForwardData__sinit = 0:i64
global ForwardData__sv_instance = 0:i64
# jsig ForwardData__sget_instance -> i64
fn ForwardData__sget_instance ()
    returning i64
    (ForwardData__clinit)
    return (deref ForwardData__sv_instance)
# jsig ForwardData__sset_instance i64 -> i64
fn ForwardData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ForwardData__clinit)
    ForwardData__sv_instance = v
    return v
# jsig ForwardData__clinit -> i64
fn ForwardData__clinit ()
    returning i64
    if ((deref ForwardData__sinit) != 0:i64)
        return 0:i64
    ForwardData__sinit = 1:i64
    (Object__clinit)
    ForwardData__sv_instance = (ForwardData__new_0)
    return 0:i64
# jsig ForwardData__initFields i64 -> i64
fn ForwardData__initFields (this)
    returning i64
    let this = (jI this)
    (ForwardData__uset_PAGE this (jr_str "FORWARD_PAGE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ForwardData__uset_NAME this (jr_str "FORWARD_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ForwardData__uset_VALUE this (jr_str "FORWARD_VALUE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ForwardData__init_0 i64 -> i64
fn ForwardData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ForwardData__initFields this)
    return 0:i64
# jsig ForwardData__new_0 -> i64
fn ForwardData__new_0 ()
    returning i64
    (ForwardData__clinit)
    local this : i64 = (jnew (deref jcid_ForwardData) (deref jsize_ForwardData))
    (ForwardData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ForwardData__s_getInstance_0 -> i64
fn ForwardData__s_getInstance_0 ()
    returning i64
    (ForwardData__clinit)
    return (ForwardData__sget_instance)


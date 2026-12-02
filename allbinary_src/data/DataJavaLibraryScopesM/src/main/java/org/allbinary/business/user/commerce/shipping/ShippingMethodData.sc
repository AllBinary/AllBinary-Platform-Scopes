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
# jpackage org.allbinary.business.user.commerce.shipping
# jclass ShippingMethodData extends Object
global ShippingMethodData__sinit = 0:i64
global ShippingMethodData__sv_DESCRIPTION = 0:i64
# jsig ShippingMethodData__sget_DESCRIPTION -> i64
fn ShippingMethodData__sget_DESCRIPTION ()
    returning i64
    (ShippingMethodData__clinit)
    return (deref ShippingMethodData__sv_DESCRIPTION)
# jsig ShippingMethodData__sset_DESCRIPTION i64 -> i64
fn ShippingMethodData__sset_DESCRIPTION (v)
    returning i64
    let v = (jI v)
    (ShippingMethodData__clinit)
    ShippingMethodData__sv_DESCRIPTION = v
    return v
global ShippingMethodData__sv_DEFAULT = 0:i64
# jsig ShippingMethodData__sget_DEFAULT -> i64
fn ShippingMethodData__sget_DEFAULT ()
    returning i64
    (ShippingMethodData__clinit)
    return (deref ShippingMethodData__sv_DEFAULT)
# jsig ShippingMethodData__sset_DEFAULT i64 -> i64
fn ShippingMethodData__sset_DEFAULT (v)
    returning i64
    let v = (jI v)
    (ShippingMethodData__clinit)
    ShippingMethodData__sv_DEFAULT = v
    return v
global ShippingMethodData__sv_NAME = 0:i64
# jsig ShippingMethodData__sget_NAME -> i64
fn ShippingMethodData__sget_NAME ()
    returning i64
    (ShippingMethodData__clinit)
    return (deref ShippingMethodData__sv_NAME)
# jsig ShippingMethodData__sset_NAME i64 -> i64
fn ShippingMethodData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ShippingMethodData__clinit)
    ShippingMethodData__sv_NAME = v
    return v
global ShippingMethodData__sv_GROUP = 0:i64
# jsig ShippingMethodData__sget_GROUP -> i64
fn ShippingMethodData__sget_GROUP ()
    returning i64
    (ShippingMethodData__clinit)
    return (deref ShippingMethodData__sv_GROUP)
# jsig ShippingMethodData__sset_GROUP i64 -> i64
fn ShippingMethodData__sset_GROUP (v)
    returning i64
    let v = (jI v)
    (ShippingMethodData__clinit)
    ShippingMethodData__sv_GROUP = v
    return v
global ShippingMethodData__sv_COST = 0:i64
# jsig ShippingMethodData__sget_COST -> i64
fn ShippingMethodData__sget_COST ()
    returning i64
    (ShippingMethodData__clinit)
    return (deref ShippingMethodData__sv_COST)
# jsig ShippingMethodData__sset_COST i64 -> i64
fn ShippingMethodData__sset_COST (v)
    returning i64
    let v = (jI v)
    (ShippingMethodData__clinit)
    ShippingMethodData__sv_COST = v
    return v
# jsig ShippingMethodData__clinit -> i64
fn ShippingMethodData__clinit ()
    returning i64
    if ((deref ShippingMethodData__sinit) != 0:i64)
        return 0:i64
    ShippingMethodData__sinit = 1:i64
    (Object__clinit)
    ShippingMethodData__sv_DESCRIPTION = (jr_str "SHIPPINGMETHOD_DESCRIPTION")
    ShippingMethodData__sv_DEFAULT = (jr_str "SHIPPINGMETHOD_DEFAULT")
    ShippingMethodData__sv_NAME = (jr_str "SHIPPINGMETHOD_NAME")
    ShippingMethodData__sv_GROUP = (jr_str "SHIPPINGMETHOD_GROUP")
    ShippingMethodData__sv_COST = (jr_str "SHIPPINGMETHOD_COST")
    return 0:i64
# jsig ShippingMethodData__initFields i64 -> i64
fn ShippingMethodData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingMethodData__init_0 i64 -> i64
fn ShippingMethodData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodData__initFields this)
    return 0:i64
# jsig ShippingMethodData__new_0 -> i64
fn ShippingMethodData__new_0 ()
    returning i64
    (ShippingMethodData__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethodData) (deref jsize_ShippingMethodData))
    (ShippingMethodData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


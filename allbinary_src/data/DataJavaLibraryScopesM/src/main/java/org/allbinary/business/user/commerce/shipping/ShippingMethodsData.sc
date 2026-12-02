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
# jclass ShippingMethodsData extends Object
global ShippingMethodsData__sinit = 0:i64
global ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES = 0:i64
# jsig ShippingMethodsData__sget_SHIPPINGMETHODSORDERSUMMARIES -> i64
fn ShippingMethodsData__sget_SHIPPINGMETHODSORDERSUMMARIES ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES)
# jsig ShippingMethodsData__sset_SHIPPINGMETHODSORDERSUMMARIES i64 -> i64
fn ShippingMethodsData__sset_SHIPPINGMETHODSORDERSUMMARIES (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES = v
    return v
global ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY = 0:i64
# jsig ShippingMethodsData__sget_SHIPPINGMETHODORDERSUMMARY -> i64
fn ShippingMethodsData__sget_SHIPPINGMETHODORDERSUMMARY ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY)
# jsig ShippingMethodsData__sset_SHIPPINGMETHODORDERSUMMARY i64 -> i64
fn ShippingMethodsData__sset_SHIPPINGMETHODORDERSUMMARY (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY = v
    return v
global ShippingMethodsData__sv_SHIPPINGMETHODS = 0:i64
# jsig ShippingMethodsData__sget_SHIPPINGMETHODS -> i64
fn ShippingMethodsData__sget_SHIPPINGMETHODS ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_SHIPPINGMETHODS)
# jsig ShippingMethodsData__sset_SHIPPINGMETHODS i64 -> i64
fn ShippingMethodsData__sset_SHIPPINGMETHODS (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_SHIPPINGMETHODS = v
    return v
global ShippingMethodsData__sv_NAME = 0:i64
# jsig ShippingMethodsData__sget_NAME -> i64
fn ShippingMethodsData__sget_NAME ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_NAME)
# jsig ShippingMethodsData__sset_NAME i64 -> i64
fn ShippingMethodsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_NAME = v
    return v
global ShippingMethodsData__sv_SHIPPINGCOST = 0:i64
# jsig ShippingMethodsData__sget_SHIPPINGCOST -> i64
fn ShippingMethodsData__sget_SHIPPINGCOST ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_SHIPPINGCOST)
# jsig ShippingMethodsData__sset_SHIPPINGCOST i64 -> i64
fn ShippingMethodsData__sset_SHIPPINGCOST (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_SHIPPINGCOST = v
    return v
global ShippingMethodsData__sv_TAXRATE = 0:i64
# jsig ShippingMethodsData__sget_TAXRATE -> i64
fn ShippingMethodsData__sget_TAXRATE ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_TAXRATE)
# jsig ShippingMethodsData__sset_TAXRATE i64 -> i64
fn ShippingMethodsData__sset_TAXRATE (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_TAXRATE = v
    return v
global ShippingMethodsData__sv_SUBTOTAL = 0:i64
# jsig ShippingMethodsData__sget_SUBTOTAL -> i64
fn ShippingMethodsData__sget_SUBTOTAL ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_SUBTOTAL)
# jsig ShippingMethodsData__sset_SUBTOTAL i64 -> i64
fn ShippingMethodsData__sset_SUBTOTAL (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_SUBTOTAL = v
    return v
global ShippingMethodsData__sv_TAX = 0:i64
# jsig ShippingMethodsData__sget_TAX -> i64
fn ShippingMethodsData__sget_TAX ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_TAX)
# jsig ShippingMethodsData__sset_TAX i64 -> i64
fn ShippingMethodsData__sset_TAX (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_TAX = v
    return v
global ShippingMethodsData__sv_TOTAL = 0:i64
# jsig ShippingMethodsData__sget_TOTAL -> i64
fn ShippingMethodsData__sget_TOTAL ()
    returning i64
    (ShippingMethodsData__clinit)
    return (deref ShippingMethodsData__sv_TOTAL)
# jsig ShippingMethodsData__sset_TOTAL i64 -> i64
fn ShippingMethodsData__sset_TOTAL (v)
    returning i64
    let v = (jI v)
    (ShippingMethodsData__clinit)
    ShippingMethodsData__sv_TOTAL = v
    return v
# jsig ShippingMethodsData__clinit -> i64
fn ShippingMethodsData__clinit ()
    returning i64
    if ((deref ShippingMethodsData__sinit) != 0:i64)
        return 0:i64
    ShippingMethodsData__sinit = 1:i64
    (Object__clinit)
    ShippingMethodsData__sv_SHIPPINGMETHODSORDERSUMMARIES = (jr_str "SHIPPINGMETHODS_ORDERSUMMARIES")
    ShippingMethodsData__sv_SHIPPINGMETHODORDERSUMMARY = (jr_str "SHIPPINGMETHOD_ORDERSUMMARY")
    ShippingMethodsData__sv_SHIPPINGMETHODS = (jr_str "SHIPPINGMETHODS")
    ShippingMethodsData__sv_NAME = (jr_str "SHIPPINGMETHODS_NAME")
    ShippingMethodsData__sv_SHIPPINGCOST = (jr_str "SHIPPINGMETHOD_SHIPPINGCOST")
    ShippingMethodsData__sv_TAXRATE = (jr_str "SHIPPINGMETHOD_TAXRATE")
    ShippingMethodsData__sv_SUBTOTAL = (jr_str "SHIPPINGMETHOD_SUBTOTAL")
    ShippingMethodsData__sv_TAX = (jr_str "SHIPPINGMETHOD_TAX")
    ShippingMethodsData__sv_TOTAL = (jr_str "SHIPPINGMETHOD_TOTAL")
    return 0:i64
# jsig ShippingMethodsData__initFields i64 -> i64
fn ShippingMethodsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingMethodsData__init_0 i64 -> i64
fn ShippingMethodsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShippingMethodsData__initFields this)
# jsig ShippingMethodsData__new_0 -> i64
fn ShippingMethodsData__new_0 ()
    returning i64
    (ShippingMethodsData__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethodsData) (deref jsize_ShippingMethodsData))
    (ShippingMethodsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


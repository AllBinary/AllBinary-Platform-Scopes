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
# jpackage org.allbinary.business.user.commerce.inventory.order
# jclass OrderData extends Object
global OrderData__sinit = 0:i64
global OrderData__sv_ORDERS = 0:i64
# jsig OrderData__sget_ORDERS -> i64
fn OrderData__sget_ORDERS ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_ORDERS)
# jsig OrderData__sset_ORDERS i64 -> i64
fn OrderData__sset_ORDERS (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_ORDERS = v
    return v
global OrderData__sv_ORDER = 0:i64
# jsig OrderData__sget_ORDER -> i64
fn OrderData__sget_ORDER ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_ORDER)
# jsig OrderData__sset_ORDER i64 -> i64
fn OrderData__sset_ORDER (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_ORDER = v
    return v
global OrderData__sv_ID = 0:i64
# jsig OrderData__sget_ID -> i64
fn OrderData__sget_ID ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_ID)
# jsig OrderData__sset_ID i64 -> i64
fn OrderData__sset_ID (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_ID = v
    return v
global OrderData__sv_CUSTOMERCOMMENT = 0:i64
# jsig OrderData__sget_CUSTOMERCOMMENT -> i64
fn OrderData__sget_CUSTOMERCOMMENT ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_CUSTOMERCOMMENT)
# jsig OrderData__sset_CUSTOMERCOMMENT i64 -> i64
fn OrderData__sset_CUSTOMERCOMMENT (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_CUSTOMERCOMMENT = v
    return v
global OrderData__sv_CUSTOMERCANCELCOMMENT = 0:i64
# jsig OrderData__sget_CUSTOMERCANCELCOMMENT -> i64
fn OrderData__sget_CUSTOMERCANCELCOMMENT ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_CUSTOMERCANCELCOMMENT)
# jsig OrderData__sset_CUSTOMERCANCELCOMMENT i64 -> i64
fn OrderData__sset_CUSTOMERCANCELCOMMENT (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_CUSTOMERCANCELCOMMENT = v
    return v
global OrderData__sv_STORECOMMENT = 0:i64
# jsig OrderData__sget_STORECOMMENT -> i64
fn OrderData__sget_STORECOMMENT ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_STORECOMMENT)
# jsig OrderData__sset_STORECOMMENT i64 -> i64
fn OrderData__sset_STORECOMMENT (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_STORECOMMENT = v
    return v
global OrderData__sv_STORECANCELCOMMENT = 0:i64
# jsig OrderData__sget_STORECANCELCOMMENT -> i64
fn OrderData__sget_STORECANCELCOMMENT ()
    returning i64
    (OrderData__clinit)
    return (deref OrderData__sv_STORECANCELCOMMENT)
# jsig OrderData__sset_STORECANCELCOMMENT i64 -> i64
fn OrderData__sset_STORECANCELCOMMENT (v)
    returning i64
    let v = (jI v)
    (OrderData__clinit)
    OrderData__sv_STORECANCELCOMMENT = v
    return v
# jsig OrderData__clinit -> i64
fn OrderData__clinit ()
    returning i64
    if ((deref OrderData__sinit) != 0:i64)
        return 0:i64
    OrderData__sinit = 1:i64
    (Object__clinit)
    OrderData__sv_ORDERS = (jr_str "ORDERS")
    OrderData__sv_ORDER = (jr_str "ORDER")
    OrderData__sv_ID = (jr_str "ORDER_ID")
    OrderData__sv_CUSTOMERCOMMENT = (jr_str "ORDER_CUSTOMER_COMMENT")
    OrderData__sv_CUSTOMERCANCELCOMMENT = (jr_str "ORDER_CUSTOMER_CANCEL_COMMENT")
    OrderData__sv_STORECOMMENT = (jr_str "ORDER_STORE_COMMENT")
    OrderData__sv_STORECANCELCOMMENT = (jr_str "ORDER_STORE_CANCEL_COMMENT")
    return 0:i64
# jsig OrderData__initFields i64 -> i64
fn OrderData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrderData__init_0 i64 -> i64
fn OrderData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OrderData__initFields this)
# jsig OrderData__new_0 -> i64
fn OrderData__new_0 ()
    returning i64
    (OrderData__clinit)
    local this : i64 = (jnew (deref jcid_OrderData) (deref jsize_OrderData))
    (OrderData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


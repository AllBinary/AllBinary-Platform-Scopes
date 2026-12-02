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
# jpackage org.allbinary.business.user.commerce.inventory.basket
# jclass BasketData extends Object
global BasketData__sinit = 0:i64
global BasketData__sv_BASKET = 0:i64
# jsig BasketData__sget_BASKET -> i64
fn BasketData__sget_BASKET ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_BASKET)
# jsig BasketData__sset_BASKET i64 -> i64
fn BasketData__sset_BASKET (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_BASKET = v
    return v
global BasketData__sv_NAME = 0:i64
# jsig BasketData__sget_NAME -> i64
fn BasketData__sget_NAME ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_NAME)
# jsig BasketData__sset_NAME i64 -> i64
fn BasketData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_NAME = v
    return v
global BasketData__sv_BASKETREVIEW = 0:i64
# jsig BasketData__sget_BASKETREVIEW -> i64
fn BasketData__sget_BASKETREVIEW ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_BASKETREVIEW)
# jsig BasketData__sset_BASKETREVIEW i64 -> i64
fn BasketData__sset_BASKETREVIEW (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_BASKETREVIEW = v
    return v
global BasketData__sv_TOTALWEIGHT = 0:i64
# jsig BasketData__sget_TOTALWEIGHT -> i64
fn BasketData__sget_TOTALWEIGHT ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_TOTALWEIGHT)
# jsig BasketData__sset_TOTALWEIGHT i64 -> i64
fn BasketData__sset_TOTALWEIGHT (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_TOTALWEIGHT = v
    return v
global BasketData__sv_ITEMTOTAL = 0:i64
# jsig BasketData__sget_ITEMTOTAL -> i64
fn BasketData__sget_ITEMTOTAL ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_ITEMTOTAL)
# jsig BasketData__sset_ITEMTOTAL i64 -> i64
fn BasketData__sset_ITEMTOTAL (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_ITEMTOTAL = v
    return v
global BasketData__sv_ITEMTOTALINBASKET = 0:i64
# jsig BasketData__sget_ITEMTOTALINBASKET -> i64
fn BasketData__sget_ITEMTOTALINBASKET ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_ITEMTOTALINBASKET)
# jsig BasketData__sset_ITEMTOTALINBASKET i64 -> i64
fn BasketData__sset_ITEMTOTALINBASKET (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_ITEMTOTALINBASKET = v
    return v
global BasketData__sv_SUBTOTAL = 0:i64
# jsig BasketData__sget_SUBTOTAL -> i64
fn BasketData__sget_SUBTOTAL ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_SUBTOTAL)
# jsig BasketData__sset_SUBTOTAL i64 -> i64
fn BasketData__sset_SUBTOTAL (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_SUBTOTAL = v
    return v
global BasketData__sv_ISEMPTY = 0:i64
# jsig BasketData__sget_ISEMPTY -> i64
fn BasketData__sget_ISEMPTY ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_ISEMPTY)
# jsig BasketData__sset_ISEMPTY i64 -> i64
fn BasketData__sset_ISEMPTY (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_ISEMPTY = v
    return v
global BasketData__sv_INSERT = 0:i64
# jsig BasketData__sget_INSERT -> i64
fn BasketData__sget_INSERT ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_INSERT)
# jsig BasketData__sset_INSERT i64 -> i64
fn BasketData__sset_INSERT (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_INSERT = v
    return v
global BasketData__sv_DELETE = 0:i64
# jsig BasketData__sget_DELETE -> i64
fn BasketData__sget_DELETE ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_DELETE)
# jsig BasketData__sset_DELETE i64 -> i64
fn BasketData__sset_DELETE (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_DELETE = v
    return v
global BasketData__sv_ADJUST = 0:i64
# jsig BasketData__sget_ADJUST -> i64
fn BasketData__sget_ADJUST ()
    returning i64
    (BasketData__clinit)
    return (deref BasketData__sv_ADJUST)
# jsig BasketData__sset_ADJUST i64 -> i64
fn BasketData__sset_ADJUST (v)
    returning i64
    let v = (jI v)
    (BasketData__clinit)
    BasketData__sv_ADJUST = v
    return v
# jsig BasketData__clinit -> i64
fn BasketData__clinit ()
    returning i64
    if ((deref BasketData__sinit) != 0:i64)
        return 0:i64
    BasketData__sinit = 1:i64
    (Object__clinit)
    BasketData__sv_BASKET = (jr_str "BASKET")
    BasketData__sv_NAME = (jr_str "NAME")
    BasketData__sv_BASKETREVIEW = (jr_str "BASKET_REVIEW")
    BasketData__sv_TOTALWEIGHT = (jr_str "BASKET_TOTALWEIGTH")
    BasketData__sv_ITEMTOTAL = (jr_str "BASKET_ITEMTOTAL")
    BasketData__sv_ITEMTOTALINBASKET = (jr_str "BASKET_ITEMTOTALINBASKET")
    BasketData__sv_SUBTOTAL = (jr_str "BASKET_SUBTOTAL")
    BasketData__sv_ISEMPTY = (jr_str "BASKET_ISEMPTY")
    BasketData__sv_INSERT = (jr_str "BASKET_INSERT")
    BasketData__sv_DELETE = (jr_str "BASKET_DELETE")
    BasketData__sv_ADJUST = (jr_str "BASKET_ADJUST")
    return 0:i64
# jsig BasketData__initFields i64 -> i64
fn BasketData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasketData__init_0 i64 -> i64
fn BasketData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketData__initFields this)
    return 0:i64
# jsig BasketData__new_0 -> i64
fn BasketData__new_0 ()
    returning i64
    (BasketData__clinit)
    local this : i64 = (jnew (deref jcid_BasketData) (deref jsize_BasketData))
    (BasketData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


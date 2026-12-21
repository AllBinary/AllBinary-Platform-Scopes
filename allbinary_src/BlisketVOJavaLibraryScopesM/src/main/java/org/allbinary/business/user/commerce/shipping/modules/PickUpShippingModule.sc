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
# jpackage org.allbinary.business.user.commerce.shipping.modules
# jclass PickUpShippingModule extends Object implements ShippingInterface
# jfield PickUpShippingModule commonStrings name description
global PickUpShippingModule__sinit = 0:i64
# jsig PickUpShippingModule__clinit -> i64
fn PickUpShippingModule__clinit ()
    returning i64
    if ((deref PickUpShippingModule__sinit) != 0:i64)
        return 0:i64
    PickUpShippingModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PickUpShippingModule__initFields i64 -> i64
fn PickUpShippingModule__initFields (this)
    returning i64
    let this = (jI this)
    (PickUpShippingModule__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickUpShippingModule__uset_name this (jr_str "No Shipping (For Pickup Orders Only)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickUpShippingModule__uset_description this (jr_str "This shipping method is for pickup orders only."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickUpShippingModule__init_0 i64 -> i64
fn PickUpShippingModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickUpShippingModule__initFields this)
    return 0:i64
# jsig PickUpShippingModule__new_0 -> i64
fn PickUpShippingModule__new_0 ()
    returning i64
    (PickUpShippingModule__clinit)
    local this : i64 = (jnew (deref jcid_PickUpShippingModule) (deref jsize_PickUpShippingModule))
    (PickUpShippingModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickUpShippingModule__m_getCost_1__pO__xOrderInterface i64 i64 -> i64
fn PickUpShippingModule__m_getCost_1__pO__xOrderInterface (this p_order)
    returning i64
    let this = (jI this)
    let p_order = (jI p_order)
    local l_order : i64 = p_order
    return (Money__new_0)
# jsig PickUpShippingModule__m_getDescription_0 i64 -> i64
fn PickUpShippingModule__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (PickUpShippingModule__uget_description this)
# jsig PickUpShippingModule__m_getName_0 i64 -> i64
fn PickUpShippingModule__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (PickUpShippingModule__uget_name this)


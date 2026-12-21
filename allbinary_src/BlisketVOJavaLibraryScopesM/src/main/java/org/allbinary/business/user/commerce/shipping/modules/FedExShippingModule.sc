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
# jclass FedExShippingModule extends Object implements ShippingInterface
# jfield FedExShippingModule name description
global FedExShippingModule__sinit = 0:i64
# jsig FedExShippingModule__clinit -> i64
fn FedExShippingModule__clinit ()
    returning i64
    if ((deref FedExShippingModule__sinit) != 0:i64)
        return 0:i64
    FedExShippingModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FedExShippingModule__initFields i64 -> i64
fn FedExShippingModule__initFields (this)
    returning i64
    let this = (jI this)
    (FedExShippingModule__uset_name this (jr_str "FedEx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FedExShippingModule__uset_description this (jr_str "Fast Mail"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FedExShippingModule__init_0 i64 -> i64
fn FedExShippingModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FedExShippingModule__initFields this)
    return 0:i64
# jsig FedExShippingModule__new_0 -> i64
fn FedExShippingModule__new_0 ()
    returning i64
    (FedExShippingModule__clinit)
    local this : i64 = (jnew (deref jcid_FedExShippingModule) (deref jsize_FedExShippingModule))
    (FedExShippingModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FedExShippingModule__m_getCost_1__pO__xOrderInterface i64 i64 -> i64
fn FedExShippingModule__m_getCost_1__pO__xOrderInterface (this p_order)
    returning i64
    let this = (jI this)
    let p_order = (jI p_order)
    local l_order : i64 = p_order
    return (Money__new_0)
# jsig FedExShippingModule__m_getDescription_0 i64 -> i64
fn FedExShippingModule__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (FedExShippingModule__uget_description this)
# jsig FedExShippingModule__m_getName_0 i64 -> i64
fn FedExShippingModule__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (FedExShippingModule__uget_name this)


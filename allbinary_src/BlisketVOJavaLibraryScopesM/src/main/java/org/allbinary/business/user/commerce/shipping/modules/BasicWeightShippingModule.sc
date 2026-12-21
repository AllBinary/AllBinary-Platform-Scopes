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
# jclass BasicWeightShippingModule extends Object implements ShippingInterface
# jfield BasicWeightShippingModule commonStrings name description
global BasicWeightShippingModule__sinit = 0:i64
# jsig BasicWeightShippingModule__clinit -> i64
fn BasicWeightShippingModule__clinit ()
    returning i64
    if ((deref BasicWeightShippingModule__sinit) != 0:i64)
        return 0:i64
    BasicWeightShippingModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicWeightShippingModule__initFields i64 -> i64
fn BasicWeightShippingModule__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWeightShippingModule__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeightShippingModule__uset_name this (jr_str "Basic Shipping (5 to 7 working days)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeightShippingModule__uset_description this (jr_str "We will soon provide a variety of shipping methods."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeightShippingModule__init_0 i64 -> i64
fn BasicWeightShippingModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeightShippingModule__initFields this)
    return 0:i64
# jsig BasicWeightShippingModule__new_0 -> i64
fn BasicWeightShippingModule__new_0 ()
    returning i64
    (BasicWeightShippingModule__clinit)
    local this : i64 = (jnew (deref jcid_BasicWeightShippingModule) (deref jsize_BasicWeightShippingModule))
    (BasicWeightShippingModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWeightShippingModule__m_getCost_1__pO__xOrderInterface i64 i64 -> i64
fn BasicWeightShippingModule__m_getCost_1__pO__xOrderInterface (this p_order)
    returning i64
    let this = (jI this)
    let p_order = (jI p_order)
    local l_order : i64 = p_order
    local l_basket : i64 = (jm_getBasket_0 (deref l_order))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_money : i64 = (Money__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_money) (jm_getTotalWeight_0 (deref l_basket)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_multiply_1__hI (deref l_money) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_money) (jr_str "3.50"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_money)
# jsig BasicWeightShippingModule__m_getDescription_0 i64 -> i64
fn BasicWeightShippingModule__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWeightShippingModule__uget_description this)
# jsig BasicWeightShippingModule__m_getName_0 i64 -> i64
fn BasicWeightShippingModule__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicWeightShippingModule__uget_name this)


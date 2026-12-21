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
# jclass UpsShippingModule extends Object implements ShippingInterface
# jfield UpsShippingModule name description
global UpsShippingModule__sinit = 0:i64
# jsig UpsShippingModule__clinit -> i64
fn UpsShippingModule__clinit ()
    returning i64
    if ((deref UpsShippingModule__sinit) != 0:i64)
        return 0:i64
    UpsShippingModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UpsShippingModule__initFields i64 -> i64
fn UpsShippingModule__initFields (this)
    returning i64
    let this = (jI this)
    (UpsShippingModule__uset_name this (jr_str "UPS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpsShippingModule__uset_description this (jr_str "Brown Mail"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpsShippingModule__init_0 i64 -> i64
fn UpsShippingModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpsShippingModule__initFields this)
    return 0:i64
# jsig UpsShippingModule__new_0 -> i64
fn UpsShippingModule__new_0 ()
    returning i64
    (UpsShippingModule__clinit)
    local this : i64 = (jnew (deref jcid_UpsShippingModule) (deref jsize_UpsShippingModule))
    (UpsShippingModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpsShippingModule__m_getCost_1__pO__xOrderInterface i64 i64 -> i64
fn UpsShippingModule__m_getCost_1__pO__xOrderInterface (this p_order)
    returning i64
    let this = (jI this)
    let p_order = (jI p_order)
    local l_order : i64 = p_order
    return (Money__new_0)
# jsig UpsShippingModule__m_getDescription_0 i64 -> i64
fn UpsShippingModule__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (UpsShippingModule__uget_description this)
# jsig UpsShippingModule__m_getName_0 i64 -> i64
fn UpsShippingModule__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (UpsShippingModule__uget_name this)


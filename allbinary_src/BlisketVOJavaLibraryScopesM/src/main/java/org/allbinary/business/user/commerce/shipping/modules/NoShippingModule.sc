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
# jclass NoShippingModule extends Object implements ShippingInterface
# jfield NoShippingModule commonStrings name description
global NoShippingModule__sinit = 0:i64
# jsig NoShippingModule__clinit -> i64
fn NoShippingModule__clinit ()
    returning i64
    if ((deref NoShippingModule__sinit) != 0:i64)
        return 0:i64
    NoShippingModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NoShippingModule__initFields i64 -> i64
fn NoShippingModule__initFields (this)
    returning i64
    let this = (jI this)
    (NoShippingModule__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoShippingModule__uset_name this (jr_str "No Shipping"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoShippingModule__uset_description this (jr_str "This shipping method is for items that are not shipped."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoShippingModule__init_0 i64 -> i64
fn NoShippingModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoShippingModule__initFields this)
    return 0:i64
# jsig NoShippingModule__new_0 -> i64
fn NoShippingModule__new_0 ()
    returning i64
    (NoShippingModule__clinit)
    local this : i64 = (jnew (deref jcid_NoShippingModule) (deref jsize_NoShippingModule))
    (NoShippingModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoShippingModule__m_getCost_1__pO__xOrderInterface i64 i64 -> i64
fn NoShippingModule__m_getCost_1__pO__xOrderInterface (this p_order)
    returning i64
    let this = (jI this)
    let p_order = (jI p_order)
    local l_order : i64 = p_order
    return (Money__new_0)
# jsig NoShippingModule__m_getDescription_0 i64 -> i64
fn NoShippingModule__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (NoShippingModule__uget_description this)
# jsig NoShippingModule__m_getName_0 i64 -> i64
fn NoShippingModule__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (NoShippingModule__uget_name this)


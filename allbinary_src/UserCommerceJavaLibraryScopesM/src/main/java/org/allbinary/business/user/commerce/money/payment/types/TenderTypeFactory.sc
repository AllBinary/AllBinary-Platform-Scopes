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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass TenderTypeFactory extends Object
# jfield TenderTypeFactory CREDITCARD CHECK ACH
global TenderTypeFactory__sinit = 0:i64
global TenderTypeFactory__sv_instance = 0:i64
# jsig TenderTypeFactory__sget_instance -> i64
fn TenderTypeFactory__sget_instance ()
    returning i64
    (TenderTypeFactory__clinit)
    return (deref TenderTypeFactory__sv_instance)
# jsig TenderTypeFactory__sset_instance i64 -> i64
fn TenderTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TenderTypeFactory__clinit)
    TenderTypeFactory__sv_instance = v
    return v
# jsig TenderTypeFactory__clinit -> i64
fn TenderTypeFactory__clinit ()
    returning i64
    if ((deref TenderTypeFactory__sinit) != 0:i64)
        return 0:i64
    TenderTypeFactory__sinit = 1:i64
    (Object__clinit)
    TenderTypeFactory__sv_instance = (TenderTypeFactory__new_0)
    return 0:i64
# jsig TenderTypeFactory__initFields i64 -> i64
fn TenderTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TenderTypeFactory__uset_CREDITCARD this (TenderType__new_1 (jr_str "Credit Card")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TenderTypeFactory__uset_CHECK this (TenderType__new_1 (jr_str "Check")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TenderTypeFactory__uset_ACH this (TenderType__new_1 (jr_str "Ach")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TenderTypeFactory__init_0 i64 -> i64
fn TenderTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TenderTypeFactory__initFields this)
# jsig TenderTypeFactory__new_0 -> i64
fn TenderTypeFactory__new_0 ()
    returning i64
    (TenderTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_TenderTypeFactory) (deref jsize_TenderTypeFactory))
    (TenderTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TenderTypeFactory__s_getInstance_0 -> i64
fn TenderTypeFactory__s_getInstance_0 ()
    returning i64
    (TenderTypeFactory__clinit)
    return (TenderTypeFactory__sget_instance)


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
# jclass CreditCardTypeFactory extends Object
# jfield CreditCardTypeFactory VISA MASTERCARD DISCOVER AMERICANEXPRESS
global CreditCardTypeFactory__sinit = 0:i64
global CreditCardTypeFactory__sv_instance = 0:i64
# jsig CreditCardTypeFactory__sget_instance -> i64
fn CreditCardTypeFactory__sget_instance ()
    returning i64
    (CreditCardTypeFactory__clinit)
    return (deref CreditCardTypeFactory__sv_instance)
# jsig CreditCardTypeFactory__sset_instance i64 -> i64
fn CreditCardTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CreditCardTypeFactory__clinit)
    CreditCardTypeFactory__sv_instance = v
    return v
# jsig CreditCardTypeFactory__clinit -> i64
fn CreditCardTypeFactory__clinit ()
    returning i64
    if ((deref CreditCardTypeFactory__sinit) != 0:i64)
        return 0:i64
    CreditCardTypeFactory__sinit = 1:i64
    (Object__clinit)
    CreditCardTypeFactory__sv_instance = (CreditCardTypeFactory__new_0)
    return 0:i64
# jsig CreditCardTypeFactory__initFields i64 -> i64
fn CreditCardTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CreditCardTypeFactory__uset_VISA this (CreditCardType__new_1 (jr_str "Visa")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreditCardTypeFactory__uset_MASTERCARD this (CreditCardType__new_1 (jr_str "MasterCard")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreditCardTypeFactory__uset_DISCOVER this (CreditCardType__new_1 (jr_str "Discover")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreditCardTypeFactory__uset_AMERICANEXPRESS this (CreditCardType__new_1 (jr_str "AMX")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreditCardTypeFactory__init_0 i64 -> i64
fn CreditCardTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CreditCardTypeFactory__initFields this)
# jsig CreditCardTypeFactory__new_0 -> i64
fn CreditCardTypeFactory__new_0 ()
    returning i64
    (CreditCardTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_CreditCardTypeFactory) (deref jsize_CreditCardTypeFactory))
    (CreditCardTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreditCardTypeFactory__s_getInstance_0 -> i64
fn CreditCardTypeFactory__s_getInstance_0 ()
    returning i64
    (CreditCardTypeFactory__clinit)
    return (CreditCardTypeFactory__sget_instance)


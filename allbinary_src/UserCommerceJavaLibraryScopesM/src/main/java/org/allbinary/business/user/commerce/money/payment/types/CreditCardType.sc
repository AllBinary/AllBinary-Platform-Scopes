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
# jclass CreditCardType extends Object
# jfield CreditCardType name
global CreditCardType__sinit = 0:i64
global CreditCardType__sv_MAXLEN = 0:i64
# jsig CreditCardType__sget_MAXLEN -> i64
fn CreditCardType__sget_MAXLEN ()
    returning i64
    (CreditCardType__clinit)
    return (deref CreditCardType__sv_MAXLEN)
# jsig CreditCardType__sset_MAXLEN i64 -> i64
fn CreditCardType__sset_MAXLEN (v)
    returning i64
    let v = (jI v)
    (CreditCardType__clinit)
    CreditCardType__sv_MAXLEN = v
    return v
# jsig CreditCardType__clinit -> i64
fn CreditCardType__clinit ()
    returning i64
    if ((deref CreditCardType__sinit) != 0:i64)
        return 0:i64
    CreditCardType__sinit = 1:i64
    (Object__clinit)
    CreditCardType__sv_MAXLEN = 19:i64
    return 0:i64
# jsig CreditCardType__initFields i64 -> i64
fn CreditCardType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CreditCardType__init_1 i64 i64 -> i64
fn CreditCardType__init_1 (this p_cardType)
    returning i64
    let this = (jI this)
    let p_cardType = (jI p_cardType)
    local l_cardType : i64 = p_cardType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreditCardType__initFields this)
    (CreditCardType__uset_name this (deref l_cardType))
    return 0:i64
# jsig CreditCardType__new_1 i64 -> i64
fn CreditCardType__new_1 (p_cardType)
    returning i64
    let p_cardType = (jI p_cardType)
    (CreditCardType__clinit)
    local this : i64 = (jnew (deref jcid_CreditCardType) (deref jsize_CreditCardType))
    (CreditCardType__init_1 (deref this) p_cardType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreditCardType__m_toString_0 i64 -> i64
fn CreditCardType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (CreditCardType__uget_name this)


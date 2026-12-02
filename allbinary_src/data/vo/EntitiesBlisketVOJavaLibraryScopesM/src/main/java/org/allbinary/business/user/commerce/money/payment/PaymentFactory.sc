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
# jpackage org.allbinary.business.user.commerce.money.payment
# jclass PaymentFactory extends Object
global PaymentFactory__sinit = 0:i64
# jsig PaymentFactory__clinit -> i64
fn PaymentFactory__clinit ()
    returning i64
    if ((deref PaymentFactory__sinit) != 0:i64)
        return 0:i64
    PaymentFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentFactory__initFields i64 -> i64
fn PaymentFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentFactory__init_0 i64 -> i64
fn PaymentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentFactory__initFields this)
    return 0:i64
# jsig PaymentFactory__new_0 -> i64
fn PaymentFactory__new_0 ()
    returning i64
    (PaymentFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentFactory) (deref jsize_PaymentFactory))
    (PaymentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentFactory__s_getInstance_1__pO i64 -> i64
fn PaymentFactory__s_getInstance_1__pO (p_request)
    returning i64
    let p_request = (jI p_request)
    (PaymentFactory__clinit)
    local l_request : i64 = p_request
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (Payment__new_1 (deref l_request))


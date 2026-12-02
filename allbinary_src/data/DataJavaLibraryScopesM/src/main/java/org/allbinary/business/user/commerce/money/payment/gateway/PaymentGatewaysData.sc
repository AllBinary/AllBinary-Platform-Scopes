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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway
# jclass PaymentGatewaysData extends Object
global PaymentGatewaysData__sinit = 0:i64
global PaymentGatewaysData__sv_NAME = 0:i64
# jsig PaymentGatewaysData__sget_NAME -> i64
fn PaymentGatewaysData__sget_NAME ()
    returning i64
    (PaymentGatewaysData__clinit)
    return (deref PaymentGatewaysData__sv_NAME)
# jsig PaymentGatewaysData__sset_NAME i64 -> i64
fn PaymentGatewaysData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (PaymentGatewaysData__clinit)
    PaymentGatewaysData__sv_NAME = v
    return v
# jsig PaymentGatewaysData__clinit -> i64
fn PaymentGatewaysData__clinit ()
    returning i64
    if ((deref PaymentGatewaysData__sinit) != 0:i64)
        return 0:i64
    PaymentGatewaysData__sinit = 1:i64
    (Object__clinit)
    PaymentGatewaysData__sv_NAME = (jr_str "PAYMENTGATEWAYS_NAME")
    return 0:i64
# jsig PaymentGatewaysData__initFields i64 -> i64
fn PaymentGatewaysData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewaysData__init_0 i64 -> i64
fn PaymentGatewaysData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewaysData__initFields this)
    return 0:i64
# jsig PaymentGatewaysData__new_0 -> i64
fn PaymentGatewaysData__new_0 ()
    returning i64
    (PaymentGatewaysData__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewaysData) (deref jsize_PaymentGatewaysData))
    (PaymentGatewaysData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


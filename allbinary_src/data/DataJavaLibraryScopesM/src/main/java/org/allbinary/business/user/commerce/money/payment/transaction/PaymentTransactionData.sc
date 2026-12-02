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
# jpackage org.allbinary.business.user.commerce.money.payment.transaction
# jclass PaymentTransactionData extends Object
global PaymentTransactionData__sinit = 0:i64
global PaymentTransactionData__sv_NAME = 0:i64
# jsig PaymentTransactionData__sget_NAME -> i64
fn PaymentTransactionData__sget_NAME ()
    returning i64
    (PaymentTransactionData__clinit)
    return (deref PaymentTransactionData__sv_NAME)
# jsig PaymentTransactionData__sset_NAME i64 -> i64
fn PaymentTransactionData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (PaymentTransactionData__clinit)
    PaymentTransactionData__sv_NAME = v
    return v
# jsig PaymentTransactionData__clinit -> i64
fn PaymentTransactionData__clinit ()
    returning i64
    if ((deref PaymentTransactionData__sinit) != 0:i64)
        return 0:i64
    PaymentTransactionData__sinit = 1:i64
    (Object__clinit)
    PaymentTransactionData__sv_NAME = (jr_str "PAYMENTTRANSACTION_NAME")
    return 0:i64
# jsig PaymentTransactionData__initFields i64 -> i64
fn PaymentTransactionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentTransactionData__init_0 i64 -> i64
fn PaymentTransactionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionData__initFields this)
    return 0:i64
# jsig PaymentTransactionData__new_0 -> i64
fn PaymentTransactionData__new_0 ()
    returning i64
    (PaymentTransactionData__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTransactionData) (deref jsize_PaymentTransactionData))
    (PaymentTransactionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


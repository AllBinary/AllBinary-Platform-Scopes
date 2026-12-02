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
# jclass PaymentException extends Exception
global PaymentException__sinit = 0:i64
# jsig PaymentException__clinit -> i64
fn PaymentException__clinit ()
    returning i64
    if ((deref PaymentException__sinit) != 0:i64)
        return 0:i64
    PaymentException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig PaymentException__initFields i64 -> i64
fn PaymentException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentException__init_1 i64 i64 -> i64
fn PaymentException__init_1 (this p_error)
    returning i64
    let this = (jI this)
    let p_error = (jI p_error)
    local l_error : i64 = p_error
    (Exception__init_1 this (deref l_error))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentException__initFields this)
    return 0:i64
# jsig PaymentException__new_1 i64 -> i64
fn PaymentException__new_1 (p_error)
    returning i64
    let p_error = (jI p_error)
    (PaymentException__clinit)
    local this : i64 = (jnew (deref jcid_PaymentException) (deref jsize_PaymentException))
    (PaymentException__init_1 (deref this) p_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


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
# jclass BasicPaymentTypeUtil extends Object
# jfield BasicPaymentTypeUtil paymentTypeVector
global BasicPaymentTypeUtil__sinit = 0:i64
global BasicPaymentTypeUtil__sv_instance = 0:i64
# jsig BasicPaymentTypeUtil__sget_instance -> i64
fn BasicPaymentTypeUtil__sget_instance ()
    returning i64
    (BasicPaymentTypeUtil__clinit)
    return (deref BasicPaymentTypeUtil__sv_instance)
# jsig BasicPaymentTypeUtil__sset_instance i64 -> i64
fn BasicPaymentTypeUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicPaymentTypeUtil__clinit)
    BasicPaymentTypeUtil__sv_instance = v
    return v
# jsig BasicPaymentTypeUtil__clinit -> i64
fn BasicPaymentTypeUtil__clinit ()
    returning i64
    if ((deref BasicPaymentTypeUtil__sinit) != 0:i64)
        return 0:i64
    BasicPaymentTypeUtil__sinit = 1:i64
    (Object__clinit)
    BasicPaymentTypeUtil__sv_instance = (BasicPaymentTypeUtil__new_0)
    return 0:i64
# jsig BasicPaymentTypeUtil__initFields i64 -> i64
fn BasicPaymentTypeUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BasicPaymentTypeUtil__uset_paymentTypeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaymentTypeUtil__s_getInstance_0 -> i64
fn BasicPaymentTypeUtil__s_getInstance_0 ()
    returning i64
    (BasicPaymentTypeUtil__clinit)
    return (BasicPaymentTypeUtil__sget_instance)
# jsig BasicPaymentTypeUtil__init_0 i64 -> i64
fn BasicPaymentTypeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentTypeUtil__initFields this)
    return 0:i64
# jsig BasicPaymentTypeUtil__new_0 -> i64
fn BasicPaymentTypeUtil__new_0 ()
    returning i64
    (BasicPaymentTypeUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicPaymentTypeUtil) (deref jsize_BasicPaymentTypeUtil))
    (BasicPaymentTypeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPaymentTypeUtil__m_add_1__pO__xBasicPaymentType i64 i64 -> i64
fn BasicPaymentTypeUtil__m_add_1__pO__xBasicPaymentType (this p_paymentType)
    returning i64
    let this = (jI this)
    let p_paymentType = (jI p_paymentType)
    local l_paymentType : i64 = p_paymentType
    (jm_add_1__hO__xBasicPaymentType (BasicPaymentTypeUtil__uget_paymentTypeVector this) (deref l_paymentType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaymentTypeUtil__m_get_1__pS i64 i64 -> i64
fn BasicPaymentTypeUtil__m_get_1__pS (this p_paymentTypeString)
    returning i64
    let this = (jI this)
    let p_paymentTypeString = (jI p_paymentTypeString)
    local l_paymentTypeString : i64 = p_paymentTypeString
    local l_size : i64 = (jm_size_0 (BasicPaymentTypeUtil__uget_paymentTypeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67760 : bool = true
    loop ()
        if (not (deref jfirst_N67760))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67760 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_paymentType : i64 = (jm_get_1__hI (BasicPaymentTypeUtil__uget_paymentTypeVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (deref l_paymentType)) (deref l_paymentTypeString)) == 0:i64)))
            return (deref l_paymentType)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (jr_str "Unknown PaymentType: ") (deref l_paymentTypeString))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaymentTypeUtil__m_isContain_1__pO__xBasicPaymentType i64 i64 -> i64
fn BasicPaymentTypeUtil__m_isContain_1__pO__xBasicPaymentType (this p_paymentType)
    returning i64
    let this = (jI this)
    let p_paymentType = (jI p_paymentType)
    local l_paymentType : i64 = p_paymentType
    return (jm_contains_1__hO__xBasicPaymentType (BasicPaymentTypeUtil__uget_paymentTypeVector this) (deref l_paymentType))
# jsig BasicPaymentTypeUtil__m_difference_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicPaymentTypeUtil__m_difference_1__pO__xBasicArrayList (this p_a_PaymentTypeVector)
    returning i64
    let this = (jI this)
    let p_a_PaymentTypeVector = (jI p_a_PaymentTypeVector)
    local l_a_PaymentTypeVector : i64 = p_a_PaymentTypeVector
    local l_diff : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (BasicPaymentTypeUtil__uget_paymentTypeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N68228 : bool = true
    loop ()
        if (not (deref jfirst_N68228))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N68228 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_paymentType : i64 = (jm_get_1__hI (BasicPaymentTypeUtil__uget_paymentTypeVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_contains_1__hO__xBasicPaymentType (deref l_a_PaymentTypeVector) (deref l_paymentType))))
            (jm_add_1__hO__xBasicPaymentType (deref l_diff) (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_diff)


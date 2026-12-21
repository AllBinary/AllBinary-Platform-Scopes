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
# jpackage org.allbinary.business.user.commerce.money
# jclass Money extends Object
# jfield Money units DEFAULT_CURRENCY
global Money__sinit = 0:i64
# jsig Money__clinit -> i64
fn Money__clinit ()
    returning i64
    if ((deref Money__sinit) != 0:i64)
        return 0:i64
    Money__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Money__initFields i64 -> i64
fn Money__initFields (this)
    returning i64
    let this = (jI this)
    (Money__uset_DEFAULT_CURRENCY this (jr_str "USD"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__init_1 i64 i64 -> i64
fn Money__init_1 (this p_money)
    returning i64
    let this = (jI this)
    let p_money = (jI p_money)
    local l_money : i64 = p_money
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Money__initFields this)
    (Money__uset_units this (Long__new_1 (jm_getUnits_0 (deref l_money))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__new_1 i64 -> i64
fn Money__new_1 (p_money)
    returning i64
    let p_money = (jI p_money)
    (Money__clinit)
    local this : i64 = (jnew (deref jcid_Money) (deref jsize_Money))
    (Money__init_1 (deref this) p_money)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Money__init_0 i64 -> i64
fn Money__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Money__initFields this)
    (Money__uset_units this (Long__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__new_0 -> i64
fn Money__new_0 ()
    returning i64
    (Money__clinit)
    local this : i64 = (jnew (deref jcid_Money) (deref jsize_Money))
    (Money__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Money__init_b_1 i64 i64 -> i64
fn Money__init_b_1 (this p_usDollarStr)
    returning i64
    let this = (jI this)
    let p_usDollarStr = (jI p_usDollarStr)
    local l_usDollarStr : i64 = p_usDollarStr
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Money__initFields this)
    if (jt (jb ((jt (jb ((deref l_usDollarStr) != 0:i64))) and (jt (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (deref l_usDollarStr))))))
        (Money__uset_units this (Long__new_1 (Money__u_convertUsdToUnits_1__hS this (deref l_usDollarStr))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Money__new_b_1 i64 -> i64
fn Money__new_b_1 (p_usDollarStr)
    returning i64
    let p_usDollarStr = (jI p_usDollarStr)
    (Money__clinit)
    local this : i64 = (jnew (deref jcid_Money) (deref jsize_Money))
    (Money__init_b_1 (deref this) p_usDollarStr)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Money__init_c_1 i64 i64 -> i64
fn Money__init_c_1 (this p_units)
    returning i64
    let this = (jI this)
    let p_units = (jI p_units)
    local l_units : i64 = p_units
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Money__initFields this)
    (Money__uset_units this (Long__new_1 (deref l_units)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__new_c_1 i64 -> i64
fn Money__new_c_1 (p_units)
    returning i64
    let p_units = (jI p_units)
    (Money__clinit)
    local this : i64 = (jnew (deref jcid_Money) (deref jsize_Money))
    (Money__init_c_1 (deref this) p_units)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Money__m_isValid_0 i64 -> i64
fn Money__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jt (jb ((Money__uget_units this) != 0:i64))) and (jt (jb ((jm_longValue_0 (Money__uget_units this)) > 0:i64)))))) and (jt (jb ((jm_longValue_0 (Money__uget_units this)) < (Long__sget_MAX_VALUE)))))))
        return 1:i64
    else
        return 0:i64
# jsig Money__m_add_1__pO__xMoney i64 i64 -> i64
fn Money__m_add_1__pO__xMoney (this p_moreMoney)
    returning i64
    let this = (jI this)
    let p_moreMoney = (jI p_moreMoney)
    local l_moreMoney : i64 = p_moreMoney
    (jm_add_1__hS this (jm_toString_0 (deref l_moreMoney)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__m_add_1__pS i64 i64 -> i64
fn Money__m_add_1__pS (this p_usDollarStr)
    returning i64
    let this = (jI this)
    let p_usDollarStr = (jI p_usDollarStr)
    local l_usDollarStr : i64 = p_usDollarStr
    (Money__uset_units this (Long__new_1 (jladd (jm_longValue_0 (Money__uget_units this)) (Money__u_convertUsdToUnits_1__hS this (deref l_usDollarStr)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__m_subtract_1__pS i64 i64 -> i64
fn Money__m_subtract_1__pS (this p_usDollarStr)
    returning i64
    let this = (jI this)
    let p_usDollarStr = (jI p_usDollarStr)
    local l_usDollarStr : i64 = p_usDollarStr
    (Money__uset_units this (Long__new_1 (jlsub (jm_longValue_0 (Money__uget_units this)) (Money__u_convertUsdToUnits_1__hS this (deref l_usDollarStr)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__m_multiply_1__pO__xFloat i64 i64 -> i64
fn Money__m_multiply_1__pO__xFloat (this p_multiplier)
    returning i64
    let this = (jI this)
    let p_multiplier = (jI p_multiplier)
    local l_multiplier : i64 = p_multiplier
    (Money__uset_units this (Long__new_1 (jm_longValue_0 (Float__new_1 (jd2f (jd ((jf (jd2f (jl2d (jm_longValue_0 (Money__uget_units this))))) * (jf (jm_floatValue_0 (deref l_multiplier))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__m_multiply_1__pI i64 i64 -> i64
fn Money__m_multiply_1__pI (this p_multiplier)
    returning i64
    let this = (jI this)
    let p_multiplier = (jI p_multiplier)
    local l_multiplier : i64 = p_multiplier
    (Money__uset_units this (Long__new_1 (jlmul (jm_longValue_0 (Money__uget_units this)) (deref l_multiplier))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Money__m_convertUnitsTo_1__pS i64 i64 -> i64
fn Money__m_convertUnitsTo_1__pS (this p_currency)
    returning i64
    let this = (jI this)
    let p_currency = (jI p_currency)
    local l_currency : i64 = p_currency
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hS (deref l_currency) (Money__uget_DEFAULT_CURRENCY this)) == 0:i64)))
        local l_dollar : i64 = (jldiv (jm_longValue_0 (Money__uget_units this)) 100:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_cents : i64 = (jlsub (jm_longValue_0 (Money__uget_units this)) (jlmul (deref l_dollar) 100:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Long__new_1 (deref l_dollar))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_cents) < 10:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Long__new_1 (deref l_cents))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig Money__m_convertUsdToUnits_1__pS i64 i64 -> i64
fn Money__m_convertUsdToUnits_1__pS (this p_usDollarStr)
    returning i64
    let this = (jI this)
    let p_usDollarStr = (jI p_usDollarStr)
    local l_usDollarStr : i64 = p_usDollarStr
    local l_localUnit : i64 = 0:i64
    local l_index : i64 = (jm_indexOf_1__hS (deref l_usDollarStr) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dollarStr : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_centsStr : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    if (jt (jb ((deref l_index) < 1:i64)))
        l_dollarStr = (jr_newString1 (deref l_usDollarStr))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_centsStr = (jr_str "00")
        _;
    else
        l_dollarStr = (jr_newString1 (jm_substring_2__hII (deref l_usDollarStr) 0:i64 (deref l_index)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_centsStr = (jr_newString1 (jm_substring_1__hI (deref l_usDollarStr) (ji ((deref l_index) + 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_localUnit = (jm_longValue_0 (Long__new_1 (jlmul (jm_longValue_0 (Long__new_1 (deref l_dollarStr))) 100:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_localUnit = (jladd (deref l_localUnit) (jm_longValue_0 (Long__new_1 (deref l_centsStr))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_localUnit)
# jsig Money__m_getUnits_0 i64 -> i64
fn Money__m_getUnits_0 (this)
    returning i64
    let this = (jI this)
    return (jm_longValue_0 (Money__uget_units this))
# jsig Money__m_getUnitsLong_0 i64 -> i64
fn Money__m_getUnitsLong_0 (this)
    returning i64
    let this = (jI this)
    return (Money__uget_units this)
# jsig Money__m_toString_0 i64 -> i64
fn Money__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newString1 (Money__u_convertUnitsTo_1__hS this (Money__uget_DEFAULT_CURRENCY this)))


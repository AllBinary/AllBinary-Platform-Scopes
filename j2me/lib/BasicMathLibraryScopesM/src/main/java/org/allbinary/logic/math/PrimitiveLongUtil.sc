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
# jpackage org.allbinary.logic.math
# jclass PrimitiveLongUtil extends Object
# jfield PrimitiveLongUtil logUtil powerOfTen maxValue maxDigits charArray currentTotalDigits primitiveLongSingleton
global PrimitiveLongUtil__sinit = 0:i64
# jsig PrimitiveLongUtil__clinit -> i64
fn PrimitiveLongUtil__clinit ()
    returning i64
    if ((deref PrimitiveLongUtil__sinit) != 0:i64)
        return 0:i64
    PrimitiveLongUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PrimitiveLongUtil__initFields i64 -> i64
fn PrimitiveLongUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PrimitiveLongUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongUtil__uset_primitiveLongSingleton this (PrimitiveLongSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimitiveLongUtil__s_createPowerOfTen_1__pI i64 -> i64
fn PrimitiveLongUtil__s_createPowerOfTen_1__pI (p_powerOfTen)
    returning i64
    let p_powerOfTen = (jI p_powerOfTen)
    (PrimitiveLongUtil__clinit)
    local l_powerOfTen : i64 = p_powerOfTen
    local l_primitiveLongUtil : i64 = (PrimitiveLongUtil__new_2 (deref l_powerOfTen) (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jirem (deref l_powerOfTen) 10:i64) != 0:i64)))
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSO__xString_PrimitiveLongUtil_String_Exception (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_primitiveLongUtil) (jgetf_CONSTRUCTOR (deref l_commonStrings)) (Exception__new_1 (jr_str "Max must be power of 10")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_primitiveLongUtil)
# jsig PrimitiveLongUtil__init_2 i64 i64 i64 -> i64
fn PrimitiveLongUtil__init_2 (this p_powerOfTen p_unused)
    returning i64
    let this = (jI this)
    let p_powerOfTen = (jI p_powerOfTen)
    let p_unused = (jI p_unused)
    local l_powerOfTen : i64 = p_powerOfTen
    local l_unused : i64 = p_unused
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongUtil__initFields this)
    (PrimitiveLongUtil__uset_maxDigits this (jm_getTotalDigits_1__hI (MathUtil__s_getInstance_0) (deref l_powerOfTen)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongUtil__uset_powerOfTen this (deref l_powerOfTen))
    (PrimitiveLongUtil__uset_maxValue this (ji ((ji ((deref l_powerOfTen) * 10:i64)) - 1:i64)))
    (PrimitiveLongUtil__uset_charArray this (jr_newArray (PrimitiveLongUtil__uget_maxDigits this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimitiveLongUtil__new_2 i64 i64 -> i64
fn PrimitiveLongUtil__new_2 (p_powerOfTen p_unused)
    returning i64
    let p_powerOfTen = (jI p_powerOfTen)
    let p_unused = (jI p_unused)
    (PrimitiveLongUtil__clinit)
    local this : i64 = (jnew (deref jcid_PrimitiveLongUtil) (deref jsize_PrimitiveLongUtil))
    (PrimitiveLongUtil__init_2 (deref this) p_powerOfTen p_unused)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimitiveLongUtil__m_getCharArray_1__pI i64 i64 -> i64
fn PrimitiveLongUtil__m_getCharArray_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jb ((deref l_value) < 10:i64)))
        (jm_setCurrentTotalDigits_1__hI this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jr_aget (jgetf_NUMBER_CHAR_ARRAYS (PrimitiveLongUtil__uget_primitiveLongSingleton this)) (deref l_value))
    if (jt (jb ((deref l_value) > (PrimitiveLongUtil__uget_maxValue this))))
        (jm_setCurrentTotalDigits_1__hI this 3:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_UNK (PrimitiveLongUtil__uget_primitiveLongSingleton this))
    local l_index : i64 = 0:i64
    local l_div : i64 = (PrimitiveLongUtil__uget_powerOfTen this)
    local l_lastValue : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_div) >= 1:i64)))
            local l_digit : i64 = (jidiv (ji ((deref l_value) - (deref l_lastValue))) (deref l_div))
            if (jt (jb ((jt (jb ((deref l_digit) >= 0:i64))) and (jt (jb ((deref l_digit) < 10:i64))))))
                if (jt (jb ((jt (jb ((deref l_digit) == 0:i64))) and (jt (jb ((deref l_index) == 0:i64))))))
                    _;
                else
                    (jr_aset (PrimitiveLongUtil__uget_charArray this) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (jr_aget (jgetf_NUMBER_CHAR_ARRAY (PrimitiveLongUtil__uget_primitiveLongSingleton this)) (deref l_digit)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                l_lastValue = (ji ((deref l_lastValue) + (ji ((deref l_digit) * (deref l_div)))))
                _;
            l_div = (jidiv (deref l_div) 10:i64)
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentTotalDigits_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PrimitiveLongUtil__uget_charArray this)
# jsig PrimitiveLongUtil__m_setCurrentTotalDigits_1__pI i64 i64 -> i64
fn PrimitiveLongUtil__m_setCurrentTotalDigits_1__pI (this p_currentTotalDigits)
    returning i64
    let this = (jI this)
    let p_currentTotalDigits = (jI p_currentTotalDigits)
    local l_currentTotalDigits : i64 = p_currentTotalDigits
    (PrimitiveLongUtil__uset_currentTotalDigits this (deref l_currentTotalDigits))
    return 0:i64
# jsig PrimitiveLongUtil__m_getCurrentTotalDigits_0 i64 -> i64
fn PrimitiveLongUtil__m_getCurrentTotalDigits_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveLongUtil__uget_currentTotalDigits this)
# jsig PrimitiveLongUtil__m_getMaxDigits_0 i64 -> i64
fn PrimitiveLongUtil__m_getMaxDigits_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveLongUtil__uget_maxDigits this)


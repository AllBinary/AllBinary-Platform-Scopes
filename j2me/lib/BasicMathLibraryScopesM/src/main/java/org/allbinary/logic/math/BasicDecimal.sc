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
# jclass BasicDecimal extends Object
# jfield BasicDecimal units scaled factor factorValue
global BasicDecimal__sinit = 0:i64
global BasicDecimal__sv_ZERO_BIGDECIMAL = 0:i64
# jsig BasicDecimal__sget_ZERO_BIGDECIMAL -> i64
fn BasicDecimal__sget_ZERO_BIGDECIMAL ()
    returning i64
    (BasicDecimal__clinit)
    return (deref BasicDecimal__sv_ZERO_BIGDECIMAL)
# jsig BasicDecimal__sset_ZERO_BIGDECIMAL i64 -> i64
fn BasicDecimal__sset_ZERO_BIGDECIMAL (v)
    returning i64
    let v = (jI v)
    (BasicDecimal__clinit)
    BasicDecimal__sv_ZERO_BIGDECIMAL = v
    return v
# jsig BasicDecimal__clinit -> i64
fn BasicDecimal__clinit ()
    returning i64
    if ((deref BasicDecimal__sinit) != 0:i64)
        return 0:i64
    BasicDecimal__sinit = 1:i64
    (Object__clinit)
    BasicDecimal__sv_ZERO_BIGDECIMAL = (BasicDecimal__new_1 0:i64)
    return 0:i64
# jsig BasicDecimal__initFields i64 -> i64
fn BasicDecimal__initFields (this)
    returning i64
    let this = (jI this)
    (BasicDecimal__uset_factor this (jgetf_DEFAULT_SCALE_FACTOR (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicDecimal__uset_factorValue this (jgetf_DEFAULT_SCALE_VALUE (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__s_createBigDecimal_1__pO i64 -> i64
fn BasicDecimal__s_createBigDecimal_1__pO (p_bigDecimal)
    returning i64
    let p_bigDecimal = (jI p_bigDecimal)
    (BasicDecimal__clinit)
    local l_bigDecimal : i64 = p_bigDecimal
    return (BasicDecimal__new_1 (jm_getUnscaled_0 (deref l_bigDecimal)))
# jsig BasicDecimal__init_1 i64 i64 -> i64
fn BasicDecimal__init_1 (this p_units)
    returning i64
    let this = (jI this)
    let p_units = (jI p_units)
    local l_units : i64 = p_units
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicDecimal__initFields this)
    (BasicDecimal__uset_units this (deref l_units))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__new_1 i64 -> i64
fn BasicDecimal__new_1 (p_units)
    returning i64
    let p_units = (jI p_units)
    (BasicDecimal__clinit)
    local this : i64 = (jnew (deref jcid_BasicDecimal) (deref jsize_BasicDecimal))
    (BasicDecimal__init_1 (deref this) p_units)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicDecimal__m_setint_1__pI i64 i64 -> i64
fn BasicDecimal__m_setint_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (deref l_value))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_setlong_1__pL i64 i64 -> i64
fn BasicDecimal__m_setlong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (deref l_value))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_set_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicDecimal__m_set_1__pO__xBasicDecimal (this p_bigDecimal)
    returning i64
    let this = (jI this)
    let p_bigDecimal = (jI p_bigDecimal)
    local l_bigDecimal : i64 = p_bigDecimal
    (BasicDecimal__uset_units this (jm_getUnscaled_0 (deref l_bigDecimal)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_addint_1__pI i64 i64 -> i64
fn BasicDecimal__m_addint_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jladd (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_addlong_1__pL i64 i64 -> i64
fn BasicDecimal__m_addlong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jladd (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_add_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicDecimal__m_add_1__pO__xBasicDecimal (this p_bigDecimal)
    returning i64
    let this = (jI this)
    let p_bigDecimal = (jI p_bigDecimal)
    local l_bigDecimal : i64 = p_bigDecimal
    (BasicDecimal__uset_units this (jladd (BasicDecimal__uget_units this) (jm_getUnscaled_0 (deref l_bigDecimal))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_subtractint_1__pI i64 i64 -> i64
fn BasicDecimal__m_subtractint_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jlsub (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_subtractlong_1__pL i64 i64 -> i64
fn BasicDecimal__m_subtractlong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jlsub (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_subtract_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicDecimal__m_subtract_1__pO__xBasicDecimal (this p_bigDecimal)
    returning i64
    let this = (jI this)
    let p_bigDecimal = (jI p_bigDecimal)
    local l_bigDecimal : i64 = p_bigDecimal
    (BasicDecimal__uset_units this (jlsub (BasicDecimal__uget_units this) (jm_getUnscaled_0 (deref l_bigDecimal))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_multiplyint_1__pI i64 i64 -> i64
fn BasicDecimal__m_multiplyint_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jlmul (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_multiplylong_1__pL i64 i64 -> i64
fn BasicDecimal__m_multiplylong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jlmul (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_multiply_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicDecimal__m_multiply_1__pO__xBasicDecimal (this p_bigDecimal)
    returning i64
    let this = (jI this)
    let p_bigDecimal = (jI p_bigDecimal)
    local l_bigDecimal : i64 = p_bigDecimal
    (BasicDecimal__uset_units this (jlmul (BasicDecimal__uget_units this) (jm_getUnscaled_0 (deref l_bigDecimal))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_divideint_1__pI i64 i64 -> i64
fn BasicDecimal__m_divideint_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jldiv (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_dividelong_1__pL i64 i64 -> i64
fn BasicDecimal__m_dividelong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicDecimal__uset_units this (jldiv (BasicDecimal__uget_units this) (deref l_value)))
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_divide_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicDecimal__m_divide_1__pO__xBasicDecimal (this p_bigDecimal)
    returning i64
    let this = (jI this)
    let p_bigDecimal = (jI p_bigDecimal)
    local l_bigDecimal : i64 = p_bigDecimal
    (BasicDecimal__uset_units this (jldiv (BasicDecimal__uget_units this) (jm_getUnscaled_0 (deref l_bigDecimal))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateScaled_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicDecimal__m_getUnscaled_0 i64 -> i64
fn BasicDecimal__m_getUnscaled_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDecimal__uget_units this)
# jsig BasicDecimal__m_updateScaled_0 i64 -> i64
fn BasicDecimal__m_updateScaled_0 (this)
    returning i64
    let this = (jI this)
    (BasicDecimal__uset_scaled this (ji (jldiv (BasicDecimal__uget_units this) (BasicDecimal__uget_factorValue this))))
    return 0:i64
# jsig BasicDecimal__m_getScaled_0 i64 -> i64
fn BasicDecimal__m_getScaled_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDecimal__uget_scaled this)
# jsig BasicDecimal__m_toString_0 i64 -> i64
fn BasicDecimal__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_strOfLong (BasicDecimal__uget_units this))
# jsig BasicDecimal__m_getScaledFactor_0 i64 -> i64
fn BasicDecimal__m_getScaledFactor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDecimal__uget_factor this)
# jsig BasicDecimal__m_getScaledFactorValue_0 i64 -> i64
fn BasicDecimal__m_getScaledFactorValue_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDecimal__uget_factorValue this)


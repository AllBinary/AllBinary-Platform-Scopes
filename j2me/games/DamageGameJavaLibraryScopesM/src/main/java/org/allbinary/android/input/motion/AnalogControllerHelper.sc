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
# jpackage org.allbinary.android.input.motion
# jclass AnalogControllerHelper extends Object
# jfield AnalogControllerHelper reduceTimeFactor SCALE_VALUE rightTimeElapsedHelper leftTimeElapsedHelper downTimeElapsedHelper upTimeElapsedHelper
global AnalogControllerHelper__sinit = 0:i64
# jsig AnalogControllerHelper__clinit -> i64
fn AnalogControllerHelper__clinit ()
    returning i64
    if ((deref AnalogControllerHelper__sinit) != 0:i64)
        return 0:i64
    AnalogControllerHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AnalogControllerHelper__initFields i64 -> i64
fn AnalogControllerHelper__initFields (this)
    returning i64
    let this = (jI this)
    (AnalogControllerHelper__uset_SCALE_VALUE this (jgetf_SCALE_VALUE (AnalogControllerConfigurationFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerHelper__uset_rightTimeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerHelper__uset_leftTimeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerHelper__uset_downTimeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerHelper__uset_upTimeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogControllerHelper__init_1 i64 i64 -> i64
fn AnalogControllerHelper__init_1 (this p_reduceTimeFactor)
    returning i64
    let this = (jI this)
    let p_reduceTimeFactor = (jI p_reduceTimeFactor)
    local l_reduceTimeFactor : i64 = p_reduceTimeFactor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerHelper__initFields this)
    (AnalogControllerHelper__uset_reduceTimeFactor this (deref l_reduceTimeFactor))
    return 0:i64
# jsig AnalogControllerHelper__new_1 i64 -> i64
fn AnalogControllerHelper__new_1 (p_reduceTimeFactor)
    returning i64
    let p_reduceTimeFactor = (jI p_reduceTimeFactor)
    (AnalogControllerHelper__clinit)
    local this : i64 = (jnew (deref jcid_AnalogControllerHelper) (deref jsize_AnalogControllerHelper))
    (AnalogControllerHelper__init_1 (deref this) p_reduceTimeFactor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogControllerHelper__m_right_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn AnalogControllerHelper__m_right_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_collidableDestroyableDamageableLayer p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    local l_xAnalogValue : i64 = p_xAnalogValue
    (jsetf_delay (AnalogControllerHelper__uget_rightTimeElapsedHelper this) (jishr (ji ((AnalogControllerHelper__uget_SCALE_VALUE this) - (deref l_xAnalogValue))) (AnalogControllerHelper__uget_reduceTimeFactor this)))
    if (jt (jm_isTimeTNT_0 (AnalogControllerHelper__uget_rightTimeElapsedHelper this)))
        (jm_right_0 (deref l_collidableDestroyableDamageableLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AnalogControllerHelper__m_left_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn AnalogControllerHelper__m_left_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_collidableDestroyableDamageableLayer p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    local l_xAnalogValue : i64 = p_xAnalogValue
    (jsetf_delay (AnalogControllerHelper__uget_leftTimeElapsedHelper this) (jishr (ji ((AnalogControllerHelper__uget_SCALE_VALUE this) + (deref l_xAnalogValue))) (AnalogControllerHelper__uget_reduceTimeFactor this)))
    if (jt (jm_isTimeTNT_0 (AnalogControllerHelper__uget_leftTimeElapsedHelper this)))
        (jm_left_0 (deref l_collidableDestroyableDamageableLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AnalogControllerHelper__m_up_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn AnalogControllerHelper__m_up_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_collidableDestroyableDamageableLayer p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    local l_xAnalogValue : i64 = p_xAnalogValue
    (jsetf_delay (AnalogControllerHelper__uget_upTimeElapsedHelper this) (jishr (ji ((AnalogControllerHelper__uget_SCALE_VALUE this) - (deref l_xAnalogValue))) (AnalogControllerHelper__uget_reduceTimeFactor this)))
    if (jt (jm_isTimeTNT_0 (AnalogControllerHelper__uget_upTimeElapsedHelper this)))
        (jm_up_0 (deref l_collidableDestroyableDamageableLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AnalogControllerHelper__m_down_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn AnalogControllerHelper__m_down_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_collidableDestroyableDamageableLayer p_xAnalogValue)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    let p_xAnalogValue = (jI p_xAnalogValue)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    local l_xAnalogValue : i64 = p_xAnalogValue
    (jsetf_delay (AnalogControllerHelper__uget_downTimeElapsedHelper this) (jishr (ji ((AnalogControllerHelper__uget_SCALE_VALUE this) + (deref l_xAnalogValue))) (AnalogControllerHelper__uget_reduceTimeFactor this)))
    if (jt (jm_isTimeTNT_0 (AnalogControllerHelper__uget_downTimeElapsedHelper this)))
        (jm_down_0 (deref l_collidableDestroyableDamageableLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


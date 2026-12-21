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
# jpackage org.allbinary.input.motion.button
# jclass TouchScreenFactory extends Object
# jfield TouchScreenFactory logUtil touch multiTouch multiTouchDistinct touchScreenType
global TouchScreenFactory__sinit = 0:i64
global TouchScreenFactory__sv_SINGLETON = 0:i64
# jsig TouchScreenFactory__sget_SINGLETON -> i64
fn TouchScreenFactory__sget_SINGLETON ()
    returning i64
    (TouchScreenFactory__clinit)
    return (deref TouchScreenFactory__sv_SINGLETON)
# jsig TouchScreenFactory__sset_SINGLETON i64 -> i64
fn TouchScreenFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (TouchScreenFactory__clinit)
    TouchScreenFactory__sv_SINGLETON = v
    return v
# jsig TouchScreenFactory__clinit -> i64
fn TouchScreenFactory__clinit ()
    returning i64
    if ((deref TouchScreenFactory__sinit) != 0:i64)
        return 0:i64
    TouchScreenFactory__sinit = 1:i64
    (Object__clinit)
    TouchScreenFactory__sv_SINGLETON = (TouchScreenFactory__new_0)
    return 0:i64
# jsig TouchScreenFactory__initFields i64 -> i64
fn TouchScreenFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TouchScreenFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchScreenFactory__uset_touchScreenType this (jgetf_NOTOUCH (TouchScreenTypesFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchScreenFactory__init_0 i64 -> i64
fn TouchScreenFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchScreenFactory__initFields this)
    loop ()
        (jm_setTouch_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setMultiTouch_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (TouchScreenFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) (TouchScreenFactory__sget_SINGLETON) (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchScreenFactory__new_0 -> i64
fn TouchScreenFactory__new_0 ()
    returning i64
    (TouchScreenFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchScreenFactory) (deref jsize_TouchScreenFactory))
    (TouchScreenFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchScreenFactory__s_getInstance_0 -> i64
fn TouchScreenFactory__s_getInstance_0 ()
    returning i64
    (TouchScreenFactory__clinit)
    return (TouchScreenFactory__sget_SINGLETON)
# jsig TouchScreenFactory__m_setMultiTouch_1__pZ i64 i64 -> i64
fn TouchScreenFactory__m_setMultiTouch_1__pZ (this p_multiTouch)
    returning i64
    let this = (jI this)
    let p_multiTouch = (jI p_multiTouch)
    local l_multiTouch : i64 = p_multiTouch
    (TouchScreenFactory__uset_multiTouch this (deref l_multiTouch))
    return 0:i64
# jsig TouchScreenFactory__m_isMultiTouch_0 i64 -> i64
fn TouchScreenFactory__m_isMultiTouch_0 (this)
    returning i64
    let this = (jI this)
    return (TouchScreenFactory__uget_multiTouch this)
# jsig TouchScreenFactory__m_setTouch_1__pZ i64 i64 -> i64
fn TouchScreenFactory__m_setTouch_1__pZ (this p_touch)
    returning i64
    let this = (jI this)
    let p_touch = (jI p_touch)
    local l_touch : i64 = p_touch
    (TouchScreenFactory__uset_touch this (deref l_touch))
    return 0:i64
# jsig TouchScreenFactory__m_isTouch_0 i64 -> i64
fn TouchScreenFactory__m_isTouch_0 (this)
    returning i64
    let this = (jI this)
    return (TouchScreenFactory__uget_touch this)
# jsig TouchScreenFactory__m_setMultiTouchDistinct_1__pZ i64 i64 -> i64
fn TouchScreenFactory__m_setMultiTouchDistinct_1__pZ (this p_multiTouchDistinct)
    returning i64
    let this = (jI this)
    let p_multiTouchDistinct = (jI p_multiTouchDistinct)
    local l_multiTouchDistinct : i64 = p_multiTouchDistinct
    (TouchScreenFactory__uset_multiTouchDistinct this (deref l_multiTouchDistinct))
    return 0:i64
# jsig TouchScreenFactory__m_isMultiTouchDistinct_0 i64 -> i64
fn TouchScreenFactory__m_isMultiTouchDistinct_0 (this)
    returning i64
    let this = (jI this)
    return (TouchScreenFactory__uget_multiTouchDistinct this)
# jsig TouchScreenFactory__m_setTouchScreenType_1__pO__xTouchScreenType i64 i64 -> i64
fn TouchScreenFactory__m_setTouchScreenType_1__pO__xTouchScreenType (this p_touchScreenType)
    returning i64
    let this = (jI this)
    let p_touchScreenType = (jI p_touchScreenType)
    local l_touchScreenType : i64 = p_touchScreenType
    (TouchScreenFactory__uset_touchScreenType this (deref l_touchScreenType))
    return 0:i64
# jsig TouchScreenFactory__m_getTouchScreenType_0 i64 -> i64
fn TouchScreenFactory__m_getTouchScreenType_0 (this)
    returning i64
    let this = (jI this)
    return (TouchScreenFactory__uget_touchScreenType this)
# jsig TouchScreenFactory__m_toString_0 i64 -> i64
fn TouchScreenFactory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "TouchScreen: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isTouch_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " MultiTouch: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isMultiTouch_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Distinct MultiTouch: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isMultiTouchDistinct_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " TouchScreenType: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getTouchScreenType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


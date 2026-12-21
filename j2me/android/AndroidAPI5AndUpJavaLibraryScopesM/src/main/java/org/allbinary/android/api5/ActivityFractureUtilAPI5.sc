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
# jpackage org.allbinary.android.api5
# jclass ActivityFractureUtilAPI5 extends ActivityFractureUtilAPI1
# jfield ActivityFractureUtilAPI5 FEATURE_TOUCHSCREEN_MULTITOUCH FEATURE_TOUCHSCREEN FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT
global ActivityFractureUtilAPI5__sinit = 0:i64
global ActivityFractureUtilAPI5__sv_instance5 = 0:i64
# jsig ActivityFractureUtilAPI5__sget_instance5 -> i64
fn ActivityFractureUtilAPI5__sget_instance5 ()
    returning i64
    (ActivityFractureUtilAPI5__clinit)
    return (deref ActivityFractureUtilAPI5__sv_instance5)
# jsig ActivityFractureUtilAPI5__sset_instance5 i64 -> i64
fn ActivityFractureUtilAPI5__sset_instance5 (v)
    returning i64
    let v = (jI v)
    (ActivityFractureUtilAPI5__clinit)
    ActivityFractureUtilAPI5__sv_instance5 = v
    return v
# jsig ActivityFractureUtilAPI5__clinit -> i64
fn ActivityFractureUtilAPI5__clinit ()
    returning i64
    if ((deref ActivityFractureUtilAPI5__sinit) != 0:i64)
        return 0:i64
    ActivityFractureUtilAPI5__sinit = 1:i64
    (ActivityFractureUtilAPI1__clinit)
    ActivityFractureUtilAPI5__sv_instance5 = (ActivityFractureUtilAPI5__new_0)
    return 0:i64
# jsig ActivityFractureUtilAPI5__initFields i64 -> i64
fn ActivityFractureUtilAPI5__initFields (this)
    returning i64
    let this = (jI this)
    (ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN_MULTITOUCH this (jr_str "android.hardware.touchscreen.multitouch"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN this (jr_str "android.hardware.touchscreen"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT this (jr_str "android.hardware.touchscreen.multitouch.distinct"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ActivityFractureUtilAPI5__init_0 i64 -> i64
fn ActivityFractureUtilAPI5__init_0 (this)
    returning i64
    let this = (jI this)
    (ActivityFractureUtilAPI1__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureUtilAPI5__initFields this)
# jsig ActivityFractureUtilAPI5__new_0 -> i64
fn ActivityFractureUtilAPI5__new_0 ()
    returning i64
    (ActivityFractureUtilAPI5__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureUtilAPI5) (deref jsize_ActivityFractureUtilAPI5))
    (ActivityFractureUtilAPI5__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureUtilAPI5__s_getInstance_0 -> i64
fn ActivityFractureUtilAPI5__s_getInstance_0 ()
    returning i64
    (ActivityFractureUtilAPI5__clinit)
    return (ActivityFractureUtilAPI5__sget_instance5)
# jsig ActivityFractureUtilAPI5__m_process_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI5__m_process_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    local l_touchScreenFactory : i64 = (TouchScreenFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchScreenTypeFactory : i64 = (TouchScreenTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTouch_1__hZ (deref l_touchScreenFactory) (jm_isTouch_1__hO__xActivity this (deref l_activity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMultiTouch_1__hZ (deref l_touchScreenFactory) (jm_isMultiTouch_1__hO__xActivity this (deref l_activity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMultiTouchDistinct_1__hZ (deref l_touchScreenFactory) (jm_isMultiTouchDistinct_1__hO__xActivity this (deref l_activity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xActivity (deref l_touchScreenTypeFactory) (deref l_activity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_touchScreenFactory)) this (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ActivityFractureUtilAPI5__m_isTouch_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI5__m_isTouch_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return (jm_isFeature_2__hOS__xActivity_String this (deref l_activity) (ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN this))
# jsig ActivityFractureUtilAPI5__m_isMultiTouch_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI5__m_isMultiTouch_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return (jm_isFeature_2__hOS__xActivity_String this (deref l_activity) (ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN_MULTITOUCH this))
# jsig ActivityFractureUtilAPI5__m_isMultiTouchDistinct_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI5__m_isMultiTouchDistinct_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return (jm_isFeature_2__hOS__xActivity_String this (deref l_activity) (ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT this))
# jsig ActivityFractureUtilAPI5__m_isFeature_2__pOS__xActivity_String i64 i64 i64 -> i64
fn ActivityFractureUtilAPI5__m_isFeature_2__pOS__xActivity_String (this p_activity p_property)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    let p_property = (jI p_property)
    local l_activity : i64 = p_activity
    local l_property : i64 = p_property
    return (jm_hasSystemFeature_1__hS (jm_getPackageManager_0 (deref l_activity)) (deref l_property))


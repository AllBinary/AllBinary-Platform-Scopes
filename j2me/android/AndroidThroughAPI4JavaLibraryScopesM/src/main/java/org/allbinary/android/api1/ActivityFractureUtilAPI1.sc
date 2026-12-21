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
# jpackage org.allbinary.android.api1
# jclass ActivityFractureUtilAPI1 extends ActivityFractureUtil
global ActivityFractureUtilAPI1__sinit = 0:i64
global ActivityFractureUtilAPI1__sv_instance = 0:i64
# jsig ActivityFractureUtilAPI1__sget_instance -> i64
fn ActivityFractureUtilAPI1__sget_instance ()
    returning i64
    (ActivityFractureUtilAPI1__clinit)
    return (deref ActivityFractureUtilAPI1__sv_instance)
# jsig ActivityFractureUtilAPI1__sset_instance i64 -> i64
fn ActivityFractureUtilAPI1__sset_instance (v)
    returning i64
    let v = (jI v)
    (ActivityFractureUtilAPI1__clinit)
    ActivityFractureUtilAPI1__sv_instance = v
    return v
# jsig ActivityFractureUtilAPI1__clinit -> i64
fn ActivityFractureUtilAPI1__clinit ()
    returning i64
    if ((deref ActivityFractureUtilAPI1__sinit) != 0:i64)
        return 0:i64
    ActivityFractureUtilAPI1__sinit = 1:i64
    (ActivityFractureUtil__clinit)
    ActivityFractureUtilAPI1__sv_instance = (ActivityFractureUtilAPI1__new_0)
    return 0:i64
# jsig ActivityFractureUtilAPI1__initFields i64 -> i64
fn ActivityFractureUtilAPI1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureUtilAPI1__init_0 i64 -> i64
fn ActivityFractureUtilAPI1__init_0 (this)
    returning i64
    let this = (jI this)
    (ActivityFractureUtil__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureUtilAPI1__initFields this)
# jsig ActivityFractureUtilAPI1__new_0 -> i64
fn ActivityFractureUtilAPI1__new_0 ()
    returning i64
    (ActivityFractureUtilAPI1__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureUtilAPI1) (deref jsize_ActivityFractureUtilAPI1))
    (ActivityFractureUtilAPI1__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureUtilAPI1__s_getInstance_0 -> i64
fn ActivityFractureUtilAPI1__s_getInstance_0 ()
    returning i64
    (ActivityFractureUtilAPI1__clinit)
    return (ActivityFractureUtilAPI1__sget_instance)
# jsig ActivityFractureUtilAPI1__m_process_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI1__m_process_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    return 0:i64
# jsig ActivityFractureUtilAPI1__m_setFullScreen_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI1__m_setFullScreen_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (jm_setFlags_2__hUU (jm_getWindow_0 (deref l_activity)) (jgetf_FLAG_FULLSCREEN (WindowManager__sget_LayoutParams)) (jgetf_FLAG_FULLSCREEN (WindowManager__sget_LayoutParams)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


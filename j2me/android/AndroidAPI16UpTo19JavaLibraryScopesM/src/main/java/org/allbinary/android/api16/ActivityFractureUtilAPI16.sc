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
# jpackage org.allbinary.android.api16
# jclass ActivityFractureUtilAPI16 extends ActivityFractureUtilAPI5
global ActivityFractureUtilAPI16__sinit = 0:i64
global ActivityFractureUtilAPI16__sv_instance16 = 0:i64
# jsig ActivityFractureUtilAPI16__sget_instance16 -> i64
fn ActivityFractureUtilAPI16__sget_instance16 ()
    returning i64
    (ActivityFractureUtilAPI16__clinit)
    return (deref ActivityFractureUtilAPI16__sv_instance16)
# jsig ActivityFractureUtilAPI16__sset_instance16 i64 -> i64
fn ActivityFractureUtilAPI16__sset_instance16 (v)
    returning i64
    let v = (jI v)
    (ActivityFractureUtilAPI16__clinit)
    ActivityFractureUtilAPI16__sv_instance16 = v
    return v
# jsig ActivityFractureUtilAPI16__clinit -> i64
fn ActivityFractureUtilAPI16__clinit ()
    returning i64
    if ((deref ActivityFractureUtilAPI16__sinit) != 0:i64)
        return 0:i64
    ActivityFractureUtilAPI16__sinit = 1:i64
    (ActivityFractureUtilAPI5__clinit)
    ActivityFractureUtilAPI16__sv_instance16 = (ActivityFractureUtilAPI16__new_0)
    return 0:i64
# jsig ActivityFractureUtilAPI16__initFields i64 -> i64
fn ActivityFractureUtilAPI16__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureUtilAPI16__init_0 i64 -> i64
fn ActivityFractureUtilAPI16__init_0 (this)
    returning i64
    let this = (jI this)
    (ActivityFractureUtilAPI5__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureUtilAPI16__initFields this)
# jsig ActivityFractureUtilAPI16__new_0 -> i64
fn ActivityFractureUtilAPI16__new_0 ()
    returning i64
    (ActivityFractureUtilAPI16__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureUtilAPI16) (deref jsize_ActivityFractureUtilAPI16))
    (ActivityFractureUtilAPI16__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureUtilAPI16__s_getInstance_0 -> i64
fn ActivityFractureUtilAPI16__s_getInstance_0 ()
    returning i64
    (ActivityFractureUtilAPI16__clinit)
    return (ActivityFractureUtilAPI16__sget_instance16)
# jsig ActivityFractureUtilAPI16__m_setFullScreen_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI16__m_setFullScreen_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    local l_decorView : i64 = (jm_getDecorView_0 (jm_getWindow_0 (deref l_activity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_visibility : i64 = ((View__sget_SYSTEM_UI_FLAG_HIDE_NAVIGATION) | (View__sget_SYSTEM_UI_FLAG_FULLSCREEN))
    (jm_setSystemUiVisibility_1__hI (deref l_decorView) (deref l_visibility))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


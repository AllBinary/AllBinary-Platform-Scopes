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
# jpackage org.allbinary.android.api30
# jclass ActivityFractureUtilAPI30 extends ActivityFractureUtilAPI5
global ActivityFractureUtilAPI30__sinit = 0:i64
global ActivityFractureUtilAPI30__sv_instance30 = 0:i64
# jsig ActivityFractureUtilAPI30__sget_instance30 -> i64
fn ActivityFractureUtilAPI30__sget_instance30 ()
    returning i64
    (ActivityFractureUtilAPI30__clinit)
    return (deref ActivityFractureUtilAPI30__sv_instance30)
# jsig ActivityFractureUtilAPI30__sset_instance30 i64 -> i64
fn ActivityFractureUtilAPI30__sset_instance30 (v)
    returning i64
    let v = (jI v)
    (ActivityFractureUtilAPI30__clinit)
    ActivityFractureUtilAPI30__sv_instance30 = v
    return v
# jsig ActivityFractureUtilAPI30__clinit -> i64
fn ActivityFractureUtilAPI30__clinit ()
    returning i64
    if ((deref ActivityFractureUtilAPI30__sinit) != 0:i64)
        return 0:i64
    ActivityFractureUtilAPI30__sinit = 1:i64
    (ActivityFractureUtilAPI5__clinit)
    ActivityFractureUtilAPI30__sv_instance30 = (ActivityFractureUtilAPI30__new_0)
    return 0:i64
# jsig ActivityFractureUtilAPI30__initFields i64 -> i64
fn ActivityFractureUtilAPI30__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActivityFractureUtilAPI30__init_0 i64 -> i64
fn ActivityFractureUtilAPI30__init_0 (this)
    returning i64
    let this = (jI this)
    (ActivityFractureUtilAPI5__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ActivityFractureUtilAPI30__initFields this)
# jsig ActivityFractureUtilAPI30__new_0 -> i64
fn ActivityFractureUtilAPI30__new_0 ()
    returning i64
    (ActivityFractureUtilAPI30__clinit)
    local this : i64 = (jnew (deref jcid_ActivityFractureUtilAPI30) (deref jsize_ActivityFractureUtilAPI30))
    (ActivityFractureUtilAPI30__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActivityFractureUtilAPI30__s_getInstance_0 -> i64
fn ActivityFractureUtilAPI30__s_getInstance_0 ()
    returning i64
    (ActivityFractureUtilAPI30__clinit)
    return (ActivityFractureUtilAPI30__sget_instance30)
# jsig ActivityFractureUtilAPI30__m_setFullScreen_1__pO__xActivity i64 i64 -> i64
fn ActivityFractureUtilAPI30__m_setFullScreen_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    local l_window : i64 = (jm_getWindow_0 (deref l_activity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_windowInsetsController : i64 = (WindowCompat__s_getInsetsController_2__hOU (deref l_window) (jm_getDecorView_0 (deref l_window)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_hide_1__hU (deref l_windowInsetsController) (jm_systemBars_0 (WindowInsetsCompat__sget_Type)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSystemBarsBehavior_1__hU (deref l_windowInsetsController) (WindowInsetsControllerCompat__sget_BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


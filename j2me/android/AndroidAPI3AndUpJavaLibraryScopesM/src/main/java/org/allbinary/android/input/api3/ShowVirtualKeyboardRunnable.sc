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
# jpackage org.allbinary.android.input.api3
# jclass ShowVirtualKeyboardRunnable extends Object implements Runnable
# jfield ShowVirtualKeyboardRunnable logUtil activity
global ShowVirtualKeyboardRunnable__sinit = 0:i64
# jsig ShowVirtualKeyboardRunnable__clinit -> i64
fn ShowVirtualKeyboardRunnable__clinit ()
    returning i64
    if ((deref ShowVirtualKeyboardRunnable__sinit) != 0:i64)
        return 0:i64
    ShowVirtualKeyboardRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShowVirtualKeyboardRunnable__initFields i64 -> i64
fn ShowVirtualKeyboardRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (ShowVirtualKeyboardRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShowVirtualKeyboardRunnable__init_1 i64 i64 -> i64
fn ShowVirtualKeyboardRunnable__init_1 (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShowVirtualKeyboardRunnable__initFields this)
    (ShowVirtualKeyboardRunnable__uset_activity this (deref l_activity))
    return 0:i64
# jsig ShowVirtualKeyboardRunnable__new_1 i64 -> i64
fn ShowVirtualKeyboardRunnable__new_1 (p_activity)
    returning i64
    let p_activity = (jI p_activity)
    (ShowVirtualKeyboardRunnable__clinit)
    local this : i64 = (jnew (deref jcid_ShowVirtualKeyboardRunnable) (deref jsize_ShowVirtualKeyboardRunnable))
    (ShowVirtualKeyboardRunnable__init_1 (deref this) p_activity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShowVirtualKeyboardRunnable__m_run_0 i64 -> i64
fn ShowVirtualKeyboardRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_inputMethodManager : i64 = (jm_getSystemService_1__hU (ShowVirtualKeyboardRunnable__uget_activity this) (Context__sget_INPUT_METHOD_SERVICE))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewCompositeInterface : i64 = (ShowVirtualKeyboardRunnable__uget_activity this)
        if (jt (jb ((deref l_viewCompositeInterface) == 0:i64)))
            (ForcedLogUtil__s_log_2__hSO (jr_str "Activity Null") this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_view : i64 = (jm_getView_0 (deref l_viewCompositeInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_toggleSoftInputFromWindow_3__hUUI (deref l_inputMethodManager) (jm_getWindowToken_0 (deref l_view)) (InputMethodManager__sget_SHOW_FORCED) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ShowVirtualKeyboardRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


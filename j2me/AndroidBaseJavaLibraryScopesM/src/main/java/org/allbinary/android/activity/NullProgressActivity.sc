#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.android.activity
# jclass NullProgressActivity extends Object implements ProgressActivityInterface
global NullProgressActivity__sinit = 0:i64
global NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY = 0:i64
# jsig NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY -> i64
fn NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY ()
    returning i64
    (NullProgressActivity__clinit)
    return (deref NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY)
# jsig NullProgressActivity__sset_NULL_PROGRESS_ACTIVITY i64 -> i64
fn NullProgressActivity__sset_NULL_PROGRESS_ACTIVITY (v)
    returning i64
    let v = (jI v)
    (NullProgressActivity__clinit)
    NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY = v
    return v
# jsig NullProgressActivity__clinit -> i64
fn NullProgressActivity__clinit ()
    returning i64
    if ((deref NullProgressActivity__sinit) != 0:i64)
        return 0:i64
    NullProgressActivity__sinit = 1:i64
    (Object__clinit)
    NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY = (NullProgressActivity__new_0)
    return 0:i64
# jsig NullProgressActivity__initFields i64 -> i64
fn NullProgressActivity__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullProgressActivity__init_0 i64 -> i64
fn NullProgressActivity__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullProgressActivity__initFields this)
# jsig NullProgressActivity__new_0 -> i64
fn NullProgressActivity__new_0 ()
    returning i64
    (NullProgressActivity__clinit)
    local this : i64 = (jnew (deref jcid_NullProgressActivity) (deref jsize_NullProgressActivity))
    (NullProgressActivity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullProgressActivity__m_runOnUiThread_1__pO__xRunnable i64 i64 -> i64
fn NullProgressActivity__m_runOnUiThread_1__pO__xRunnable (this p_action)
    returning i64
    let this = (jI this)
    let p_action = (jI p_action)
    local l_action : i64 = p_action
    return 0:i64
# jsig NullProgressActivity__m_onDismissTitleProgressBar_0 i64 -> i64
fn NullProgressActivity__m_onDismissTitleProgressBar_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullProgressActivity__m_onShowTitleProgressBar_2__pIZ i64 i64 i64 -> i64
fn NullProgressActivity__m_onShowTitleProgressBar_2__pIZ (this p_value p_indeterminate)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_indeterminate = (jI p_indeterminate)
    local l_value : i64 = p_value
    local l_indeterminate : i64 = p_indeterminate
    return 0:i64
# jsig NullProgressActivity__m_onTitleProgressBarSetProgress_1__pI i64 i64 -> i64
fn NullProgressActivity__m_onTitleProgressBarSetProgress_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64


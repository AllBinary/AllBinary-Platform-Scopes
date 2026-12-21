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
# jclass NullKeyInputViewComposite extends Object implements KeyInputViewCompositeInterface
global NullKeyInputViewComposite__sinit = 0:i64
global NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE = 0:i64
# jsig NullKeyInputViewComposite__sget_NULL_KEY_INPUT_VIEW_COMPOSITE -> i64
fn NullKeyInputViewComposite__sget_NULL_KEY_INPUT_VIEW_COMPOSITE ()
    returning i64
    (NullKeyInputViewComposite__clinit)
    return (deref NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE)
# jsig NullKeyInputViewComposite__sset_NULL_KEY_INPUT_VIEW_COMPOSITE i64 -> i64
fn NullKeyInputViewComposite__sset_NULL_KEY_INPUT_VIEW_COMPOSITE (v)
    returning i64
    let v = (jI v)
    (NullKeyInputViewComposite__clinit)
    NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE = v
    return v
# jsig NullKeyInputViewComposite__clinit -> i64
fn NullKeyInputViewComposite__clinit ()
    returning i64
    if ((deref NullKeyInputViewComposite__sinit) != 0:i64)
        return 0:i64
    NullKeyInputViewComposite__sinit = 1:i64
    (Object__clinit)
    NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE = (NullKeyInputViewComposite__new_0)
    return 0:i64
# jsig NullKeyInputViewComposite__initFields i64 -> i64
fn NullKeyInputViewComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullKeyInputViewComposite__init_0 i64 -> i64
fn NullKeyInputViewComposite__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullKeyInputViewComposite__initFields this)
# jsig NullKeyInputViewComposite__new_0 -> i64
fn NullKeyInputViewComposite__new_0 ()
    returning i64
    (NullKeyInputViewComposite__clinit)
    local this : i64 = (jnew (deref jcid_NullKeyInputViewComposite) (deref jsize_NullKeyInputViewComposite))
    (NullKeyInputViewComposite__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullKeyInputViewComposite__m_setKeyInputView_1__pO__xView i64 i64 -> i64
fn NullKeyInputViewComposite__m_setKeyInputView_1__pO__xView (this p_keyInputView)
    returning i64
    let this = (jI this)
    let p_keyInputView = (jI p_keyInputView)
    local l_keyInputView : i64 = p_keyInputView
    return 0:i64
# jsig NullKeyInputViewComposite__m_getRootView_0 i64 -> i64
fn NullKeyInputViewComposite__m_getRootView_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullKeyInputViewComposite__m_getView_0 i64 -> i64
fn NullKeyInputViewComposite__m_getView_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullKeyInputViewComposite__m_runOnUiThread_1__pO__xRunnable i64 i64 -> i64
fn NullKeyInputViewComposite__m_runOnUiThread_1__pO__xRunnable (this p_action)
    returning i64
    let this = (jI this)
    let p_action = (jI p_action)
    local l_action : i64 = p_action
    return 0:i64


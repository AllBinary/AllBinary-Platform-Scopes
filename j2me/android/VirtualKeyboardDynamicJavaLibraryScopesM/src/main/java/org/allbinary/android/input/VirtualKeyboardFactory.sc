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
# jpackage org.allbinary.android.input
# jclass VirtualKeyboardFactory extends Object
global VirtualKeyboardFactory__sinit = 0:i64
global VirtualKeyboardFactory__sv_virtualKeyboard = 0:i64
# jsig VirtualKeyboardFactory__sget_virtualKeyboard -> i64
fn VirtualKeyboardFactory__sget_virtualKeyboard ()
    returning i64
    (VirtualKeyboardFactory__clinit)
    return (deref VirtualKeyboardFactory__sv_virtualKeyboard)
# jsig VirtualKeyboardFactory__sset_virtualKeyboard i64 -> i64
fn VirtualKeyboardFactory__sset_virtualKeyboard (v)
    returning i64
    let v = (jI v)
    (VirtualKeyboardFactory__clinit)
    VirtualKeyboardFactory__sv_virtualKeyboard = v
    return v
# jsig VirtualKeyboardFactory__clinit -> i64
fn VirtualKeyboardFactory__clinit ()
    returning i64
    if ((deref VirtualKeyboardFactory__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboardFactory__sinit = 1:i64
    (Object__clinit)
    VirtualKeyboardFactory__sv_virtualKeyboard = (VirtualKeyboard__sget_NULL_VIRTUAL_KEYBOARD)
    return 0:i64
# jsig VirtualKeyboardFactory__initFields i64 -> i64
fn VirtualKeyboardFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboardFactory__init_0 i64 -> i64
fn VirtualKeyboardFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VirtualKeyboardFactory__initFields this)
# jsig VirtualKeyboardFactory__new_0 -> i64
fn VirtualKeyboardFactory__new_0 ()
    returning i64
    (VirtualKeyboardFactory__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboardFactory) (deref jsize_VirtualKeyboardFactory))
    (VirtualKeyboardFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VirtualKeyboardFactory__s_init_1__pO i64 -> i64
fn VirtualKeyboardFactory__s_init_1__pO (p_activity)
    returning i64
    let p_activity = (jI p_activity)
    (VirtualKeyboardFactory__clinit)
    local l_activity : i64 = p_activity
    local l_SDK_VERSION : i64 = (jm_getVersion_0 (AndroidInfoFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_SDK_VERSION) <= 2:i64)))
        (VirtualKeyboardFactory__sset_virtualKeyboard (VirtualKeyboardAPI1__new_1 (deref l_activity)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (VirtualKeyboardFactory__sset_virtualKeyboard (VirtualKeyboardAPI3__new_1 (deref l_activity)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VirtualKeyboardFactory__s_getInstance_0 -> i64
fn VirtualKeyboardFactory__s_getInstance_0 ()
    returning i64
    (VirtualKeyboardFactory__clinit)
    return (VirtualKeyboardFactory__sget_virtualKeyboard)


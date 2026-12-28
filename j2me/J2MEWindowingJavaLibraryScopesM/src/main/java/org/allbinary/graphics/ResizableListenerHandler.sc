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
# jpackage org.allbinary.graphics
# jclass ResizableListenerHandler extends Object
# jfield ResizableListenerHandler lockObject
global ResizableListenerHandler__sinit = 0:i64
global ResizableListenerHandler__sv_instance = 0:i64
# jsig ResizableListenerHandler__sget_instance -> i64
fn ResizableListenerHandler__sget_instance ()
    returning i64
    (ResizableListenerHandler__clinit)
    return (deref ResizableListenerHandler__sv_instance)
# jsig ResizableListenerHandler__sset_instance i64 -> i64
fn ResizableListenerHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (ResizableListenerHandler__clinit)
    ResizableListenerHandler__sv_instance = v
    return v
# jsig ResizableListenerHandler__clinit -> i64
fn ResizableListenerHandler__clinit ()
    returning i64
    if ((deref ResizableListenerHandler__sinit) != 0:i64)
        return 0:i64
    ResizableListenerHandler__sinit = 1:i64
    (Object__clinit)
    ResizableListenerHandler__sv_instance = (ResizableListenerHandler__new_0)
    return 0:i64
# jsig ResizableListenerHandler__initFields i64 -> i64
fn ResizableListenerHandler__initFields (this)
    returning i64
    let this = (jI this)
    (ResizableListenerHandler__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResizableListenerHandler__init_0 i64 -> i64
fn ResizableListenerHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ResizableListenerHandler__initFields this)
# jsig ResizableListenerHandler__new_0 -> i64
fn ResizableListenerHandler__new_0 ()
    returning i64
    (ResizableListenerHandler__clinit)
    local this : i64 = (jnew (deref jcid_ResizableListenerHandler) (deref jsize_ResizableListenerHandler))
    (ResizableListenerHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResizableListenerHandler__s_getInstance_0 -> i64
fn ResizableListenerHandler__s_getInstance_0 ()
    returning i64
    (ResizableListenerHandler__clinit)
    return (ResizableListenerHandler__sget_instance)
# jsig ResizableListenerHandler__m_setListener_1__pO__xResizableListenerInterface i64 i64 -> i64
fn ResizableListenerHandler__m_setListener_1__pO__xResizableListenerInterface (this p_resizableListenerInterface)
    returning i64
    let this = (jI this)
    let p_resizableListenerInterface = (jI p_resizableListenerInterface)
    local l_resizableListenerInterface : i64 = p_resizableListenerInterface
    return 0:i64
# jsig ResizableListenerHandler__m_fire_1__pZ i64 i64 -> i64
fn ResizableListenerHandler__m_fire_1__pZ (this p_isFullScreen)
    returning i64
    let this = (jI this)
    let p_isFullScreen = (jI p_isFullScreen)
    local l_isFullScreen : i64 = p_isFullScreen
    return 0:i64
# jsig ResizableListenerHandler__m_fireEvent_1__pZ i64 i64 -> i64
fn ResizableListenerHandler__m_fireEvent_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64


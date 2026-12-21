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
# jpackage org.allbinary.game.displayable
# jclass GameLevelDisplayChangeEventListenersFactory extends Object
# jfield GameLevelDisplayChangeEventListenersFactory list
global GameLevelDisplayChangeEventListenersFactory__sinit = 0:i64
global GameLevelDisplayChangeEventListenersFactory__sv_instance = 0:i64
# jsig GameLevelDisplayChangeEventListenersFactory__sget_instance -> i64
fn GameLevelDisplayChangeEventListenersFactory__sget_instance ()
    returning i64
    (GameLevelDisplayChangeEventListenersFactory__clinit)
    return (deref GameLevelDisplayChangeEventListenersFactory__sv_instance)
# jsig GameLevelDisplayChangeEventListenersFactory__sset_instance i64 -> i64
fn GameLevelDisplayChangeEventListenersFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameLevelDisplayChangeEventListenersFactory__clinit)
    GameLevelDisplayChangeEventListenersFactory__sv_instance = v
    return v
# jsig GameLevelDisplayChangeEventListenersFactory__clinit -> i64
fn GameLevelDisplayChangeEventListenersFactory__clinit ()
    returning i64
    if ((deref GameLevelDisplayChangeEventListenersFactory__sinit) != 0:i64)
        return 0:i64
    GameLevelDisplayChangeEventListenersFactory__sinit = 1:i64
    (Object__clinit)
    GameLevelDisplayChangeEventListenersFactory__sv_instance = (GameLevelDisplayChangeEventListenersFactory__new_0)
    return 0:i64
# jsig GameLevelDisplayChangeEventListenersFactory__initFields i64 -> i64
fn GameLevelDisplayChangeEventListenersFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameLevelDisplayChangeEventListenersFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameLevelDisplayChangeEventListenersFactory__init_0 i64 -> i64
fn GameLevelDisplayChangeEventListenersFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameLevelDisplayChangeEventListenersFactory__initFields this)
# jsig GameLevelDisplayChangeEventListenersFactory__new_0 -> i64
fn GameLevelDisplayChangeEventListenersFactory__new_0 ()
    returning i64
    (GameLevelDisplayChangeEventListenersFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameLevelDisplayChangeEventListenersFactory) (deref jsize_GameLevelDisplayChangeEventListenersFactory))
    (GameLevelDisplayChangeEventListenersFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameLevelDisplayChangeEventListenersFactory__s_getInstance_0 -> i64
fn GameLevelDisplayChangeEventListenersFactory__s_getInstance_0 ()
    returning i64
    (GameLevelDisplayChangeEventListenersFactory__clinit)
    return (GameLevelDisplayChangeEventListenersFactory__sget_instance)
# jsig GameLevelDisplayChangeEventListenersFactory__m_add_1__pO__xDisplayChangeEventListener i64 i64 -> i64
fn GameLevelDisplayChangeEventListenersFactory__m_add_1__pO__xDisplayChangeEventListener (this p_displayChangeEventListener)
    returning i64
    let this = (jI this)
    let p_displayChangeEventListener = (jI p_displayChangeEventListener)
    local l_displayChangeEventListener : i64 = p_displayChangeEventListener
    (jm_add_1__hO__xDisplayChangeEventListener (GameLevelDisplayChangeEventListenersFactory__uget_list this) (deref l_displayChangeEventListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO__xDisplayChangeEventListener (DisplayChangeEventHandler__s_getInstance_0) (deref l_displayChangeEventListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameLevelDisplayChangeEventListenersFactory__m_clear_0 i64 -> i64
fn GameLevelDisplayChangeEventListenersFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    local l_displayChangeEventHandler : i64 = (DisplayChangeEventHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayChangeEventListener : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (GameLevelDisplayChangeEventListenersFactory__uget_list this))
    local jfirst_N67390 : bool = true
    loop ()
        jfirst_N67390 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_displayChangeEventListener = (jr_aget (jgetf_objectArray (GameLevelDisplayChangeEventListenersFactory__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeListener_1__hO__xDisplayChangeEventListener (deref l_displayChangeEventHandler) (deref l_displayChangeEventListener))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GameLevelDisplayChangeEventListenersFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


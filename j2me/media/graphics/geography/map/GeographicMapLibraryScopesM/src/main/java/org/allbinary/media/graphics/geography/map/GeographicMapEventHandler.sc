#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapEventHandler extends BasicEventHandler
# jfield GeographicMapEventHandler list
global GeographicMapEventHandler__sinit = 0:i64
global GeographicMapEventHandler__sv_instance = 0:i64
# jsig GeographicMapEventHandler__sget_instance -> i64
fn GeographicMapEventHandler__sget_instance ()
    returning i64
    (GeographicMapEventHandler__clinit)
    return (deref GeographicMapEventHandler__sv_instance)
# jsig GeographicMapEventHandler__sset_instance i64 -> i64
fn GeographicMapEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeographicMapEventHandler__clinit)
    GeographicMapEventHandler__sv_instance = v
    return v
# jsig GeographicMapEventHandler__clinit -> i64
fn GeographicMapEventHandler__clinit ()
    returning i64
    if ((deref GeographicMapEventHandler__sinit) != 0:i64)
        return 0:i64
    GeographicMapEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GeographicMapEventHandler__sv_instance = (GeographicMapEventHandler__new_0)
    return 0:i64
# jsig GeographicMapEventHandler__initFields i64 -> i64
fn GeographicMapEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapEventHandler__s_getInstance_0 -> i64
fn GeographicMapEventHandler__s_getInstance_0 ()
    returning i64
    (GeographicMapEventHandler__clinit)
    return (GeographicMapEventHandler__sget_instance)
# jsig GeographicMapEventHandler__init_0 i64 -> i64
fn GeographicMapEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapEventHandler__initFields this)
    return 0:i64
# jsig GeographicMapEventHandler__new_0 -> i64
fn GeographicMapEventHandler__new_0 ()
    returning i64
    (GeographicMapEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapEventHandler) (deref jsize_GeographicMapEventHandler))
    (GeographicMapEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapEventHandler__m_addListener_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn GeographicMapEventHandler__m_addListener_1__pO__xAllBinaryGameLayer (this p_gameLayer)
    returning i64
    let this = (jI this)
    let p_gameLayer = (jI p_gameLayer)
    local l_gameLayer : i64 = p_gameLayer
    if (jt (jnot (jm_contains_1__hO__xAllBinaryGameLayer (GeographicMapEventHandler__uget_list this) (deref l_gameLayer))))
        (jm_add_1__hO__xAllBinaryGameLayer (GeographicMapEventHandler__uget_list this) (deref l_gameLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeographicMapEventHandler__m_removeAllListeners_0 i64 -> i64
fn GeographicMapEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (GeographicMapEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn GeographicMapEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (GeographicMapEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapEventHandler__m_fireEvent_0 i64 -> i64
fn GeographicMapEventHandler__m_fireEvent_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_size_0 (GeographicMapEventHandler__uget_list this))
    local jfirst_N69982 : bool = true
    loop ()
        jfirst_N69982 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_gameLayer : i64 = (jm_get_1__hI (GeographicMapEventHandler__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_move_0 (deref l_gameLayer))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (GeographicMapEventHandler__uget_logUtil this) (jgetf_EXCEPTION (GeographicMapEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


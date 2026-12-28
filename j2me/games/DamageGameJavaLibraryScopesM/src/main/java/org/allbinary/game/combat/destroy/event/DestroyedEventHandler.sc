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
# jpackage org.allbinary.game.combat.destroy.event
# jclass DestroyedEventHandler extends BasicEventHandler
# jfield DestroyedEventHandler list
global DestroyedEventHandler__sinit = 0:i64
global DestroyedEventHandler__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig DestroyedEventHandler__sget_CLASS_LOCK_OBJECT -> i64
fn DestroyedEventHandler__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (DestroyedEventHandler__clinit)
    return (deref DestroyedEventHandler__sv_CLASS_LOCK_OBJECT)
# jsig DestroyedEventHandler__sset_CLASS_LOCK_OBJECT i64 -> i64
fn DestroyedEventHandler__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (DestroyedEventHandler__clinit)
    DestroyedEventHandler__sv_CLASS_LOCK_OBJECT = v
    return v
global DestroyedEventHandler__sv_instance = 0:i64
# jsig DestroyedEventHandler__sget_instance -> i64
fn DestroyedEventHandler__sget_instance ()
    returning i64
    (DestroyedEventHandler__clinit)
    return (deref DestroyedEventHandler__sv_instance)
# jsig DestroyedEventHandler__sset_instance i64 -> i64
fn DestroyedEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (DestroyedEventHandler__clinit)
    DestroyedEventHandler__sv_instance = v
    return v
# jsig DestroyedEventHandler__clinit -> i64
fn DestroyedEventHandler__clinit ()
    returning i64
    if ((deref DestroyedEventHandler__sinit) != 0:i64)
        return 0:i64
    DestroyedEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    DestroyedEventHandler__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    DestroyedEventHandler__sv_instance = (DestroyedEventHandler__new_0)
    return 0:i64
# jsig DestroyedEventHandler__initFields i64 -> i64
fn DestroyedEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (DestroyedEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEventHandler__s_getInstance_0 -> i64
fn DestroyedEventHandler__s_getInstance_0 ()
    returning i64
    (DestroyedEventHandler__clinit)
    return (DestroyedEventHandler__sget_instance)
# jsig DestroyedEventHandler__init_0 i64 -> i64
fn DestroyedEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyedEventHandler__initFields this)
    return 0:i64
# jsig DestroyedEventHandler__new_0 -> i64
fn DestroyedEventHandler__new_0 ()
    returning i64
    (DestroyedEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_DestroyedEventHandler) (deref jsize_DestroyedEventHandler))
    (DestroyedEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyedEventHandler__m_addListener_1__pO__xCollidableDestroyableDamageableLayer i64 i64 -> i64
fn DestroyedEventHandler__m_addListener_1__pO__xCollidableDestroyableDamageableLayer (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    if (jt (jnot (jm_contains_1__hO__xCollidableDestroyableDamageableLayer (DestroyedEventHandler__uget_list this) (deref l_collidableDestroyableDamageableLayer))))
        (jm_add_1__hO__xCollidableDestroyableDamageableLayer (DestroyedEventHandler__uget_list this) (deref l_collidableDestroyableDamageableLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DestroyedEventHandler__m_removeAllListeners_0 i64 -> i64
fn DestroyedEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (DestroyedEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn DestroyedEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (DestroyedEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn DestroyedEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (DestroyedEventHandler__uget_list this))
    local jfirst_N76241 : bool = true
    loop ()
        jfirst_N76241 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_collidableDestroyableDamageableLayer : i64 = (jr_aget (jgetf_objectArray (DestroyedEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onDestroyed_1__hO__xDestroyedEvent (deref l_collidableDestroyableDamageableLayer) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (DestroyedEventHandler__uget_logUtil this) (jgetf_EXCEPTION (DestroyedEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_fireEvent_1__hO__xAllBinaryEventObject this (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn DestroyedEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_destroyedEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onDestroyed_1__hO__xDestroyedEvent (deref l_destroyedEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


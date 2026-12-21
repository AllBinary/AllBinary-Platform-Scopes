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
# jpackage org.allbinary.game.terrain
# jclass TerrainEventHandler extends BasicEventHandler
# jfield TerrainEventHandler list
global TerrainEventHandler__sinit = 0:i64
global TerrainEventHandler__sv_hashtable = 0:i64
# jsig TerrainEventHandler__sget_hashtable -> i64
fn TerrainEventHandler__sget_hashtable ()
    returning i64
    (TerrainEventHandler__clinit)
    return (deref TerrainEventHandler__sv_hashtable)
# jsig TerrainEventHandler__sset_hashtable i64 -> i64
fn TerrainEventHandler__sset_hashtable (v)
    returning i64
    let v = (jI v)
    (TerrainEventHandler__clinit)
    TerrainEventHandler__sv_hashtable = v
    return v
# jsig TerrainEventHandler__clinit -> i64
fn TerrainEventHandler__clinit ()
    returning i64
    if ((deref TerrainEventHandler__sinit) != 0:i64)
        return 0:i64
    TerrainEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    TerrainEventHandler__sv_hashtable = (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
    return 0:i64
# jsig TerrainEventHandler__initFields i64 -> i64
fn TerrainEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (TerrainEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventHandler__s_init_0 -> i64
fn TerrainEventHandler__s_init_0 ()
    returning i64
    (TerrainEventHandler__clinit)
    (TerrainEventHandler__sset_hashtable (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventHandler__s_getInstance_1__pO i64 -> i64
fn TerrainEventHandler__s_getInstance_1__pO (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (TerrainEventHandler__clinit)
    local l_anyType : i64 = p_anyType
    local l_eventHandlerCanBeNull : i64 = (jm_get_1__hO__xAny (TerrainEventHandler__sget_hashtable) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_eventHandlerCanBeNull) == 0:i64)))
        l_eventHandlerCanBeNull = (TerrainEventHandler__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xAny_Any (TerrainEventHandler__sget_hashtable) (deref l_anyType) (deref l_eventHandlerCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_eventHandlerCanBeNull)
# jsig TerrainEventHandler__init_0 i64 -> i64
fn TerrainEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TerrainEventHandler__initFields this)
    return 0:i64
# jsig TerrainEventHandler__new_0 -> i64
fn TerrainEventHandler__new_0 ()
    returning i64
    (TerrainEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_TerrainEventHandler) (deref jsize_TerrainEventHandler))
    (TerrainEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainEventHandler__m_addListener_1__pO__xTerrainEventListener i64 i64 -> i64
fn TerrainEventHandler__m_addListener_1__pO__xTerrainEventListener (this p_terrainEventListener)
    returning i64
    let this = (jI this)
    let p_terrainEventListener = (jI p_terrainEventListener)
    local l_terrainEventListener : i64 = p_terrainEventListener
    if (jt (jnot (jm_contains_1__hO__xTerrainEventListener (TerrainEventHandler__uget_list this) (deref l_terrainEventListener))))
        (jm_add_1__hO__xTerrainEventListener (TerrainEventHandler__uget_list this) (deref l_terrainEventListener))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TerrainEventHandler__m_removeAllListeners_0 i64 -> i64
fn TerrainEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (TerrainEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn TerrainEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (TerrainEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn TerrainEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (TerrainEventHandler__uget_list this))
    local jfirst_N69463 : bool = true
    loop ()
        jfirst_N69463 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_terrainEventListener : i64 = (jm_get_1__hI (TerrainEventHandler__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onTerrainEvent_1__hO__xTerrainEvent (deref l_terrainEventListener) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (TerrainEventHandler__uget_logUtil this) (jgetf_EXCEPTION (TerrainEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig TerrainEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn TerrainEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_terrainEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onTerrainEvent_1__hO__xTerrainEvent (deref l_terrainEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


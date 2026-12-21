# Generated Code Do Not Modify
# jpackage org.allbinary.game.terrain
# jclass TerrainEventListener extends Object implements TerrainEventListenerInterface
# jfield TerrainEventListener list
global TerrainEventListener__sinit = 0:i64
# jsig TerrainEventListener__clinit -> i64
fn TerrainEventListener__clinit ()
    returning i64
    if ((deref TerrainEventListener__sinit) != 0:i64)
        return 0:i64
    TerrainEventListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TerrainEventListener__initFields i64 -> i64
fn TerrainEventListener__initFields (this)
    returning i64
    let this = (jI this)
    (TerrainEventListener__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventListener__init_0 i64 -> i64
fn TerrainEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TerrainEventListener__initFields this)
# jsig TerrainEventListener__new_0 -> i64
fn TerrainEventListener__new_0 ()
    returning i64
    (TerrainEventListener__clinit)
    local this : i64 = (jnew (deref jcid_TerrainEventListener) (deref jsize_TerrainEventListener))
    (TerrainEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn TerrainEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventListener__m_onTerrainEvent_1__pO__xTerrainEvent i64 i64 -> i64
fn TerrainEventListener__m_onTerrainEvent_1__pO__xTerrainEvent (this p_terrainEvent)
    returning i64
    let this = (jI this)
    let p_terrainEvent = (jI p_terrainEvent)
    local l_terrainEvent : i64 = p_terrainEvent
    (jm_clear_0 (TerrainEventListener__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xTerrainEvent (TerrainEventListener__uget_list this) (deref l_terrainEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TerrainEventListener__m_getList_0 i64 -> i64
fn TerrainEventListener__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (TerrainEventListener__uget_list this)


# Generated Code Do Not Modify
# jpackage org.allbinary.game.input.analog
# jclass AnalogLocationInputFactory extends Object
# jfield AnalogLocationInputFactory list
global AnalogLocationInputFactory__sinit = 0:i64
global AnalogLocationInputFactory__sv_instance = 0:i64
# jsig AnalogLocationInputFactory__sget_instance -> i64
fn AnalogLocationInputFactory__sget_instance ()
    returning i64
    (AnalogLocationInputFactory__clinit)
    return (deref AnalogLocationInputFactory__sv_instance)
# jsig AnalogLocationInputFactory__sset_instance i64 -> i64
fn AnalogLocationInputFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnalogLocationInputFactory__clinit)
    AnalogLocationInputFactory__sv_instance = v
    return v
# jsig AnalogLocationInputFactory__clinit -> i64
fn AnalogLocationInputFactory__clinit ()
    returning i64
    if ((deref AnalogLocationInputFactory__sinit) != 0:i64)
        return 0:i64
    AnalogLocationInputFactory__sinit = 1:i64
    (Object__clinit)
    AnalogLocationInputFactory__sv_instance = (AnalogLocationInputFactory__new_0)
    return 0:i64
# jsig AnalogLocationInputFactory__initFields i64 -> i64
fn AnalogLocationInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AnalogLocationInputFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogLocationInputFactory__s_getInstance_0 -> i64
fn AnalogLocationInputFactory__s_getInstance_0 ()
    returning i64
    (AnalogLocationInputFactory__clinit)
    return (AnalogLocationInputFactory__sget_instance)
# jsig AnalogLocationInputFactory__init_0 i64 -> i64
fn AnalogLocationInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogLocationInputFactory__initFields this)
    return 0:i64
# jsig AnalogLocationInputFactory__new_0 -> i64
fn AnalogLocationInputFactory__new_0 ()
    returning i64
    (AnalogLocationInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_AnalogLocationInputFactory) (deref jsize_AnalogLocationInputFactory))
    (AnalogLocationInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogLocationInputFactory__m_addPlayer_1__pI i64 i64 -> i64
fn AnalogLocationInputFactory__m_addPlayer_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    local l_analogLocationInput : i64 = (AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT)
    if (jt (jb ((deref l_playerInputId) < (jm_size_0 (AnalogLocationInputFactory__uget_list this)))))
        l_analogLocationInput = (jm_get_1__hI (AnalogLocationInputFactory__uget_list this) (deref l_playerInputId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_analogLocationInput) == (AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT))))
        l_analogLocationInput = (AnalogLocationInput__new_1 (deref l_playerInputId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xAnalogLocationInput (AnalogLocationInputFactory__uget_list this) (deref l_analogLocationInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AnalogLocationInputFactory__m_getInstanceForPlayer_1__pI i64 i64 -> i64
fn AnalogLocationInputFactory__m_getInstanceForPlayer_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    return (jm_get_1__hI (AnalogLocationInputFactory__uget_list this) (deref l_playerInputId))
# jsig AnalogLocationInputFactory__m_getList_0 i64 -> i64
fn AnalogLocationInputFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInputFactory__uget_list this)


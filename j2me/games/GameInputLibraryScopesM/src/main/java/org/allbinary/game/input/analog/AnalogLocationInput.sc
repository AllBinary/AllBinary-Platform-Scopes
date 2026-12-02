# Generated Code Do Not Modify
# jpackage org.allbinary.game.input.analog
# jclass AnalogLocationInput extends Object
# jfield AnalogLocationInput playerId customGPoint rz rightTrigger leftTrigger
global AnalogLocationInput__sinit = 0:i64
global AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT = 0:i64
# jsig AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT -> i64
fn AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT ()
    returning i64
    (AnalogLocationInput__clinit)
    return (deref AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT)
# jsig AnalogLocationInput__sset_NULL_ANALOG_LOCATION_INPUT i64 -> i64
fn AnalogLocationInput__sset_NULL_ANALOG_LOCATION_INPUT (v)
    returning i64
    let v = (jI v)
    (AnalogLocationInput__clinit)
    AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT = v
    return v
# jsig AnalogLocationInput__clinit -> i64
fn AnalogLocationInput__clinit ()
    returning i64
    if ((deref AnalogLocationInput__sinit) != 0:i64)
        return 0:i64
    AnalogLocationInput__sinit = 1:i64
    (Object__clinit)
    AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT = (AnalogLocationInput__new_1 -1:i64)
    return 0:i64
# jsig AnalogLocationInput__initFields i64 -> i64
fn AnalogLocationInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnalogLocationInput__init_1 i64 i64 -> i64
fn AnalogLocationInput__init_1 (this p_playerId)
    returning i64
    let this = (jI this)
    let p_playerId = (jI p_playerId)
    local l_playerId : i64 = p_playerId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogLocationInput__initFields this)
    (AnalogLocationInput__uset_playerId this (deref l_playerId))
    (AnalogLocationInput__uset_customGPoint this (CustomGPoint__new_3 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogLocationInput__new_1 i64 -> i64
fn AnalogLocationInput__new_1 (p_playerId)
    returning i64
    let p_playerId = (jI p_playerId)
    (AnalogLocationInput__clinit)
    local this : i64 = (jnew (deref jcid_AnalogLocationInput) (deref jsize_AnalogLocationInput))
    (AnalogLocationInput__init_1 (deref this) p_playerId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogLocationInput__m_getPlayerId_0 i64 -> i64
fn AnalogLocationInput__m_getPlayerId_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInput__uget_playerId this)
# jsig AnalogLocationInput__m_getCustomGPoint_0 i64 -> i64
fn AnalogLocationInput__m_getCustomGPoint_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInput__uget_customGPoint this)
# jsig AnalogLocationInput__m_getRz_0 i64 -> i64
fn AnalogLocationInput__m_getRz_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInput__uget_rz this)
# jsig AnalogLocationInput__m_setRz_1__pI i64 i64 -> i64
fn AnalogLocationInput__m_setRz_1__pI (this p_rz)
    returning i64
    let this = (jI this)
    let p_rz = (jI p_rz)
    local l_rz : i64 = p_rz
    (AnalogLocationInput__uset_rz this (deref l_rz))
    return 0:i64
# jsig AnalogLocationInput__m_getRightTrigger_0 i64 -> i64
fn AnalogLocationInput__m_getRightTrigger_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInput__uget_rightTrigger this)
# jsig AnalogLocationInput__m_setRightTrigger_1__pI i64 i64 -> i64
fn AnalogLocationInput__m_setRightTrigger_1__pI (this p_rightTrigger)
    returning i64
    let this = (jI this)
    let p_rightTrigger = (jI p_rightTrigger)
    local l_rightTrigger : i64 = p_rightTrigger
    (AnalogLocationInput__uset_rightTrigger this (deref l_rightTrigger))
    return 0:i64
# jsig AnalogLocationInput__m_getLeftTrigger_0 i64 -> i64
fn AnalogLocationInput__m_getLeftTrigger_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogLocationInput__uget_leftTrigger this)
# jsig AnalogLocationInput__m_setLeftTrigger_1__pI i64 i64 -> i64
fn AnalogLocationInput__m_setLeftTrigger_1__pI (this p_leftTrigger)
    returning i64
    let this = (jI this)
    let p_leftTrigger = (jI p_leftTrigger)
    local l_leftTrigger : i64 = p_leftTrigger
    (AnalogLocationInput__uset_leftTrigger this (deref l_leftTrigger))
    return 0:i64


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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonInput extends Input implements GameKeyEventSourceInterface
# jfield TouchButtonInput logUtil gameKeyEventFactory TOUCH_BUTTON_SOURCE_ID gameKeyEvent
global TouchButtonInput__sinit = 0:i64
# jsig TouchButtonInput__clinit -> i64
fn TouchButtonInput__clinit ()
    returning i64
    if ((deref TouchButtonInput__sinit) != 0:i64)
        return 0:i64
    TouchButtonInput__sinit = 1:i64
    (Input__clinit)
    return 0:i64
# jsig TouchButtonInput__initFields i64 -> i64
fn TouchButtonInput__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonInput__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonInput__uset_TOUCH_BUTTON_SOURCE_ID this (jgetf_TOUCH_BUTTON_SOURCE_ID (TouchButtonInput__uget_gameKeyEventFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonInput__uset_gameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonInput__init_2 i64 i64 i64 -> i64
fn TouchButtonInput__init_2 (this p_id p_name)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    (Input__init_2 this (deref l_id) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonInput__initFields this)
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hIO (deref l_inputFactory) (jm_getId_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonInput__new_2 i64 i64 -> i64
fn TouchButtonInput__new_2 (p_id p_name)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    (TouchButtonInput__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonInput) (deref jsize_TouchButtonInput))
    (TouchButtonInput__init_2 (deref this) p_id p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonInput__m_update_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn TouchButtonInput__m_update_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    loop ()
        local l_gameKey : i64 = (jm_getInstance_1__hI (deref l_inputToGameKeyMapping) (jm_getId_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (TouchButtonInput__uset_gameKeyEvent this (jm_getInstanceForInput_2__hOO (TouchButtonInput__uget_gameKeyEventFactory this) this (deref l_gameKey)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (TouchButtonInput__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_UPDATE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonInput__m_getSourceId_0 i64 -> i64
fn TouchButtonInput__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonInput__uget_TOUCH_BUTTON_SOURCE_ID this)
# jsig TouchButtonInput__m_getGameKeyEvent_0 i64 -> i64
fn TouchButtonInput__m_getGameKeyEvent_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonInput__uget_gameKeyEvent this)


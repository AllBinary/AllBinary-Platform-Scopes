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
# jpackage org.allbinary.game.displayable.canvas
# jclass DemoGameBehavior extends Object
# jfield DemoGameBehavior logUtil
global DemoGameBehavior__sinit = 0:i64
global DemoGameBehavior__sv_instance = 0:i64
# jsig DemoGameBehavior__sget_instance -> i64
fn DemoGameBehavior__sget_instance ()
    returning i64
    (DemoGameBehavior__clinit)
    return (deref DemoGameBehavior__sv_instance)
# jsig DemoGameBehavior__sset_instance i64 -> i64
fn DemoGameBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (DemoGameBehavior__clinit)
    DemoGameBehavior__sv_instance = v
    return v
# jsig DemoGameBehavior__clinit -> i64
fn DemoGameBehavior__clinit ()
    returning i64
    if ((deref DemoGameBehavior__sinit) != 0:i64)
        return 0:i64
    DemoGameBehavior__sinit = 1:i64
    (Object__clinit)
    DemoGameBehavior__sv_instance = (DemoGameBehavior__new_0)
    return 0:i64
# jsig DemoGameBehavior__initFields i64 -> i64
fn DemoGameBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (DemoGameBehavior__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameBehavior__init_0 i64 -> i64
fn DemoGameBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DemoGameBehavior__initFields this)
# jsig DemoGameBehavior__new_0 -> i64
fn DemoGameBehavior__new_0 ()
    returning i64
    (DemoGameBehavior__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameBehavior) (deref jsize_DemoGameBehavior))
    (DemoGameBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameBehavior__s_getInstance_0 -> i64
fn DemoGameBehavior__s_getInstance_0 ()
    returning i64
    (DemoGameBehavior__clinit)
    return (DemoGameBehavior__sget_instance)
# jsig DemoGameBehavior__m_init_0 i64 -> i64
fn DemoGameBehavior__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameBehavior__m_pause_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_pause_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_unPause_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_unPause_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_updateTouch_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_updateTouch_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_updateScreenButtonPaintable_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_updateScreenButtonPaintable_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_setTouchPaintableP_1__hU (deref l_allBinaryGameCanvas) (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameBehavior__m_setGameState_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_setGameState_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_removeAllGameKeyInputListeners_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_removeAllGameKeyInputListeners_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_updateEndGameProcessor_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_updateEndGameProcessor_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_buildGame_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_buildGame_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig DemoGameBehavior__m_run_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DemoGameBehavior__m_run_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DemoGameBehavior__uget_logUtil this) (jm_toString_0 (jgetf_BOT (GameTypeFactory__s_getInstance_0))) this (jgetf_RUN (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameBehavior__m_setHighScore_6__pOOSLZZ__xAbeClientInformationInterface_AllBinaryGameCanvas_String_long_boolean_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn DemoGameBehavior__m_setHighScore_6__pOOSLZZ__xAbeClientInformationInterface_AllBinaryGameCanvas_String_long_boolean_boolean (this p_abeClientInformation p_allBinaryGameCanvas p_name p_score p_autoSubmit p_isLast)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    let p_name = (jI p_name)
    let p_score = (jI p_score)
    let p_autoSubmit = (jI p_autoSubmit)
    let p_isLast = (jI p_isLast)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    local l_name : i64 = p_name
    local l_score : i64 = p_score
    local l_autoSubmit : i64 = p_autoSubmit
    local l_isLast : i64 = p_isLast
    return 0:i64


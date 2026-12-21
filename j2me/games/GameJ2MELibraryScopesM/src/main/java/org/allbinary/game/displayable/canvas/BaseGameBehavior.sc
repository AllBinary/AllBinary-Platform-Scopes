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
# jclass BaseGameBehavior extends DemoGameBehavior
global BaseGameBehavior__sinit = 0:i64
global BaseGameBehavior__sv_instanceC = 0:i64
# jsig BaseGameBehavior__sget_instanceC -> i64
fn BaseGameBehavior__sget_instanceC ()
    returning i64
    (BaseGameBehavior__clinit)
    return (deref BaseGameBehavior__sv_instanceC)
# jsig BaseGameBehavior__sset_instanceC i64 -> i64
fn BaseGameBehavior__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (BaseGameBehavior__clinit)
    BaseGameBehavior__sv_instanceC = v
    return v
# jsig BaseGameBehavior__clinit -> i64
fn BaseGameBehavior__clinit ()
    returning i64
    if ((deref BaseGameBehavior__sinit) != 0:i64)
        return 0:i64
    BaseGameBehavior__sinit = 1:i64
    (DemoGameBehavior__clinit)
    BaseGameBehavior__sv_instanceC = (BaseGameBehavior__new_0)
    return 0:i64
# jsig BaseGameBehavior__initFields i64 -> i64
fn BaseGameBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseGameBehavior__init_0 i64 -> i64
fn BaseGameBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (DemoGameBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseGameBehavior__initFields this)
# jsig BaseGameBehavior__new_0 -> i64
fn BaseGameBehavior__new_0 ()
    returning i64
    (BaseGameBehavior__clinit)
    local this : i64 = (jnew (deref jcid_BaseGameBehavior) (deref jsize_BaseGameBehavior))
    (BaseGameBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseGameBehavior__s_getInstance_0 -> i64
fn BaseGameBehavior__s_getInstance_0 ()
    returning i64
    (BaseGameBehavior__clinit)
    return (BaseGameBehavior__sget_instanceC)
# jsig BaseGameBehavior__m_init_0 i64 -> i64
fn BaseGameBehavior__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameAdStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_playingAdState_0 (deref l_gameAdState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_pause_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_pause_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AS_GAME_THREAD (OpenGLFeatureFactory__s_getInstance_0))))
        local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunnable_1__hU (deref l_currentDisplayableFactory) (jgetf_gamePauseRunnable (deref l_allBinaryGameCanvas)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseGameBehavior__m_unPause_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_unPause_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    if (jt (jm_isDefault_1__hU (Features__s_getInstance_0) (jgetf_OPENGL_AS_GAME_THREAD (OpenGLFeatureFactory__s_getInstance_0))))
        local l_currentDisplayableFactory : i64 = (CurrentDisplayableFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunnable_1__hU (deref l_currentDisplayableFactory) (jgetf_gameRunnable (deref l_allBinaryGameCanvas)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setDisplayable_1__hO__xAllBinaryGameCanvas (deref l_currentDisplayableFactory) (deref l_allBinaryGameCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseGameBehavior__m_updateTouch_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_updateTouch_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_updateTouch2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_updateScreenButtonPaintable_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_updateScreenButtonPaintable_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_updateScreenButtonPaintable2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_setGameState_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_setGameState_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_updateGameState_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_removeAllGameKeyInputListeners_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_removeAllGameKeyInputListeners_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_removeAllGameKeyInputListeners2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_updateEndGameProcessor_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_updateEndGameProcessor_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_updateEndGameProcessor2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_buildGame_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_buildGame_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_buildGame2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_run_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseGameBehavior__m_run_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_run2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameBehavior__m_setHighScore_6__pOOSLZZ__xAbeClientInformationInterface_AllBinaryGameCanvas_String_long_boolean_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn BaseGameBehavior__m_setHighScore_6__pOOSLZZ__xAbeClientInformationInterface_AllBinaryGameCanvas_String_long_boolean_boolean (this p_abeClientInformation p_allBinaryGameCanvas p_name p_score p_autoSubmit p_isLast)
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
    (jm_setHighScore2_5__hOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean (deref l_allBinaryGameCanvas) (deref l_abeClientInformation) (deref l_name) (deref l_score) (deref l_autoSubmit) (deref l_isLast))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


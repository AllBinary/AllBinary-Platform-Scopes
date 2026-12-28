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
# jpackage org.allbinary.game.displayable.canvas
# jclass NullGameCanvas extends AllBinaryGameCanvas
# jfield NullGameCanvas runningNull
global NullGameCanvas__sinit = 0:i64
global NullGameCanvas__sv_instance = 0:i64
# jsig NullGameCanvas__sget_instance -> i64
fn NullGameCanvas__sget_instance ()
    returning i64
    (NullGameCanvas__clinit)
    return (deref NullGameCanvas__sv_instance)
# jsig NullGameCanvas__sset_instance i64 -> i64
fn NullGameCanvas__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullGameCanvas__clinit)
    NullGameCanvas__sv_instance = v
    return v
global NullGameCanvas__sv_NO_GAME = 0:i64
# jsig NullGameCanvas__sget_NO_GAME -> i64
fn NullGameCanvas__sget_NO_GAME ()
    returning i64
    (NullGameCanvas__clinit)
    return (deref NullGameCanvas__sv_NO_GAME)
# jsig NullGameCanvas__sset_NO_GAME i64 -> i64
fn NullGameCanvas__sset_NO_GAME (v)
    returning i64
    let v = (jI v)
    (NullGameCanvas__clinit)
    NullGameCanvas__sv_NO_GAME = v
    return v
global NullGameCanvas__sv_TYPE = 0:i64
# jsig NullGameCanvas__sget_TYPE -> i64
fn NullGameCanvas__sget_TYPE ()
    returning i64
    (NullGameCanvas__clinit)
    return (deref NullGameCanvas__sv_TYPE)
# jsig NullGameCanvas__sset_TYPE i64 -> i64
fn NullGameCanvas__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (NullGameCanvas__clinit)
    NullGameCanvas__sv_TYPE = v
    return v
# jsig NullGameCanvas__clinit -> i64
fn NullGameCanvas__clinit ()
    returning i64
    if ((deref NullGameCanvas__sinit) != 0:i64)
        return 0:i64
    NullGameCanvas__sinit = 1:i64
    (AllBinaryGameCanvas__clinit)
    NullGameCanvas__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    NullGameCanvas__sv_NO_GAME = (jr_str "No Background Game")
    NullGameCanvas__sv_TYPE = 1:i64
    return 0:i64
# jsig NullGameCanvas__initFields i64 -> i64
fn NullGameCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (NullGameCanvas__uset_runningNull this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__s_createNull_0 -> i64
fn NullGameCanvas__s_createNull_0 ()
    returning i64
    (NullGameCanvas__clinit)
    loop ()
        local jreturn_N89207 : i64 = (NullGameCanvas__new_1 (AllBinaryGameLayerManager__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        return (deref jreturn_N89207)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSSSU (LogUtil__s_getInstance_0) (jgetf_EXCEPTION (CommonStrings__s_getInstance_0)) (jr_str "NullGameCanvas") (jgetf_GET_INSTANCE (CommonStrings__s_getInstance_0)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__s_getInstance_0 -> i64
fn NullGameCanvas__s_getInstance_0 ()
    returning i64
    (NullGameCanvas__clinit)
    if (jt (jb ((NullGameCanvas__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (NullGameCanvas__sset_instance (NullGameCanvas__s_createNull_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (NullGameCanvas__sget_instance)
# jsig NullGameCanvas__s_createCanvas_1__pO i64 -> i64
fn NullGameCanvas__s_createCanvas_1__pO (p_gameLayerManager)
    returning i64
    let p_gameLayerManager = (jI p_gameLayerManager)
    (NullGameCanvas__clinit)
    local l_gameLayerManager : i64 = p_gameLayerManager
    local l_nullGameCanvas : i64 = (NullGameCanvas__new_1 (deref l_gameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInitialized_1__hZ (deref l_nullGameCanvas) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTitle_1__hS (deref l_nullGameCanvas) (NullGameCanvas__sget_NO_GAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_nullGameCanvas)
# jsig NullGameCanvas__init_1 i64 i64 -> i64
fn NullGameCanvas__init_1 (this p_gameLayerManager)
    returning i64
    let this = (jI this)
    let p_gameLayerManager = (jI p_gameLayerManager)
    local l_gameLayerManager : i64 = p_gameLayerManager
    (AllBinaryGameCanvas__init_5 this (NullCommandListener__sget_NULL_COMMAND_LISTENER) (deref l_gameLayerManager) (NoHighScoresFactory__s_getInstance_0) (BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullGameCanvas__initFields this)
    (AllBinaryGameCanvas__m_setWait_1__hI this 1200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__new_1 i64 -> i64
fn NullGameCanvas__new_1 (p_gameLayerManager)
    returning i64
    let p_gameLayerManager = (jI p_gameLayerManager)
    (NullGameCanvas__clinit)
    local this : i64 = (jnew (deref jcid_NullGameCanvas) (deref jsize_NullGameCanvas))
    (NullGameCanvas__init_1 (deref this) p_gameLayerManager)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullGameCanvas__m_isGameOver_0 i64 -> i64
fn NullGameCanvas__m_isGameOver_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGameCanvas__m_setRunning_1__pZ i64 i64 -> i64
fn NullGameCanvas__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (NullGameCanvas__uset_runningNull this (deref l_running))
    return 0:i64
# jsig NullGameCanvas__m_isRunning_0 i64 -> i64
fn NullGameCanvas__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (NullGameCanvas__uget_runningNull this)
# jsig NullGameCanvas__m_pause_0 i64 -> i64
fn NullGameCanvas__m_pause_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPaused_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__m_unPause_0 i64 -> i64
fn NullGameCanvas__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPaused_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn NullGameCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__m_buildGameInit_1__pZ i64 i64 -> i64
fn NullGameCanvas__m_buildGameInit_1__pZ (this p_isProgress)
    returning i64
    let this = (jI this)
    let p_isProgress = (jI p_isProgress)
    local l_isProgress : i64 = p_isProgress
    return 0:i64
# jsig NullGameCanvas__m_draw_1__pO__xGraphics i64 i64 -> i64
fn NullGameCanvas__m_draw_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig NullGameCanvas__m_run_0 i64 -> i64
fn NullGameCanvas__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (NullGameCanvas__uget_logUtil this) (jgetf_START_RUNNABLE (NullGameCanvas__uget_commonStrings this)) this (jgetf_RUN (NullGameCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (NullGameCanvas__uget_logUtil this) (jgetf_END_RUNNABLE (NullGameCanvas__uget_commonStrings this)) this (jgetf_RUN (NullGameCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (NullGameCanvas__uget_logUtil this) (jgetf_EXCEPTION (NullGameCanvas__uget_commonStrings this)) this (jgetf_RUN (NullGameCanvas__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullGameCanvas__m_getType_0 i64 -> i64
fn NullGameCanvas__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (NullGameCanvas__sget_TYPE)


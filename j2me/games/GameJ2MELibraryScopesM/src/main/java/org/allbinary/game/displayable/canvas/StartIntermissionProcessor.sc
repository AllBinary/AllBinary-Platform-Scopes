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
# jclass StartIntermissionProcessor extends Processor
# jfield StartIntermissionProcessor logUtil commonStrings gameCanvas WAIT
global StartIntermissionProcessor__sinit = 0:i64
# jsig StartIntermissionProcessor__clinit -> i64
fn StartIntermissionProcessor__clinit ()
    returning i64
    if ((deref StartIntermissionProcessor__sinit) != 0:i64)
        return 0:i64
    StartIntermissionProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig StartIntermissionProcessor__initFields i64 -> i64
fn StartIntermissionProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (StartIntermissionProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionProcessor__uset_WAIT this 5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StartIntermissionProcessor__init_1 i64 i64 -> i64
fn StartIntermissionProcessor__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionProcessor__initFields this)
    (StartIntermissionProcessor__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig StartIntermissionProcessor__new_1 i64 -> i64
fn StartIntermissionProcessor__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (StartIntermissionProcessor__clinit)
    local this : i64 = (jnew (deref jcid_StartIntermissionProcessor) (deref jsize_StartIntermissionProcessor))
    (StartIntermissionProcessor__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StartIntermissionProcessor__m_process_0 i64 -> i64
fn StartIntermissionProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isElapsedTNT_1__hL (jm_getTimeDelayHelper_0 (jm_getStartIntermissionInterface_0 (StartIntermissionProcessor__uget_gameCanvas this))) (StartIntermissionProcessor__uget_WAIT this)))
        (jm_putF_3__hSOS (StartIntermissionProcessor__uget_logUtil this) (jr_str "Intermission End") this (jgetf_PROCESS (StartIntermissionProcessor__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setEnabled_1__hZ (jm_getStartIntermissionInterface_0 (StartIntermissionProcessor__uget_gameCanvas this)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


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
# jpackage org.allbinary.game.displayable
# jclass RepaintRunnable extends ARunnable
# jfield RepaintRunnable canvas
global RepaintRunnable__sinit = 0:i64
# jsig RepaintRunnable__clinit -> i64
fn RepaintRunnable__clinit ()
    returning i64
    if ((deref RepaintRunnable__sinit) != 0:i64)
        return 0:i64
    RepaintRunnable__sinit = 1:i64
    (ARunnable__clinit)
    return 0:i64
# jsig RepaintRunnable__initFields i64 -> i64
fn RepaintRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RepaintRunnable__init_1 i64 i64 -> i64
fn RepaintRunnable__init_1 (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    (ARunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RepaintRunnable__initFields this)
    (RepaintRunnable__uset_canvas this (deref l_canvas))
    return 0:i64
# jsig RepaintRunnable__new_1 i64 -> i64
fn RepaintRunnable__new_1 (p_canvas)
    returning i64
    let p_canvas = (jI p_canvas)
    (RepaintRunnable__clinit)
    local this : i64 = (jnew (deref jcid_RepaintRunnable) (deref jsize_RepaintRunnable))
    (RepaintRunnable__init_1 (deref this) p_canvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RepaintRunnable__m_run_0 i64 -> i64
fn RepaintRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_repaint_0 (RepaintRunnable__uget_canvas this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_0 (DisplayInfoSingleton__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass LazyProgressCanvas extends ProgressCanvas
global LazyProgressCanvas__sinit = 0:i64
# jsig LazyProgressCanvas__clinit -> i64
fn LazyProgressCanvas__clinit ()
    returning i64
    if ((deref LazyProgressCanvas__sinit) != 0:i64)
        return 0:i64
    LazyProgressCanvas__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig LazyProgressCanvas__initFields i64 -> i64
fn LazyProgressCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LazyProgressCanvas__init_3 i64 i64 i64 i64 -> i64
fn LazyProgressCanvas__init_3 (this p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ProgressCanvas__init_3 this (deref l_title) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyProgressCanvas__initFields this)
    return 0:i64
# jsig LazyProgressCanvas__new_3 i64 i64 i64 -> i64
fn LazyProgressCanvas__new_3 (p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (LazyProgressCanvas__clinit)
    local this : i64 = (jnew (deref jcid_LazyProgressCanvas) (deref jsize_LazyProgressCanvas))
    (LazyProgressCanvas__init_3 (deref this) p_title p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LazyProgressCanvas__m_start_0 i64 -> i64
fn LazyProgressCanvas__m_start_0 (this)
    returning i64
    let this = (jI this)
    (ProgressCanvas__m_start_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyProgressCanvas__uset_hasPainted this 0:i64)
    return 0:i64
# jsig LazyProgressCanvas__m_end_0 i64 -> i64
fn LazyProgressCanvas__m_end_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (LazyProgressCanvas__uget_logUtil this) (jgetf_START (LazyProgressCanvas__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (LazyProgressCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_endActual_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (LazyProgressCanvas__uset_paintable this (LazyProgressCanvas__uget_GAUGE_PAINTABLE this))
        (jm_runTask_0 (ImageCacheFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_progressEnded_0 (ImageCacheFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (LazyProgressCanvas__uget_logUtil this) (jgetf_EXCEPTION (LazyProgressCanvas__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (LazyProgressCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyProgressCanvas__m_inGame_0 i64 -> i64
fn LazyProgressCanvas__m_inGame_0 (this)
    returning i64
    let this = (jI this)
    (LazyProgressCanvas__uset_inGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyProgressCanvas__m_endFromInitialLazyLoadingComplete_0 i64 -> i64
fn LazyProgressCanvas__m_endFromInitialLazyLoadingComplete_0 (this)
    returning i64
    let this = (jI this)
    (ProgressCanvas__m_endFromInitialLazyLoadingComplete_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyProgressCanvas__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyProgressCanvas__m_endIfPaintedSinceStart_0 i64 -> i64
fn LazyProgressCanvas__m_endIfPaintedSinceStart_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((LazyProgressCanvas__uget_paintable this) == (LazyProgressCanvas__uget_GAUGE_PAINTABLE this)))) and (jt (LazyProgressCanvas__uget_hasPainted this)))))
        (jm_endFromInitialLazyLoadingComplete_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


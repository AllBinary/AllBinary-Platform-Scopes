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
# jpackage org.allbinary.thread
# jclass ConcurrentImageLoadingProcessor extends BaseImageLoadingProcessor
# jfield ConcurrentImageLoadingProcessor logUtil runnable
global ConcurrentImageLoadingProcessor__sinit = 0:i64
# jsig ConcurrentImageLoadingProcessor__clinit -> i64
fn ConcurrentImageLoadingProcessor__clinit ()
    returning i64
    if ((deref ConcurrentImageLoadingProcessor__sinit) != 0:i64)
        return 0:i64
    ConcurrentImageLoadingProcessor__sinit = 1:i64
    (BaseImageLoadingProcessor__clinit)
    return 0:i64
# jsig ConcurrentImageLoadingProcessor__initFields i64 -> i64
fn ConcurrentImageLoadingProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (ConcurrentImageLoadingProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConcurrentImageLoadingProcessor__init_1 i64 i64 -> i64
fn ConcurrentImageLoadingProcessor__init_1 (this p_imageCache)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    local l_imageCache : i64 = p_imageCache
    (BaseImageLoadingProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConcurrentImageLoadingProcessor__initFields this)
    (ConcurrentImageLoadingProcessor__uset_runnable this (ImageCacheRunnable__new_2 this (deref l_imageCache)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConcurrentImageLoadingProcessor__new_1 i64 -> i64
fn ConcurrentImageLoadingProcessor__new_1 (p_imageCache)
    returning i64
    let p_imageCache = (jI p_imageCache)
    (ConcurrentImageLoadingProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ConcurrentImageLoadingProcessor) (deref jsize_ConcurrentImageLoadingProcessor))
    (ConcurrentImageLoadingProcessor__init_1 (deref this) p_imageCache)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConcurrentImageLoadingProcessor__m_runTask_0 i64 -> i64
fn ConcurrentImageLoadingProcessor__m_runTask_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isRunning_0 (ConcurrentImageLoadingProcessor__uget_runnable this))))
        (jm_runTask_1__hO (ImageThreadPool__s_getInstance_0) (ConcurrentImageLoadingProcessor__uget_runnable this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass ImageCacheRunnable extends BaseImageLoadingProcessor
# jfield ImageCacheRunnable jouter imageCache
# jouter ImageCacheRunnable ConcurrentImageLoadingProcessor
global ImageCacheRunnable__sinit = 0:i64
# jsig ImageCacheRunnable__clinit -> i64
fn ImageCacheRunnable__clinit ()
    returning i64
    if ((deref ImageCacheRunnable__sinit) != 0:i64)
        return 0:i64
    ImageCacheRunnable__sinit = 1:i64
    (BaseImageLoadingProcessor__clinit)
    return 0:i64
# jsig ImageCacheRunnable__initFields i64 -> i64
fn ImageCacheRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ConcurrentImageLoadingProcessor__init_1 i64 i64 -> i64
fn ConcurrentImageLoadingProcessor__init_1 (this p_imageCache)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    local l_imageCache : i64 = p_imageCache
    (BaseImageLoadingProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConcurrentImageLoadingProcessor__initFields this)
    (ConcurrentImageLoadingProcessor__uset_imageCache this (deref l_imageCache))
    return 0:i64
# jsig ConcurrentImageLoadingProcessor__new_1 i64 -> i64
fn ConcurrentImageLoadingProcessor__new_1 (p_imageCache)
    returning i64
    let p_imageCache = (jI p_imageCache)
    (ConcurrentImageLoadingProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ConcurrentImageLoadingProcessor) (deref jsize_ConcurrentImageLoadingProcessor))
    (ConcurrentImageLoadingProcessor__init_1 (deref this) p_imageCache)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConcurrentImageLoadingProcessor__m_run_0 i64 -> i64
fn ConcurrentImageLoadingProcessor__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_waitForLoadNow_0 (ConcurrentImageLoadingProcessor__uget_imageCache this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_loadImages_0 (ConcurrentImageLoadingProcessor__uget_imageCache this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_loadRemainingAnimations_0 (ConcurrentImageLoadingProcessor__uget_imageCache this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jgetf_inProgress (deref l_progressCanvas))))
            (jm_endFromInitialLazyLoadingComplete_0 (deref l_progressCanvas))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


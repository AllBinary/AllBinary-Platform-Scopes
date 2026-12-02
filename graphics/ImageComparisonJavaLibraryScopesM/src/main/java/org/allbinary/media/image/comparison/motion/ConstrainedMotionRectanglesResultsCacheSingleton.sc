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
# jpackage org.allbinary.media.image.comparison.motion
# jclass ConstrainedMotionRectanglesResultsCacheSingleton extends Object
# jfield ConstrainedMotionRectanglesResultsCacheSingleton logUtil
global ConstrainedMotionRectanglesResultsCacheSingleton__sinit = 0:i64
global ConstrainedMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0:i64
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__sget_cacheInterface -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__sget_cacheInterface ()
    returning i64
    (ConstrainedMotionRectanglesResultsCacheSingleton__clinit)
    return (deref ConstrainedMotionRectanglesResultsCacheSingleton__sv_cacheInterface)
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__sset_cacheInterface i64 -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__sset_cacheInterface (v)
    returning i64
    let v = (jI v)
    (ConstrainedMotionRectanglesResultsCacheSingleton__clinit)
    ConstrainedMotionRectanglesResultsCacheSingleton__sv_cacheInterface = v
    return v
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__clinit -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__clinit ()
    returning i64
    if ((deref ConstrainedMotionRectanglesResultsCacheSingleton__sinit) != 0:i64)
        return 0:i64
    ConstrainedMotionRectanglesResultsCacheSingleton__sinit = 1:i64
    (Object__clinit)
    ConstrainedMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    local l_instance : i64 = (jr_str "MotionRectanglesResultsCacheSingleton")
    loop ()
        (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        (ConstrainedMotionRectanglesResultsCacheSingleton__sset_cacheInterface (CacheInterfaceFactory__s_getInstance_2__hUU (jgetf_CACHE (CacheTypeFactory__s_getInstance_0)) (jgetf_ONE_MINUTE_FIVE_MAX (CachePolicyFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSSS (deref l_logUtil) (jgetf_END (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__initFields i64 -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (ConstrainedMotionRectanglesResultsCacheSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__init_0 i64 -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConstrainedMotionRectanglesResultsCacheSingleton__initFields this)
    return 0:i64
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__new_0 -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__new_0 ()
    returning i64
    (ConstrainedMotionRectanglesResultsCacheSingleton__clinit)
    local this : i64 = (jnew (deref jcid_ConstrainedMotionRectanglesResultsCacheSingleton) (deref jsize_ConstrainedMotionRectanglesResultsCacheSingleton))
    (ConstrainedMotionRectanglesResultsCacheSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0 -> i64
fn ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0 ()
    returning i64
    (ConstrainedMotionRectanglesResultsCacheSingleton__clinit)
    return (ConstrainedMotionRectanglesResultsCacheSingleton__sget_cacheInterface)


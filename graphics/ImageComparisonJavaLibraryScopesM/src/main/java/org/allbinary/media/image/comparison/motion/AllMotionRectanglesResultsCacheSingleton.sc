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
# jclass AllMotionRectanglesResultsCacheSingleton extends Object
# jfield AllMotionRectanglesResultsCacheSingleton logUtil
global AllMotionRectanglesResultsCacheSingleton__sinit = 0:i64
global AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0:i64
# jsig AllMotionRectanglesResultsCacheSingleton__sget_cacheInterface -> i64
fn AllMotionRectanglesResultsCacheSingleton__sget_cacheInterface ()
    returning i64
    (AllMotionRectanglesResultsCacheSingleton__clinit)
    return (deref AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface)
# jsig AllMotionRectanglesResultsCacheSingleton__sset_cacheInterface i64 -> i64
fn AllMotionRectanglesResultsCacheSingleton__sset_cacheInterface (v)
    returning i64
    let v = (jI v)
    (AllMotionRectanglesResultsCacheSingleton__clinit)
    AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface = v
    return v
# jsig AllMotionRectanglesResultsCacheSingleton__clinit -> i64
fn AllMotionRectanglesResultsCacheSingleton__clinit ()
    returning i64
    if ((deref AllMotionRectanglesResultsCacheSingleton__sinit) != 0:i64)
        return 0:i64
    AllMotionRectanglesResultsCacheSingleton__sinit = 1:i64
    (Object__clinit)
    AllMotionRectanglesResultsCacheSingleton__sv_cacheInterface = 0:i64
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
        (AllMotionRectanglesResultsCacheSingleton__sset_cacheInterface (CacheInterfaceFactory__s_getInstance_2__hUU (jgetf_CACHE (CacheTypeFactory__s_getInstance_0)) (jgetf_ONE_MINUTE_FIVE_MAX (CachePolicyFactory__s_getInstance_0))))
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
# jsig AllMotionRectanglesResultsCacheSingleton__initFields i64 -> i64
fn AllMotionRectanglesResultsCacheSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (AllMotionRectanglesResultsCacheSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRectanglesResultsCacheSingleton__init_0 i64 -> i64
fn AllMotionRectanglesResultsCacheSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRectanglesResultsCacheSingleton__initFields this)
    return 0:i64
# jsig AllMotionRectanglesResultsCacheSingleton__new_0 -> i64
fn AllMotionRectanglesResultsCacheSingleton__new_0 ()
    returning i64
    (AllMotionRectanglesResultsCacheSingleton__clinit)
    local this : i64 = (jnew (deref jcid_AllMotionRectanglesResultsCacheSingleton) (deref jsize_AllMotionRectanglesResultsCacheSingleton))
    (AllMotionRectanglesResultsCacheSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllMotionRectanglesResultsCacheSingleton__s_getInstance_0 -> i64
fn AllMotionRectanglesResultsCacheSingleton__s_getInstance_0 ()
    returning i64
    (AllMotionRectanglesResultsCacheSingleton__clinit)
    return (AllMotionRectanglesResultsCacheSingleton__sget_cacheInterface)


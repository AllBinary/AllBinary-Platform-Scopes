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
# jpackage org.allbinary.media.image.comparison.color
# jclass ColorDeltaFactory extends Object
# jfield ColorDeltaFactory logUtil
global ColorDeltaFactory__sinit = 0:i64
global ColorDeltaFactory__sv_cacheInterface = 0:i64
# jsig ColorDeltaFactory__sget_cacheInterface -> i64
fn ColorDeltaFactory__sget_cacheInterface ()
    returning i64
    (ColorDeltaFactory__clinit)
    return (deref ColorDeltaFactory__sv_cacheInterface)
# jsig ColorDeltaFactory__sset_cacheInterface i64 -> i64
fn ColorDeltaFactory__sset_cacheInterface (v)
    returning i64
    let v = (jI v)
    (ColorDeltaFactory__clinit)
    ColorDeltaFactory__sv_cacheInterface = v
    return v
# jsig ColorDeltaFactory__clinit -> i64
fn ColorDeltaFactory__clinit ()
    returning i64
    if ((deref ColorDeltaFactory__sinit) != 0:i64)
        return 0:i64
    ColorDeltaFactory__sinit = 1:i64
    (Object__clinit)
    ColorDeltaFactory__sv_cacheInterface = 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    local l_instance : i64 = (jr_str "ColorDeltaFactory")
    loop ()
        (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        (ColorDeltaFactory__sset_cacheInterface (CacheInterfaceFactory__s_getInstance_2__hUU (jgetf_CACHE (CacheTypeFactory__s_getInstance_0)) (jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX (CachePolicyFactory__s_getInstance_0))))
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
# jsig ColorDeltaFactory__initFields i64 -> i64
fn ColorDeltaFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ColorDeltaFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorDeltaFactory__init_0 i64 -> i64
fn ColorDeltaFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorDeltaFactory__initFields this)
    return 0:i64
# jsig ColorDeltaFactory__new_0 -> i64
fn ColorDeltaFactory__new_0 ()
    returning i64
    (ColorDeltaFactory__clinit)
    local this : i64 = (jnew (deref jcid_ColorDeltaFactory) (deref jsize_ColorDeltaFactory))
    (ColorDeltaFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorDeltaFactory__s_getInstance_2__pII i64 i64 -> i64
fn ColorDeltaFactory__s_getInstance_2__pII (p_rgb1 p_rgb2)
    returning i64
    let p_rgb1 = (jI p_rgb1)
    let p_rgb2 = (jI p_rgb2)
    (ColorDeltaFactory__clinit)
    local l_rgb1 : i64 = p_rgb1
    local l_rgb2 : i64 = p_rgb2
    local l_colorDelta : i64 = (jm_get_1__hU (ColorDeltaFactory__sget_cacheInterface) (ColorDelta__s_getKey_2__hII (deref l_rgb1) (deref l_rgb2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_colorDelta) == 0:i64)))
        l_colorDelta = (ColorDelta__new_2 (deref l_rgb1) (deref l_rgb2))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_colorDelta)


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
# jpackage org.allbinary.media.image.comparison.pixel
# jclass PixelDeltaFactory extends Object
# jfield PixelDeltaFactory logUtil
global PixelDeltaFactory__sinit = 0:i64
global PixelDeltaFactory__sv_cacheInterface = 0:i64
# jsig PixelDeltaFactory__sget_cacheInterface -> i64
fn PixelDeltaFactory__sget_cacheInterface ()
    returning i64
    (PixelDeltaFactory__clinit)
    return (deref PixelDeltaFactory__sv_cacheInterface)
# jsig PixelDeltaFactory__sset_cacheInterface i64 -> i64
fn PixelDeltaFactory__sset_cacheInterface (v)
    returning i64
    let v = (jI v)
    (PixelDeltaFactory__clinit)
    PixelDeltaFactory__sv_cacheInterface = v
    return v
# jsig PixelDeltaFactory__clinit -> i64
fn PixelDeltaFactory__clinit ()
    returning i64
    if ((deref PixelDeltaFactory__sinit) != 0:i64)
        return 0:i64
    PixelDeltaFactory__sinit = 1:i64
    (Object__clinit)
    PixelDeltaFactory__sv_cacheInterface = 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    local l_instance : i64 = (jr_str "PixelDeltaFactory")
    loop ()
        (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        (PixelDeltaFactory__sset_cacheInterface (CacheInterfaceFactory__s_getInstance_2__hUU (jgetf_CACHE (CacheTypeFactory__s_getInstance_0)) (jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX (CachePolicyFactory__s_getInstance_0))))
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
# jsig PixelDeltaFactory__initFields i64 -> i64
fn PixelDeltaFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PixelDeltaFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PixelDeltaFactory__init_0 i64 -> i64
fn PixelDeltaFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PixelDeltaFactory__initFields this)
    return 0:i64
# jsig PixelDeltaFactory__new_0 -> i64
fn PixelDeltaFactory__new_0 ()
    returning i64
    (PixelDeltaFactory__clinit)
    local this : i64 = (jnew (deref jcid_PixelDeltaFactory) (deref jsize_PixelDeltaFactory))
    (PixelDeltaFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PixelDeltaFactory__s_getInstance_4__pIIII i64 i64 i64 i64 -> i64
fn PixelDeltaFactory__s_getInstance_4__pIIII (p_x p_y p_rgb1 p_rgb2)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_rgb1 = (jI p_rgb1)
    let p_rgb2 = (jI p_rgb2)
    (PixelDeltaFactory__clinit)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_rgb1 : i64 = p_rgb1
    local l_rgb2 : i64 = p_rgb2
    local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorDelta : i64 = (ColorDeltaFactory__s_getInstance_2__hII (deref l_rgb1) (deref l_rgb2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pixelDelta : i64 = (jm_get_1__hU (PixelDeltaFactory__sget_cacheInterface) (PixelDelta__s_getKey_2__hOO__xGPoint_ColorDelta (deref l_point) (deref l_colorDelta)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_pixelDelta) == 0:i64)))
        l_pixelDelta = (PixelDelta__new_2 (deref l_point) (deref l_colorDelta))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_pixelDelta)


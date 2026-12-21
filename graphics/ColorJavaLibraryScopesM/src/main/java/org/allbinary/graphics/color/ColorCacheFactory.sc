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
# jpackage org.allbinary.graphics.color
# jclass ColorCacheFactory extends Object
global ColorCacheFactory__sinit = 0:i64
global ColorCacheFactory__sv_cacheInterface = 0:i64
# jsig ColorCacheFactory__sget_cacheInterface -> i64
fn ColorCacheFactory__sget_cacheInterface ()
    returning i64
    (ColorCacheFactory__clinit)
    return (deref ColorCacheFactory__sv_cacheInterface)
# jsig ColorCacheFactory__sset_cacheInterface i64 -> i64
fn ColorCacheFactory__sset_cacheInterface (v)
    returning i64
    let v = (jI v)
    (ColorCacheFactory__clinit)
    ColorCacheFactory__sv_cacheInterface = v
    return v
# jsig ColorCacheFactory__clinit -> i64
fn ColorCacheFactory__clinit ()
    returning i64
    if ((deref ColorCacheFactory__sinit) != 0:i64)
        return 0:i64
    ColorCacheFactory__sinit = 1:i64
    (Object__clinit)
    ColorCacheFactory__sv_cacheInterface = 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    loop ()
        (jm_putF_3__hSUS__xString_Class_String (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (jr_str "ColorCacheFactory") (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        (ColorCacheFactory__sset_cacheInterface (AutomaticCacheInterfaceFactory__s_getInstance_3__hOUU (ColorCacheableFactory__new_0) (jgetf_CACHE (CacheTypeFactory__s_getInstance_0)) (jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX (CachePolicyFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSUS__xString_Class_String (deref l_logUtil) (jgetf_END (deref l_commonStrings)) (jr_str "ColorCacheFactory") (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSUSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "ColorCacheFactory") (deref l_STATIC_BLOCK) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorCacheFactory__initFields i64 -> i64
fn ColorCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorCacheFactory__init_0 i64 -> i64
fn ColorCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorCacheFactory__initFields this)
    return 0:i64
# jsig ColorCacheFactory__new_0 -> i64
fn ColorCacheFactory__new_0 ()
    returning i64
    (ColorCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_ColorCacheFactory) (deref jsize_ColorCacheFactory))
    (ColorCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorCacheFactory__s_getInstance_0 -> i64
fn ColorCacheFactory__s_getInstance_0 ()
    returning i64
    (ColorCacheFactory__clinit)
    return (ColorCacheFactory__sget_cacheInterface)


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
# jpackage org.allbinary.media.image.cache
# jclass BufferedImagePoolSingleton extends Object
global BufferedImagePoolSingleton__sinit = 0:i64
global BufferedImagePoolSingleton__sv_poolInterface = 0:i64
# jsig BufferedImagePoolSingleton__sget_poolInterface -> i64
fn BufferedImagePoolSingleton__sget_poolInterface ()
    returning i64
    (BufferedImagePoolSingleton__clinit)
    return (deref BufferedImagePoolSingleton__sv_poolInterface)
# jsig BufferedImagePoolSingleton__sset_poolInterface i64 -> i64
fn BufferedImagePoolSingleton__sset_poolInterface (v)
    returning i64
    let v = (jI v)
    (BufferedImagePoolSingleton__clinit)
    BufferedImagePoolSingleton__sv_poolInterface = v
    return v
# jsig BufferedImagePoolSingleton__clinit -> i64
fn BufferedImagePoolSingleton__clinit ()
    returning i64
    if ((deref BufferedImagePoolSingleton__sinit) != 0:i64)
        return 0:i64
    BufferedImagePoolSingleton__sinit = 1:i64
    (Object__clinit)
    BufferedImagePoolSingleton__sv_poolInterface = 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    local l_instance : i64 = (jr_str "BufferedImagePoolSingleton")
    loop ()
        (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (deref l_instance) (deref l_STATIC_BLOCK))
        if ((deref jexc) != 0:i64)
            break;
        (BufferedImagePoolSingleton__sset_poolInterface (PoolInterfaceFactory__s_getInstance_3__hOUU (BufferedImageCacheableFactory__new_0) (jgetf_VECTOR_POOL (PoolTypeFactory__s_getInstance_0)) (jgetf_MAX_TIME_THOUSAND_MAX (CachePolicyFactory__s_getInstance_0))))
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
# jsig BufferedImagePoolSingleton__initFields i64 -> i64
fn BufferedImagePoolSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedImagePoolSingleton__init_0 i64 -> i64
fn BufferedImagePoolSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedImagePoolSingleton__initFields this)
    return 0:i64
# jsig BufferedImagePoolSingleton__new_0 -> i64
fn BufferedImagePoolSingleton__new_0 ()
    returning i64
    (BufferedImagePoolSingleton__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImagePoolSingleton) (deref jsize_BufferedImagePoolSingleton))
    (BufferedImagePoolSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImagePoolSingleton__s_getInstance_0 -> i64
fn BufferedImagePoolSingleton__s_getInstance_0 ()
    returning i64
    (BufferedImagePoolSingleton__clinit)
    return (BufferedImagePoolSingleton__sget_poolInterface)


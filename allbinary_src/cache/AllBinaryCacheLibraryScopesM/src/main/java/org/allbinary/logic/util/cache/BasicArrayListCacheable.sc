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
# jpackage org.allbinary.logic.util.cache
# jclass BasicArrayListCacheable extends BasicArrayListD implements CacheableInterface
global BasicArrayListCacheable__sinit = 0:i64
# jsig BasicArrayListCacheable__clinit -> i64
fn BasicArrayListCacheable__clinit ()
    returning i64
    if ((deref BasicArrayListCacheable__sinit) != 0:i64)
        return 0:i64
    BasicArrayListCacheable__sinit = 1:i64
    (BasicArrayListD__clinit)
    return 0:i64
# jsig BasicArrayListCacheable__initFields i64 -> i64
fn BasicArrayListCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListCacheable__init_0 i64 -> i64
fn BasicArrayListCacheable__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicArrayListD__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicArrayListCacheable__initFields this)
# jsig BasicArrayListCacheable__new_0 -> i64
fn BasicArrayListCacheable__new_0 ()
    returning i64
    (BasicArrayListCacheable__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListCacheable) (deref jsize_BasicArrayListCacheable))
    (BasicArrayListCacheable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicArrayListCacheable__m_getKey_0 i64 -> i64
fn BasicArrayListCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))


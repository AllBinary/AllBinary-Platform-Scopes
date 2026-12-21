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
# jclass NoCacheableFactory extends Object implements CacheableInterfaceFactoryInterface
global NoCacheableFactory__sinit = 0:i64
# jsig NoCacheableFactory__clinit -> i64
fn NoCacheableFactory__clinit ()
    returning i64
    if ((deref NoCacheableFactory__sinit) != 0:i64)
        return 0:i64
    NoCacheableFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NoCacheableFactory__initFields i64 -> i64
fn NoCacheableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoCacheableFactory__init_0 i64 -> i64
fn NoCacheableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoCacheableFactory__initFields this)
    return 0:i64
# jsig NoCacheableFactory__new_0 -> i64
fn NoCacheableFactory__new_0 ()
    returning i64
    (NoCacheableFactory__clinit)
    local this : i64 = (jnew (deref jcid_NoCacheableFactory) (deref jsize_NoCacheableFactory))
    (NoCacheableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoCacheableFactory__m_getInstance_1__pO__xAny i64 i64 -> i64
fn NoCacheableFactory__m_getInstance_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jthrow (Exception__new_1 (jr_str "This Factory Does Not")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


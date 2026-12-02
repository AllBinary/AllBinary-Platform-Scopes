#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2007 AllBinary 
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
# jclass AutomaticCacheInterfaceFactory extends Object
global AutomaticCacheInterfaceFactory__sinit = 0:i64
# jsig AutomaticCacheInterfaceFactory__clinit -> i64
fn AutomaticCacheInterfaceFactory__clinit ()
    returning i64
    if ((deref AutomaticCacheInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    AutomaticCacheInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AutomaticCacheInterfaceFactory__initFields i64 -> i64
fn AutomaticCacheInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutomaticCacheInterfaceFactory__init_0 i64 -> i64
fn AutomaticCacheInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AutomaticCacheInterfaceFactory__initFields this)
    return 0:i64
# jsig AutomaticCacheInterfaceFactory__new_0 -> i64
fn AutomaticCacheInterfaceFactory__new_0 ()
    returning i64
    (AutomaticCacheInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_AutomaticCacheInterfaceFactory) (deref jsize_AutomaticCacheInterfaceFactory))
    (AutomaticCacheInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AutomaticCacheInterfaceFactory__s_getInstance_3__pOOO i64 i64 i64 -> i64
fn AutomaticCacheInterfaceFactory__s_getInstance_3__pOOO (p_cacheableInterfaceFactoryInterface p_cacheType p_cachePolicy)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    let p_cacheType = (jI p_cacheType)
    let p_cachePolicy = (jI p_cachePolicy)
    (AutomaticCacheInterfaceFactory__clinit)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    local l_cacheType : i64 = p_cacheType
    local l_cachePolicy : i64 = p_cachePolicy
    (jthrow (Exception__new_1 (jr_concat (jr_str "No such ") (jm_toString_0 (deref l_cacheType)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass PoolInterfaceFactory extends Object
global PoolInterfaceFactory__sinit = 0:i64
# jsig PoolInterfaceFactory__clinit -> i64
fn PoolInterfaceFactory__clinit ()
    returning i64
    if ((deref PoolInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    PoolInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PoolInterfaceFactory__initFields i64 -> i64
fn PoolInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PoolInterfaceFactory__init_0 i64 -> i64
fn PoolInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PoolInterfaceFactory__initFields this)
    return 0:i64
# jsig PoolInterfaceFactory__new_0 -> i64
fn PoolInterfaceFactory__new_0 ()
    returning i64
    (PoolInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_PoolInterfaceFactory) (deref jsize_PoolInterfaceFactory))
    (PoolInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PoolInterfaceFactory__s_getInstance_3__pOOO i64 i64 i64 -> i64
fn PoolInterfaceFactory__s_getInstance_3__pOOO (p_cacheableInterfaceFactoryInterface p_poolType p_cachePolicy)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    let p_poolType = (jI p_poolType)
    let p_cachePolicy = (jI p_cachePolicy)
    (PoolInterfaceFactory__clinit)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    local l_poolType : i64 = p_poolType
    local l_cachePolicy : i64 = p_cachePolicy
    (jthrow (Exception__new_1 (jr_concat (jr_str "No Such PoolType: ") (jm_toString_0 (deref l_poolType)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


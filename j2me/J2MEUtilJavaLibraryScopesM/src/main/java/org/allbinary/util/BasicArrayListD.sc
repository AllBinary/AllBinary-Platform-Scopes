#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.util
# jclass BasicArrayListD extends BasicArrayListS
global BasicArrayListD__sinit = 0:i64
# jsig BasicArrayListD__clinit -> i64
fn BasicArrayListD__clinit ()
    returning i64
    if ((deref BasicArrayListD__sinit) != 0:i64)
        return 0:i64
    BasicArrayListD__sinit = 1:i64
    (BasicArrayListS__clinit)
    return 0:i64
# jsig BasicArrayListD__initFields i64 -> i64
fn BasicArrayListD__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListD__init_0 i64 -> i64
fn BasicArrayListD__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicArrayListS__init_1 this 7:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListD__initFields this)
    return 0:i64
# jsig BasicArrayListD__new_0 -> i64
fn BasicArrayListD__new_0 ()
    returning i64
    (BasicArrayListD__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListD) (deref jsize_BasicArrayListD))
    (BasicArrayListD__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


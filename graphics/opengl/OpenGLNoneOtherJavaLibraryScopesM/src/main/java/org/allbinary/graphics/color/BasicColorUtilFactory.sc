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
# jclass BasicColorUtilFactory extends Object
global BasicColorUtilFactory__sinit = 0:i64
# jsig BasicColorUtilFactory__clinit -> i64
fn BasicColorUtilFactory__clinit ()
    returning i64
    if ((deref BasicColorUtilFactory__sinit) != 0:i64)
        return 0:i64
    BasicColorUtilFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicColorUtilFactory__initFields i64 -> i64
fn BasicColorUtilFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicColorUtilFactory__init_0 i64 -> i64
fn BasicColorUtilFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicColorUtilFactory__initFields this)
# jsig BasicColorUtilFactory__new_0 -> i64
fn BasicColorUtilFactory__new_0 ()
    returning i64
    (BasicColorUtilFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorUtilFactory) (deref jsize_BasicColorUtilFactory))
    (BasicColorUtilFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorUtilFactory__s_getInstance_0 -> i64
fn BasicColorUtilFactory__s_getInstance_0 ()
    returning i64
    (BasicColorUtilFactory__clinit)
    return (BasicColorUtil__s_getInstance_0)


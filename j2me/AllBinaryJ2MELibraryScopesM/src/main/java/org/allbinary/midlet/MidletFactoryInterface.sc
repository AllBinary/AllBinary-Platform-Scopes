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
# jpackage org.allbinary.midlet
# jclass MidletFactoryInterface extends Object
global MidletFactoryInterface__sinit = 0:i64
# jsig MidletFactoryInterface__clinit -> i64
fn MidletFactoryInterface__clinit ()
    returning i64
    if ((deref MidletFactoryInterface__sinit) != 0:i64)
        return 0:i64
    MidletFactoryInterface__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MidletFactoryInterface__initFields i64 -> i64
fn MidletFactoryInterface__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MidletFactoryInterface__init_0 i64 -> i64
fn MidletFactoryInterface__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MidletFactoryInterface__initFields this)
# jsig MidletFactoryInterface__new_0 -> i64
fn MidletFactoryInterface__new_0 ()
    returning i64
    (MidletFactoryInterface__clinit)
    local this : i64 = (jnew (deref jcid_MidletFactoryInterface) (deref jsize_MidletFactoryInterface))
    (MidletFactoryInterface__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MidletFactoryInterface__m_getInstance_0 i64 -> i64
fn MidletFactoryInterface__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryMidlet__s_getNullInstance_0)


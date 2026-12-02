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
# jpackage org.allbinary.game.input
# jclass KeyFactoryInitializer extends Init
# jfield KeyFactoryInitializer logUtil
global KeyFactoryInitializer__sinit = 0:i64
# jsig KeyFactoryInitializer__clinit -> i64
fn KeyFactoryInitializer__clinit ()
    returning i64
    if ((deref KeyFactoryInitializer__sinit) != 0:i64)
        return 0:i64
    KeyFactoryInitializer__sinit = 1:i64
    (Init__clinit)
    return 0:i64
# jsig KeyFactoryInitializer__initFields i64 -> i64
fn KeyFactoryInitializer__initFields (this)
    returning i64
    let this = (jI this)
    (KeyFactoryInitializer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyFactoryInitializer__init_0 i64 -> i64
fn KeyFactoryInitializer__init_0 (this)
    returning i64
    let this = (jI this)
    (Init__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (KeyFactoryInitializer__initFields this)
# jsig KeyFactoryInitializer__new_0 -> i64
fn KeyFactoryInitializer__new_0 ()
    returning i64
    (KeyFactoryInitializer__clinit)
    local this : i64 = (jnew (deref jcid_KeyFactoryInitializer) (deref jsize_KeyFactoryInitializer))
    (KeyFactoryInitializer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyFactoryInitializer__m_init_0 i64 -> i64
fn KeyFactoryInitializer__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (KeyFactoryInitializer__uget_logUtil this) (jgetf_START (KeyFactoryInitializer__uget_commonStrings this)) this (jgetf_INIT (KeyFactoryInitializer__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initWithRange_2__hII (SmallIntegerSingletonFactory__s_getInstance_0) 720:i64 6:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


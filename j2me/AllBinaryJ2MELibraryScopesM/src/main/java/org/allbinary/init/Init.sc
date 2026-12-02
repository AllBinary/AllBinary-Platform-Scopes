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
# jpackage org.allbinary.init
# jclass Init extends Object implements InitInterface
# jfield Init commonStrings
global Init__sinit = 0:i64
# jsig Init__clinit -> i64
fn Init__clinit ()
    returning i64
    if ((deref Init__sinit) != 0:i64)
        return 0:i64
    Init__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Init__initFields i64 -> i64
fn Init__initFields (this)
    returning i64
    let this = (jI this)
    (Init__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Init__init_0 i64 -> i64
fn Init__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Init__initFields this)
# jsig Init__new_0 -> i64
fn Init__new_0 ()
    returning i64
    (Init__clinit)
    local this : i64 = (jnew (deref jcid_Init) (deref jsize_Init))
    (Init__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Init__m_init_0 i64 -> i64
fn Init__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


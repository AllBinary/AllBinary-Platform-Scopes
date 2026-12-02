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
# jpackage org.allbinary
# jclass AndroidUtil extends Object
global AndroidUtil__sinit = 0:i64
# jsig AndroidUtil__clinit -> i64
fn AndroidUtil__clinit ()
    returning i64
    if ((deref AndroidUtil__sinit) != 0:i64)
        return 0:i64
    AndroidUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidUtil__initFields i64 -> i64
fn AndroidUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidUtil__init_0 i64 -> i64
fn AndroidUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidUtil__initFields this)
    return 0:i64
# jsig AndroidUtil__new_0 -> i64
fn AndroidUtil__new_0 ()
    returning i64
    (AndroidUtil__clinit)
    local this : i64 = (jnew (deref jcid_AndroidUtil) (deref jsize_AndroidUtil))
    (AndroidUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidUtil__s_isMemoryRestrictive_0 -> i64
fn AndroidUtil__s_isMemoryRestrictive_0 ()
    returning i64
    (AndroidUtil__clinit)
    return 1:i64
# jsig AndroidUtil__s_isAndroid_0 -> i64
fn AndroidUtil__s_isAndroid_0 ()
    returning i64
    (AndroidUtil__clinit)
    return 0:i64


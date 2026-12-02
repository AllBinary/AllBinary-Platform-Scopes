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
# jpackage org.allbinary.data.tables.user
# jclass UserEntityFactory extends Object
global UserEntityFactory__sinit = 0:i64
# jsig UserEntityFactory__clinit -> i64
fn UserEntityFactory__clinit ()
    returning i64
    if ((deref UserEntityFactory__sinit) != 0:i64)
        return 0:i64
    UserEntityFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEntityFactory__initFields i64 -> i64
fn UserEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEntityFactory__init_0 i64 -> i64
fn UserEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntityFactory__initFields this)
    return 0:i64
# jsig UserEntityFactory__new_0 -> i64
fn UserEntityFactory__new_0 ()
    returning i64
    (UserEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_UserEntityFactory) (deref jsize_UserEntityFactory))
    (UserEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEntityFactory__s_getInstance_0 -> i64
fn UserEntityFactory__s_getInstance_0 ()
    returning i64
    (UserEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (UserEntity__new_0)


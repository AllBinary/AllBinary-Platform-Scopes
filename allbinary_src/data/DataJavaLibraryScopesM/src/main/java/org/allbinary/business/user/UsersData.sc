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
# jpackage org.allbinary.business.user
# jclass UsersData extends Object
global UsersData__sinit = 0:i64
global UsersData__sv_NAME = 0:i64
# jsig UsersData__sget_NAME -> i64
fn UsersData__sget_NAME ()
    returning i64
    (UsersData__clinit)
    return (deref UsersData__sv_NAME)
# jsig UsersData__sset_NAME i64 -> i64
fn UsersData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UsersData__clinit)
    UsersData__sv_NAME = v
    return v
# jsig UsersData__clinit -> i64
fn UsersData__clinit ()
    returning i64
    if ((deref UsersData__sinit) != 0:i64)
        return 0:i64
    UsersData__sinit = 1:i64
    (Object__clinit)
    UsersData__sv_NAME = (jr_str "USERS_NAME")
    return 0:i64
# jsig UsersData__initFields i64 -> i64
fn UsersData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UsersData__init_0 i64 -> i64
fn UsersData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UsersData__initFields this)
    return 0:i64
# jsig UsersData__new_0 -> i64
fn UsersData__new_0 ()
    returning i64
    (UsersData__clinit)
    local this : i64 = (jnew (deref jcid_UsersData) (deref jsize_UsersData))
    (UsersData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


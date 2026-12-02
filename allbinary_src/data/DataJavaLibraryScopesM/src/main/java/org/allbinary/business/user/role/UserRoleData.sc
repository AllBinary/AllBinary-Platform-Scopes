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
# jpackage org.allbinary.business.user.role
# jclass UserRoleData extends Object
global UserRoleData__sinit = 0:i64
global UserRoleData__sv_NAME = 0:i64
# jsig UserRoleData__sget_NAME -> i64
fn UserRoleData__sget_NAME ()
    returning i64
    (UserRoleData__clinit)
    return (deref UserRoleData__sv_NAME)
# jsig UserRoleData__sset_NAME i64 -> i64
fn UserRoleData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (UserRoleData__clinit)
    UserRoleData__sv_NAME = v
    return v
# jsig UserRoleData__clinit -> i64
fn UserRoleData__clinit ()
    returning i64
    if ((deref UserRoleData__sinit) != 0:i64)
        return 0:i64
    UserRoleData__sinit = 1:i64
    (Object__clinit)
    UserRoleData__sv_NAME = (jr_str "ROLE")
    return 0:i64
# jsig UserRoleData__initFields i64 -> i64
fn UserRoleData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserRoleData__init_0 i64 -> i64
fn UserRoleData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleData__initFields this)
    return 0:i64
# jsig UserRoleData__new_0 -> i64
fn UserRoleData__new_0 ()
    returning i64
    (UserRoleData__clinit)
    local this : i64 = (jnew (deref jcid_UserRoleData) (deref jsize_UserRoleData))
    (UserRoleData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


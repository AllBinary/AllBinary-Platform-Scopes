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
# jclass BasicUserRoleData extends Object
global BasicUserRoleData__sinit = 0:i64
global BasicUserRoleData__sv_NAME = 0:i64
# jsig BasicUserRoleData__sget_NAME -> i64
fn BasicUserRoleData__sget_NAME ()
    returning i64
    (BasicUserRoleData__clinit)
    return (deref BasicUserRoleData__sv_NAME)
# jsig BasicUserRoleData__sset_NAME i64 -> i64
fn BasicUserRoleData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (BasicUserRoleData__clinit)
    BasicUserRoleData__sv_NAME = v
    return v
# jsig BasicUserRoleData__clinit -> i64
fn BasicUserRoleData__clinit ()
    returning i64
    if ((deref BasicUserRoleData__sinit) != 0:i64)
        return 0:i64
    BasicUserRoleData__sinit = 1:i64
    (Object__clinit)
    BasicUserRoleData__sv_NAME = (jr_str "BASIC_USER_ROLE_NAME")
    return 0:i64
# jsig BasicUserRoleData__initFields i64 -> i64
fn BasicUserRoleData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicUserRoleData__init_0 i64 -> i64
fn BasicUserRoleData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleData__initFields this)
    return 0:i64
# jsig BasicUserRoleData__new_0 -> i64
fn BasicUserRoleData__new_0 ()
    returning i64
    (BasicUserRoleData__clinit)
    local this : i64 = (jnew (deref jcid_BasicUserRoleData) (deref jsize_BasicUserRoleData))
    (BasicUserRoleData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


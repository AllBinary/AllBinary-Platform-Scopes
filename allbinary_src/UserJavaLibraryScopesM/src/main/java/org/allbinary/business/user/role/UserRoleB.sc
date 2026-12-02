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
# jclass UserRoleB extends UserRole
global UserRoleB__sinit = 0:i64
global UserRoleB__sv_roleVector = 0:i64
# jsig UserRoleB__sget_roleVector -> i64
fn UserRoleB__sget_roleVector ()
    returning i64
    (UserRoleB__clinit)
    return (deref UserRoleB__sv_roleVector)
# jsig UserRoleB__sset_roleVector i64 -> i64
fn UserRoleB__sset_roleVector (v)
    returning i64
    let v = (jI v)
    (UserRoleB__clinit)
    UserRoleB__sv_roleVector = v
    return v
# jsig UserRoleB__clinit -> i64
fn UserRoleB__clinit ()
    returning i64
    if ((deref UserRoleB__sinit) != 0:i64)
        return 0:i64
    UserRoleB__sinit = 1:i64
    (UserRole__clinit)
    UserRoleB__sv_roleVector = (BasicArrayListD__new_0)
    return 0:i64
# jsig UserRoleB__initFields i64 -> i64
fn UserRoleB__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserRoleB__init_2 i64 i64 i64 -> i64
fn UserRoleB__init_2 (this p_aBasicUserRole p_aUserFactoryInterface)
    returning i64
    let this = (jI this)
    let p_aBasicUserRole = (jI p_aBasicUserRole)
    let p_aUserFactoryInterface = (jI p_aUserFactoryInterface)
    local l_aBasicUserRole : i64 = p_aBasicUserRole
    local l_aUserFactoryInterface : i64 = p_aUserFactoryInterface
    (UserRole__init_2 this (deref l_aBasicUserRole) (deref l_aUserFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleB__initFields this)
    (jm_add_1__hO (UserRoleB__sget_roleVector) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserRoleB__new_2 i64 i64 -> i64
fn UserRoleB__new_2 (p_aBasicUserRole p_aUserFactoryInterface)
    returning i64
    let p_aBasicUserRole = (jI p_aBasicUserRole)
    let p_aUserFactoryInterface = (jI p_aUserFactoryInterface)
    (UserRoleB__clinit)
    local this : i64 = (jnew (deref jcid_UserRoleB) (deref jsize_UserRoleB))
    (UserRoleB__init_2 (deref this) p_aBasicUserRole p_aUserFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserRoleB__s_getRole_1__pS i64 -> i64
fn UserRoleB__s_getRole_1__pS (p_role)
    returning i64
    let p_role = (jI p_role)
    (UserRoleB__clinit)
    local l_role : i64 = p_role
    (UserRoleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_role))))
        local l_roleVector : i64 = (UserRoleB__s_getAll_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_size_0 (deref l_roleVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N68735 : bool = true
        loop ()
            if (not (deref jfirst_N68735))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68735 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_userRole : i64 = (jm_get_1__hI (deref l_roleVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_role) (jm_toString_0 (deref l_userRole))) == 0:i64)))
                return (deref l_userRole)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jthrow (Exception__new_1 (jr_concat (jr_str "Unable to get role - Unknown Role = ") (deref l_role))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserRoleB__s_getAll_0 -> i64
fn UserRoleB__s_getAll_0 ()
    returning i64
    (UserRoleB__clinit)
    (UserRoleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UserRoleB__sget_roleVector)


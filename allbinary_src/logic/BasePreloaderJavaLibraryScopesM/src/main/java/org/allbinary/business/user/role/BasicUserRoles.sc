#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jclass BasicUserRoles extends Object
# jfield BasicUserRoles roleVector
global BasicUserRoles__sinit = 0:i64
global BasicUserRoles__sv_instance = 0:i64
# jsig BasicUserRoles__sget_instance -> i64
fn BasicUserRoles__sget_instance ()
    returning i64
    (BasicUserRoles__clinit)
    return (deref BasicUserRoles__sv_instance)
# jsig BasicUserRoles__sset_instance i64 -> i64
fn BasicUserRoles__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicUserRoles__clinit)
    BasicUserRoles__sv_instance = v
    return v
# jsig BasicUserRoles__clinit -> i64
fn BasicUserRoles__clinit ()
    returning i64
    if ((deref BasicUserRoles__sinit) != 0:i64)
        return 0:i64
    BasicUserRoles__sinit = 1:i64
    (Object__clinit)
    BasicUserRoles__sv_instance = (BasicUserRoles__new_0)
    return 0:i64
# jsig BasicUserRoles__initFields i64 -> i64
fn BasicUserRoles__initFields (this)
    returning i64
    let this = (jI this)
    (BasicUserRoles__uset_roleVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicUserRoles__init_0 i64 -> i64
fn BasicUserRoles__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicUserRoles__initFields this)
# jsig BasicUserRoles__new_0 -> i64
fn BasicUserRoles__new_0 ()
    returning i64
    (BasicUserRoles__clinit)
    local this : i64 = (jnew (deref jcid_BasicUserRoles) (deref jsize_BasicUserRoles))
    (BasicUserRoles__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicUserRoles__s_getInstance_0 -> i64
fn BasicUserRoles__s_getInstance_0 ()
    returning i64
    (BasicUserRoles__clinit)
    return (BasicUserRoles__sget_instance)
# jsig BasicUserRoles__m_getRole_1__pS i64 i64 -> i64
fn BasicUserRoles__m_getRole_1__pS (this p_role)
    returning i64
    let this = (jI this)
    let p_role = (jI p_role)
    local l_role : i64 = p_role
    local l_roleVector : i64 = (jm_getAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_roleVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66691 : bool = true
    loop ()
        if (not (deref jfirst_N66691))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66691 = false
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
    (jthrow (Exception__new_1 (jr_str "Unable to get role - Unknown Role")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicUserRoles__m_getAll_0 i64 -> i64
fn BasicUserRoles__m_getAll_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUserRoles__uget_roleVector this)


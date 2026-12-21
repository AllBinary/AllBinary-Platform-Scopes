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
# jclass CreateUserFactory extends Object
global CreateUserFactory__sinit = 0:i64
# jsig CreateUserFactory__clinit -> i64
fn CreateUserFactory__clinit ()
    returning i64
    if ((deref CreateUserFactory__sinit) != 0:i64)
        return 0:i64
    CreateUserFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CreateUserFactory__initFields i64 -> i64
fn CreateUserFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CreateUserFactory__init_0 i64 -> i64
fn CreateUserFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateUserFactory__initFields this)
    return 0:i64
# jsig CreateUserFactory__new_0 -> i64
fn CreateUserFactory__new_0 ()
    returning i64
    (CreateUserFactory__clinit)
    local this : i64 = (jnew (deref jcid_CreateUserFactory) (deref jsize_CreateUserFactory))
    (CreateUserFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreateUserFactory__s_getInstance_1__pO i64 -> i64
fn CreateUserFactory__s_getInstance_1__pO (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (CreateUserFactory__clinit)
    local l_hashMap : i64 = p_hashMap
    if (jt (jb ((deref l_hashMap) != 0:i64)))
        local l_roleString : i64 = (jm_get_1__hS (deref l_hashMap) (jm_toString_0 (UserRoleData__sget_NAME)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_roleString))))
            local l_role : i64 = (UserRoleB__s_getRole_1__hS (deref l_roleString))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jm_getInstance_1__hO__xHashMap (jm_getUserFactory_0 (deref l_role)) (deref l_hashMap))
        else
            (jthrow (Exception__new_1 (jr_str "No Role Specified")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Null HashMap")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


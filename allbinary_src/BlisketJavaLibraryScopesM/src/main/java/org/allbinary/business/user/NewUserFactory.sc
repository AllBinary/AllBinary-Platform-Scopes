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
# jclass NewUserFactory extends Object
global NewUserFactory__sinit = 0:i64
# jsig NewUserFactory__clinit -> i64
fn NewUserFactory__clinit ()
    returning i64
    if ((deref NewUserFactory__sinit) != 0:i64)
        return 0:i64
    NewUserFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NewUserFactory__initFields i64 -> i64
fn NewUserFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewUserFactory__init_0 i64 -> i64
fn NewUserFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewUserFactory__initFields this)
    return 0:i64
# jsig NewUserFactory__new_0 -> i64
fn NewUserFactory__new_0 ()
    returning i64
    (NewUserFactory__clinit)
    local this : i64 = (jnew (deref jcid_NewUserFactory) (deref jsize_NewUserFactory))
    (NewUserFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewUserFactory__s_getInstance_0 -> i64
fn NewUserFactory__s_getInstance_0 ()
    returning i64
    (NewUserFactory__clinit)
    return (User__new_0)
# jsig NewUserFactory__s_getInstance_1__pO i64 -> i64
fn NewUserFactory__s_getInstance_1__pO (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (NewUserFactory__clinit)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
    local l_httpServletRequest : i64 = (jm_getRequest_0 (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_role : i64 = (jm_get_1__hS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_toString_0 (UserRoleData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (UserRoleData__sget_NAME)) (deref l_role))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CreateUserFactory__s_getInstance_1__hO__xHashMap (deref l_hashMap))
# jsig NewUserFactory__s_getInstance_2__pOO i64 i64 -> i64
fn NewUserFactory__s_getInstance_2__pOO (p_httpServletRequest p_propertiesHashMap)
    returning i64
    let p_httpServletRequest = (jI p_httpServletRequest)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    (NewUserFactory__clinit)
    local l_httpServletRequest : i64 = p_httpServletRequest
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    if (jt (jb ((deref l_propertiesHashMap) != 0:i64)))
        local l_requestHashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (deref l_httpServletRequest)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_roleString : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jm_toString_0 (UserRoleData__sget_NAME)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_requestHashMap) (jm_toString_0 (UserRoleData__sget_NAME)) (deref l_roleString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (CreateUserFactory__s_getInstance_1__hO__xHashMap (deref l_requestHashMap))
    else
        (jthrow (Exception__new_1 (jr_str "Null HashMap")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


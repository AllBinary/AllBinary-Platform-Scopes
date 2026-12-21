#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2019 AllBinary 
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
# jpackage org.allbinary.android
# jclass AndroidServicesUtil extends Object
# jfield AndroidServicesUtil logUtil resourceUtil SERVICE_LIMIT_MAX IS_SERVICE_RUNNING SERVICE_NOT_FOUND_RUNNING
global AndroidServicesUtil__sinit = 0:i64
global AndroidServicesUtil__sv_instance = 0:i64
# jsig AndroidServicesUtil__sget_instance -> i64
fn AndroidServicesUtil__sget_instance ()
    returning i64
    (AndroidServicesUtil__clinit)
    return (deref AndroidServicesUtil__sv_instance)
# jsig AndroidServicesUtil__sset_instance i64 -> i64
fn AndroidServicesUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidServicesUtil__clinit)
    AndroidServicesUtil__sv_instance = v
    return v
# jsig AndroidServicesUtil__clinit -> i64
fn AndroidServicesUtil__clinit ()
    returning i64
    if ((deref AndroidServicesUtil__sinit) != 0:i64)
        return 0:i64
    AndroidServicesUtil__sinit = 1:i64
    (Object__clinit)
    AndroidServicesUtil__sv_instance = (AndroidServicesUtil__new_0)
    return 0:i64
# jsig AndroidServicesUtil__initFields i64 -> i64
fn AndroidServicesUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidServicesUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidServicesUtil__uset_resourceUtil this (ResourceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidServicesUtil__uset_SERVICE_LIMIT_MAX this 1000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidServicesUtil__uset_IS_SERVICE_RUNNING this (jr_str "isServiceRunning"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidServicesUtil__uset_SERVICE_NOT_FOUND_RUNNING this (jr_str "Service not found Running: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidServicesUtil__init_0 i64 -> i64
fn AndroidServicesUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidServicesUtil__initFields this)
# jsig AndroidServicesUtil__new_0 -> i64
fn AndroidServicesUtil__new_0 ()
    returning i64
    (AndroidServicesUtil__clinit)
    local this : i64 = (jnew (deref jcid_AndroidServicesUtil) (deref jsize_AndroidServicesUtil))
    (AndroidServicesUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidServicesUtil__s_getInstance_0 -> i64
fn AndroidServicesUtil__s_getInstance_0 ()
    returning i64
    (AndroidServicesUtil__clinit)
    return (AndroidServicesUtil__sget_instance)
# jsig AndroidServicesUtil__m_isServiceRunning_1__pS i64 i64 -> i64
fn AndroidServicesUtil__m_isServiceRunning_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_activityManager : i64 = (jm_getSystemService_1__hU (jm_getContext_0 (AndroidServicesUtil__uget_resourceUtil this)) (Context__sget_ACTIVITY_SERVICE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_runningServicesList : i64 = (jm_getRunningServices_1__hI (deref l_activityManager) (AndroidServicesUtil__uget_SERVICE_LIMIT_MAX this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_runningServiceInfo : i64 = 0:i64
    local l_serviceComponent : i64 = 0:i64
    local l_serviceName : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_runningServicesList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77671 : bool = true
    loop ()
        if (not (deref jfirst_N77671))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77671 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_runningServiceInfo = (jm_get_1__hI (deref l_runningServicesList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_serviceComponent = (jgetf_service (deref l_runningServiceInfo))
        l_serviceName = (jm_toString_0 (deref l_serviceComponent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_indexOf_1__hS (deref l_serviceName) (deref l_name)) >= 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AndroidServicesUtil__uget_logUtil this) (jr_concat (AndroidServicesUtil__uget_SERVICE_NOT_FOUND_RUNNING this) (deref l_name)) this (AndroidServicesUtil__uget_IS_SERVICE_RUNNING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


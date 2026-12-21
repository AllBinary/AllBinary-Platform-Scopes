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
# jpackage org.allbinary.osgi
# jclass OSGIActivatorUtil extends Object
global OSGIActivatorUtil__sinit = 0:i64
# jsig OSGIActivatorUtil__clinit -> i64
fn OSGIActivatorUtil__clinit ()
    returning i64
    if ((deref OSGIActivatorUtil__sinit) != 0:i64)
        return 0:i64
    OSGIActivatorUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OSGIActivatorUtil__initFields i64 -> i64
fn OSGIActivatorUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OSGIActivatorUtil__init_0 i64 -> i64
fn OSGIActivatorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OSGIActivatorUtil__initFields this)
    return 0:i64
# jsig OSGIActivatorUtil__new_0 -> i64
fn OSGIActivatorUtil__new_0 ()
    returning i64
    (OSGIActivatorUtil__clinit)
    local this : i64 = (jnew (deref jcid_OSGIActivatorUtil) (deref jsize_OSGIActivatorUtil))
    (OSGIActivatorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OSGIActivatorUtil__s_registerAsService_3__pOOS i64 i64 i64 -> i64
fn OSGIActivatorUtil__s_registerAsService_3__pOOS (p_bundleContext p_anyType p_serviceName)
    returning i64
    let p_bundleContext = (jI p_bundleContext)
    let p_anyType = (jI p_anyType)
    let p_serviceName = (jI p_serviceName)
    (OSGIActivatorUtil__clinit)
    local l_bundleContext : i64 = p_bundleContext
    local l_anyType : i64 = p_anyType
    local l_serviceName : i64 = p_serviceName
    (OSGIActivatorUtil__s_registerAsService_4__hOOSU (deref l_bundleContext) (deref l_anyType) (deref l_serviceName) (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OSGIActivatorUtil__s_registerAsService_4__pOOSO i64 i64 i64 i64 -> i64
fn OSGIActivatorUtil__s_registerAsService_4__pOOSO (p_bundleContext p_anyType p_serviceName p_properties)
    returning i64
    let p_bundleContext = (jI p_bundleContext)
    let p_anyType = (jI p_anyType)
    let p_serviceName = (jI p_serviceName)
    let p_properties = (jI p_properties)
    (OSGIActivatorUtil__clinit)
    local l_bundleContext : i64 = p_bundleContext
    local l_anyType : i64 = p_anyType
    local l_serviceName : i64 = p_serviceName
    local l_properties : i64 = p_properties
    local l_serviceRegistration : i64 = (jm_registerService_3__hSOO__xString_Any_ABHashtable (deref l_bundleContext) (deref l_serviceName) (deref l_anyType) (deref l_properties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_serviceReference : i64 = (jm_getReference_0 (deref l_serviceRegistration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_serviceReference = (jm_getServiceReference_1__hS (deref l_bundleContext) (deref l_serviceName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_serviceReference) == (jgetf_NULL_SERVICE_REFERENCE (NullServiceReferenceFactory__s_getInstance_0)))))
        (jthrow (Exception__new_1 (jr_str "No Such Service Reference")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


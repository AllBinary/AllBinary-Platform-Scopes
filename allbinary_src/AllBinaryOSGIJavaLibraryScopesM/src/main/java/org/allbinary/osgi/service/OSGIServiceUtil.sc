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
# jpackage org.allbinary.osgi.service
# jclass OSGIServiceUtil extends Object
# jfield OSGIServiceUtil logUtil
global OSGIServiceUtil__sinit = 0:i64
global OSGIServiceUtil__sv_instance = 0:i64
# jsig OSGIServiceUtil__sget_instance -> i64
fn OSGIServiceUtil__sget_instance ()
    returning i64
    (OSGIServiceUtil__clinit)
    return (deref OSGIServiceUtil__sv_instance)
# jsig OSGIServiceUtil__sset_instance i64 -> i64
fn OSGIServiceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OSGIServiceUtil__clinit)
    OSGIServiceUtil__sv_instance = v
    return v
# jsig OSGIServiceUtil__clinit -> i64
fn OSGIServiceUtil__clinit ()
    returning i64
    if ((deref OSGIServiceUtil__sinit) != 0:i64)
        return 0:i64
    OSGIServiceUtil__sinit = 1:i64
    (Object__clinit)
    OSGIServiceUtil__sv_instance = (OSGIServiceUtil__new_0)
    return 0:i64
# jsig OSGIServiceUtil__initFields i64 -> i64
fn OSGIServiceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OSGIServiceUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OSGIServiceUtil__s_getInstance_0 -> i64
fn OSGIServiceUtil__s_getInstance_0 ()
    returning i64
    (OSGIServiceUtil__clinit)
    return (OSGIServiceUtil__sget_instance)
# jsig OSGIServiceUtil__init_0 i64 -> i64
fn OSGIServiceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OSGIServiceUtil__initFields this)
    return 0:i64
# jsig OSGIServiceUtil__new_0 -> i64
fn OSGIServiceUtil__new_0 ()
    returning i64
    (OSGIServiceUtil__clinit)
    local this : i64 = (jnew (deref jcid_OSGIServiceUtil) (deref jsize_OSGIServiceUtil))
    (OSGIServiceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OSGIServiceUtil__m_getServicesObjectVector_2__pOA__xBundleContext_ServiceReferenceA i64 i64 i64 -> i64
fn OSGIServiceUtil__m_getServicesObjectVector_2__pOA__xBundleContext_ServiceReferenceA (this p_bundleContext p_serviceReferences)
    returning i64
    let this = (jI this)
    let p_bundleContext = (jI p_bundleContext)
    let p_serviceReferences = (jI p_serviceReferences)
    local l_bundleContext : i64 = p_bundleContext
    local l_serviceReferences : i64 = p_serviceReferences
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_serviceReferences) != 0:i64)))
        local l_size : i64 = (jr_alen (deref l_serviceReferences))
        (jm_putF_3__hSOS (OSGIServiceUtil__uget_logUtil this) (jr_concat (jr_str "Service References: ") (jr_strOfLong (deref l_size))) this (jr_str "getServicesObjectVector"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N68816 : bool = true
        loop ()
            if (not (deref jfirst_N68816))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68816 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_serviceReference : i64 = (jr_aget (deref l_serviceReferences) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_serviceReference) != 0:i64)))
                local l_osgiServiceInterface : i64 = (jm_getService_1__hO__xServiceReference (deref l_bundleContext) (deref l_serviceReference))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_osgiServiceInterface) == 0:i64)))
                    (jthrow (Exception__new_1 (jr_str "No Service For Reference")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hO__xOSGIServiceInterface (deref l_vector) (deref l_osgiServiceInterface))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_vector)


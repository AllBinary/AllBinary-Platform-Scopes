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
# jclass InputAutomationServiceConsumer extends Object
# jfield InputAutomationServiceConsumer logUtil commonStrings osgiServiceUtil registryName bundleContext osgiServiceVisitorInterface
global InputAutomationServiceConsumer__sinit = 0:i64
# jsig InputAutomationServiceConsumer__clinit -> i64
fn InputAutomationServiceConsumer__clinit ()
    returning i64
    if ((deref InputAutomationServiceConsumer__sinit) != 0:i64)
        return 0:i64
    InputAutomationServiceConsumer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationServiceConsumer__initFields i64 -> i64
fn InputAutomationServiceConsumer__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationServiceConsumer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationServiceConsumer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationServiceConsumer__uset_osgiServiceUtil this (OSGIServiceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationServiceConsumer__init_3 i64 i64 i64 i64 -> i64
fn InputAutomationServiceConsumer__init_3 (this p_registryName p_bundleContext p_osgiServiceVisitorInterface)
    returning i64
    let this = (jI this)
    let p_registryName = (jI p_registryName)
    let p_bundleContext = (jI p_bundleContext)
    let p_osgiServiceVisitorInterface = (jI p_osgiServiceVisitorInterface)
    local l_registryName : i64 = p_registryName
    local l_bundleContext : i64 = p_bundleContext
    local l_osgiServiceVisitorInterface : i64 = p_osgiServiceVisitorInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationServiceConsumer__initFields this)
    (jm_setRegistryName_1__hS this (deref l_registryName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBundleContext_1__hO__xBundleContext this (deref l_bundleContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOsgiServiceVisitorInterface_1__hO__xOSGIServiceVisitorInterface this (deref l_osgiServiceVisitorInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationServiceConsumer__new_3 i64 i64 i64 -> i64
fn InputAutomationServiceConsumer__new_3 (p_registryName p_bundleContext p_osgiServiceVisitorInterface)
    returning i64
    let p_registryName = (jI p_registryName)
    let p_bundleContext = (jI p_bundleContext)
    let p_osgiServiceVisitorInterface = (jI p_osgiServiceVisitorInterface)
    (InputAutomationServiceConsumer__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationServiceConsumer) (deref jsize_InputAutomationServiceConsumer))
    (InputAutomationServiceConsumer__init_3 (deref this) p_registryName p_bundleContext p_osgiServiceVisitorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationServiceConsumer__m_process_0 i64 -> i64
fn InputAutomationServiceConsumer__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationServiceConsumer__uget_logUtil this) (jgetf_START (InputAutomationServiceConsumer__uget_commonStrings this)) this (jgetf_PROCESS (InputAutomationServiceConsumer__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getServicesObjectVector_2__hOA (InputAutomationServiceConsumer__uget_osgiServiceUtil this) (jm_getBundleContext_0 this) (jm_getServiceReferences_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationServiceConsumer__uget_logUtil this) (jr_concat (jr_concat (jr_str "Processing ") (jr_strOfLong (jm_size_0 (deref l_vector)))) (jr_str " Services")) this (jgetf_PROCESS (InputAutomationServiceConsumer__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_osgiServiceInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68744 : bool = true
    loop ()
        if (not (deref jfirst_N68744))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68744 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_osgiServiceInterface = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_visit_1__hO__xOSGIServiceInterface (InputAutomationServiceConsumer__u_getOsgiServiceVisitorInterface_0 this) (deref l_osgiServiceInterface))))
            (jthrow (Exception__new_1 (jr_concat (jr_str "Unable to process service: ") (jr_strOf (deref l_osgiServiceInterface)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationServiceConsumer__m_getServiceReferences_0 i64 -> i64
fn InputAutomationServiceConsumer__m_getServiceReferences_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getServiceReferences_2__hON (jm_getBundleContext_0 this) (jm_getRegistryName_0 this) 0:i64)
# jsig InputAutomationServiceConsumer__m_getBundleContext_0 i64 -> i64
fn InputAutomationServiceConsumer__m_getBundleContext_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationServiceConsumer__uget_bundleContext this)
# jsig InputAutomationServiceConsumer__m_setBundleContext_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationServiceConsumer__m_setBundleContext_1__pO__xBundleContext (this p_aBundleContext)
    returning i64
    let this = (jI this)
    let p_aBundleContext = (jI p_aBundleContext)
    local l_aBundleContext : i64 = p_aBundleContext
    (InputAutomationServiceConsumer__uset_bundleContext this (deref l_aBundleContext))
    return 0:i64
# jsig InputAutomationServiceConsumer__m_getRegistryName_0 i64 -> i64
fn InputAutomationServiceConsumer__m_getRegistryName_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationServiceConsumer__uget_registryName this)
# jsig InputAutomationServiceConsumer__m_setRegistryName_1__pS i64 i64 -> i64
fn InputAutomationServiceConsumer__m_setRegistryName_1__pS (this p_registryName)
    returning i64
    let this = (jI this)
    let p_registryName = (jI p_registryName)
    local l_registryName : i64 = p_registryName
    (InputAutomationServiceConsumer__uset_registryName this (deref l_registryName))
    return 0:i64
# jsig InputAutomationServiceConsumer__m_getOsgiServiceVisitorInterface_0 i64 -> i64
fn InputAutomationServiceConsumer__m_getOsgiServiceVisitorInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationServiceConsumer__uget_osgiServiceVisitorInterface this)
# jsig InputAutomationServiceConsumer__m_setOsgiServiceVisitorInterface_1__pO__xOSGIServiceVisitorInterface i64 i64 -> i64
fn InputAutomationServiceConsumer__m_setOsgiServiceVisitorInterface_1__pO__xOSGIServiceVisitorInterface (this p_osgiServiceVisitorInterface)
    returning i64
    let this = (jI this)
    let p_osgiServiceVisitorInterface = (jI p_osgiServiceVisitorInterface)
    local l_osgiServiceVisitorInterface : i64 = p_osgiServiceVisitorInterface
    (InputAutomationServiceConsumer__uset_osgiServiceVisitorInterface this (deref l_osgiServiceVisitorInterface))
    return 0:i64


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
# jpackage bundle.input.automation
# jclass InputAutomationBundleActivator extends Object implements BundleActivator InputAutomationBundleActivatorListenerInterface
# jfield InputAutomationBundleActivator logUtil commonStrings
global InputAutomationBundleActivator__sinit = 0:i64
global InputAutomationBundleActivator__sv_moduleManagementThread = 0:i64
# jsig InputAutomationBundleActivator__sget_moduleManagementThread -> i64
fn InputAutomationBundleActivator__sget_moduleManagementThread ()
    returning i64
    (InputAutomationBundleActivator__clinit)
    return (deref InputAutomationBundleActivator__sv_moduleManagementThread)
# jsig InputAutomationBundleActivator__sset_moduleManagementThread i64 -> i64
fn InputAutomationBundleActivator__sset_moduleManagementThread (v)
    returning i64
    let v = (jI v)
    (InputAutomationBundleActivator__clinit)
    InputAutomationBundleActivator__sv_moduleManagementThread = v
    return v
global InputAutomationBundleActivator__sv_bundleContext = 0:i64
# jsig InputAutomationBundleActivator__sget_bundleContext -> i64
fn InputAutomationBundleActivator__sget_bundleContext ()
    returning i64
    (InputAutomationBundleActivator__clinit)
    return (deref InputAutomationBundleActivator__sv_bundleContext)
# jsig InputAutomationBundleActivator__sset_bundleContext i64 -> i64
fn InputAutomationBundleActivator__sset_bundleContext (v)
    returning i64
    let v = (jI v)
    (InputAutomationBundleActivator__clinit)
    InputAutomationBundleActivator__sv_bundleContext = v
    return v
# jsig InputAutomationBundleActivator__clinit -> i64
fn InputAutomationBundleActivator__clinit ()
    returning i64
    if ((deref InputAutomationBundleActivator__sinit) != 0:i64)
        return 0:i64
    InputAutomationBundleActivator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationBundleActivator__initFields i64 -> i64
fn InputAutomationBundleActivator__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationBundleActivator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationBundleActivator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationBundleActivator__init_0 i64 -> i64
fn InputAutomationBundleActivator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputAutomationBundleActivator__initFields this)
# jsig InputAutomationBundleActivator__new_0 -> i64
fn InputAutomationBundleActivator__new_0 ()
    returning i64
    (InputAutomationBundleActivator__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationBundleActivator) (deref jsize_InputAutomationBundleActivator))
    (InputAutomationBundleActivator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationBundleActivator__s_getBundleContext_0 -> i64
fn InputAutomationBundleActivator__s_getBundleContext_0 ()
    returning i64
    (InputAutomationBundleActivator__clinit)
    return (InputAutomationBundleActivator__sget_bundleContext)
# jsig InputAutomationBundleActivator__m_start_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationBundleActivator__m_start_1__pO__xBundleContext (this p_bundleContext)
    returning i64
    let this = (jI this)
    let p_bundleContext = (jI p_bundleContext)
    local l_bundleContext : i64 = p_bundleContext
    loop ()
        (jm_putF_3__hSOS (InputAutomationBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationBundleActivator__uget_commonStrings this)) this (jgetf_START (InputAutomationBundleActivator__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (InputAutomationBundleActivator__uset_bundleContext this (deref l_bundleContext))
        (InputAutomationBundleActivator__sset_moduleManagementThread (Thread__new_1 (InputAutomationNewBundleRunnable__new_1 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_start_0 (InputAutomationBundleActivator__sget_moduleManagementThread))
        if ((deref jexc) != 0:i64)
            break;
        (InputAutomationJFrame__s_create_1__hO this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationBundleActivator__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationBundleActivator__uget_commonStrings this)) this (jgetf_START (InputAutomationBundleActivator__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationBundleActivator__m_registerAsService_0 i64 -> i64
fn InputAutomationBundleActivator__m_registerAsService_0 (this)
    returning i64
    let this = (jI this)
    (OSGIActivatorUtil__s_registerAsService_3__hOUS (jm_getBundleContext_0 this) (InputAutomationServiceFactory__s_getInstance_0) (jm_getName_0 (jr_str "InputAutomationConfigurationModuleChangeListener")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OSGIActivatorUtil__s_registerAsService_3__hOUS (jm_getBundleContext_0 this) (InputAutomationServiceFactory__s_getInstance_0) (jm_getName_0 (jr_str "InputAutomationRobotChangeListener")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationBundleActivator__m_useServices_0 i64 -> i64
fn InputAutomationBundleActivator__m_useServices_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (InputAutomationRobotServiceConsumer__new_1 (jm_getBundleContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_0 (InputAutomationModuleServiceConsumer__new_1 (jm_getBundleContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationBundleActivator__m_stop_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationBundleActivator__m_stop_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (jm_putF_3__hSOS (InputAutomationBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationBundleActivator__uget_commonStrings this)) this (jr_str "stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((InputAutomationJFrame__s_getInstance_0) != 0:i64)))
        (InputAutomationJFrame__s_destroy_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (InputAutomationBundleActivator__uget_logUtil this) (jr_str "Nothing to stop") this (jr_str "stop"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


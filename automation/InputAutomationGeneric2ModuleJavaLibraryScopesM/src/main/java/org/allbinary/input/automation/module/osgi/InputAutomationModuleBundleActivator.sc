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
# jpackage org.allbinary.input.automation.module.osgi
# jclass InputAutomationModuleBundleActivator extends Object implements BundleActivator
# jfield InputAutomationModuleBundleActivator logUtil commonStrings inputAutomationModuleInterface serviceFactory
global InputAutomationModuleBundleActivator__sinit = 0:i64
# jsig InputAutomationModuleBundleActivator__clinit -> i64
fn InputAutomationModuleBundleActivator__clinit ()
    returning i64
    if ((deref InputAutomationModuleBundleActivator__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleBundleActivator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleBundleActivator__initFields i64 -> i64
fn InputAutomationModuleBundleActivator__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleBundleActivator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleBundleActivator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__init_0 i64 -> i64
fn InputAutomationModuleBundleActivator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleBundleActivator__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__new_0 -> i64
fn InputAutomationModuleBundleActivator__new_0 ()
    returning i64
    (InputAutomationModuleBundleActivator__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleBundleActivator) (deref jsize_InputAutomationModuleBundleActivator))
    (InputAutomationModuleBundleActivator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleBundleActivator__m_init_0 i64 -> i64
fn InputAutomationModuleBundleActivator__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_getInputAutomationConfigurationModuleChangeListener_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_getInputAutomationConfigurationModuleChangeListener_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    local l_serviceReference : i64 = (jm_getServiceReference_1__hS (deref l_context) (jm_getName_0 (jr_str "InputAutomationConfigurationModuleChangeListener")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_serviceReference) != 0:i64)))
        local l_inputAutomationConfigurationModuleChangeListener : i64 = (jm_getService_1__hO__xServiceReference (deref l_context) (deref l_serviceReference))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_inputAutomationConfigurationModuleChangeListener) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "No Service For ServiceReference")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_inputAutomationConfigurationModuleChangeListener)
    else
        (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jr_concat (jr_str "No ServiceReference: ") (jm_getName_0 (jr_str "InputAutomationConfigurationModuleChangeListener"))) this (jr_str "addModules"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
# jsig InputAutomationModuleBundleActivator__m_addModules_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_addModules_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    loop ()
        (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jr_str "addModules"))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputAutomationConfigurationModuleChangeListener : i64 = (jm_getInputAutomationConfigurationModuleChangeListener_1__hO__xBundleContext this (deref l_context))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_inputAutomationConfigurationModuleChangeListener) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N68921 : bool = true
            loop ()
                if (not (deref jfirst_N68921))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N68921 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (jm_getInputAutomationModuleInterface_0 this))))))
                    break;
                local l_inputAutomationConfigurationModuleChangeEvent : i64 = (InputAutomationConfigurationUtil__s_getChangeEvent_1__hU (jr_aget (jm_getInputAutomationModuleInterface_0 this) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_onAdd_1__hO__xInputAutomationConfigurationModuleChangeEvent (deref l_inputAutomationConfigurationModuleChangeListener) (deref l_inputAutomationConfigurationModuleChangeEvent))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jr_str "addModules"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_registerAsService_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_registerAsService_1__pO__xBundleContext (this p_bundleContext)
    returning i64
    let this = (jI this)
    let p_bundleContext = (jI p_bundleContext)
    local l_bundleContext : i64 = p_bundleContext
    (OSGIActivatorUtil__s_registerAsService_3__hOOS (deref l_bundleContext) (InputAutomationModuleBundleActivator__u_getServiceFactory_0 this) (jm_getName_0 (jr_str "InputAutomationModuleServiceInterface")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_removeModules_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_removeModules_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    loop ()
        (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jr_str "removeModules"))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputAutomationConfigurationModuleChangeListener : i64 = (jm_getInputAutomationConfigurationModuleChangeListener_1__hO__xBundleContext this (deref l_context))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_inputAutomationConfigurationModuleChangeListener) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N69488 : bool = true
            loop ()
                if (not (deref jfirst_N69488))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N69488 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (jm_getInputAutomationModuleInterface_0 this))))))
                    break;
                local l_inputAutomationConfigurationModuleChangeEvent : i64 = (InputAutomationConfigurationUtil__s_getChangeEvent_1__hU (jr_aget (jm_getInputAutomationModuleInterface_0 this) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_onRemove_1__hO__xInputAutomationConfigurationModuleChangeEvent (deref l_inputAutomationConfigurationModuleChangeListener) (deref l_inputAutomationConfigurationModuleChangeEvent))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jr_str "removeModules"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_start_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_start_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jgetf_START (InputAutomationModuleBundleActivator__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addModules_1__hO__xBundleContext this (deref l_context))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_registerAsService_1__hO__xBundleContext this (deref l_context))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_stop_1__pO__xBundleContext i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_stop_1__pO__xBundleContext (this p_context)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    local l_context : i64 = p_context
    (jm_putF_3__hSOS (InputAutomationModuleBundleActivator__uget_logUtil this) (jgetf_START (InputAutomationModuleBundleActivator__uget_commonStrings this)) this (jr_str "stop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeModules_1__hO__xBundleContext this (deref l_context))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_getInputAutomationModuleInterface_0 i64 -> i64
fn InputAutomationModuleBundleActivator__m_getInputAutomationModuleInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleBundleActivator__uget_inputAutomationModuleInterface this)
# jsig InputAutomationModuleBundleActivator__m_setInputAutomationModuleInterface_1__pA__xInputAutomationModuleFactoryInterfaceA i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_setInputAutomationModuleInterface_1__pA__xInputAutomationModuleFactoryInterfaceA (this p_inputAutomationModuleInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterface = (jI p_inputAutomationModuleInterface)
    local l_inputAutomationModuleInterface : i64 = p_inputAutomationModuleInterface
    (InputAutomationModuleBundleActivator__uset_inputAutomationModuleInterface this (deref l_inputAutomationModuleInterface))
    return 0:i64
# jsig InputAutomationModuleBundleActivator__m_getServiceFactory_0 i64 -> i64
fn InputAutomationModuleBundleActivator__m_getServiceFactory_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleBundleActivator__uget_serviceFactory this)
# jsig InputAutomationModuleBundleActivator__m_setServiceFactory_1__pO__xServiceFactory i64 i64 -> i64
fn InputAutomationModuleBundleActivator__m_setServiceFactory_1__pO__xServiceFactory (this p_serviceObject)
    returning i64
    let this = (jI this)
    let p_serviceObject = (jI p_serviceObject)
    local l_serviceObject : i64 = p_serviceObject
    (InputAutomationModuleBundleActivator__uset_serviceFactory this (deref l_serviceObject))
    return 0:i64


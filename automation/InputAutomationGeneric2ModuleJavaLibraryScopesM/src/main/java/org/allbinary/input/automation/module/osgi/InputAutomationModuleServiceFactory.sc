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
# jclass InputAutomationModuleServiceFactory extends Object implements ServiceFactory
# jfield InputAutomationModuleServiceFactory logUtil commonStrings inputAutomationModuleInterfaceArray
global InputAutomationModuleServiceFactory__sinit = 0:i64
# jsig InputAutomationModuleServiceFactory__clinit -> i64
fn InputAutomationModuleServiceFactory__clinit ()
    returning i64
    if ((deref InputAutomationModuleServiceFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleServiceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleServiceFactory__initFields i64 -> i64
fn InputAutomationModuleServiceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleServiceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleServiceFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleServiceFactory__init_0 i64 -> i64
fn InputAutomationModuleServiceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleServiceFactory__initFields this)
    return 0:i64
# jsig InputAutomationModuleServiceFactory__new_0 -> i64
fn InputAutomationModuleServiceFactory__new_0 ()
    returning i64
    (InputAutomationModuleServiceFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleServiceFactory) (deref jsize_InputAutomationModuleServiceFactory))
    (InputAutomationModuleServiceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleServiceFactory__m_getService_2__pOO__xBundle_ServiceRegistration i64 i64 i64 -> i64
fn InputAutomationModuleServiceFactory__m_getService_2__pOO__xBundle_ServiceRegistration (this p_bundle p_registration)
    returning i64
    let this = (jI this)
    let p_bundle = (jI p_bundle)
    let p_registration = (jI p_registration)
    local l_bundle : i64 = p_bundle
    local l_registration : i64 = p_registration
    (jm_putF_3__hSOS (InputAutomationModuleServiceFactory__uget_logUtil this) (jgetf_START (InputAutomationModuleServiceFactory__uget_commonStrings this)) this (jr_str "getService"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputAutomationModuleService__new_1 (jm_getInputAutomationModuleInterfaceArray_0 this))
# jsig InputAutomationModuleServiceFactory__m_ungetService_3__pOOO__xBundle_ServiceRegistration_Any i64 i64 i64 i64 -> i64
fn InputAutomationModuleServiceFactory__m_ungetService_3__pOOO__xBundle_ServiceRegistration_Any (this p_bundle p_registration p_service)
    returning i64
    let this = (jI this)
    let p_bundle = (jI p_bundle)
    let p_registration = (jI p_registration)
    let p_service = (jI p_service)
    local l_bundle : i64 = p_bundle
    local l_registration : i64 = p_registration
    local l_service : i64 = p_service
    return 0:i64
# jsig InputAutomationModuleServiceFactory__m_getInputAutomationModuleInterfaceArray_0 i64 -> i64
fn InputAutomationModuleServiceFactory__m_getInputAutomationModuleInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleServiceFactory__uget_inputAutomationModuleInterfaceArray this)
# jsig InputAutomationModuleServiceFactory__m_setInputAutomationModuleInterfaceArray_1__pA__xInputAutomationModuleFactoryInterfaceA i64 i64 -> i64
fn InputAutomationModuleServiceFactory__m_setInputAutomationModuleInterfaceArray_1__pA__xInputAutomationModuleFactoryInterfaceA (this p_inputAutomationModuleInterfaceArray)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterfaceArray = (jI p_inputAutomationModuleInterfaceArray)
    local l_inputAutomationModuleInterfaceArray : i64 = p_inputAutomationModuleInterfaceArray
    (InputAutomationModuleServiceFactory__uset_inputAutomationModuleInterfaceArray this (deref l_inputAutomationModuleInterfaceArray))
    return 0:i64


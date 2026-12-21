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
# jpackage org.allbinary.input.automation.osgi
# jclass InputAutomationServiceFactory extends Object implements ServiceFactory
# jfield InputAutomationServiceFactory logUtil commonStrings
global InputAutomationServiceFactory__sinit = 0:i64
global InputAutomationServiceFactory__sv_inputAutomationServiceFactory = 0:i64
# jsig InputAutomationServiceFactory__sget_inputAutomationServiceFactory -> i64
fn InputAutomationServiceFactory__sget_inputAutomationServiceFactory ()
    returning i64
    (InputAutomationServiceFactory__clinit)
    return (deref InputAutomationServiceFactory__sv_inputAutomationServiceFactory)
# jsig InputAutomationServiceFactory__sset_inputAutomationServiceFactory i64 -> i64
fn InputAutomationServiceFactory__sset_inputAutomationServiceFactory (v)
    returning i64
    let v = (jI v)
    (InputAutomationServiceFactory__clinit)
    InputAutomationServiceFactory__sv_inputAutomationServiceFactory = v
    return v
# jsig InputAutomationServiceFactory__clinit -> i64
fn InputAutomationServiceFactory__clinit ()
    returning i64
    if ((deref InputAutomationServiceFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationServiceFactory__sinit = 1:i64
    (Object__clinit)
    InputAutomationServiceFactory__sv_inputAutomationServiceFactory = (InputAutomationServiceFactory__new_0)
    return 0:i64
# jsig InputAutomationServiceFactory__initFields i64 -> i64
fn InputAutomationServiceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationServiceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationServiceFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationServiceFactory__init_0 i64 -> i64
fn InputAutomationServiceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationServiceFactory__initFields this)
    return 0:i64
# jsig InputAutomationServiceFactory__new_0 -> i64
fn InputAutomationServiceFactory__new_0 ()
    returning i64
    (InputAutomationServiceFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationServiceFactory) (deref jsize_InputAutomationServiceFactory))
    (InputAutomationServiceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationServiceFactory__s_getInstance_0 -> i64
fn InputAutomationServiceFactory__s_getInstance_0 ()
    returning i64
    (InputAutomationServiceFactory__clinit)
    return (InputAutomationServiceFactory__sget_inputAutomationServiceFactory)
# jsig InputAutomationServiceFactory__m_getService_2__pOO__xBundle_ServiceRegistration i64 i64 i64 -> i64
fn InputAutomationServiceFactory__m_getService_2__pOO__xBundle_ServiceRegistration (this p_bundle p_registration)
    returning i64
    let this = (jI this)
    let p_bundle = (jI p_bundle)
    let p_registration = (jI p_registration)
    local l_bundle : i64 = p_bundle
    local l_registration : i64 = p_registration
    (jm_putF_3__hSOS (InputAutomationServiceFactory__uget_logUtil this) (jgetf_START (InputAutomationServiceFactory__uget_commonStrings this)) this (jr_str "getService"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputAutomationJFrame__s_getInstance_0)
# jsig InputAutomationServiceFactory__m_ungetService_3__pOOO__xBundle_ServiceRegistration_Any i64 i64 i64 i64 -> i64
fn InputAutomationServiceFactory__m_ungetService_3__pOOO__xBundle_ServiceRegistration_Any (this p_bundle p_registration p_service)
    returning i64
    let this = (jI this)
    let p_bundle = (jI p_bundle)
    let p_registration = (jI p_registration)
    let p_service = (jI p_service)
    local l_bundle : i64 = p_bundle
    local l_registration : i64 = p_registration
    local l_service : i64 = p_service
    return 0:i64


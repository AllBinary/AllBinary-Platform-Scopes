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
# jpackage org.allbinary.logic.communication.smtp.event.handler.factory
# jclass AdminUserEmailEventHandlerSingletons extends Object
# jfield AdminUserEmailEventHandlerSingletons logUtil commonStrings userEmailEventHandlerHashMap
global AdminUserEmailEventHandlerSingletons__sinit = 0:i64
global AdminUserEmailEventHandlerSingletons__sv_instance = 0:i64
# jsig AdminUserEmailEventHandlerSingletons__sget_instance -> i64
fn AdminUserEmailEventHandlerSingletons__sget_instance ()
    returning i64
    (AdminUserEmailEventHandlerSingletons__clinit)
    return (deref AdminUserEmailEventHandlerSingletons__sv_instance)
# jsig AdminUserEmailEventHandlerSingletons__sset_instance i64 -> i64
fn AdminUserEmailEventHandlerSingletons__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdminUserEmailEventHandlerSingletons__clinit)
    AdminUserEmailEventHandlerSingletons__sv_instance = v
    return v
# jsig AdminUserEmailEventHandlerSingletons__clinit -> i64
fn AdminUserEmailEventHandlerSingletons__clinit ()
    returning i64
    if ((deref AdminUserEmailEventHandlerSingletons__sinit) != 0:i64)
        return 0:i64
    AdminUserEmailEventHandlerSingletons__sinit = 1:i64
    (Object__clinit)
    AdminUserEmailEventHandlerSingletons__sv_instance = (AdminUserEmailEventHandlerSingletons__new_0)
    return 0:i64
# jsig AdminUserEmailEventHandlerSingletons__initFields i64 -> i64
fn AdminUserEmailEventHandlerSingletons__initFields (this)
    returning i64
    let this = (jI this)
    (AdminUserEmailEventHandlerSingletons__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminUserEmailEventHandlerSingletons__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminUserEmailEventHandlerSingletons__uset_userEmailEventHandlerHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminUserEmailEventHandlerSingletons__s_getInstance_0 -> i64
fn AdminUserEmailEventHandlerSingletons__s_getInstance_0 ()
    returning i64
    (AdminUserEmailEventHandlerSingletons__clinit)
    return (AdminUserEmailEventHandlerSingletons__sget_instance)
# jsig AdminUserEmailEventHandlerSingletons__init_0 i64 -> i64
fn AdminUserEmailEventHandlerSingletons__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminUserEmailEventHandlerSingletons__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AdminUserEmailEventHandlerSingletons__uget_logUtil this) (jgetf_START (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AdminUserEmailEventHandlerSingletons__new_0 -> i64
fn AdminUserEmailEventHandlerSingletons__new_0 ()
    returning i64
    (AdminUserEmailEventHandlerSingletons__clinit)
    local this : i64 = (jnew (deref jcid_AdminUserEmailEventHandlerSingletons) (deref jsize_AdminUserEmailEventHandlerSingletons))
    (AdminUserEmailEventHandlerSingletons__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminUserEmailEventHandlerSingletons__m_getInstance_2__pOO__xAbeClientInformationInterface_UserEmailEventNameData i64 i64 i64 -> i64
fn AdminUserEmailEventHandlerSingletons__m_getInstance_2__pOO__xAbeClientInformationInterface_UserEmailEventNameData (this p_abeClientInformation p_userEmailEventNameData)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AdminUserEmailEventHandlerSingletons__uget_logUtil this) (jgetf_START (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)) this (jgetf_GET_INSTANCE (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_userEmailEventHandler : i64 = (jm_get_1__hO__xUserEmailEventNameData (AdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap this) (deref l_userEmailEventNameData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_userEmailEventHandler) == 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminUserEmailEventHandlerSingletons__uget_logUtil this) (jr_str "Creating New Named UserEmailEventHandler") this (jgetf_GET_INSTANCE (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_userVector : i64 = (jm_getAdministrators_0 (UserEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_newUserEmailEventHandler : i64 = (jm_getEventHandler_3__hOOO__xAbeClientInformationInterface_UserEmailEventNameData_BasicArrayList (EmailEventHandlerUtil__s_getInstance_0) (deref l_abeClientInformation) (deref l_userEmailEventNameData) (deref l_userVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xUserEmailEventNameData_UserEmailEventHandler (AdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap this) (deref l_userEmailEventNameData) (deref l_newUserEmailEventHandler))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_newUserEmailEventHandler)
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdminUserEmailEventHandlerSingletons__uget_logUtil this) (jr_str "Returning existing UserEmailEventHandler") this (jgetf_GET_INSTANCE (AdminUserEmailEventHandlerSingletons__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_userEmailEventHandler)


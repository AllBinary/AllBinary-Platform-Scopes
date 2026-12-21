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
# jclass UserEmailEventHandlerSingletons extends Object
# jfield UserEmailEventHandlerSingletons logUtil commonStrings userEmailEventHandlerHashMap
global UserEmailEventHandlerSingletons__sinit = 0:i64
global UserEmailEventHandlerSingletons__sv_instance = 0:i64
# jsig UserEmailEventHandlerSingletons__sget_instance -> i64
fn UserEmailEventHandlerSingletons__sget_instance ()
    returning i64
    (UserEmailEventHandlerSingletons__clinit)
    return (deref UserEmailEventHandlerSingletons__sv_instance)
# jsig UserEmailEventHandlerSingletons__sset_instance i64 -> i64
fn UserEmailEventHandlerSingletons__sset_instance (v)
    returning i64
    let v = (jI v)
    (UserEmailEventHandlerSingletons__clinit)
    UserEmailEventHandlerSingletons__sv_instance = v
    return v
# jsig UserEmailEventHandlerSingletons__clinit -> i64
fn UserEmailEventHandlerSingletons__clinit ()
    returning i64
    if ((deref UserEmailEventHandlerSingletons__sinit) != 0:i64)
        return 0:i64
    UserEmailEventHandlerSingletons__sinit = 1:i64
    (Object__clinit)
    UserEmailEventHandlerSingletons__sv_instance = (UserEmailEventHandlerSingletons__new_0)
    return 0:i64
# jsig UserEmailEventHandlerSingletons__initFields i64 -> i64
fn UserEmailEventHandlerSingletons__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailEventHandlerSingletons__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventHandlerSingletons__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventHandlerSingletons__uset_userEmailEventHandlerHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandlerSingletons__s_getInstance_0 -> i64
fn UserEmailEventHandlerSingletons__s_getInstance_0 ()
    returning i64
    (UserEmailEventHandlerSingletons__clinit)
    return (UserEmailEventHandlerSingletons__sget_instance)
# jsig UserEmailEventHandlerSingletons__init_0 i64 -> i64
fn UserEmailEventHandlerSingletons__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventHandlerSingletons__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventHandlerSingletons__uget_logUtil this) (jgetf_START (UserEmailEventHandlerSingletons__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (UserEmailEventHandlerSingletons__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UserEmailEventHandlerSingletons__new_0 -> i64
fn UserEmailEventHandlerSingletons__new_0 ()
    returning i64
    (UserEmailEventHandlerSingletons__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventHandlerSingletons) (deref jsize_UserEmailEventHandlerSingletons))
    (UserEmailEventHandlerSingletons__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventHandlerSingletons__m_getInstance_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface i64 i64 i64 i64 -> i64
fn UserEmailEventHandlerSingletons__m_getInstance_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface (this p_abeClientInformation p_userEmailEventNameData p_userInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_userInterface = (jI p_userInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_userInterface : i64 = p_userInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventHandlerSingletons__uget_logUtil this) (jgetf_START (UserEmailEventHandlerSingletons__uget_commonStrings this)) this (jgetf_GET_INSTANCE (UserEmailEventHandlerSingletons__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_userEmailEventHandler : i64 = (jm_get_1__hO__xUserEmailEventNameData (UserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap this) (deref l_userEmailEventNameData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_userEmailEventHandler) == 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserEmailEventHandlerSingletons__uget_logUtil this) (jr_str "Creating New Named UserEmailEventHandler") this (jgetf_GET_INSTANCE (UserEmailEventHandlerSingletons__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_newUserEmailEventHandler : i64 = (UserEmailEventHandler__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_vector : i64 = (EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__hOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface (deref l_abeClientInformation) (deref l_userEmailEventNameData) (deref l_userInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addListener_1__hO__xBasicArrayList (deref l_newUserEmailEventHandler) (deref l_vector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addListener_1__hO__xLogUserEmailEventListenerModule (deref l_newUserEmailEventHandler) (LogUserEmailEventListenerModule__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xUserEmailEventNameData_UserEmailEventHandler (UserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap this) (deref l_userEmailEventNameData) (deref l_newUserEmailEventHandler))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_newUserEmailEventHandler)
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserEmailEventHandlerSingletons__uget_logUtil this) (jr_str "Returning existing UserEmailEventHandler") this (jgetf_GET_INSTANCE (UserEmailEventHandlerSingletons__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_userEmailEventHandler)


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
# jpackage org.allbinary.logic.communication.smtp.email
# jclass NewPasswordEmail extends Object
# jfield NewPasswordEmail logUtil commonStrings abeClientInformation userInterface newPassword
global NewPasswordEmail__sinit = 0:i64
# jsig NewPasswordEmail__clinit -> i64
fn NewPasswordEmail__clinit ()
    returning i64
    if ((deref NewPasswordEmail__sinit) != 0:i64)
        return 0:i64
    NewPasswordEmail__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NewPasswordEmail__initFields i64 -> i64
fn NewPasswordEmail__initFields (this)
    returning i64
    let this = (jI this)
    (NewPasswordEmail__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewPasswordEmail__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewPasswordEmail__init_3 i64 i64 i64 i64 -> i64
fn NewPasswordEmail__init_3 (this p_abeClientInformation p_userInterface p_newPassword)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userInterface = (jI p_userInterface)
    let p_newPassword = (jI p_newPassword)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userInterface : i64 = p_userInterface
    local l_newPassword : i64 = p_newPassword
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewPasswordEmail__initFields this)
    (NewPasswordEmail__uset_abeClientInformation this (deref l_abeClientInformation))
    (NewPasswordEmail__uset_userInterface this (deref l_userInterface))
    (NewPasswordEmail__uset_newPassword this (deref l_newPassword))
    return 0:i64
# jsig NewPasswordEmail__new_3 i64 i64 i64 -> i64
fn NewPasswordEmail__new_3 (p_abeClientInformation p_userInterface p_newPassword)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userInterface = (jI p_userInterface)
    let p_newPassword = (jI p_newPassword)
    (NewPasswordEmail__clinit)
    local this : i64 = (jnew (deref jcid_NewPasswordEmail) (deref jsize_NewPasswordEmail))
    (NewPasswordEmail__init_3 (deref this) p_abeClientInformation p_userInterface p_newPassword)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewPasswordEmail__m_process_0 i64 -> i64
fn NewPasswordEmail__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_notifyStoreAdmin_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_notifyUser_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewPasswordEmail__m_notifyStoreAdmin_0 i64 -> i64
fn NewPasswordEmail__m_notifyStoreAdmin_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NewPasswordEmail__uget_logUtil this) (jr_str "notifyStoreAdmin") this (jr_str "notifyStoreAdmin"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_emailSubject : i64 = (jr_concat (jr_str "New Password For User: ") (jm_getUserName_0 (NewPasswordEmail__uget_userInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_emailBody : i64 = (jr_concat (jr_str "New Password: ") (NewPasswordEmail__uget_newPassword this))
        local l_basicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_emailSubject) (deref l_emailBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_emailInfo : i64 = (EmailInfo__new_1 (deref l_basicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminUserEmailEventHandler : i64 = (jm_getInstance_2__hOU (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (NewPasswordEmail__uget_abeClientInformation this) (UserEmailEventNameData__sget_NEWPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hUO (deref l_adminUserEmailEventHandler) (UserEmailEventNameData__sget_NEWPASSWORD) (deref l_emailInfo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (NewPasswordEmail__uget_logUtil this) (jgetf_EXCEPTION (NewPasswordEmail__uget_commonStrings this)) this (jr_str "emailAdmin") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewPasswordEmail__m_notifyUser_0 i64 -> i64
fn NewPasswordEmail__m_notifyUser_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (NewPasswordEmail__uget_logUtil this) (jr_str "Email User") this (jr_str "notifyUser()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_subject : i64 = (jr_str "New Password")
        local l_body : i64 = (jr_concat (jr_str "New Password: ") (NewPasswordEmail__uget_newPassword this))
        local l_basicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_subject) (deref l_body))
        if ((deref jexc) != 0:i64)
            break;
        local l_emailInfo : i64 = (EmailInfo__new_1 (deref l_basicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventHandler : i64 = (jm_getInstance_3__hOUO (UserEmailEventHandlerSingletons__s_getInstance_0) (NewPasswordEmail__uget_abeClientInformation this) (UserEmailEventNameData__sget_NEWPASSWORD) (NewPasswordEmail__uget_userInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hUO (deref l_userEmailEventHandler) (UserEmailEventNameData__sget_NEWPASSWORD) (deref l_emailInfo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (NewPasswordEmail__uget_logUtil this) (jgetf_EXCEPTION (NewPasswordEmail__uget_commonStrings this)) this (jr_str "notifyUser") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


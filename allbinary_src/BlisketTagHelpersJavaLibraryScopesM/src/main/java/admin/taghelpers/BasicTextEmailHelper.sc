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
# jpackage admin.taghelpers
# jclass BasicTextEmailHelper extends TagHelper
# jfield BasicTextEmailHelper abeClientInformation hashMap pageContext
global BasicTextEmailHelper__sinit = 0:i64
# jsig BasicTextEmailHelper__clinit -> i64
fn BasicTextEmailHelper__clinit ()
    returning i64
    if ((deref BasicTextEmailHelper__sinit) != 0:i64)
        return 0:i64
    BasicTextEmailHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig BasicTextEmailHelper__initFields i64 -> i64
fn BasicTextEmailHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTextEmailHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTextEmailHelper__init_2 i64 i64 i64 -> i64
fn BasicTextEmailHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTextEmailHelper__initFields this)
    (BasicTextEmailHelper__uset_pageContext this (deref l_pageContext))
    (BasicTextEmailHelper__uset_hashMap this (deref l_hashMap))
    return 0:i64
# jsig BasicTextEmailHelper__new_2 i64 i64 -> i64
fn BasicTextEmailHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicTextEmailHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasicTextEmailHelper) (deref jsize_BasicTextEmailHelper))
    (BasicTextEmailHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTextEmailHelper__m_send_0 i64 -> i64
fn BasicTextEmailHelper__m_send_0 (this)
    returning i64
    let this = (jI this)
    local l_adminEmailSubject : i64 = (jm_get_1__hS (BasicTextEmailHelper__uget_hashMap this) (jr_str "Subject"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailTextBody : i64 = (jm_get_1__hS (BasicTextEmailHelper__uget_hashMap this) (jr_str "Body"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminBasicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailInfo : i64 = (EmailInfo__new_1 (deref l_adminBasicEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminUserEmailEventHandler : i64 = (jm_getInstance_2__hOU (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (BasicTextEmailHelper__uget_abeClientInformation this) (UserEmailEventNameData__sget_INSTALLER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_adminUserEmailEventHandler) (UserEmailEventNameData__sget_INSTALLER) (deref l_adminEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


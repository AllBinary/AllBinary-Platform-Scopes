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
# jclass StaticPagesRequestHelper extends AbContext implements TagHelperInterface
# jfield StaticPagesRequestHelper logUtil abeClientInformation request storeName searchParams xslFile
global StaticPagesRequestHelper__sinit = 0:i64
# jsig StaticPagesRequestHelper__clinit -> i64
fn StaticPagesRequestHelper__clinit ()
    returning i64
    if ((deref StaticPagesRequestHelper__sinit) != 0:i64)
        return 0:i64
    StaticPagesRequestHelper__sinit = 1:i64
    (AbContext__clinit)
    return 0:i64
# jsig StaticPagesRequestHelper__initFields i64 -> i64
fn StaticPagesRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPagesRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesRequestHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelper__init_2 i64 i64 i64 -> i64
fn StaticPagesRequestHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (AbContext__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesRequestHelper__initFields this)
    (StaticPagesRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesRequestHelper__uset_xslFile this (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_TEMPLATEFILENAME (TransformInfoData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelper__new_2 i64 i64 -> i64
fn StaticPagesRequestHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (StaticPagesRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_StaticPagesRequestHelper) (deref jsize_StaticPagesRequestHelper))
    (StaticPagesRequestHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPagesRequestHelper__m_getFormData_0 i64 -> i64
fn StaticPagesRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (StaticPagesRequestHelper__uset_storeName this (jm_getParameter_1__hS (StaticPagesRequestHelper__uget_request this) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesRequestHelper__uset_searchParams this (SearchParams__new_1 (StaticPagesRequestHelper__uget_request this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelper__m_email_0 i64 -> i64
fn StaticPagesRequestHelper__m_email_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StaticPagesRequestHelper__uget_logUtil this) (jr_str "Generated Static Pages Notification Email") this (jr_str "email"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (StaticPagesRequestHelper__uget_storeName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminEmailSubject : i64 = (jr_str "Generated Static Pages Email Notification")
        local l_adminEmailTextBody : i64 = (jr_concat (jr_str "Generated static pages for store: ") (StaticPagesRequestHelper__uget_storeName this))
        local l_adminBasicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminBasicEmailInfo : i64 = (StoreEmailInfo__new_3 (deref l_storeFrontInterface) (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminEmailInfo : i64 = (EmailInfo__new_1 (deref l_storeAdminBasicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminEmailInfo : i64 = (EmailInfo__new_1 (deref l_adminBasicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminUserEmailEventHandler : i64 = (jm_getInstance_2__hOU (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (StaticPagesRequestHelper__uget_abeClientInformation this) (UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminUserEmailEventHandler : i64 = (jm_getInstance_3__hUOO (StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0) (UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES) (StaticPagesRequestHelper__uget_abeClientInformation this) (deref l_storeFrontInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hUO (deref l_storeAdminUserEmailEventHandler) (UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES) (deref l_storeAdminEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hUO (deref l_adminUserEmailEventHandler) (UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES) (deref l_adminEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StaticPagesRequestHelper__uget_logUtil this) (jgetf_FAILURE (StaticPagesRequestHelper__uget_commonStrings this)) this (jr_str "email") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelper__m_generateStaticPages_0 i64 -> i64
fn StaticPagesRequestHelper__m_generateStaticPages_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_contentType : i64 = (jm_get_1__hO (AcceptableResponseGenerator__s_getInstance_0) (StaticPagesRequestHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            break;
        local l_searchRequest : i64 = (SearchRequest__new_6 0:i64 (StaticPagesRequestHelper__uget_searchParams this) (StaticPagesRequestHelper__uget_xslFile this) (deref l_contentType) (jm_getPropertiesHashMap_0 this) (jm_getPageContext_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_generateAll_1__hS (ProductListingFactory__s_getInstance_1__hO__xSearchRequest (deref l_searchRequest)) (StaticPagesRequestHelper__uget_storeName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_email_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StaticPagesRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "generateStaticPages()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to generate staticpages table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StaticPagesRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StaticPagesRequestHelper__uget_commonStrings this)) this (jr_str "generateStaticPages()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelper__m_makePublic_0 i64 -> i64
fn StaticPagesRequestHelper__m_makePublic_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (StaticPagesRequestHelper__uget_storeName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_fromAbPath : i64 = (AbPath__new_2 (jr_concat (jm_getTestHtmlPath_0 (deref l_storeFrontInterface)) (jm_getStaticPath_0 (deref l_storeFrontInterface))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_toAbPath : i64 = (AbPath__new_2 (jr_concat (jr_concat (jr_concat (URLGLOBALS__s_getWebappPath_0) (jm_getName_0 (deref l_storeFrontInterface))) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))) (jm_getStaticPath_0 (deref l_storeFrontInterface))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_copy_2__hOO__xAbPath_AbPath (FileUtil__s_getInstance_0) (deref l_fromAbPath) (deref l_toAbPath))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Made Public")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StaticPagesRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "makePublic()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to makePublic")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StaticPagesRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StaticPagesRequestHelper__uget_commonStrings this)) this (jr_str "makePublic()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


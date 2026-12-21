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
# jpackage admin.tags
# jclass StoreFrontsTag extends TableTag
# jfield StoreFrontsTag logUtil
global StoreFrontsTag__sinit = 0:i64
# jsig StoreFrontsTag__clinit -> i64
fn StoreFrontsTag__clinit ()
    returning i64
    if ((deref StoreFrontsTag__sinit) != 0:i64)
        return 0:i64
    StoreFrontsTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig StoreFrontsTag__initFields i64 -> i64
fn StoreFrontsTag__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsTag__init_0 i64 -> i64
fn StoreFrontsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xStoreFrontsHelperFactory this (StoreFrontsHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xStoreFrontsRequestHelperFactory this (StoreFrontsRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsTag__new_0 -> i64
fn StoreFrontsTag__new_0 ()
    returning i64
    (StoreFrontsTag__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsTag) (deref jsize_StoreFrontsTag))
    (StoreFrontsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsTag__m_generateSelect_0 i64 -> i64
fn StoreFrontsTag__m_generateSelect_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (StoreFrontsTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "generateSelect") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to generate storefronts select")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StoreFrontsTag__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsTag__uget_commonStrings this)) this (jr_str "generateSelect()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsTag__m_install_0 i64 -> i64
fn StoreFrontsTag__m_install_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagRequestHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (StoreFrontsTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "install") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to generate storefronts select")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StoreFrontsTag__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsTag__uget_commonStrings this)) this (jr_str "generateSelect()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsTag__m_sendStoreCreatedEmails_0 i64 -> i64
fn StoreFrontsTag__m_sendStoreCreatedEmails_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagRequestHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (StoreFrontsTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "sendStoreCreatedEmails") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to send email")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StoreFrontsTag__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsTag__uget_commonStrings this)) this (jr_str "sendStoreCreatedEmails()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsTag__m_doStartTag_0 i64 -> i64
fn StoreFrontsTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_SELECT (deref l_storeFrontData))) == 0:i64)))
                    (jm_print_1 (jm_getOut_0 (StoreFrontsTag__uget_pageContext this)) (jr_strOf (jm_generateSelect_0 this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSTALL (deref l_storeFrontData))) == 0:i64)))
                        (jm_put_2__hSU (jm_getPropertiesHashMap_0 this) (jr_str "current") (jm_getCurrent_0 this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_put_2__hSU (jm_getPropertiesHashMap_0 this) (jr_str "total") (jm_getTotal_0 this))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((jm_intValue_0 (jm_getCurrent_0 this)) == (jm_intValue_0 (jm_getTotal_0 this)))))
                            return (TagSupport__sget_EVAL_BODY_INCLUDE)
                        (jm_install_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSTALL_COMPLETE (deref l_storeFrontData))) == 0:i64)))
                            (jm_sendStoreCreatedEmails_0 this)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            return (TableTag__m_doStartTag_0 this)
                        _;
                    _;
                _;
            _;
        return (StoreFrontsTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (StoreFrontsTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StoreFrontsTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StoreFrontsTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (StoreFrontsTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass CategoryTag extends TableTag
# jfield CategoryTag logUtil xsl
global CategoryTag__sinit = 0:i64
# jsig CategoryTag__clinit -> i64
fn CategoryTag__clinit ()
    returning i64
    if ((deref CategoryTag__sinit) != 0:i64)
        return 0:i64
    CategoryTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig CategoryTag__initFields i64 -> i64
fn CategoryTag__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryTag__init_0 i64 -> i64
fn CategoryTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xCategoryHelperFactory this (CategoryHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xCategoryRequestHelperFactory this (CategoryRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryTag__new_0 -> i64
fn CategoryTag__new_0 ()
    returning i64
    (CategoryTag__clinit)
    local this : i64 = (jnew (deref jcid_CategoryTag) (deref jsize_CategoryTag))
    (CategoryTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryTag__m_setXsl_1__pS i64 i64 -> i64
fn CategoryTag__m_setXsl_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (CategoryTag__uset_xsl this (deref l_value))
    return 0:i64
# jsig CategoryTag__m_viewCategory_0 i64 -> i64
fn CategoryTag__m_viewCategory_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (CategoryRequestHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (CategoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "viewCategory") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to view a Category")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (CategoryTag__uget_logUtil this) (jgetf_EXCEPTION (CategoryTag__uget_commonStrings this)) this (jr_str "viewCategory()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryTag__m_viewCategories_0 i64 -> i64
fn CategoryTag__m_viewCategories_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (CategoryRequestHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (CategoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "viewCategories") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to view a Categories")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (CategoryTag__uget_logUtil this) (jgetf_EXCEPTION (CategoryTag__uget_commonStrings this)) this (jr_str "viewCategories()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryTag__m_doStartTag_0 i64 -> i64
fn CategoryTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_TEMPLATEFILENAME (TransformInfoData__s_getInstance_0)) (CategoryTag__uget_xsl this))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_VIEW (CategoryData__s_getInstance_0))) == 0:i64)))
                    local l_output : i64 = (jm_viewCategory_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_print_1__hS (jm_getOut_0 (CategoryTag__uget_pageContext this)) (deref l_output))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_VIEW (CategoryData__s_getInstance_0))) == 0:i64)))
                        local l_output : i64 = (jm_viewCategories_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_print_1__hS (jm_getOut_0 (CategoryTag__uget_pageContext this)) (deref l_output))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    else
                        return (TableTag__m_doStartTag_0 this)
                    _;
                _;
            _;
        return (CategoryTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (CategoryTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (CategoryTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (CategoryTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (CategoryTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


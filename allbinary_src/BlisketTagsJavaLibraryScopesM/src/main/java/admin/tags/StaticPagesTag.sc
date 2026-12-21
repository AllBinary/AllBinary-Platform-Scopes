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
# jclass StaticPagesTag extends TableTag
# jfield StaticPagesTag logUtil xslFile
global StaticPagesTag__sinit = 0:i64
# jsig StaticPagesTag__clinit -> i64
fn StaticPagesTag__clinit ()
    returning i64
    if ((deref StaticPagesTag__sinit) != 0:i64)
        return 0:i64
    StaticPagesTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig StaticPagesTag__initFields i64 -> i64
fn StaticPagesTag__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPagesTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesTag__init_0 i64 -> i64
fn StaticPagesTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xStaticPagesHelperFactory this (StaticPagesHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xStaticPagesRequestHelperFactory this (StaticPagesRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesTag__new_0 -> i64
fn StaticPagesTag__new_0 ()
    returning i64
    (StaticPagesTag__clinit)
    local this : i64 = (jnew (deref jcid_StaticPagesTag) (deref jsize_StaticPagesTag))
    (StaticPagesTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPagesTag__m_setXsl_1__pS i64 i64 -> i64
fn StaticPagesTag__m_setXsl_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StaticPagesTag__uset_xslFile this (deref l_value))
    return 0:i64
# jsig StaticPagesTag__m_generateStaticPages_0 i64 -> i64
fn StaticPagesTag__m_generateStaticPages_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (StaticPagesRequestHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (StaticPagesTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "generateStaticPages") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to generate staticpages table")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StaticPagesTag__uget_logUtil this) (jgetf_EXCEPTION (StaticPagesTag__uget_commonStrings this)) this (jr_str "generateStaticPages()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesTag__m_makePublic_0 i64 -> i64
fn StaticPagesTag__m_makePublic_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (StaticPagesRequestHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (StaticPagesTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "makePublic") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to makePublic")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (StaticPagesTag__uget_logUtil this) (jgetf_EXCEPTION (StaticPagesTag__uget_commonStrings this)) this (jr_str "makePublic()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesTag__m_doStartTag_0 i64 -> i64
fn StaticPagesTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (SearchData__sget_GENERATESTATICPAGES)) == 0:i64)))
                    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_TEMPLATEFILENAME (TransformInfoData__s_getInstance_0)) (StaticPagesTag__uget_xslFile this))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_output : i64 = (jm_generateStaticPages_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_print_1__hS (jm_getOut_0 (StaticPagesTag__uget_pageContext this)) (deref l_output))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (SearchData__sget_MAKEPUBLIC)) == 0:i64)))
                        local l_output : i64 = (jm_makePublic_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_print_1__hS (jm_getOut_0 (StaticPagesTag__uget_pageContext this)) (deref l_output))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    else
                        return (TableTag__m_doStartTag_0 this)
                    _;
                _;
            _;
        return (StaticPagesTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (StaticPagesTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StaticPagesTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StaticPagesTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (StaticPagesTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage tags
# jclass ModifyTag extends HelperTag
# jfield ModifyTag logUtil
global ModifyTag__sinit = 0:i64
# jsig ModifyTag__clinit -> i64
fn ModifyTag__clinit ()
    returning i64
    if ((deref ModifyTag__sinit) != 0:i64)
        return 0:i64
    ModifyTag__sinit = 1:i64
    (HelperTag__clinit)
    return 0:i64
# jsig ModifyTag__initFields i64 -> i64
fn ModifyTag__initFields (this)
    returning i64
    let this = (jI this)
    (ModifyTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTag__init_1 i64 i64 -> i64
fn ModifyTag__init_1 (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (HelperTag__init_1 this (deref l_tagHelperFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ModifyTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (ModifyTag__uget_logUtil this) (jgetf_START (ModifyTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ModifyTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ModifyTag__new_1 i64 -> i64
fn ModifyTag__new_1 (p_tagHelperFactoryInterface)
    returning i64
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    (ModifyTag__clinit)
    local this : i64 = (jnew (deref jcid_ModifyTag) (deref jsize_ModifyTag))
    (ModifyTag__init_1 (deref this) p_tagHelperFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModifyTag__m_insert_0 i64 -> i64
fn ModifyTag__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "insert") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to insert")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ModifyTag__uget_logUtil this) (jgetf_EXCEPTION (ModifyTag__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTag__m_delete_0 i64 -> i64
fn ModifyTag__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_delete (ModifyTag__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ModifyTag__uget_logUtil this) (jgetf_EXCEPTION (ModifyTag__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTag__m_update_0 i64 -> i64
fn ModifyTag__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getHelper_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "update") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getHelper_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ModifyTag__uget_logUtil this) (jgetf_EXCEPTION (ModifyTag__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ModifyTag__m_doStartTag_0 i64 -> i64
fn ModifyTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            local l_request : i64 = (jm_getRequest_0 (ModifyTag__uget_pageContext this))
            if ((deref jexc) != 0:i64)
                break;
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Command: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getCommand_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Request URI: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getRequestURI_0 (deref l_request)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (ModifyTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (ModifyTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            _;
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            (jm_setHelper_0 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (deref l_commonStrings))) == 0:i64)))
                local l_output : i64 = (jm_insert_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_print_1__hS (jm_getOut_0 (ModifyTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (deref l_commonStrings))) == 0:i64)))
                    local l_output : i64 = (jm_delete_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_print_1__hS (jm_getOut_0 (ModifyTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (deref l_commonStrings))) == 0:i64)))
                        local l_output : i64 = (jm_update_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_print_1__hS (jm_getOut_0 (ModifyTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    _;
                _;
            _;
        return (ModifyTag__uget_EVAL_BODY_INCLUDE this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (ModifyTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ModifyTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (ModifyTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (ModifyTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


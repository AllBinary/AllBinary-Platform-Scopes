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
# jpackage tags.generic.inventory
# jclass InventoryTag extends StoreValidationTransformTag
# jfield InventoryTag logUtil
global InventoryTag__sinit = 0:i64
# jsig InventoryTag__clinit -> i64
fn InventoryTag__clinit ()
    returning i64
    if ((deref InventoryTag__sinit) != 0:i64)
        return 0:i64
    InventoryTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig InventoryTag__initFields i64 -> i64
fn InventoryTag__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryTag__init_0 i64 -> i64
fn InventoryTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryTag__initFields this)
    return 0:i64
# jsig InventoryTag__new_0 -> i64
fn InventoryTag__new_0 ()
    returning i64
    (InventoryTag__clinit)
    local this : i64 = (jnew (deref jcid_InventoryTag) (deref jsize_InventoryTag))
    (InventoryTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryTag__m_search_0 i64 -> i64
fn InventoryTag__m_search_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (InventoryHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (InventoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "search") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (deref l_result))
        if ((deref jexc) != 0:i64)
            break;
        break;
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
            local l_error : i64 = (jr_str "Failed to search Inventory by keyword")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (InventoryTag__uget_logUtil this) (jgetf_EXCEPTION (InventoryTag__uget_commonStrings this)) this (jr_str "search()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            loop ()
                (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (jr_concat (deref l_error) (jr_str "<br>")))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (jr_concat (jr_concat (jr_str "Exception: ") (jr_strOf (deref l_e))) (jr_str "<br>")))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e2 : i64 = (deref jexc)
                jexc = 0:i64
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_put_4__hSOSU (InventoryTag__uget_logUtil this) (jr_str "Exception in Exception Handling") this (jr_str "search()") (deref l_e))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryTag__m_viewSummary_0 i64 -> i64
fn InventoryTag__m_viewSummary_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (InventoryHelperFactory__new_0) (jm_getPropertiesHashMap_0 this) (InventoryTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "viewSummary") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (deref l_result))
        if ((deref jexc) != 0:i64)
            break;
        break;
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
            local l_error : i64 = (jr_str "Failed to View Summary")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (InventoryTag__uget_logUtil this) (jgetf_EXCEPTION (InventoryTag__uget_commonStrings this)) this (jr_str "viewSummary()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            loop ()
                (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (jr_concat (deref l_error) (jr_str "<br>")))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_print_1__hS (jm_getOut_0 (InventoryTag__uget_pageContext this)) (jr_concat (jr_concat (jr_str "Exception: ") (jr_strOf (deref l_e))) (jr_str "<br>")))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e2 : i64 = (deref jexc)
                jexc = 0:i64
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_put_4__hSOSU (InventoryTag__uget_logUtil this) (jr_str "Exception in Exception Handling") this (jr_str "viewSummary())") (deref l_e))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryTag__m_doStartTag_0 i64 -> i64
fn InventoryTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_SEARCH)) == 0:i64)))
                (jm_setName_1__hS this (jr_str "Basic Search Inventory View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.generic.inventory.AutoSearchValidationInventoryView"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_search_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                return (InventoryTag__uget_EVAL_BODY_INCLUDE this)
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEWSUMMARY)) == 0:i64)))
                    (jm_setName_1__hS this (jr_str "Basic Inventory View"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setObjectFile_1__hS this (jr_str "views.generic.inventory.AutoValidationInventoryView"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_viewSummary_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    return (InventoryTag__uget_EVAL_BODY_INCLUDE this)
                else
                    if (jt (jb ((jm_compareTo_1__hU (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Basic Inventory View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.generic.inventory.AutoValidationInventoryView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        return (StoreValidationTransformTag__m_doStartTag_0 this)
                    else
                        (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            _;
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (InventoryTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (InventoryTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (InventoryTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (InventoryTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


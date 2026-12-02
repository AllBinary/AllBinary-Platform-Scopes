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
# jpackage tags.admin
# jclass DateRangeOrderHistoryTag extends StoreValidationTransformTag
# jfield DateRangeOrderHistoryTag logUtil status
global DateRangeOrderHistoryTag__sinit = 0:i64
# jsig DateRangeOrderHistoryTag__clinit -> i64
fn DateRangeOrderHistoryTag__clinit ()
    returning i64
    if ((deref DateRangeOrderHistoryTag__sinit) != 0:i64)
        return 0:i64
    DateRangeOrderHistoryTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig DateRangeOrderHistoryTag__initFields i64 -> i64
fn DateRangeOrderHistoryTag__initFields (this)
    returning i64
    let this = (jI this)
    (DateRangeOrderHistoryTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryTag__init_0 i64 -> i64
fn DateRangeOrderHistoryTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryTag__initFields this)
    return 0:i64
# jsig DateRangeOrderHistoryTag__new_0 -> i64
fn DateRangeOrderHistoryTag__new_0 ()
    returning i64
    (DateRangeOrderHistoryTag__clinit)
    local this : i64 = (jnew (deref jcid_DateRangeOrderHistoryTag) (deref jsize_DateRangeOrderHistoryTag))
    (DateRangeOrderHistoryTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DateRangeOrderHistoryTag__m_setStatus_1__pS i64 i64 -> i64
fn DateRangeOrderHistoryTag__m_setStatus_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DateRangeOrderHistoryTag__uset_status this (deref l_value))
    return 0:i64
# jsig DateRangeOrderHistoryTag__m_doStartTag_0 i64 -> i64
fn DateRangeOrderHistoryTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (DateRangeOrderHistoryTag__uget_logUtil this) (jr_str "Tag Start") this (jgetf_DO_START_TAG (DateRangeOrderHistoryTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setName_1__hS this (jr_str "Range Order History View"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setObjectFile_1__hS this (jr_str "views.admin.orderhistory.DateRangeOrderHistoryView"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hU (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                _;
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (DateRangeOrderHistoryTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (DateRangeOrderHistoryTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


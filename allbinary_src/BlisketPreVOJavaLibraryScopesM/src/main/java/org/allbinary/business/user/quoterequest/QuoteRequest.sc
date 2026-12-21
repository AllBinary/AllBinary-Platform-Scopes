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
# jpackage org.allbinary.business.user.quoterequest
# jclass QuoteRequest extends Object
# jfield QuoteRequest logUtil commonStrings id userName projectInfo userComments budget timeFrame comments
global QuoteRequest__sinit = 0:i64
# jsig QuoteRequest__clinit -> i64
fn QuoteRequest__clinit ()
    returning i64
    if ((deref QuoteRequest__sinit) != 0:i64)
        return 0:i64
    QuoteRequest__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig QuoteRequest__initFields i64 -> i64
fn QuoteRequest__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequest__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequest__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequest__init_2 i64 i64 i64 -> i64
fn QuoteRequest__init_2 (this p_userName p_request)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_request = (jI p_request)
    local l_userName : i64 = p_userName
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequest__initFields this)
    local l_quoteRequestData : i64 = (QuoteRequestData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequest__uset_id this (jm_getNext_0 (QuoteRequestIdGenerator__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS this (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProjectInfo_1__hO__xString this (jm_getParameter_1__hS (deref l_request) (jgetf_PROJECT_INFO (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserComments_1__hO__xString this (jm_getParameter_1__hS (deref l_request) (jgetf_CUSTOMER_COMMENTS (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBudget_1__hO__xString this (jm_getParameter_1__hS (deref l_request) (jgetf_BUDGET (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeFrame_1__hO__xString this (jm_getParameter_1__hS (deref l_request) (jgetf_TIMEFRAME (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setComments_1__hO__xString this (jm_getParameter_1__hS (deref l_request) (jgetf_COMMENTS (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (QuoteRequest__uget_logUtil this) (jr_concat (jr_str "Created with: ") (jr_strOf (jm_toHashMap_0 this))) this (jgetf_CONSTRUCTOR (QuoteRequest__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig QuoteRequest__new_2 i64 i64 -> i64
fn QuoteRequest__new_2 (p_userName p_request)
    returning i64
    let p_userName = (jI p_userName)
    let p_request = (jI p_request)
    (QuoteRequest__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequest) (deref jsize_QuoteRequest))
    (QuoteRequest__init_2 (deref this) p_userName p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequest__init_1 i64 i64 -> i64
fn QuoteRequest__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequest__initFields this)
    local l_quoteRequestData : i64 = (QuoteRequestData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequest__uset_id this (jm_get_1__hS (deref l_hashMap) (jgetf_ID (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProjectInfo_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_PROJECT_INFO (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserComments_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMER_COMMENTS (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBudget_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_BUDGET (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeFrame_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_TIMEFRAME (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setComments_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_COMMENTS (deref l_quoteRequestData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (QuoteRequest__uget_logUtil this) (jr_concat (jr_str "Created with: ") (jr_strOf (jm_toHashMap_0 this))) this (jgetf_CONSTRUCTOR (QuoteRequest__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig QuoteRequest__new_1 i64 -> i64
fn QuoteRequest__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (QuoteRequest__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequest) (deref jsize_QuoteRequest))
    (QuoteRequest__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequest__m_isValid_0 i64 -> i64
fn QuoteRequest__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_userName this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userName this)) < 4:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userName this)) > 250:i64))))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_projectInfo this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_projectInfo this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_projectInfo this)) > (AbSqlData__sget_MAXBLOB)))))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_userComments this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userComments this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userComments this)) > (AbSqlData__sget_MAXBLOB)))))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_budget this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_budget this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_budget this)) > (AbSqlData__sget_MAXBLOB)))))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_timeFrame this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_timeFrame this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_timeFrame this)) > (AbSqlData__sget_MAXBLOB)))))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_comments this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_comments this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_comments this)) > (AbSqlData__sget_MAXBLOB)))))))
            l_valid = 0:i64
            _;
        return (deref l_valid)
# jsig QuoteRequest__m_validationInfo_0 i64 -> i64
fn QuoteRequest__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_userName this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userName this)) < 4:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userName this)) > 250:i64))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a User Name with more than 4 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_projectInfo this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_projectInfo this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_projectInfo this)) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Please enter Project Info with less than ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_userComments this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userComments this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_userComments this)) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Please enter User Comments with less than ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_budget this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_budget this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_budget this)) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Please enter Budget with less than ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_timeFrame this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_timeFrame this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_timeFrame this)) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Please enter time frame with less than ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((QuoteRequest__uget_comments this) == 0:i64))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_comments this)) < 0:i64)))))) or (jt (jb ((jm_length_0 (QuoteRequest__uget_comments this)) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Please enter comments with less than ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (QuoteRequest__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequest__m_toVector_0 i64 -> i64
fn QuoteRequest__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_projectInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_userComments this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_budget this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_timeFrame this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (QuoteRequest__uget_comments this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig QuoteRequest__m_toHashMap_0 i64 -> i64
fn QuoteRequest__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_quoteRequestData : i64 = (QuoteRequestData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_USERNAME) (QuoteRequest__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_PROJECT_INFO (deref l_quoteRequestData)) (QuoteRequest__uget_projectInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_CUSTOMER_COMMENTS (deref l_quoteRequestData)) (QuoteRequest__uget_userComments this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_BUDGET (deref l_quoteRequestData)) (QuoteRequest__uget_budget this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_TIMEFRAME (deref l_quoteRequestData)) (QuoteRequest__uget_timeFrame this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_COMMENTS (deref l_quoteRequestData)) (QuoteRequest__uget_comments this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig QuoteRequest__m_setUserName_1__pS i64 i64 -> i64
fn QuoteRequest__m_setUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_userName this (deref l_value))
    return 0:i64
# jsig QuoteRequest__m_setProjectInfo_1__pS i64 i64 -> i64
fn QuoteRequest__m_setProjectInfo_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_projectInfo this (deref l_value))
    return 0:i64
# jsig QuoteRequest__m_setUserComments_1__pS i64 i64 -> i64
fn QuoteRequest__m_setUserComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_userComments this (deref l_value))
    return 0:i64
# jsig QuoteRequest__m_setBudget_1__pS i64 i64 -> i64
fn QuoteRequest__m_setBudget_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_budget this (deref l_value))
    return 0:i64
# jsig QuoteRequest__m_setTimeFrame_1__pS i64 i64 -> i64
fn QuoteRequest__m_setTimeFrame_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_timeFrame this (deref l_value))
    return 0:i64
# jsig QuoteRequest__m_setComments_1__pS i64 i64 -> i64
fn QuoteRequest__m_setComments_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (QuoteRequest__uset_comments this (deref l_value))
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((QuoteRequest__uget_comments this) == 0:i64)))
        (QuoteRequest__uset_comments this (jgetf_EMPTY_STRING (deref l_stringUtil)))
        _;
    return 0:i64
# jsig QuoteRequest__m_getUserName_0 i64 -> i64
fn QuoteRequest__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_userName this)
# jsig QuoteRequest__m_getProjectInfo_0 i64 -> i64
fn QuoteRequest__m_getProjectInfo_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_projectInfo this)
# jsig QuoteRequest__m_getUserComments_0 i64 -> i64
fn QuoteRequest__m_getUserComments_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_userComments this)
# jsig QuoteRequest__m_getBudget_0 i64 -> i64
fn QuoteRequest__m_getBudget_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_budget this)
# jsig QuoteRequest__m_getTimeFrame_0 i64 -> i64
fn QuoteRequest__m_getTimeFrame_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_timeFrame this)
# jsig QuoteRequest__m_getComments_0 i64 -> i64
fn QuoteRequest__m_getComments_0 (this)
    returning i64
    let this = (jI this)
    return (QuoteRequest__uget_comments this)


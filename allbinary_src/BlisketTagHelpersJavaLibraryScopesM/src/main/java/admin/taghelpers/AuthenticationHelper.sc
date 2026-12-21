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
# jclass AuthenticationHelper extends TagHelper
# jfield AuthenticationHelper logUtil weblisketSession authenticated sessionUserName role timeout attemptsInteger
global AuthenticationHelper__sinit = 0:i64
# jsig AuthenticationHelper__clinit -> i64
fn AuthenticationHelper__clinit ()
    returning i64
    if ((deref AuthenticationHelper__sinit) != 0:i64)
        return 0:i64
    AuthenticationHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig AuthenticationHelper__initFields i64 -> i64
fn AuthenticationHelper__initFields (this)
    returning i64
    let this = (jI this)
    (AuthenticationHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__init_2 i64 i64 i64 -> i64
fn AuthenticationHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (AuthenticationHelper__init_b_2 this (deref l_hashMap) (jm_getRequest_0 (deref l_pageContext)))
    return 0:i64
# jsig AuthenticationHelper__new_2 i64 i64 -> i64
fn AuthenticationHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (AuthenticationHelper__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationHelper) (deref jsize_AuthenticationHelper))
    (AuthenticationHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationHelper__init_b_2 i64 i64 i64 -> i64
fn AuthenticationHelper__init_b_2 (this p_hashMap p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_hashMap : i64 = p_hashMap
    local l_httpServletRequest : i64 = p_httpServletRequest
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelper__initFields this)
    (AuthenticationHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hOOS (AuthenticationHelper__uget_logUtil this) (jm_outputSessionInfo_0 this) this (jgetf_CONSTRUCTOR (AuthenticationHelper__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AuthenticationHelper__new_b_2 i64 i64 -> i64
fn AuthenticationHelper__new_b_2 (p_hashMap p_httpServletRequest)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    (AuthenticationHelper__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationHelper) (deref jsize_AuthenticationHelper))
    (AuthenticationHelper__init_b_2 (deref this) p_hashMap p_httpServletRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationHelper__m_getFormData_0 i64 -> i64
fn AuthenticationHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (AuthenticationHelper__uset_authenticated this (jm_getAuthentication_0 (AuthenticationHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelper__uset_sessionUserName this (jm_getUserName_0 (AuthenticationHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelper__uset_role this (jm_getRole_0 (AuthenticationHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelper__uset_attemptsInteger this (jm_getAttempts_0 (AuthenticationHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelper__uset_timeout this (jm_getTimeout_0 (AuthenticationHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_invalidateSession_0 i64 -> i64
fn AuthenticationHelper__m_invalidateSession_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_clear_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        return (Integer__new_1 (TagSupport__sget_EVAL_BODY_INCLUDE))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "invalidateSession()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_isSessionOld_0 i64 -> i64
fn AuthenticationHelper__m_isSessionOld_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AuthenticationHelper__uget_role this) != 0:i64)))
        local l_timeCreated : i64 = (jm_getCreationTime_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_sessionTimout : i64 = (jm_getSessionTimeout_0 (AuthenticationHelper__uget_role this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_timeFirst : i64 = (jlsub (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_sessionTimout))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_timeFirst) > (deref l_timeCreated))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Session Is Old - Timeout: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_sessionTimout))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Eval: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timeFirst))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " > "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timeCreated))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isSessionOld()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 1:i64
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jr_str "Role Is Not In Session") this (jr_str "isSessionOld()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (jm_isRarelyUsedSession_0 this)
# jsig AuthenticationHelper__m_isRarelyUsedSession_0 i64 -> i64
fn AuthenticationHelper__m_isRarelyUsedSession_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AuthenticationHelper__uget_role this) != 0:i64)))
        local l_timeCreated : i64 = (jm_getCreationTime_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lastAccess : i64 = (jm_getLastAccessedTime_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_inactivityAllowed : i64 = (jm_getSessionInactivityTimeout_0 (AuthenticationHelper__uget_role this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_timeFirst : i64 = (jlsub (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_lastAccess))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Session Is Rarely Used - Timeout: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_lastAccess))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Eval: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timeFirst))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " > "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_inactivityAllowed))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isRarelyUsedSession()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jr_str "Role Is Not In Session") this (jr_str "isRarelyUsedSession()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig AuthenticationHelper__m_validRole_0 i64 -> i64
fn AuthenticationHelper__m_validRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Trying New login<p/>"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set valid role")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "validRole()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_invalidRole_0 i64 -> i64
fn AuthenticationHelper__m_invalidRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setAuthenticated_1__hZ (AuthenticationHelper__uget_weblisketSession this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Sorry your username and password is invalid on this page. "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Trying New login<p/>"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set role invalid")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "invalidRole()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_isAuthenticated_0 i64 -> i64
fn AuthenticationHelper__m_isAuthenticated_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (AuthenticationHelper__uget_authenticated this)))
        return 1:i64
    else
        return 0:i64
# jsig AuthenticationHelper__m_isAuthenticationSessionValid_1__pO__xBasicArrayList i64 i64 -> i64
fn AuthenticationHelper__m_isAuthenticationSessionValid_1__pO__xBasicArrayList (this p_roles)
    returning i64
    let this = (jI this)
    let p_roles = (jI p_roles)
    local l_roles : i64 = p_roles
    loop ()
        if (jt (jb ((AuthenticationHelper__uget_role this) != 0:i64)))
            if (jt (jm_isAuthenticated_0 this))
                if (jt (jb ((AuthenticationHelper__uget_sessionUserName this) != 0:i64)))
                    local l_basicUserRole : i64 = (jm_getBasicUserRole_0 (AuthenticationHelper__uget_role this))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_basicUserRoleArray : i64 = (jm_toArray_0 (deref l_roles))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_size : i64 = (jr_alen (deref l_basicUserRoleArray))
                    local l_index : i64 = 0:i64
                    local jfirst_N76273 : bool = true
                    loop ()
                        if (not (deref jfirst_N76273))
                            l_index = (ji ((deref l_index) + 1:i64))
                            _;
                        jfirst_N76273 = false
                        if (not (jt (jb ((deref l_index) < (deref l_size)))))
                            break;
                        local l_mustBeOfRole : i64 = (jr_aget (deref l_basicUserRoleArray) (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_equals_1__hO__xBasicUserRole (deref l_basicUserRole) (deref l_mustBeOfRole)))
                            if (jt (jm_equals_1__hU (deref l_basicUserRole) (jgetf_CUSTOMER (UserRoleFactory__s_getInstance_0))))
                                local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
                                if ((deref jexc) != 0:i64)
                                    break;
                                local l_userInterface : i64 = (jm_getUser_1__hS (deref l_userEntityInterface) (AuthenticationHelper__uget_sessionUserName this))
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jnot (jm_booleanValue_0 (jm_isSessionValid_0 (deref l_userInterface)))))
                                    return 0:i64
                                _;
                            return 1:i64
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return 0:i64
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jr_str "Role Is Not In Session") this (jr_str "isAuthenticationSessionValid()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "isAuthenticatedSessionValid()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_nextAttempt_0 i64 -> i64
fn AuthenticationHelper__m_nextAttempt_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((AuthenticationHelper__uget_attemptsInteger this) != 0:i64))) and (jt (jb ((jm_intValue_0 (AuthenticationHelper__uget_attemptsInteger this)) > 0:i64))))))
        (jm_setAttempts_1__hO__xInteger (AuthenticationHelper__uget_weblisketSession this) (Integer__new_1 (ji ((jm_intValue_0 (AuthenticationHelper__uget_attemptsInteger this)) + 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setAttempts_1__hO__xInteger (AuthenticationHelper__uget_weblisketSession this) (Integer__new_1 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AuthenticationHelper__m_processIfNewLogin_2__pSS i64 i64 i64 -> i64
fn AuthenticationHelper__m_processIfNewLogin_2__pSS (this p_userName p_password)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationHelper__uget_logUtil this) (jr_concat (jr_str "Starting: ") (deref l_userName)) this (jr_str "processIfNewLogin()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_userName) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_userName) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64)))))) and (jt (jb ((deref l_password) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (deref l_password) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64))))))
            local l_login : i64 = 0:i64
            local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            l_login = (jm_login_2__hSS (deref l_userEntityInterface) (deref l_userName) (deref l_password))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_login) (GLOBALS2__sget_LOGINSUCCESS)) == 0:i64)))
                local l_userInterface : i64 = (jm_getUser_1__hS (deref l_userEntityInterface) (deref l_userName))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_booleanValue_0 (jm_isSessionValid_0 (deref l_userInterface))))
                    (jm_setAttempts_1__hO__xInteger (AuthenticationHelper__uget_weblisketSession this) (Integer__new_1 0:i64))
                    if ((deref jexc) != 0:i64)
                        break;
                    return 1:i64
                _;
            (jm_nextAttempt_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        (jm_nextAttempt_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "processIfNewLogin()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_processInvalidation_0 i64 -> i64
fn AuthenticationHelper__m_processInvalidation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (AuthenticationHelper__uget_timeout this)))
            (jm_invalidateSession_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        (jm_setTimeout_1__hS (AuthenticationHelper__uget_weblisketSession this) (jgetf_TRUE_STRING (BooleanFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationHelper__uget_commonStrings this)) this (jr_str "processInvalidation()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_outputSessionInfo_0 i64 -> i64
fn AuthenticationHelper__m_outputSessionInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeCreated : i64 = (jm_getCreationTime_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_lastAccess : i64 = (jm_getLastAccessedTime_0 (AuthenticationHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Time Since Last Access: ") (jr_strOfLong (jlsub (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_lastAccess)))) (jr_str "<br/>\x0A")))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((AuthenticationHelper__uget_role this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Auth: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AuthenticationHelper__uget_authenticated this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " UserName: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AuthenticationHelper__uget_sessionUserName this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Role: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (AuthenticationHelper__uget_role this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>\x0A"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Time Left: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendlong_1__hL (deref l_stringBuffer) (jlsub (jm_getSessionTimeout_0 (AuthenticationHelper__uget_role this)) (jlsub (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_timeCreated))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>\x0A"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Inactivity Time Allowed: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendlong_1__hL (deref l_stringBuffer) (jm_getSessionTimeout_0 (AuthenticationHelper__uget_role this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>\x0A"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Inactivity Time Allowed: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendlong_1__hL (deref l_stringBuffer) (jm_getSessionInactivityTimeout_0 (AuthenticationHelper__uget_role this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>\x0A"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Role Is Not Set<br/>\x0A"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_str "Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelper__m_getRole_0 i64 -> i64
fn AuthenticationHelper__m_getRole_0 (this)
    returning i64
    let this = (jI this)
    return (AuthenticationHelper__uget_role this)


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
# jclass FileAuthenticationTag extends CustomTagSupport
# jfield FileAuthenticationTag logUtil attemptsInteger weblisketSession request command userName password newPassword authenticated sessionUserName role timeout roles
global FileAuthenticationTag__sinit = 0:i64
# jsig FileAuthenticationTag__clinit -> i64
fn FileAuthenticationTag__clinit ()
    returning i64
    if ((deref FileAuthenticationTag__sinit) != 0:i64)
        return 0:i64
    FileAuthenticationTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig FileAuthenticationTag__initFields i64 -> i64
fn FileAuthenticationTag__initFields (this)
    returning i64
    let this = (jI this)
    (FileAuthenticationTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__init_0 i64 -> i64
fn FileAuthenticationTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileAuthenticationTag__initFields this)
    return 0:i64
# jsig FileAuthenticationTag__new_0 -> i64
fn FileAuthenticationTag__new_0 ()
    returning i64
    (FileAuthenticationTag__clinit)
    local this : i64 = (jnew (deref jcid_FileAuthenticationTag) (deref jsize_FileAuthenticationTag))
    (FileAuthenticationTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileAuthenticationTag__m_setCommand_1__pS i64 i64 -> i64
fn FileAuthenticationTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (FileAuthenticationTag__uset_command this (deref l_command))
    return 0:i64
# jsig FileAuthenticationTag__m_setUserName_1__pS i64 i64 -> i64
fn FileAuthenticationTag__m_setUserName_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (FileAuthenticationTag__uset_userName this (deref l_userName))
    return 0:i64
# jsig FileAuthenticationTag__m_setPassword_1__pS i64 i64 -> i64
fn FileAuthenticationTag__m_setPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FileAuthenticationTag__uset_password this (deref l_value))
    return 0:i64
# jsig FileAuthenticationTag__m_setNewPassword_1__pS i64 i64 -> i64
fn FileAuthenticationTag__m_setNewPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FileAuthenticationTag__uset_newPassword this (deref l_value))
    return 0:i64
# jsig FileAuthenticationTag__m_setRoles_1__pO__xBasicArrayList i64 i64 -> i64
fn FileAuthenticationTag__m_setRoles_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (FileAuthenticationTag__uset_roles this (deref l_values))
    return 0:i64
# jsig FileAuthenticationTag__m_makeSessionValid_2__pOS__xBasicUserRole_String i64 i64 i64 -> i64
fn FileAuthenticationTag__m_makeSessionValid_2__pOS__xBasicUserRole_String (this p_storedRole p_userName)
    returning i64
    let this = (jI this)
    let p_storedRole = (jI p_storedRole)
    let p_userName = (jI p_userName)
    local l_storedRole : i64 = p_storedRole
    local l_userName : i64 = p_userName
    (jm_setAuthenticated_0 (FileAuthenticationTag__uget_weblisketSession this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRole_1__hO__xBasicUserRole (FileAuthenticationTag__uget_weblisketSession this) (deref l_storedRole))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (FileAuthenticationTag__uget_weblisketSession this) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLEPASSWORD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_getFormData_0 i64 -> i64
fn FileAuthenticationTag__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (FileAuthenticationTag__uset_authenticated this (jm_getAuthentication_0 (FileAuthenticationTag__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileAuthenticationTag__uset_sessionUserName this (jm_getUserName_0 (FileAuthenticationTag__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileAuthenticationTag__uset_role this (jm_getRole_0 (FileAuthenticationTag__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileAuthenticationTag__uset_attemptsInteger this (jm_getAttempts_0 (FileAuthenticationTag__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileAuthenticationTag__uset_timeout this (jm_getTimeout_0 (FileAuthenticationTag__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_nextAttempt_0 i64 -> i64
fn FileAuthenticationTag__m_nextAttempt_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((FileAuthenticationTag__uget_attemptsInteger this) != 0:i64))) and (jt (jb ((jm_intValue_0 (FileAuthenticationTag__uget_attemptsInteger this)) > 0:i64))))))
        (jm_setAttempts_1__hO__xInteger (FileAuthenticationTag__uget_weblisketSession this) (Integer__new_1 (ji ((jm_intValue_0 (FileAuthenticationTag__uget_attemptsInteger this)) + 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setAttempts_1__hO__xInteger (FileAuthenticationTag__uget_weblisketSession this) (Integer__new_1 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FileAuthenticationTag__m_changePassword_0 i64 -> i64
fn FileAuthenticationTag__m_changePassword_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_userName : i64 = (jm_getParameter_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_password : i64 = (jm_getParameter_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLEPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPassword : i64 = (jm_getParameter_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLENEWPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        local l_newReenteredPassword : i64 = (jm_getParameter_1__hS (FileAuthenticationTag__uget_request this) (WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_newPassword) (deref l_newReenteredPassword)) != 0:i64)))
            return 0:i64
        local l_installerInfo : i64 = (InstallerInfo__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_2__hSS (deref l_installerInfo) (deref l_userName) (deref l_password)))
            (jm_setPassword_1__hS (deref l_installerInfo) (deref l_newPassword))
            if ((deref jexc) != 0:i64)
                break;
            (jm_write_0 (deref l_installerInfo))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setUserName_1__hS (FileAuthenticationTag__uget_weblisketSession this) (deref l_userName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPassword_1__hS (FileAuthenticationTag__uget_weblisketSession this) (deref l_newPassword))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        return 0:i64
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
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "invalidateSession()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_invalidateSession_0 i64 -> i64
fn FileAuthenticationTag__m_invalidateSession_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_clear_0 (FileAuthenticationTag__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_intValue_0 (Integer__new_1 (TagSupport__sget_EVAL_BODY_INCLUDE)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "invalidateSession()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (TagSupport__sget_SKIP_BODY)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_isSessionOld_0 i64 -> i64
fn FileAuthenticationTag__m_isSessionOld_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((FileAuthenticationTag__uget_role this) != 0:i64)))
            local l_timeCreated : i64 = (jm_getCreationTime_0 (FileAuthenticationTag__uget_weblisketSession this))
            if ((deref jexc) != 0:i64)
                break;
            local l_sessionTimout : i64 = (jm_getSessionTimeout_0 (FileAuthenticationTag__uget_role this))
            if ((deref jexc) != 0:i64)
                break;
            local l_calendar : i64 = (Calendar__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_timeFirst : i64 = (jlsub (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_sessionTimout))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_timeFirst) > (deref l_timeCreated))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Session Is Old - Timeout: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_sessionTimout))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Eval: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timeFirst))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " > "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timeCreated))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isSessionOld()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (jm_booleanValue_0 1:i64)
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Role Is Not In Session") this (jr_str "isSessionOld()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (jm_booleanValue_0 (jm_isRarelyUsedSession_0 this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "isSessionOld()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_isRarelyUsedSession_0 i64 -> i64
fn FileAuthenticationTag__m_isRarelyUsedSession_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((FileAuthenticationTag__uget_role this) != 0:i64)))
        local l_timeCreated : i64 = (jm_getCreationTime_0 (FileAuthenticationTag__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lastAccess : i64 = (jm_getLastAccessedTime_0 (FileAuthenticationTag__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_timePassed : i64 = (jm_getSessionInactivityTimeout_0 (FileAuthenticationTag__uget_role this))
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
            (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_timePassed))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isRarelyUsedSession()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_AUTHENTICATION (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Role Is Not In Session") this (jr_str "isRarelyUsedSession()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig FileAuthenticationTag__m_isRoleValid_0 i64 -> i64
fn FileAuthenticationTag__m_isRoleValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_makeSessionValid_2__hUS this (jgetf_INSTALLER (BasicUserRoleFactory__s_getInstance_0)) (FileAuthenticationTag__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 1:i64)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "isRoleValid()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_validRole_0 i64 -> i64
fn FileAuthenticationTag__m_validRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Trying New login<p>"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set valid role")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "validRole()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_invalidRole_0 i64 -> i64
fn FileAuthenticationTag__m_invalidRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setAuthenticated_1__hZ (FileAuthenticationTag__uget_weblisketSession this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Sorry your username and password is invalid on this page."))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Trying New login<p>"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set role invalid")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "invalidRole()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_isAuthenticationSessionValid_0 i64 -> i64
fn FileAuthenticationTag__m_isAuthenticationSessionValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (FileAuthenticationTag__uget_authenticated this)))
            local l_size : i64 = (jm_size_0 (FileAuthenticationTag__uget_roles this))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N76196 : bool = true
            loop ()
                if (not (deref jfirst_N76196))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N76196 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_mustBeOfRole : i64 = (jm_get_1__hI (FileAuthenticationTag__uget_roles this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((FileAuthenticationTag__uget_sessionUserName this) != 0:i64))) and (jt (jm_equals_1__hO__xBasicUserRole (FileAuthenticationTag__uget_role this) (deref l_mustBeOfRole))))))
                    return (jm_booleanValue_0 1:i64)
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            return (jm_booleanValue_0 0:i64)
        return (jm_booleanValue_0 0:i64)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "isAuthenticationSessionValid()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_processIfNewLogin_0 i64 -> i64
fn FileAuthenticationTag__m_processIfNewLogin_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Starting for User: ") (FileAuthenticationTag__uget_userName this)) (jr_str " Attempt: ")) (jr_strOf (jm_getAttempts_0 (FileAuthenticationTag__uget_weblisketSession this)))) this (jr_str "processIfNewLogin()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((FileAuthenticationTag__uget_userName this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_userName this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64)))))) and (jt (jb ((FileAuthenticationTag__uget_password this) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_password this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64))))))
            local l_login : i64 = 0:i64
            local l_installerInfo : i64 = (InstallerInfo__new_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isValid_2__hSS (deref l_installerInfo) (FileAuthenticationTag__uget_userName this) (FileAuthenticationTag__uget_password this)))
                l_login = (GLOBALS2__sget_LOGINSUCCESS)
                _;
            else
                l_login = (GLOBALS2__sget_LOGINFAILED)
                _;
            if (jt (jb ((jm_compareTo_1__hS (deref l_login) (GLOBALS2__sget_LOGINSUCCESS)) == 0:i64)))
                (jm_setAttempts_1__hO__xInteger (FileAuthenticationTag__uget_weblisketSession this) (Integer__new_1 0:i64))
                if ((deref jexc) != 0:i64)
                    break;
                return (jm_booleanValue_0 1:i64)
            (jm_nextAttempt_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return (jm_booleanValue_0 0:i64)
        (jm_nextAttempt_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 0:i64)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "processIfNewLogin()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_processInvalidation_0 i64 -> i64
fn FileAuthenticationTag__m_processInvalidation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (FileAuthenticationTag__uget_timeout this)))
            (jm_invalidateSession_0 this)
            if ((deref jexc) != 0:i64)
                break;
            return (jm_booleanValue_0 1:i64)
        (jm_setTimeout_1__hS (FileAuthenticationTag__uget_weblisketSession this) (jgetf_TRUE_STRING (BooleanFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 0:i64)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FileAuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (FileAuthenticationTag__uget_commonStrings this)) this (jr_str "isSetToInvalidate()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileAuthenticationTag__m_doStartTag_0 i64 -> i64
fn FileAuthenticationTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (FileAuthenticationTag__uset_request this (jm_getRequest_0 (FileAuthenticationTag__uget_pageContext this)))
        if ((deref jexc) != 0:i64)
            break;
        (FileAuthenticationTag__uset_weblisketSession this (BasicWeblisketSession__new_1 (FileAuthenticationTag__uget_pageContext this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_getFormData_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Started") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((FileAuthenticationTag__uget_command this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_CHANGEPASSWORD)) == 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Change Password") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jnot (jm_changePassword_0 this)))
                    (jm_print_1__hS (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_str "Password Change Attempt Failed.<p>"))
                    if ((deref jexc) != 0:i64)
                        break;
                    return (FileAuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                else
                    (jm_print_1__hS (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_str "Password Changed Successfully.<p>"))
                    if ((deref jexc) != 0:i64)
                        break;
                    return (FileAuthenticationTag__uget_SKIP_BODY this)
            else
                if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (WeblisketSessionData__sget_INVALIDATESESSION)) == 0:i64)))
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "INVALIDATESESSION") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    return (jm_invalidateSession_0 this)
                else
                    if (jt (jm_isSessionOld_0 this))
                        if (jt (jm_processInvalidation_0 this))
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Processing Invalidation") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            (jm_print_1__hS (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_str "Please login again.<p>"))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                return (TagSupport__sget_SKIP_BODY)
                            else
                                return (TagSupport__sget_EVAL_BODY_INCLUDE)
                        else
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Preparing session for invalidation") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                return (TagSupport__sget_SKIP_BODY)
                            else
                                return (TagSupport__sget_EVAL_BODY_INCLUDE)
                    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((FileAuthenticationTag__uget_userName this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_userName this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64)))))) and (jt (jb ((jt (jb ((FileAuthenticationTag__uget_password this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_password this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))))) and (jt (jb ((FileAuthenticationTag__uget_roles this) != 0:i64)))))) and (jt (jm_isAuthenticationSessionValid_0 this)))))
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Authenticated session is valid") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                            return (TagSupport__sget_EVAL_BODY_INCLUDE)
                        else
                            return (TagSupport__sget_SKIP_BODY)
                    if (jt (jb ((jt (jb ((jt (jb ((FileAuthenticationTag__uget_userName this) != 0:i64))) and (jt (jb ((FileAuthenticationTag__uget_password this) != 0:i64)))))) and (jt (jm_processIfNewLogin_0 this)))))
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Processing new login.") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jm_isRoleValid_0 this))
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Role is valid - Processing new login") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            (jm_print_1 (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_strOf (FileAuthenticationTag__u_validRole_0 this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                return (FileAuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                            else
                                return (FileAuthenticationTag__uget_SKIP_BODY this)
                        else
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Role is not valid - Processing new login") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            (jm_print_1 (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_strOf (FileAuthenticationTag__u_invalidRole_0 this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                return (FileAuthenticationTag__uget_SKIP_BODY this)
                            else
                                return (FileAuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                    else
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jr_str "Invalid Login") this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((FileAuthenticationTag__uget_userName this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_userName this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64)))))) and (jt (jb ((FileAuthenticationTag__uget_password this) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_password this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) != 0:i64))))))
                            (jm_print_1__hS (jm_getOut_0 (FileAuthenticationTag__uget_pageContext this)) (jr_str "Sorry your username and/or password is invalid.<p>"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                        local l_stringBuffer : i64 = (StringMaker__new_0)
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Major authentication error - userName: "))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (FileAuthenticationTag__uget_userName this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Password: "))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (FileAuthenticationTag__uget_password this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Command: "))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_stringBuffer) (FileAuthenticationTag__uget_command this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_putF_3__hSOS (FileAuthenticationTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (FileAuthenticationTag__uget_tagStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if (jt (jb ((jm_compareTo_1__hS (FileAuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                        return (TagSupport__sget_SKIP_BODY)
                    else
                        return (TagSupport__sget_EVAL_BODY_INCLUDE)
        return (FileAuthenticationTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (FileAuthenticationTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (FileAuthenticationTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (FileAuthenticationTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (FileAuthenticationTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jclass AuthenticationRequestHelper extends TagHelper
# jfield AuthenticationRequestHelper logUtil abeClientInformation weblisketSession request
global AuthenticationRequestHelper__sinit = 0:i64
# jsig AuthenticationRequestHelper__clinit -> i64
fn AuthenticationRequestHelper__clinit ()
    returning i64
    if ((deref AuthenticationRequestHelper__sinit) != 0:i64)
        return 0:i64
    AuthenticationRequestHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig AuthenticationRequestHelper__initFields i64 -> i64
fn AuthenticationRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (AuthenticationRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationRequestHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationRequestHelper__init_2 i64 i64 i64 -> i64
fn AuthenticationRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationRequestHelper__initFields this)
    (AuthenticationRequestHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationRequestHelper__new_2 i64 i64 -> i64
fn AuthenticationRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (AuthenticationRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationRequestHelper) (deref jsize_AuthenticationRequestHelper))
    (AuthenticationRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationRequestHelper__init_b_2 i64 i64 i64 -> i64
fn AuthenticationRequestHelper__init_b_2 (this p_hashMap p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_hashMap : i64 = p_hashMap
    local l_httpServletRequest : i64 = p_httpServletRequest
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationRequestHelper__initFields this)
    (AuthenticationRequestHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationRequestHelper__uset_request this (deref l_httpServletRequest))
    return 0:i64
# jsig AuthenticationRequestHelper__new_b_2 i64 i64 -> i64
fn AuthenticationRequestHelper__new_b_2 (p_hashMap p_httpServletRequest)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    (AuthenticationRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationRequestHelper) (deref jsize_AuthenticationRequestHelper))
    (AuthenticationRequestHelper__init_b_2 (deref this) p_hashMap p_httpServletRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationRequestHelper__m_generateNewPassword_0 i64 -> i64
fn AuthenticationRequestHelper__m_generateNewPassword_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((AuthenticationRequestHelper__uget_weblisketSession this) != 0:i64))) and (jt (jb ((jm_getId_0 (AuthenticationRequestHelper__uget_weblisketSession this)) != 0:i64))))))
        local l_startIndex : i64 = (jm_length_0 (jm_getId_0 (AuthenticationRequestHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_startIndex) >= 8:i64)))
            return (jm_substring_1__hI (jm_getId_0 (AuthenticationRequestHelper__uget_weblisketSession this)) (ji ((deref l_startIndex) - 8:i64)))
        else
            (jthrow (Exception__new_1 (jr_str "Error Generating New Password")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jthrow (Exception__new_1 (jr_str "No Session Available For Generating New Password")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AuthenticationRequestHelper__m_newPassword_0 i64 -> i64
fn AuthenticationRequestHelper__m_newPassword_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_userName : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_email : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (UserData__sget_MAINEMAIL))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_concat (jr_str "Generating New Password For: ") (deref l_userName)) this (jr_str "newPassword()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_userInterface : i64 = (jm_getUser_1__hS (deref l_userEntityInterface) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getMainEmail_0 (deref l_userInterface)) (deref l_email)) != 0:i64)))
            if (jt (jb ((jt (jb ((jm_getSecondaryEmail_0 (deref l_userInterface)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getSecondaryEmail_0 (deref l_userInterface)) (deref l_email)) != 0:i64))))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_str "Requested Email Is Not In User Profile") this (jr_str "newPassword()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return 0:i64
            _;
        local l_newPassword : i64 = (jm_generateNewPassword_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPassword_1__hS (deref l_userInterface) (deref l_newPassword))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPasswordHashMap : i64 = (jm_toPasswordHashMap_0 (deref l_userInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_2__hSO__xString_HashMap (UserEntityFactory__s_getInstance_0) (deref l_userName) (deref l_newPasswordHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_0 (NewPasswordEmail__new_3 (AuthenticationRequestHelper__uget_abeClientInformation this) (deref l_userInterface) (deref l_newPassword)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_concat (jr_str "Generated New Password For: ") (deref l_userName)) this (jr_str "newPassword()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationRequestHelper__uget_commonStrings this)) this (jr_str "newPassword()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationRequestHelper__m_changePassword_0 i64 -> i64
fn AuthenticationRequestHelper__m_changePassword_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_userName : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_passwordString : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPassword : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLENEWPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        local l_newReenteredPassword : i64 = (jm_getParameter_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_concat (jr_str "Changing Password For User: ") (deref l_userName)) this (jr_str "changePassword()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_password : i64 = (Password__new_1 (deref l_newPassword))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (deref l_password)))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_str "New Password Is Not Valid") this (jr_str "changePassword()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (deref l_newPassword) (deref l_newReenteredPassword)) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_str "New Password Fields Do Not Match") this (jr_str "changePassword()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_sessionPassword : i64 = (jm_getPassword_0 (AuthenticationRequestHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_userInterface : i64 = (jm_getUser_1__hS (deref l_userEntityInterface) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        local l_login : i64 = (jm_login_2__hSS (deref l_userEntityInterface) (deref l_userName) (deref l_passwordString))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_login) (GLOBALS2__sget_LOGINSUCCESS)) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_str "Authentication Successful") this (jr_str "changePassword()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_newPasswordHashMap : i64 = (jm_toHashMap_1__hN (deref l_password) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_update_2__hSO__xString_HashMap (UserEntityFactory__s_getInstance_0) (deref l_userName) (deref l_newPasswordHashMap))
            if ((deref jexc) != 0:i64)
                break;
            (jm_process_0 (NewPasswordEmail__new_3 (AuthenticationRequestHelper__uget_abeClientInformation this) (deref l_userInterface) (deref l_newPassword)))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_str "Authentication Failed") this (jr_str "changePassword()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationRequestHelper__uget_logUtil this) (jr_str "Authentication Failed") this (jr_str "changePassword()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationRequestHelper__m_isRoleValid_3__pSSO__xString_String_BasicArrayList i64 i64 i64 i64 -> i64
fn AuthenticationRequestHelper__m_isRoleValid_3__pSSO__xString_String_BasicArrayList (this p_userName p_password p_roles)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    let p_roles = (jI p_roles)
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    local l_roles : i64 = p_roles
    loop ()
        local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_userInterface : i64 = (jm_getUser_1__hS (deref l_userEntityInterface) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getRole_0 (deref l_userInterface)) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Role is null: ") (jr_strOf (jm_getRole_0 (deref l_userInterface)))) (jr_str " Valid Roles: ")) (jm_toString_0 (deref l_roles))) this (jr_str "isRoleValid()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_basicUserRoleArray : i64 = (jm_toArray_0 (deref l_roles))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_basicUserRoleArray))
        local l_index : i64 = 0:i64
        local jfirst_N76490 : bool = true
        loop ()
            if (not (deref jfirst_N76490))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76490 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_nextRole : i64 = (jr_aget (deref l_basicUserRoleArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_equals_1__hO__xBasicUserRole (jm_getBasicUserRole_0 (jm_getRole_0 (deref l_userInterface))) (deref l_nextRole)))
                (jm_validateSession_1__hO__xWeblisketSessionInterface (deref l_userInterface) (AuthenticationRequestHelper__uget_weblisketSession this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeAttribute_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeAttribute_1__hS (AuthenticationRequestHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEPASSWORD))
                if ((deref jexc) != 0:i64)
                    break;
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Role is not valid: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getRole_0 (deref l_userInterface))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Valid Roles: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_roles)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AuthenticationRequestHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "isRoleValid()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AuthenticationRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationRequestHelper__uget_commonStrings this)) this (jr_str "isRoleValid()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


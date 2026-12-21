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
# jclass AuthenticationTag extends CustomTagSupport
# jfield AuthenticationTag logUtil command userName password newPassword roles propertiesHashMap
global AuthenticationTag__sinit = 0:i64
# jsig AuthenticationTag__clinit -> i64
fn AuthenticationTag__clinit ()
    returning i64
    if ((deref AuthenticationTag__sinit) != 0:i64)
        return 0:i64
    AuthenticationTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig AuthenticationTag__initFields i64 -> i64
fn AuthenticationTag__initFields (this)
    returning i64
    let this = (jI this)
    (AuthenticationTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__init_0 i64 -> i64
fn AuthenticationTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationTag__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationTag__uset_userName this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (AuthenticationTag__uset_password this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    return 0:i64
# jsig AuthenticationTag__new_0 -> i64
fn AuthenticationTag__new_0 ()
    returning i64
    (AuthenticationTag__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationTag) (deref jsize_AuthenticationTag))
    (AuthenticationTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationTag__m_setCommand_1__pS i64 i64 -> i64
fn AuthenticationTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (AuthenticationTag__uset_command this (deref l_command))
    return 0:i64
# jsig AuthenticationTag__m_setUserName_1__pS i64 i64 -> i64
fn AuthenticationTag__m_setUserName_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (AuthenticationTag__uset_userName this (deref l_userName))
    return 0:i64
# jsig AuthenticationTag__m_setPassword_1__pS i64 i64 -> i64
fn AuthenticationTag__m_setPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (AuthenticationTag__uset_password this (deref l_value))
    return 0:i64
# jsig AuthenticationTag__m_setNewPassword_1__pS i64 i64 -> i64
fn AuthenticationTag__m_setNewPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (AuthenticationTag__uset_newPassword this (deref l_value))
    return 0:i64
# jsig AuthenticationTag__m_setRoles_1__pO__xBasicArrayList i64 i64 -> i64
fn AuthenticationTag__m_setRoles_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AuthenticationTag__uset_roles this (deref l_values))
    return 0:i64
# jsig AuthenticationTag__m_changePassword_0 i64 -> i64
fn AuthenticationTag__m_changePassword_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationRequestHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "changePassword") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "changePassword()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_newPassword_0 i64 -> i64
fn AuthenticationTag__m_newPassword_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationRequestHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "newPassword") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "newPassword()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_invalidateSession_0 i64 -> i64
fn AuthenticationTag__m_invalidateSession_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "invalidateSession") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_resultInteger : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_intValue_0 (deref l_resultInteger))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "invalidateSession()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (TagSupport__sget_SKIP_BODY)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_isSessionOld_0 i64 -> i64
fn AuthenticationTag__m_isSessionOld_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "isSessionOld") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_resultBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_resultBoolean))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "isSessionOld()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_isRoleValid_0 i64 -> i64
fn AuthenticationTag__m_isRoleValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationRequestHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodParams : i64 = (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 (jr_classNameOf (AuthenticationTag__uget_userName this))) (jr_aput ja1 1:i64 (jr_classNameOf (AuthenticationTag__uget_password this))) (jr_aput ja1 2:i64 (jr_classNameOf (AuthenticationTag__uget_roles this))) ja1)
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSA__xString_ClassA (deref l_addressHelperClass) (jr_str "isRoleValid") (deref l_methodParams))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodArgs : i64 = (do (let ja2 = (jr_newArray 3:i64)) (jr_aput ja2 0:i64 (AuthenticationTag__uget_userName this)) (jr_aput ja2 1:i64 (AuthenticationTag__uget_password this)) (jr_aput ja2 2:i64 (AuthenticationTag__uget_roles this)) ja2)
        local l_resultBoolean : i64 = (jm_invoke_2__hOA__xAny_AnyA (deref l_method) (deref l_anyType) (deref l_methodArgs))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_resultBoolean))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "isRoleValid()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_validRole_0 i64 -> i64
fn AuthenticationTag__m_validRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "validRole") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to set valid role")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "validRole()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_invalidRole_0 i64 -> i64
fn AuthenticationTag__m_invalidRole_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "invalidRole") 0:i64)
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
            local l_error : i64 = (jr_str "Failed to set role invalid")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "invalidRole()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_isAuthenticationSessionValid_0 i64 -> i64
fn AuthenticationTag__m_isAuthenticationSessionValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodParams : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jr_classNameOf (AuthenticationTag__uget_roles this))) ja1)
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSA__xString_ClassA (deref l_addressHelperClass) (jr_str "isAuthenticationSessionValid") (deref l_methodParams))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodArgs : i64 = (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (AuthenticationTag__uget_roles this)) ja2)
        local l_resultBoolean : i64 = (jm_invoke_2__hOA__xAny_AnyA (deref l_method) (deref l_anyType) (deref l_methodArgs))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_resultBoolean))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "isAuthenticationSessionValid()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_processIfNewLogin_0 i64 -> i64
fn AuthenticationTag__m_processIfNewLogin_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_helperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodParams : i64 = (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (jr_classNameOf (AuthenticationTag__uget_userName this))) (jr_aput ja1 1:i64 (jr_classNameOf (AuthenticationTag__uget_password this))) ja1)
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSA__xString_ClassA (deref l_helperClass) (jr_str "processIfNewLogin") (deref l_methodParams))
        if ((deref jexc) != 0:i64)
            break;
        local l_methodArgs : i64 = (do (let ja2 = (jr_newArray 2:i64)) (jr_aput ja2 0:i64 (AuthenticationTag__uget_userName this)) (jr_aput ja2 1:i64 (AuthenticationTag__uget_password this)) ja2)
        local l_resultBoolean : i64 = (jm_invoke_2__hOA__xAny_AnyA (deref l_method) (deref l_anyType) (deref l_methodArgs))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_resultBoolean))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "processIfNewLogin()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_processInvalidation_0 i64 -> i64
fn AuthenticationTag__m_processInvalidation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (AuthenticationHelperFactory__new_0) (AuthenticationTag__uget_propertiesHashMap this) (AuthenticationTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "processInvalidation") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_resultBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_resultBoolean))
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
                (jm_put_4__hSOSU (AuthenticationTag__uget_logUtil this) (jgetf_EXCEPTION (AuthenticationTag__uget_commonStrings this)) this (jr_str "isSetToInvalidate()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationTag__m_doStartTag_0 i64 -> i64
fn AuthenticationTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            local l_request : i64 = (jm_getRequest_0 (AuthenticationTag__uget_pageContext this))
            if ((deref jexc) != 0:i64)
                break;
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Request URI: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getRequestURI_0 (deref l_request)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((AuthenticationTag__uget_command this) != 0:i64)))
            (AuthenticationTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_NEWPASSWORD)) == 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "New Password") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jnot (jm_newPassword_0 this)))
                    (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "New Password Request Failed.<p/>"))
                    if ((deref jexc) != 0:i64)
                        break;
                    return (AuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                else
                    (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "New Password Was Sent.<p/>"))
                    if ((deref jexc) != 0:i64)
                        break;
                    return (AuthenticationTag__uget_SKIP_BODY this)
            else
                if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_CHANGEPASSWORD)) == 0:i64)))
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Change Password") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if (jt (jnot (jm_changePassword_0 this)))
                        (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "Password Change Attempt Failed.<p/>"))
                        if ((deref jexc) != 0:i64)
                            break;
                        return (AuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                    else
                        (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "Password Changed Successfully.<p/>"))
                        if ((deref jexc) != 0:i64)
                            break;
                        return (AuthenticationTag__uget_SKIP_BODY this)
                else
                    if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (WeblisketSessionData__sget_INVALIDATESESSION)) == 0:i64)))
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "INVALIDATESESSION") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        return (jm_invalidateSession_0 this)
                    else
                        if (jt (jm_isSessionOld_0 this))
                            if (jt (jm_processInvalidation_0 this))
                                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                    (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Processing Invalidation") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "Please login again.<p>"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                    return (TagSupport__sget_SKIP_BODY)
                                else
                                    return (TagSupport__sget_EVAL_BODY_INCLUDE)
                            else
                                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                    (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Preparing session for invalidation") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                    return (TagSupport__sget_SKIP_BODY)
                                else
                                    return (TagSupport__sget_EVAL_BODY_INCLUDE)
                        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((AuthenticationTag__uget_userName this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_userName this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64)))))) and (jt (jb ((jt (jb ((AuthenticationTag__uget_password this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_password this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))))) and (jt (jb ((AuthenticationTag__uget_roles this) != 0:i64)))))) and (jt (jm_isAuthenticationSessionValid_0 this)))))
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Authenticated session is valid") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                return (TagSupport__sget_EVAL_BODY_INCLUDE)
                            else
                                return (TagSupport__sget_SKIP_BODY)
                        if (jt (jb ((jt (jb ((jt (jb ((AuthenticationTag__uget_userName this) != 0:i64))) and (jt (jb ((AuthenticationTag__uget_password this) != 0:i64)))))) and (jt (jm_processIfNewLogin_0 this)))))
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Processing new login.") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            if (jt (jm_isRoleValid_0 this))
                                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                    (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Role is valid - Processing new login") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                (jm_print_1 (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_strOf (AuthenticationTag__u_validRole_0 this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                    return (AuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                                else
                                    return (AuthenticationTag__uget_SKIP_BODY this)
                            else
                                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                    (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Role is not valid - Processing new login") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                (jm_print_1 (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_strOf (AuthenticationTag__u_invalidRole_0 this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                                    return (AuthenticationTag__uget_SKIP_BODY this)
                                else
                                    return (AuthenticationTag__uget_EVAL_BODY_INCLUDE this)
                        else
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jr_str "Invalid Login") this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((AuthenticationTag__uget_userName this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_userName this) (jgetf_EMPTY_STRING (deref l_stringUtil))) != 0:i64)))))) and (jt (jb ((AuthenticationTag__uget_password this) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_password this) (jgetf_EMPTY_STRING (deref l_stringUtil))) != 0:i64))))))
                                (jm_print_1__hS (jm_getOut_0 (AuthenticationTag__uget_pageContext this)) (jr_str "Sorry your username and/or password is invalid.<p/>"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (AuthenticationTag__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Major authentication error - userName: ")) (AuthenticationTag__uget_userName this)) (jr_str " Password: ")) (AuthenticationTag__uget_password this)) (jr_str " Command: ")) (AuthenticationTag__uget_command this))) this (jgetf_DO_START_TAG (AuthenticationTag__uget_tagStrings this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        if (jt (jb ((jm_compareTo_1__hS (AuthenticationTag__uget_command this) (GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED)) == 0:i64)))
                            return (TagSupport__sget_SKIP_BODY)
                        else
                            return (TagSupport__sget_EVAL_BODY_INCLUDE)
        return (AuthenticationTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (AuthenticationTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AuthenticationTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (AuthenticationTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (AuthenticationTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


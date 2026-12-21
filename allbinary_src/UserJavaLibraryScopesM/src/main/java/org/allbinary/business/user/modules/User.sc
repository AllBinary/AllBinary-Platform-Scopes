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
# jpackage org.allbinary.business.user.modules
# jclass User extends Object implements UserInterface
# jfield User logUtil userName prefixName firstName lastName middleName suffixName company positionAtCompany mainEmail secondaryEmail homePhone cellPhone workPhone otherContact electronicDevice fax role encryption secret password enable permissions userConfigurationInterface
global User__sinit = 0:i64
# jsig User__clinit -> i64
fn User__clinit ()
    returning i64
    if ((deref User__sinit) != 0:i64)
        return 0:i64
    User__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig User__initFields i64 -> i64
fn User__initFields (this)
    returning i64
    let this = (jI this)
    (User__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__init_0 i64 -> i64
fn User__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__initFields this)
    (User__uset_userConfigurationInterface this (UserConfigurationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_password this (Password__new_1 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__new_0 -> i64
fn User__new_0 ()
    returning i64
    (User__clinit)
    local this : i64 = (jnew (deref jcid_User) (deref jsize_User))
    (User__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig User__init_1 i64 i64 -> i64
fn User__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__initFields this)
    (jm_getFormData_1__hU this (jm_toHashMap_0 (RequestParams__new_1 (deref l_request))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_userConfigurationInterface this (UserConfigurationInterfaceFactory__s_getInstance_1__hO (jm_getRole_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__new_1 i64 -> i64
fn User__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (User__clinit)
    local this : i64 = (jnew (deref jcid_User) (deref jsize_User))
    (User__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig User__init_b_1 i64 i64 -> i64
fn User__init_b_1 (this p_userHashMap)
    returning i64
    let this = (jI this)
    let p_userHashMap = (jI p_userHashMap)
    local l_userHashMap : i64 = p_userHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_userHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_userConfigurationInterface this (UserConfigurationInterfaceFactory__s_getInstance_1__hO (jm_getRole_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__new_b_1 i64 -> i64
fn User__new_b_1 (p_userHashMap)
    returning i64
    let p_userHashMap = (jI p_userHashMap)
    (User__clinit)
    local this : i64 = (jnew (deref jcid_User) (deref jsize_User))
    (User__init_b_1 (deref this) p_userHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig User__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn User__m_getFormData_1__pO__xHashMap (this p_userHashMap)
    returning i64
    let this = (jI this)
    let p_userHashMap = (jI p_userHashMap)
    local l_userHashMap : i64 = p_userHashMap
    (User__uset_userName this (jm_get_0 (UserName__new_1 (deref l_userHashMap))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_passwordString : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_PASSWORD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (User__uget_userName this))) and (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_passwordString))))))
        (User__uset_userName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (WeblisketSessionData__sget_REMOVABLEUSERNAME))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_passwordString = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (WeblisketSessionData__sget_REMOVABLEPASSWORD)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_encryption : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (jgetf_ENCRYPTION (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_secret : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_SECRET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_password this (Password__new_1 (deref l_passwordString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_prefixName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_PREFIXNAME))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_firstName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_FIRSTNAME))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_lastName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_LASTNAME))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_middleName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_MIDDLENAME))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_suffixName this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_SUFFIXNAME))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_company this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_COMPANY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_positionAtCompany this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_POSITIONATCOMPANY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_mainEmail this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_MAINEMAIL))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_secondaryEmail this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_SECONDARYEMAIL))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_homePhone this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_HOMEPHONE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_cellPhone this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_CELLPHONE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_workPhone this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_WORKPHONE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_otherContact this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_OTHERCONTACT))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_electronicDevice this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_ELECTRONICDEVICE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_fax this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_FAX))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_role this (UserRoleB__s_getRole_1__hO__xString (jm_get_1__hS (deref l_userHashMap) (jm_toString_0 (UserRoleData__sget_NAME)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (User__uset_permissions this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (UserData__sget_PERMISSIONS))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (User__uget_permissions this)))) and (jt (jb ((jm_compareTo_1__hS (User__uget_permissions this) (jgetf_NAME (StoreFrontData__s_getInstance_0))) == 0:i64))))))
        (User__uset_permissions this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((User__uget_permissions this) == 0:i64)))
            (User__uset_permissions this (jr_str "No Permissions"))
            _;
        _;
    (User__uset_enable this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_userHashMap) (jgetf_ENABLE (EntryData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_isValid_0 i64 -> i64
fn User__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_1__hS (UserName__s_getInstance_0) (User__uget_userName this)))))
            l_valid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (User__uget_password this)))))
            l_valid = 0:i64
            _;
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_firstName this) 1:i64 (UserData__sget_MAXLEN))))
            l_valid = 0:i64
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_lastName this) 1:i64 (UserData__sget_MAXLEN))))
            l_valid = 0:i64
            _;
        if (jt (jb ((jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_mainEmail this) 1:i64 (UserData__sget_MAXLEN)))) or (jt (jb ((jm_indexOf_1__hS (User__uget_mainEmail this) (jr_str "@")) == -1:i64))))))
            l_valid = 0:i64
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (User__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_validationInfo_0 i64 -> i64
fn User__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (UserName__s_getValidationInfo_1__hS (User__uget_userName this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getValidationInfo_0 (User__uget_password this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_firstName this) 1:i64 (UserData__sget_MAXLEN))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid First Name.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_lastName this) 1:i64 (UserData__sget_MAXLEN))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid Last Name.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (User__uget_mainEmail this) 1:i64 (UserData__sget_MAXLEN)))) or (jt (jb ((jm_indexOf_1__hS (User__uget_mainEmail this) (jr_str "@")) == -1:i64))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid email address.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (User__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_setUserName_1__pS i64 i64 -> i64
fn User__m_setUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_userName this (deref l_value))
    return 0:i64
# jsig User__m_setPrefixName_1__pS i64 i64 -> i64
fn User__m_setPrefixName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_prefixName this (deref l_value))
    return 0:i64
# jsig User__m_setFirstName_1__pS i64 i64 -> i64
fn User__m_setFirstName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_firstName this (deref l_value))
    return 0:i64
# jsig User__m_setLastName_1__pS i64 i64 -> i64
fn User__m_setLastName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_lastName this (deref l_value))
    return 0:i64
# jsig User__m_setMiddleName_1__pS i64 i64 -> i64
fn User__m_setMiddleName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_middleName this (deref l_value))
    return 0:i64
# jsig User__m_setSuffixName_1__pS i64 i64 -> i64
fn User__m_setSuffixName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_suffixName this (deref l_value))
    return 0:i64
# jsig User__m_setCompany_1__pS i64 i64 -> i64
fn User__m_setCompany_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_company this (deref l_value))
    return 0:i64
# jsig User__m_setPositionAtCompany_1__pS i64 i64 -> i64
fn User__m_setPositionAtCompany_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_positionAtCompany this (deref l_value))
    return 0:i64
# jsig User__m_setMainEmail_1__pS i64 i64 -> i64
fn User__m_setMainEmail_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_mainEmail this (deref l_value))
    return 0:i64
# jsig User__m_setSecondaryEmail_1__pS i64 i64 -> i64
fn User__m_setSecondaryEmail_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_secondaryEmail this (deref l_value))
    return 0:i64
# jsig User__m_setHomePhone_1__pS i64 i64 -> i64
fn User__m_setHomePhone_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_homePhone this (deref l_value))
    return 0:i64
# jsig User__m_setCellPhone_1__pS i64 i64 -> i64
fn User__m_setCellPhone_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_cellPhone this (deref l_value))
    return 0:i64
# jsig User__m_setWorkPhone_1__pS i64 i64 -> i64
fn User__m_setWorkPhone_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_workPhone this (deref l_value))
    return 0:i64
# jsig User__m_setOtherContact_1__pS i64 i64 -> i64
fn User__m_setOtherContact_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_otherContact this (deref l_value))
    return 0:i64
# jsig User__m_setElectronicContact_1__pS i64 i64 -> i64
fn User__m_setElectronicContact_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_electronicDevice this (deref l_value))
    return 0:i64
# jsig User__m_setFax_1__pS i64 i64 -> i64
fn User__m_setFax_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_fax this (deref l_value))
    return 0:i64
# jsig User__m_setRole_1__pO__xUserRole i64 i64 -> i64
fn User__m_setRole_1__pO__xUserRole (this p_role)
    returning i64
    let this = (jI this)
    let p_role = (jI p_role)
    local l_role : i64 = p_role
    (User__uset_role this (deref l_role))
    return 0:i64
# jsig User__m_setPermissions_1__pS i64 i64 -> i64
fn User__m_setPermissions_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_permissions this (deref l_value))
    return 0:i64
# jsig User__m_setEncryption_1__pS i64 i64 -> i64
fn User__m_setEncryption_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_encryption this (deref l_value))
    return 0:i64
# jsig User__m_setSecret_1__pS i64 i64 -> i64
fn User__m_setSecret_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (User__uset_secret this (deref l_value))
    return 0:i64
# jsig User__m_setPassword_1__pS i64 i64 -> i64
fn User__m_setPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_set_1__hS (User__uget_password this) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_enable_0 i64 -> i64
fn User__m_enable_0 (this)
    returning i64
    let this = (jI this)
    (jm_setEnable_1__hS this (jr_str "Yes"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_disable_0 i64 -> i64
fn User__m_disable_0 (this)
    returning i64
    let this = (jI this)
    (jm_setEnable_1__hS this (jr_str "No"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_setEnable_1__pS i64 i64 -> i64
fn User__m_setEnable_1__pS (this p_enable)
    returning i64
    let this = (jI this)
    let p_enable = (jI p_enable)
    local l_enable : i64 = p_enable
    (User__uset_enable this (deref l_enable))
    return 0:i64
# jsig User__m_getUserName_0 i64 -> i64
fn User__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_userName this)
# jsig User__m_getPrefixName_0 i64 -> i64
fn User__m_getPrefixName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_prefixName this)
# jsig User__m_getFirstName_0 i64 -> i64
fn User__m_getFirstName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_firstName this)
# jsig User__m_getLastName_0 i64 -> i64
fn User__m_getLastName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_lastName this)
# jsig User__m_getMiddleName_0 i64 -> i64
fn User__m_getMiddleName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_middleName this)
# jsig User__m_getSuffixName_0 i64 -> i64
fn User__m_getSuffixName_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_suffixName this)
# jsig User__m_getCompany_0 i64 -> i64
fn User__m_getCompany_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_company this)
# jsig User__m_getPositionAtCompany_0 i64 -> i64
fn User__m_getPositionAtCompany_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_positionAtCompany this)
# jsig User__m_getMainEmail_0 i64 -> i64
fn User__m_getMainEmail_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_mainEmail this)
# jsig User__m_getSecondaryEmail_0 i64 -> i64
fn User__m_getSecondaryEmail_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_secondaryEmail this)
# jsig User__m_getHomePhone_0 i64 -> i64
fn User__m_getHomePhone_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_homePhone this)
# jsig User__m_getCellPhone_0 i64 -> i64
fn User__m_getCellPhone_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_cellPhone this)
# jsig User__m_getWorkPhone_0 i64 -> i64
fn User__m_getWorkPhone_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_workPhone this)
# jsig User__m_getOtherContact_0 i64 -> i64
fn User__m_getOtherContact_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_otherContact this)
# jsig User__m_getElectronicContact_0 i64 -> i64
fn User__m_getElectronicContact_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_electronicDevice this)
# jsig User__m_getFax_0 i64 -> i64
fn User__m_getFax_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_fax this)
# jsig User__m_getRole_0 i64 -> i64
fn User__m_getRole_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_role this)
# jsig User__m_getPermissions_0 i64 -> i64
fn User__m_getPermissions_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_permissions this)
# jsig User__m_getEncryption_0 i64 -> i64
fn User__m_getEncryption_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_encryption this)
# jsig User__m_getSecret_0 i64 -> i64
fn User__m_getSecret_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_secret this)
# jsig User__m_getPassword_0 i64 -> i64
fn User__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_0 (User__uget_password this))
# jsig User__m_toVector_0 i64 -> i64
fn User__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_prefixName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_firstName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_lastName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_middleName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_suffixName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_company this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_positionAtCompany this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_mainEmail this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_secondaryEmail this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_homePhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_cellPhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_workPhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_otherContact this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_electronicDevice this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_fax this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (jm_toString_0 (jm_getRole_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userConfigurationDomDocumentMapping : i64 = (UserConfigurationDomDocumentMapping__new_1 (jm_getUserConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (jm_toDomDocumentString_0 (deref l_userConfigurationDomDocumentMapping)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_permissions this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAllList_1__hU (deref l_values) (jm_toVector_1__hS (User__uget_password this) (User__uget_secret this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (User__uget_enable this))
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
# jsig User__m_toHashMap_0 i64 -> i64
fn User__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_USERNAME) (User__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_PREFIXNAME) (User__uget_prefixName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_FIRSTNAME) (User__uget_firstName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_LASTNAME) (User__uget_lastName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_MIDDLENAME) (User__uget_middleName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_SUFFIXNAME) (User__uget_suffixName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_COMPANY) (User__uget_company this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_POSITIONATCOMPANY) (User__uget_positionAtCompany this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_MAINEMAIL) (User__uget_mainEmail this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_SECONDARYEMAIL) (User__uget_secondaryEmail this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_HOMEPHONE) (User__uget_homePhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_CELLPHONE) (User__uget_cellPhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_WORKPHONE) (User__uget_workPhone this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_OTHERCONTACT) (User__uget_otherContact this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_ELECTRONICDEVICE) (User__uget_electronicDevice this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_FAX) (User__uget_fax this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getRole_0 this) != 0:i64)))
        (jm_put_2__hSS (deref l_values) (jm_toString_0 (UserRoleData__sget_NAME)) (jm_toString_0 (jm_getRole_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_userConfigurationDomDocumentMapping : i64 = (UserConfigurationDomDocumentMapping__new_1 (jm_getUserConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_CONFIGURATION) (jm_toDomDocumentString_0 (deref l_userConfigurationDomDocumentMapping)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_PERMISSIONS) (User__uget_permissions this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putAll_1__hU (deref l_values) (jm_toHashMap_1__hS (User__uget_password this) (User__uget_secret this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ENABLE (EntryData__s_getInstance_0)) (User__uget_enable this))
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
# jsig User__m_toPasswordHashMap_0 i64 -> i64
fn User__m_toPasswordHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toHashMap_1__hS (User__uget_password this) (User__uget_secret this))
# jsig User__m_validateSession_1__pO__xWeblisketSessionInterface i64 i64 -> i64
fn User__m_validateSession_1__pO__xWeblisketSessionInterface (this p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_weblisketSession : i64 = p_weblisketSession
    (jm_setAuthenticated_0 (deref l_weblisketSession))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRole_1__hO (deref l_weblisketSession) (jm_getRole_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hO (deref l_weblisketSession) (jm_getUserName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig User__m_updateSession_1__pO__xWeblisketSessionInterface i64 i64 -> i64
fn User__m_updateSession_1__pO__xWeblisketSessionInterface (this p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_weblisketSession : i64 = p_weblisketSession
    return 0:i64
# jsig User__m_isSessionValid_0 i64 -> i64
fn User__m_isSessionValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig User__m_getKey_0 i64 -> i64
fn User__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_userName this)
# jsig User__m_toValidationInfoDoc_0 i64 -> i64
fn User__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig User__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn User__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig User__m_getUserConfigurationInterface_0 i64 -> i64
fn User__m_getUserConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (User__uget_userConfigurationInterface this)
# jsig User__m_setUserConfigurationInterface_1__pO__xUserConfigurationInterface i64 i64 -> i64
fn User__m_setUserConfigurationInterface_1__pO__xUserConfigurationInterface (this p_userConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userConfigurationInterface = (jI p_userConfigurationInterface)
    local l_userConfigurationInterface : i64 = p_userConfigurationInterface
    (User__uset_userConfigurationInterface this (deref l_userConfigurationInterface))
    return 0:i64


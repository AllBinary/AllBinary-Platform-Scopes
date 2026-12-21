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
# jpackage org.allbinary.business.user.address
# jclass StreetAddress extends Object
# jfield StreetAddress logUtil id name street city state code country isDefault
global StreetAddress__sinit = 0:i64
# jsig StreetAddress__clinit -> i64
fn StreetAddress__clinit ()
    returning i64
    if ((deref StreetAddress__sinit) != 0:i64)
        return 0:i64
    StreetAddress__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StreetAddress__initFields i64 -> i64
fn StreetAddress__initFields (this)
    returning i64
    let this = (jI this)
    (StreetAddress__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_isDefault this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__init_0 i64 -> i64
fn StreetAddress__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    return 0:i64
# jsig StreetAddress__new_0 -> i64
fn StreetAddress__new_0 ()
    returning i64
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__init_1 i64 i64 -> i64
fn StreetAddress__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    local l_nameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_name this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_nameNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_streetNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_STREET) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_street this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_streetNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cityNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_CITY) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_city this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_cityNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stateNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_STATE) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_state this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_stateNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_codeNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_CODE) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_code this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_codeNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_countryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (StreetAddressData__sget_COUNTRY) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_country this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_countryNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__new_1 i64 -> i64
fn StreetAddress__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__init_b_1 i64 i64 -> i64
fn StreetAddress__init_b_1 (this p_streetAddress)
    returning i64
    let this = (jI this)
    let p_streetAddress = (jI p_streetAddress)
    local l_streetAddress : i64 = p_streetAddress
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    (StreetAddress__uset_id this (jm_getId_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_name this (jm_getName_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_street this (jm_getStreet_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_city this (jm_getCity_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_state this (jm_getState_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_code this (jm_getCode_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_country this (jm_getCountry_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_isDefault this (jm_isDefault_0 (deref l_streetAddress)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__new_b_1 i64 -> i64
fn StreetAddress__new_b_1 (p_streetAddress)
    returning i64
    let p_streetAddress = (jI p_streetAddress)
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_b_1 (deref this) p_streetAddress)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__init_c_1 i64 i64 -> i64
fn StreetAddress__init_c_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    (jm_setId_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStreet_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_STREET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCity_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_CITY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setState_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_STATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCode_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_CODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCountry_1__hU this (jm_getParameter_1__hS (deref l_request) (StreetAddressData__sget_COUNTRY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__new_c_1 i64 -> i64
fn StreetAddress__new_c_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_c_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn StreetAddress__init_6 (this p_name p_street p_city p_state p_code p_country)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_street = (jI p_street)
    let p_city = (jI p_city)
    let p_state = (jI p_state)
    let p_code = (jI p_code)
    let p_country = (jI p_country)
    local l_name : i64 = p_name
    local l_street : i64 = p_street
    local l_city : i64 = p_city
    local l_state : i64 = p_state
    local l_code : i64 = p_code
    local l_country : i64 = p_country
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    (StreetAddress__uset_name this (deref l_name))
    (StreetAddress__uset_street this (deref l_street))
    (StreetAddress__uset_city this (deref l_city))
    (StreetAddress__uset_state this (deref l_state))
    (StreetAddress__uset_code this (deref l_code))
    (StreetAddress__uset_country this (deref l_country))
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn StreetAddress__new_6 (p_name p_street p_city p_state p_code p_country)
    returning i64
    let p_name = (jI p_name)
    let p_street = (jI p_street)
    let p_city = (jI p_city)
    let p_state = (jI p_state)
    let p_code = (jI p_code)
    let p_country = (jI p_country)
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_6 (deref this) p_name p_street p_city p_state p_code p_country)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__init_d_1 i64 i64 -> i64
fn StreetAddress__init_d_1 (this p_address)
    returning i64
    let this = (jI this)
    let p_address = (jI p_address)
    local l_address : i64 = p_address
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__initFields this)
    (StreetAddress__uset_id this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_name this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_street this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_STREET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_city this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_CITY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_state this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_STATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_code this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_CODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddress__uset_country this (jm_get_1__hS (deref l_address) (StreetAddressData__sget_COUNTRY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_def : i64 = (jm_get_1__hS (deref l_address) (StreetAddressData__sget_DEFAULT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_def) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_def) (StreetAddressData__sget_DEFAULT)) == 0:i64))))))
        (StreetAddress__uset_isDefault this 1:i64)
        _;
    else
        (StreetAddress__uset_isDefault this 0:i64)
        _;
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__new_d_1 i64 -> i64
fn StreetAddress__new_d_1 (p_address)
    returning i64
    let p_address = (jI p_address)
    (StreetAddress__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddress) (deref jsize_StreetAddress))
    (StreetAddress__init_d_1 (deref this) p_address)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddress__m_log_0 i64 -> i64
fn StreetAddress__m_log_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StreetAddress__uget_logUtil this) (jr_concat (jr_str "Created Address: \x0A") (jr_strOf (jm_toHashMap_0 this))) this (jr_str "log"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StreetAddress__m_setId_1__pS i64 i64 -> i64
fn StreetAddress__m_setId_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (StreetAddress__uset_id this (deref l_id))
    return 0:i64
# jsig StreetAddress__m_setName_1__pS i64 i64 -> i64
fn StreetAddress__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (StreetAddress__uset_name this (deref l_name))
    return 0:i64
# jsig StreetAddress__m_setStreet_1__pS i64 i64 -> i64
fn StreetAddress__m_setStreet_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StreetAddress__uset_street this (deref l_value))
    return 0:i64
# jsig StreetAddress__m_setCity_1__pS i64 i64 -> i64
fn StreetAddress__m_setCity_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StreetAddress__uset_city this (deref l_value))
    return 0:i64
# jsig StreetAddress__m_setState_1__pS i64 i64 -> i64
fn StreetAddress__m_setState_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StreetAddress__uset_state this (deref l_value))
    return 0:i64
# jsig StreetAddress__m_setCode_1__pS i64 i64 -> i64
fn StreetAddress__m_setCode_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StreetAddress__uset_code this (deref l_value))
    return 0:i64
# jsig StreetAddress__m_setCountry_1__pS i64 i64 -> i64
fn StreetAddress__m_setCountry_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StreetAddress__uset_country this (deref l_value))
    return 0:i64
# jsig StreetAddress__m_getName_0 i64 -> i64
fn StreetAddress__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_name this)
# jsig StreetAddress__m_getStreet_0 i64 -> i64
fn StreetAddress__m_getStreet_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_street this)
# jsig StreetAddress__m_getCity_0 i64 -> i64
fn StreetAddress__m_getCity_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_city this)
# jsig StreetAddress__m_getState_0 i64 -> i64
fn StreetAddress__m_getState_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_state this)
# jsig StreetAddress__m_getCode_0 i64 -> i64
fn StreetAddress__m_getCode_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_code this)
# jsig StreetAddress__m_getCountry_0 i64 -> i64
fn StreetAddress__m_getCountry_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_country this)
# jsig StreetAddress__m_getId_0 i64 -> i64
fn StreetAddress__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_id this)
# jsig StreetAddress__m_isDefault_0 i64 -> i64
fn StreetAddress__m_isDefault_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddress__uget_isDefault this)
# jsig StreetAddress__m_isEmpty_0 i64 -> i64
fn StreetAddress__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getName_0 this) == 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getName_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) and (jt (jb ((jm_getStreet_0 this) == 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getStreet_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) and (jt (jb ((jm_getCity_0 this) == 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCity_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) and (jt (jb ((jm_getState_0 this) == 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getState_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) and (jt (jb ((jm_getCode_0 this) == 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCode_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) and (jt (jb ((jm_getCountry_0 this) == 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCountry_0 this) (deref l_EMPTY_STRING)) == 0:i64))))))
        return 1:i64
    return 0:i64
# jsig StreetAddress__m_isValid_0 i64 -> i64
fn StreetAddress__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getName_0 this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getName_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_getStreet_0 this) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getStreet_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_getCity_0 this) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCity_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_getState_0 this) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getState_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_getCode_0 this) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCode_0 this) (deref l_EMPTY_STRING)) == 0:i64)))))) or (jt (jb ((jm_getCountry_0 this) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCountry_0 this) (deref l_EMPTY_STRING)) == 0:i64))))))
        return 0:i64
    return 1:i64
# jsig StreetAddress__m_validationInfo_0 i64 -> i64
fn StreetAddress__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Address Failed To Validate - All fields must contain data.<br></br>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_getName_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid name"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hOII (deref l_stringValidationUtil) (jm_getStreet_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid street"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hOII (deref l_stringValidationUtil) (jm_getCity_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid city"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hOII (deref l_stringValidationUtil) (jm_getState_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid state"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hOII (deref l_stringValidationUtil) (jm_getCode_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid zipcode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hOII (deref l_stringValidationUtil) (jm_getCountry_0 this) (StreetAddressData__sget_MIN) (StreetAddressData__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Please enter a valid country"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br></br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig StreetAddress__m_toValidationInfoDoc_0 i64 -> i64
fn StreetAddress__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StreetAddress__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn StreetAddress__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (StreetAddressData__sget_FORM))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO (deref l_node) (jm_toXmlNode_1__hO__xDocument this (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (StreetAddress__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "toValidationInfoNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddress__m_toHashMap_0 i64 -> i64
fn StreetAddress__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_ID) (StreetAddress__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_NAME) (StreetAddress__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_STREET) (StreetAddress__uget_street this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_CITY) (StreetAddress__uget_city this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_STATE) (StreetAddress__uget_state this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_CODE) (StreetAddress__uget_code this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (StreetAddressData__sget_COUNTRY) (StreetAddress__uget_country this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig StreetAddress__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StreetAddress__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (StreetAddressData__sget_ADDRESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N79255 : bool = true
    loop ()
        if (not (deref jfirst_N79255))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N79255 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (deref l_name)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


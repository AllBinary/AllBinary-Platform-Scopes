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
# jpackage org.allbinary.business.context.modules.storefront
# jclass StoreFront extends Object implements StoreFrontInterface
# jfield StoreFront logUtil commonStrings directory stringUtil abPathUtil name basketName homeHostName homeHostNamePath hostName hostNamePath testHomeHostName testHomeHostNamePath testHostName testHostNamePath imagePath staticPath categoryPath inventoryControl contextConfigurationInterface subStores tagLocation packageLocation ftp ftpPath ftpUserName ftpPassword testFtp testFtpPath testFtpUserName testFtpPassword timeCreated lastModified MINCHAR MINSTORENAMELENGTH MAXCHAR EMPTY_STRING ONE_EMPTY_STRING_ARRAY
global StoreFront__sinit = 0:i64
global StoreFront__sv_RESOURCES = 0:i64
# jsig StoreFront__sget_RESOURCES -> i64
fn StoreFront__sget_RESOURCES ()
    returning i64
    (StoreFront__clinit)
    return (deref StoreFront__sv_RESOURCES)
# jsig StoreFront__sset_RESOURCES i64 -> i64
fn StoreFront__sset_RESOURCES (v)
    returning i64
    let v = (jI v)
    (StoreFront__clinit)
    StoreFront__sv_RESOURCES = v
    return v
# jsig StoreFront__clinit -> i64
fn StoreFront__clinit ()
    returning i64
    if ((deref StoreFront__sinit) != 0:i64)
        return 0:i64
    StoreFront__sinit = 1:i64
    (Object__clinit)
    StoreFront__sv_RESOURCES = (jr_concat (jr_str " Resources") (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    return 0:i64
# jsig StoreFront__initFields i64 -> i64
fn StoreFront__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFront__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_abPathUtil this (AbPathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_name this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_basketName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_homeHostName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_homeHostNamePath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_hostName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_hostNamePath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHomeHostName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHomeHostNamePath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHostName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHostNamePath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_imagePath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_staticPath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_categoryPath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_inventoryControl this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_subStores this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_tagLocation this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_packageLocation this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftp this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpPath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpUserName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpPassword this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtp this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpPath this (jgetf_NO_ABPATH (StoreFront__uget_abPathUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpUserName this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpPassword this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_timeCreated this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_lastModified this (jgetf_EMPTY_STRING (StoreFront__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_MINCHAR this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_MINSTORENAMELENGTH this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_MAXCHAR this 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ONE_EMPTY_STRING_ARRAY this (jgetf_ONE_EMPTY_STRING_ARRAY (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__init_0 i64 -> i64
fn StoreFront__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__initFields this)
    (StoreFront__uset_contextConfigurationInterface this (ContextConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__new_0 -> i64
fn StoreFront__new_0 ()
    returning i64
    (StoreFront__clinit)
    local this : i64 = (jnew (deref jcid_StoreFront) (deref jsize_StoreFront))
    (StoreFront__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFront__init_1 i64 i64 -> i64
fn StoreFront__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__initFields this)
    (jm_getFormData_1__hU this (jm_toHashMap_0 (RequestParams__new_1 (deref l_request))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreFront__uget_logUtil this) (jr_str "TWB- needs update for adding and updating context configuration - currently defaults to admin context config") this (jr_str "StoreFront"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setContextConfigurationInterface_1__hU this (jm_getInstance_1__hS (ContextConfigurationInterfaceFactory__s_getInstance_0) (jr_str "Admin")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__new_1 i64 -> i64
fn StoreFront__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (StoreFront__clinit)
    local this : i64 = (jnew (deref jcid_StoreFront) (deref jsize_StoreFront))
    (StoreFront__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFront__init_b_1 i64 i64 -> i64
fn StoreFront__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_domDocumentString : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_CONFIGURATION (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_domDocumentString) == 0:i64)))
        local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_domDocumentString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setContextConfigurationInterface_1__hU this (jm_getInstance_1__hO__xDocument (ContextConfigurationInterfaceFactory__s_getInstance_0) (deref l_document)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StoreFront__new_b_1 i64 -> i64
fn StoreFront__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (StoreFront__clinit)
    local this : i64 = (jnew (deref jcid_StoreFront) (deref jsize_StoreFront))
    (StoreFront__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFront__m_isColumn_1__pS i64 i64 -> i64
fn StoreFront__m_isColumn_1__pS (this p_columnName)
    returning i64
    let this = (jI this)
    let p_columnName = (jI p_columnName)
    local l_columnName : i64 = p_columnName
    if (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_columnName) (jgetf_NAME (StoreFrontData__s_getInstance_0))) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_columnName) (UserData__sget_MAINEMAIL)) == 0:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig StoreFront__m_createPath_2__pSO__xString_HashMap i64 i64 i64 -> i64
fn StoreFront__m_createPath_2__pSO__xString_HashMap (this p_key p_hashMap)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_hashMap = (jI p_hashMap)
    local l_key : i64 = p_key
    local l_hashMap : i64 = p_hashMap
    return (AbPath__new_2 (jm_create_3__hSSO__xString_String_HashMap this (StoreFront__uget_EMPTY_STRING this) (deref l_key) (deref l_hashMap)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig StoreFront__m_createPath_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn StoreFront__m_createPath_3__pSSO__xString_String_HashMap (this p_append p_key p_hashMap)
    returning i64
    let this = (jI this)
    let p_append = (jI p_append)
    let p_key = (jI p_key)
    let p_hashMap = (jI p_hashMap)
    local l_append : i64 = p_append
    local l_key : i64 = p_key
    local l_hashMap : i64 = p_hashMap
    return (AbPath__new_2 (jm_create_3__hSSO__xString_String_HashMap this (deref l_append) (deref l_key) (deref l_hashMap)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig StoreFront__m_get_2__pSO__xString_HashMap i64 i64 i64 -> i64
fn StoreFront__m_get_2__pSO__xString_HashMap (this p_key p_hashMap)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_hashMap = (jI p_hashMap)
    local l_key : i64 = p_key
    local l_hashMap : i64 = p_hashMap
    return (jm_create_3__hSSO__xString_String_HashMap this (StoreFront__uget_EMPTY_STRING this) (deref l_key) (deref l_hashMap))
# jsig StoreFront__m_create_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn StoreFront__m_create_3__pSSO__xString_String_HashMap (this p_append p_key p_hashMap)
    returning i64
    let this = (jI this)
    let p_append = (jI p_append)
    let p_key = (jI p_key)
    let p_hashMap = (jI p_hashMap)
    local l_append : i64 = p_append
    local l_key : i64 = p_key
    local l_hashMap : i64 = p_hashMap
    local l_path : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_path)))
        return (StoreFront__uget_EMPTY_STRING this)
    else
        if (jt (jm_isColumn_1__hS this (deref l_path)))
            return (jr_concat (jr_strOf (jm_get_1__hS (deref l_hashMap) (deref l_path))) (deref l_append))
        else
            return (deref l_path)
# jsig StoreFront__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn StoreFront__m_getFormData_1__pO__xHashMap (this p_storeHashMap)
    returning i64
    let this = (jI this)
    let p_storeHashMap = (jI p_storeHashMap)
    local l_storeHashMap : i64 = p_storeHashMap
    local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_name this (jm_get_1__hS (deref l_storeHashMap) (jgetf_NAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_basketName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_NAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_homeHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOMEHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_homeHostNamePath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_HOMEHOSTNAMEPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_hostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_hostNamePath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_HOSTNAMEPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHomeHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOMEHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHomeHostNamePath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_TESTHOMEHOSTNAMEPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testHostNamePath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_TESTHOSTNAMEPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_imagePath this (jm_createPath_3__hSSO__xString_String_HashMap this (StoreFront__sget_RESOURCES) (jgetf_IMAGEPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_staticPath this (jm_createPath_3__hSSO__xString_String_HashMap this (jr_concat (jr_str " Products") (jgetf_SEPARATOR (AbPathData__s_getInstance_0))) (jgetf_STATICPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_categoryPath this (jm_createPath_3__hSSO__xString_String_HashMap this (StoreFront__sget_RESOURCES) (jgetf_CATEGORYPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_inventoryControl this (jm_get_1__hS (deref l_storeHashMap) (jgetf_INVENTORYCONTROL (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_subStores this (jm_get_1__hS (deref l_storeHashMap) (jgetf_SUBSTORES (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_tagLocation this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TAGLOCATION (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_packageLocation this (jm_get_1__hS (deref l_storeHashMap) (jgetf_PACKAGELOCATION (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftp this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTP (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpPath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_FTPPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpUserName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTPUSERNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_ftpPassword this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTPPASSWORD (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtp this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTP (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpPath this (jm_createPath_2__hSO__xString_HashMap this (jgetf_TESTFTPPATH (deref l_storeFrontData)) (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpUserName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTPUSERNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_testFtpPassword this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTPPASSWORD (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_timeCreated this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFront__uset_lastModified this (jm_get_1__hS (deref l_storeHashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_isNameValid_0 i64 -> i64
fn StoreFront__m_isNameValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (StoreFront__uget_name this) (StoreFront__uget_MINSTORENAMELENGTH this) (StoreFront__uget_MAXCHAR this))))
        return 0:i64
    else
        local l_isEscapedCharactersContained : i64 = 0:i64
        local l_storeNameEscaped : i64 = (StringEscapeUtils__s_escapeHtml3_1__hS (StoreFront__uget_name this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (StoreFront__uget_name this) (deref l_storeNameEscaped)) != 0:i64)))
            l_isEscapedCharactersContained = 1:i64
            _;
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_isSpacesContained : i64 = 0:i64
        if (jt (jm_containsSpaces_1__hS (deref l_stringValidationUtil) (StoreFront__uget_name this)))
            l_isSpacesContained = 1:i64
            _;
        if (jt (jb ((jt (deref l_isSpacesContained)) or (jt (deref l_isEscapedCharactersContained)))))
            local l_hashMap : i64 = (SpecialCharacterUtil__s_getHashMap_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_2__hAA (deref l_hashMap) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (jgetf_SPACE (CommonSeps__s_getInstance_0))) ja1) (StoreFront__uget_ONE_EMPTY_STRING_ARRAY this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (StoreFront__uset_name this (jm_all_1__hS (Replace__new_1 (deref l_hashMap)) (StoreFront__uget_name this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 1:i64
# jsig StoreFront__m_isValid_0 i64 -> i64
fn StoreFront__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_valid : i64 = 1:i64
    l_valid = (jm_isNameValid_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_basketName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_homeHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_homeHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_hostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_hostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testHomeHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testHomeHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_imagePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_staticPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_categoryPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_inventoryControl this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_subStores this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_tagLocation this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_packageLocation this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftp this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_ftpPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftpUserName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftpPassword this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtp this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testFtpPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtpUserName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtpPassword this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        l_valid = 0:i64
        _;
    if (jt (jb ((jm_booleanValue_0 (deref l_valid)) == 1:i64)))
        return 1:i64
    else
        return 0:i64
# jsig StoreFront__m_nameValidationInfo_0 i64 -> i64
fn StoreFront__m_nameValidationInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_name this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name is invalid. Must be < "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    return (StoreFront__uget_EMPTY_STRING this)
# jsig StoreFront__m_validationInfo_0 i64 -> i64
fn StoreFront__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_nameValidationInfo_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_basketName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Basket name is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_homeHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Home host name is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_homeHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Home host name path is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_hostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Host name is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_hostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Host name path is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (StoreFront__uget_MAXCHAR this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testHomeHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test home host name is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testHomeHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test home host name path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testHostName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test host name is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testHostNamePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test host name path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_imagePath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Image path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_staticPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Static path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_categoryPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Category path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_inventoryControl this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Inventory control is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_subStores this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Sub stores is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_tagLocation this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Tag location is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_packageLocation this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Package location is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftp this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Ftp is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_ftpPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Ftp path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftpUserName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Ftp username is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_ftpPassword this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Ftp password is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtp this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test ftp is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (jm_toString_0 (StoreFront__uget_testFtpPath this)) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test ftp Path is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtpUserName this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test ftp username is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (StoreFront__uget_testFtpPassword this) (StoreFront__uget_MINCHAR this) (StoreFront__uget_MAXCHAR this))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Test ftp password is invalid. Must be < ") (jr_strOfLong (StoreFront__uget_MAXCHAR this))) (jr_str " and > 0 characters.<br>")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFront__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_getTestHtmlPath_0 i64 -> i64
fn StoreFront__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    return (jladd (URLGLOBALS__s_getTestHtmlPath_0) (jm_getCurrentHostNamePath_0 this))
# jsig StoreFront__m_getCurrentHostName_0 i64 -> i64
fn StoreFront__m_getCurrentHostName_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = (StoreFront__uget_EMPTY_STRING this)
    if (jt (URLGLOBALS__s_isTestingMode_0))
        l_location = (jm_getTestHostName_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_location = (jm_getHostName_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_location)
# jsig StoreFront__m_getCurrentHostNamePath_0 i64 -> i64
fn StoreFront__m_getCurrentHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = (StoreFront__uget_EMPTY_STRING this)
    if (jt (URLGLOBALS__s_isTestingMode_0))
        l_location = (jm_getTestHostNamePath_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_location = (jm_getHostNamePath_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_location)
# jsig StoreFront__m_getCurrentHomeHostName_0 i64 -> i64
fn StoreFront__m_getCurrentHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = (StoreFront__uget_EMPTY_STRING this)
    if (jt (URLGLOBALS__s_isTestingMode_0))
        l_location = (jm_getTestHomeHostName_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_location = (jm_getHomeHostName_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_location)
# jsig StoreFront__m_getCurrentHomeHostNamePath_0 i64 -> i64
fn StoreFront__m_getCurrentHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = (StoreFront__uget_EMPTY_STRING this)
    if (jt (URLGLOBALS__s_isTestingMode_0))
        l_location = (jm_getTestHomeHostNamePath_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_location = (jm_getHomeHostNamePath_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_location)
# jsig StoreFront__m_getName_0 i64 -> i64
fn StoreFront__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_name this)
# jsig StoreFront__m_getBasketName_0 i64 -> i64
fn StoreFront__m_getBasketName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_basketName this)
# jsig StoreFront__m_getHomeHostName_0 i64 -> i64
fn StoreFront__m_getHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_homeHostName this)
# jsig StoreFront__m_getHomeHostNamePath_0 i64 -> i64
fn StoreFront__m_getHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_homeHostNamePath this))
# jsig StoreFront__m_getHostName_0 i64 -> i64
fn StoreFront__m_getHostName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_hostName this)
# jsig StoreFront__m_getHostNamePath_0 i64 -> i64
fn StoreFront__m_getHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_hostNamePath this))
# jsig StoreFront__m_getTestHomeHostName_0 i64 -> i64
fn StoreFront__m_getTestHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_testHomeHostName this)
# jsig StoreFront__m_getTestHomeHostNamePath_0 i64 -> i64
fn StoreFront__m_getTestHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_testHomeHostNamePath this))
# jsig StoreFront__m_getTestHostName_0 i64 -> i64
fn StoreFront__m_getTestHostName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_testHostName this)
# jsig StoreFront__m_getTestHostNamePath_0 i64 -> i64
fn StoreFront__m_getTestHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_testHostNamePath this))
# jsig StoreFront__m_getStaticPath_0 i64 -> i64
fn StoreFront__m_getStaticPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_staticPath this))
# jsig StoreFront__m_getCategoryPath_0 i64 -> i64
fn StoreFront__m_getCategoryPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_categoryPath this))
# jsig StoreFront__m_getInventoryControl_0 i64 -> i64
fn StoreFront__m_getInventoryControl_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_inventoryControl this)
# jsig StoreFront__m_getSubStores_0 i64 -> i64
fn StoreFront__m_getSubStores_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_SEMICOLON (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_subStoreVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (StoreFront__uget_subStores this) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_subStoreVector)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_getTagLocation_0 i64 -> i64
fn StoreFront__m_getTagLocation_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_tagLocation this)
# jsig StoreFront__m_getPackageLocation_0 i64 -> i64
fn StoreFront__m_getPackageLocation_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_packageLocation this)
# jsig StoreFront__m_getFtp_0 i64 -> i64
fn StoreFront__m_getFtp_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_ftp this)
# jsig StoreFront__m_getFtpUserName_0 i64 -> i64
fn StoreFront__m_getFtpUserName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_ftpUserName this)
# jsig StoreFront__m_getFtpPassword_0 i64 -> i64
fn StoreFront__m_getFtpPassword_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_ftpPassword this)
# jsig StoreFront__m_getTestFtp_0 i64 -> i64
fn StoreFront__m_getTestFtp_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_testFtp this)
# jsig StoreFront__m_getTestFtpUserName_0 i64 -> i64
fn StoreFront__m_getTestFtpUserName_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_testFtpUserName this)
# jsig StoreFront__m_getTestFtpPassword_0 i64 -> i64
fn StoreFront__m_getTestFtpPassword_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_testFtpPassword this)
# jsig StoreFront__m_getFtpPath_0 i64 -> i64
fn StoreFront__m_getFtpPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_ftpPath this))
# jsig StoreFront__m_getTestFtpPath_0 i64 -> i64
fn StoreFront__m_getTestFtpPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (StoreFront__uget_testFtpPath this))
# jsig StoreFront__m_getTimeCreated_0 i64 -> i64
fn StoreFront__m_getTimeCreated_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_timeCreated this)
# jsig StoreFront__m_getLastModified_0 i64 -> i64
fn StoreFront__m_getLastModified_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_lastModified this)
# jsig StoreFront__m_setName_1__pS i64 i64 -> i64
fn StoreFront__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_name this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setBasketName_1__pS i64 i64 -> i64
fn StoreFront__m_setBasketName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_basketName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setHomeHostName_1__pS i64 i64 -> i64
fn StoreFront__m_setHomeHostName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_homeHostName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setHomeHostNamePath_1__pS i64 i64 -> i64
fn StoreFront__m_setHomeHostNamePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_homeHostNamePath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setHostName_1__pS i64 i64 -> i64
fn StoreFront__m_setHostName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_hostName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setHostNamePath_1__pS i64 i64 -> i64
fn StoreFront__m_setHostNamePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_hostNamePath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setTestHomeHostName_1__pS i64 i64 -> i64
fn StoreFront__m_setTestHomeHostName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testHomeHostName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTestHomeHostNamePath_1__pS i64 i64 -> i64
fn StoreFront__m_setTestHomeHostNamePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testHomeHostNamePath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setTestHostName_1__pS i64 i64 -> i64
fn StoreFront__m_setTestHostName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testHostName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTestHostNamePath_1__pS i64 i64 -> i64
fn StoreFront__m_setTestHostNamePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testHostNamePath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setImagePath_1__pS i64 i64 -> i64
fn StoreFront__m_setImagePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_imagePath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setStaticPath_1__pS i64 i64 -> i64
fn StoreFront__m_setStaticPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_staticPath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setCategoryPath_1__pS i64 i64 -> i64
fn StoreFront__m_setCategoryPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_categoryPath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setSubStores_1__pS i64 i64 -> i64
fn StoreFront__m_setSubStores_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_subStores this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTagLocation_1__pS i64 i64 -> i64
fn StoreFront__m_setTagLocation_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_tagLocation this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setPackageLocation_1__pS i64 i64 -> i64
fn StoreFront__m_setPackageLocation_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_packageLocation this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setInventoryControl_1__pS i64 i64 -> i64
fn StoreFront__m_setInventoryControl_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_inventoryControl this (deref l_value))
    return 0:i64
# jsig StoreFront__m_getPackageLocation_1__pS i64 i64 -> i64
fn StoreFront__m_getPackageLocation_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_packageLocation this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setFtp_1__pS i64 i64 -> i64
fn StoreFront__m_setFtp_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_ftp this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setFtpUserName_1__pS i64 i64 -> i64
fn StoreFront__m_setFtpUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_ftpUserName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setFtpPassword_1__pS i64 i64 -> i64
fn StoreFront__m_setFtpPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_ftpPassword this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTestFtp_1__pS i64 i64 -> i64
fn StoreFront__m_setTestFtp_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testFtp this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTestFtpUserName_1__pS i64 i64 -> i64
fn StoreFront__m_setTestFtpUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testFtpUserName this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTestFtpPassword_1__pS i64 i64 -> i64
fn StoreFront__m_setTestFtpPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testFtpPassword this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setTimeCreated_1__pS i64 i64 -> i64
fn StoreFront__m_setTimeCreated_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_timeCreated this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setLastModified_1__pS i64 i64 -> i64
fn StoreFront__m_setLastModified_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_lastModified this (deref l_value))
    return 0:i64
# jsig StoreFront__m_setFtpPath_1__pS i64 i64 -> i64
fn StoreFront__m_setFtpPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_ftpPath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_setTestFtpPath_1__pS i64 i64 -> i64
fn StoreFront__m_setTestFtpPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (StoreFront__uset_testFtpPath this (AbPath__new_2 (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_createDirectories_0 i64 -> i64
fn StoreFront__m_createDirectories_0 (this)
    returning i64
    let this = (jI this)
    local l_storeAbPath : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (jr_strOf (jm_getCurrentHomeHostNamePath_0 this))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_create_1__hO__xAbPath (StoreFront__uget_directory this) (deref l_storeAbPath))))
        return 0:i64
    if (jt (jnot (jm_create_1__hO__xAbPath (StoreFront__uget_directory this) (AbPath__new_2 (jladd (deref l_storeAbPath) (jm_getCategoryPath_0 this)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))))
        return 0:i64
    if (jt (jnot (jm_create_1__hO__xAbPath (StoreFront__uget_directory this) (AbPath__new_2 (jladd (deref l_storeAbPath) (jm_getStaticPath_0 this)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))))
        return 0:i64
    return 1:i64
# jsig StoreFront__m_install_2__pII i64 i64 i64 -> i64
fn StoreFront__m_install_2__pII (this p_current p_total)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    loop ()
        if (jt (jnot (jm_createDirectories_0 this)))
            (jthrow (Exception__new_1 (jr_str "Unable to create store directories")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewPath : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_viewPath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INSTALLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fromDirectoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_viewPath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "special"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fromSpecialDirectoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_viewPath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_toDirectoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_current) == 0:i64)))
            if (jt (jnot (jm_create_1__hO__xAbPath (StoreFront__uget_directory this) (deref l_toDirectoryAbPath))))
                (jthrow (Exception__new_1 (jr_concat (jr_str "Unable to create store view directory: ") (jm_toString_0 (deref l_toDirectoryAbPath)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_viewTotal : i64 = (jidiv (ji ((deref l_total) * 85:i64)) 100:i64)
        local l_installTotal : i64 = (jidiv (ji ((deref l_total) * 93:i64)) 100:i64)
        if (jt (jb ((deref l_current) < (deref l_viewTotal))))
            local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_fromSpecialDirectoryAbPath))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isDirectory_0 (deref l_file)))
                local l_halfViewTotal : i64 = (jidiv (deref l_viewTotal) 2:i64)
                if (jt (jb ((deref l_current) < (deref l_halfViewTotal))))
                    (jm_installViews_4__hOOII__xAbPath_AbPath_int_int this (deref l_fromSpecialDirectoryAbPath) (deref l_toDirectoryAbPath) (deref l_current) (deref l_halfViewTotal))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((deref l_current) < (deref l_viewTotal))))
                        (jm_installViews_4__hOOII__xAbPath_AbPath_int_int this (deref l_fromDirectoryAbPath) (deref l_toDirectoryAbPath) (ji ((deref l_current) - (deref l_halfViewTotal))) (ji ((deref l_viewTotal) - (deref l_halfViewTotal))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            else
                (jm_installViews_4__hOOII__xAbPath_AbPath_int_int this (deref l_fromDirectoryAbPath) (deref l_toDirectoryAbPath) (deref l_current) (deref l_viewTotal))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jb ((deref l_current) < (deref l_installTotal))))
                (jm_installResources_3__hOII__xAbPath_int_int this (deref l_fromDirectoryAbPath) (ji ((deref l_current) - (deref l_viewTotal))) (ji ((deref l_installTotal) - (deref l_viewTotal))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_installMedia_3__hOII__xAbPath_int_int this (deref l_fromDirectoryAbPath) (ji ((deref l_current) - (deref l_installTotal))) (ji ((deref l_total) - (deref l_installTotal))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFront__uget_logUtil this) (jgetf_EXCEPTION (StoreFront__uget_commonStrings this)) this (jr_str "install()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_installViews_4__pOOII__xAbPath_AbPath_int_int i64 i64 i64 i64 i64 -> i64
fn StoreFront__m_installViews_4__pOOII__xAbPath_AbPath_int_int (this p_fromDirectoryAbPath p_toDirectoryAbPath p_current p_total)
    returning i64
    let this = (jI this)
    let p_fromDirectoryAbPath = (jI p_fromDirectoryAbPath)
    let p_toDirectoryAbPath = (jI p_toDirectoryAbPath)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_fromDirectoryAbPath : i64 = p_fromDirectoryAbPath
    local l_toDirectoryAbPath : i64 = p_toDirectoryAbPath
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    (jm_copyDirectoryPortion_6__hOOZZII__xAbPath_AbPath_boolean_boolean_int_int (FileUtil__s_getInstance_0) (deref l_fromDirectoryAbPath) (deref l_toDirectoryAbPath) 1:i64 0:i64 (deref l_current) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_installResources_3__pOII__xAbPath_int_int i64 i64 i64 i64 -> i64
fn StoreFront__m_installResources_3__pOII__xAbPath_int_int (this p_fromDirectoryAbPath p_current p_total)
    returning i64
    let this = (jI this)
    let p_fromDirectoryAbPath = (jI p_fromDirectoryAbPath)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_fromDirectoryAbPath : i64 = p_fromDirectoryAbPath
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromDirectoryAbPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Resources"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_installCategoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getCurrentHomeHostNamePath_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getCategoryPath_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_categoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copyDirectoryPortion_6__hOOZZII__xAbPath_AbPath_boolean_boolean_int_int (FileUtil__s_getInstance_0) (deref l_installCategoryAbPath) (deref l_categoryAbPath) 1:i64 0:i64 (deref l_current) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_installMedia_3__pOII__xAbPath_int_int i64 i64 i64 i64 -> i64
fn StoreFront__m_installMedia_3__pOII__xAbPath_int_int (this p_fromDirectoryAbPath p_current p_total)
    returning i64
    let this = (jI this)
    let p_fromDirectoryAbPath = (jI p_fromDirectoryAbPath)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_fromDirectoryAbPath : i64 = p_fromDirectoryAbPath
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromDirectoryAbPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TEMPLATEPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "images"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewStoreImagesDirectoryAbPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeAbPath : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (jr_strOf (jm_getCurrentHomeHostNamePath_0 this))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copyDirectoryPortion_6__hOOZZII__xAbPath_AbPath_boolean_boolean_int_int (FileUtil__s_getInstance_0) (deref l_viewStoreImagesDirectoryAbPath) (deref l_storeAbPath) 1:i64 0:i64 (deref l_current) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFront__m_toVector_0 i64 -> i64
fn StoreFront__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_dataVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_homeHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_homeHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_hostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_hostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_testHomeHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_testHomeHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_testHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_testHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_imagePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_staticPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_categoryPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_inventoryControl this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contextConfigurationDomDocumentMapping : i64 = (ContextConfigurationDomDocumentMapping__new_1 (jm_getContextConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toDomDocumentString_0 (deref l_contextConfigurationDomDocumentMapping)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_subStores this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_tagLocation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_packageLocation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_ftp this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_ftpPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_ftpUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_ftpPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_testFtp this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (jm_toString_0 (StoreFront__uget_testFtpPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_testFtpUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (StoreFront__uget_testFtpPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_dataVector) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_dataVector)
# jsig StoreFront__m_toHashMap_0 i64 -> i64
fn StoreFront__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_NAME (deref l_storeFrontData)) (StoreFront__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_HOMEHOSTNAME (deref l_storeFrontData)) (StoreFront__uget_homeHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_HOMEHOSTNAMEPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_homeHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_HOSTNAME (deref l_storeFrontData)) (StoreFront__uget_hostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_HOSTNAMEPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_hostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTHOMEHOSTNAME (deref l_storeFrontData)) (StoreFront__uget_testHomeHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTHOMEHOSTNAMEPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_testHomeHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTHOSTNAME (deref l_storeFrontData)) (StoreFront__uget_testHostName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTHOSTNAMEPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_testHostNamePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_IMAGEPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_imagePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_STATICPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_staticPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_CATEGORYPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_categoryPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_INVENTORYCONTROL (deref l_storeFrontData)) (StoreFront__uget_inventoryControl this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contextConfigurationDomDocumentMapping : i64 = (ContextConfigurationDomDocumentMapping__new_1 (jm_getContextConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_CONFIGURATION (deref l_storeFrontData)) (jm_toDomDocumentString_0 (deref l_contextConfigurationDomDocumentMapping)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_SUBSTORES (deref l_storeFrontData)) (StoreFront__uget_subStores this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TAGLOCATION (deref l_storeFrontData)) (StoreFront__uget_tagLocation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_PACKAGELOCATION (deref l_storeFrontData)) (StoreFront__uget_packageLocation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_FTP (deref l_storeFrontData)) (StoreFront__uget_ftp this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_FTPPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_ftpPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_FTPUSERNAME (deref l_storeFrontData)) (StoreFront__uget_ftpUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_FTPPASSWORD (deref l_storeFrontData)) (StoreFront__uget_ftpPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTFTP (deref l_storeFrontData)) (StoreFront__uget_testFtp this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTFTPPATH (deref l_storeFrontData)) (jm_toString_0 (StoreFront__uget_testFtpPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTFTPUSERNAME (deref l_storeFrontData)) (StoreFront__uget_testFtpUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_TESTFTPPASSWORD (deref l_storeFrontData)) (StoreFront__uget_testFtpPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_dataHashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_dataHashMap)
# jsig StoreFront__m_getKey_0 i64 -> i64
fn StoreFront__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig StoreFront__m_getContextConfigurationInterface_0 i64 -> i64
fn StoreFront__m_getContextConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFront__uget_contextConfigurationInterface this)
# jsig StoreFront__m_setContextConfigurationInterface_1__pO__xContextConfigurationInterface i64 i64 -> i64
fn StoreFront__m_setContextConfigurationInterface_1__pO__xContextConfigurationInterface (this p_contextConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    local l_contextConfigurationInterface : i64 = p_contextConfigurationInterface
    (StoreFront__uset_contextConfigurationInterface this (deref l_contextConfigurationInterface))
    return 0:i64


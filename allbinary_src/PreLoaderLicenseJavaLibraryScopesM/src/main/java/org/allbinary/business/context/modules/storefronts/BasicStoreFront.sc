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
# jpackage org.allbinary.business.context.modules.storefronts
# jclass BasicStoreFront extends Object implements BasicStoreFrontInterface
# jfield BasicStoreFront name userName basketName homeHostName homeHostNamePath hostName hostNamePath testHomeHostName testHomeHostNamePath testHostName testHostNamePath imagePath staticPath categoryPath inventoryControl subStores tagLocation packageLocation ftp ftpPath ftpUserName ftpPassword testFtp testFtpPath testFtpUserName testFtpPassword timeCreated lastModified
global BasicStoreFront__sinit = 0:i64
# jsig BasicStoreFront__clinit -> i64
fn BasicStoreFront__clinit ()
    returning i64
    if ((deref BasicStoreFront__sinit) != 0:i64)
        return 0:i64
    BasicStoreFront__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicStoreFront__initFields i64 -> i64
fn BasicStoreFront__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicStoreFront__init_0 i64 -> i64
fn BasicStoreFront__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__initFields this)
    return 0:i64
# jsig BasicStoreFront__new_0 -> i64
fn BasicStoreFront__new_0 ()
    returning i64
    (BasicStoreFront__clinit)
    local this : i64 = (jnew (deref jcid_BasicStoreFront) (deref jsize_BasicStoreFront))
    (BasicStoreFront__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicStoreFront__init_1 i64 i64 -> i64
fn BasicStoreFront__init_1 (this p_storeHashMap)
    returning i64
    let this = (jI this)
    let p_storeHashMap = (jI p_storeHashMap)
    local l_storeHashMap : i64 = p_storeHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__initFields this)
    local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_name this (jm_get_1__hS (deref l_storeHashMap) (jgetf_NAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_userName this (jm_get_1__hS (deref l_storeHashMap) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_basketName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_NAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_homeHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOMEHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_homeHostNamePath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOMEHOSTNAMEPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_hostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_hostNamePath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_HOSTNAMEPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testHomeHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOMEHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testHomeHostNamePath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOMEHOSTNAMEPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testHostName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOSTNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testHostNamePath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTHOSTNAMEPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_imagePath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_IMAGEPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_staticPath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_STATICPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_categoryPath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_CATEGORYPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_inventoryControl this (jm_get_1__hS (deref l_storeHashMap) (jgetf_INVENTORYCONTROL (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_subStores this (jm_get_1__hS (deref l_storeHashMap) (jgetf_SUBSTORES (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_tagLocation this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TAGLOCATION (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_packageLocation this (jm_get_1__hS (deref l_storeHashMap) (jgetf_PACKAGELOCATION (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_ftp this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTP (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_ftpPath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTPPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_ftpUserName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTPUSERNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_ftpPassword this (jm_get_1__hS (deref l_storeHashMap) (jgetf_FTPPASSWORD (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testFtp this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTP (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testFtpPath this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTPPATH (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testFtpUserName this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTPUSERNAME (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_testFtpPassword this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TESTFTPPASSWORD (deref l_storeFrontData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_timeCreated this (jm_get_1__hS (deref l_storeHashMap) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFront__uset_lastModified this (jm_get_1__hS (deref l_storeHashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicStoreFront__new_1 i64 -> i64
fn BasicStoreFront__new_1 (p_storeHashMap)
    returning i64
    let p_storeHashMap = (jI p_storeHashMap)
    (BasicStoreFront__clinit)
    local this : i64 = (jnew (deref jcid_BasicStoreFront) (deref jsize_BasicStoreFront))
    (BasicStoreFront__init_1 (deref this) p_storeHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicStoreFront__m_getTestHtmlPath_0 i64 -> i64
fn BasicStoreFront__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    return (jladd (URLGLOBALS__s_getTestHtmlPath_0) (jm_getCurrentHostNamePath_0 this))
# jsig BasicStoreFront__m_getCurrentHostName_0 i64 -> i64
fn BasicStoreFront__m_getCurrentHostName_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = 0:i64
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
# jsig BasicStoreFront__m_getCurrentHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getCurrentHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = 0:i64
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
# jsig BasicStoreFront__m_getCurrentHomeHostName_0 i64 -> i64
fn BasicStoreFront__m_getCurrentHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = 0:i64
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
# jsig BasicStoreFront__m_getCurrentHomeHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getCurrentHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    local l_location : i64 = 0:i64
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
# jsig BasicStoreFront__m_getName_0 i64 -> i64
fn BasicStoreFront__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_name this)
# jsig BasicStoreFront__m_getUserName_0 i64 -> i64
fn BasicStoreFront__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_userName this)
# jsig BasicStoreFront__m_getBasketName_0 i64 -> i64
fn BasicStoreFront__m_getBasketName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_basketName this)
# jsig BasicStoreFront__m_getHomeHostName_0 i64 -> i64
fn BasicStoreFront__m_getHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_homeHostName this)
# jsig BasicStoreFront__m_getHomeHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_homeHostNamePath this)
# jsig BasicStoreFront__m_getHostName_0 i64 -> i64
fn BasicStoreFront__m_getHostName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_hostName this)
# jsig BasicStoreFront__m_getHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_hostNamePath this)
# jsig BasicStoreFront__m_getTestHomeHostName_0 i64 -> i64
fn BasicStoreFront__m_getTestHomeHostName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testHomeHostName this)
# jsig BasicStoreFront__m_getTestHomeHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getTestHomeHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testHomeHostNamePath this)
# jsig BasicStoreFront__m_getTestHostName_0 i64 -> i64
fn BasicStoreFront__m_getTestHostName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testHostName this)
# jsig BasicStoreFront__m_getTestHostNamePath_0 i64 -> i64
fn BasicStoreFront__m_getTestHostNamePath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testHostNamePath this)
# jsig BasicStoreFront__m_getStaticPath_0 i64 -> i64
fn BasicStoreFront__m_getStaticPath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_staticPath this)
# jsig BasicStoreFront__m_getCategoryPath_0 i64 -> i64
fn BasicStoreFront__m_getCategoryPath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_categoryPath this)
# jsig BasicStoreFront__m_getInventoryControl_0 i64 -> i64
fn BasicStoreFront__m_getInventoryControl_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_inventoryControl this)
# jsig BasicStoreFront__m_getSubStores_0 i64 -> i64
fn BasicStoreFront__m_getSubStores_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_SEMICOLON (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_subStoreVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (BasicStoreFront__uget_subStores this) (BasicArrayListD__new_0))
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
# jsig BasicStoreFront__m_getTagLocation_0 i64 -> i64
fn BasicStoreFront__m_getTagLocation_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_tagLocation this)
# jsig BasicStoreFront__m_getPackageLocation_0 i64 -> i64
fn BasicStoreFront__m_getPackageLocation_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_packageLocation this)
# jsig BasicStoreFront__m_getFtp_0 i64 -> i64
fn BasicStoreFront__m_getFtp_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_ftp this)
# jsig BasicStoreFront__m_getFtpUserName_0 i64 -> i64
fn BasicStoreFront__m_getFtpUserName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_ftpUserName this)
# jsig BasicStoreFront__m_getFtpPassword_0 i64 -> i64
fn BasicStoreFront__m_getFtpPassword_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_ftpPassword this)
# jsig BasicStoreFront__m_getTestFtp_0 i64 -> i64
fn BasicStoreFront__m_getTestFtp_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testFtp this)
# jsig BasicStoreFront__m_getTestFtpUserName_0 i64 -> i64
fn BasicStoreFront__m_getTestFtpUserName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testFtpUserName this)
# jsig BasicStoreFront__m_getTestFtpPassword_0 i64 -> i64
fn BasicStoreFront__m_getTestFtpPassword_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testFtpPassword this)
# jsig BasicStoreFront__m_getFtpPath_0 i64 -> i64
fn BasicStoreFront__m_getFtpPath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_ftpPath this)
# jsig BasicStoreFront__m_getTestFtpPath_0 i64 -> i64
fn BasicStoreFront__m_getTestFtpPath_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_testFtpPath this)
# jsig BasicStoreFront__m_getTimeCreated_0 i64 -> i64
fn BasicStoreFront__m_getTimeCreated_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_timeCreated this)
# jsig BasicStoreFront__m_getLastModified_0 i64 -> i64
fn BasicStoreFront__m_getLastModified_0 (this)
    returning i64
    let this = (jI this)
    return (BasicStoreFront__uget_lastModified this)


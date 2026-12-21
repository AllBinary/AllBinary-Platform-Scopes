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
# jpackage org.allbinary.business.installer
# jclass InitDbCrypted extends AbDatabaseManagement
# jfield InitDbCrypted logUtil userDbInitInfo inventoryDbInitInfo historyDbInitInfo staticpagesDbInitInfo logDbInitInfo SQL_FILE
global InitDbCrypted__sinit = 0:i64
# jsig InitDbCrypted__clinit -> i64
fn InitDbCrypted__clinit ()
    returning i64
    if ((deref InitDbCrypted__sinit) != 0:i64)
        return 0:i64
    InitDbCrypted__sinit = 1:i64
    (AbDatabaseManagement__clinit)
    return 0:i64
# jsig InitDbCrypted__initFields i64 -> i64
fn InitDbCrypted__initFields (this)
    returning i64
    let this = (jI this)
    (InitDbCrypted__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDbCrypted__uset_SQL_FILE this (jr_str "initWeblisket.sql"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDbCrypted__init_1 i64 i64 -> i64
fn InitDbCrypted__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbDatabaseManagement__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDbCrypted__initFields this)
    return 0:i64
# jsig InitDbCrypted__new_1 i64 -> i64
fn InitDbCrypted__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (InitDbCrypted__clinit)
    local this : i64 = (jnew (deref jcid_InitDbCrypted) (deref jsize_InitDbCrypted))
    (InitDbCrypted__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitDbCrypted__m_addUsers_0 i64 -> i64
fn InitDbCrypted__m_addUsers_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jgetf_START (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_userDbInitInfo this (UserDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_inventoryDbInitInfo this (InventoryDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_historyDbInitInfo this (HistoryDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_staticpagesDbInitInfo this (StaticPagesDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_logDbInitInfo this (LogDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_CUSTOMERDB : i64 = (jm_getName_0 (InitDbCrypted__uget_userDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_CUSTOMERDBUSER : i64 = (jm_getUserName_0 (InitDbCrypted__uget_userDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_CUSTOMERDBPASSWORD : i64 = (jm_getPassword_0 (InitDbCrypted__uget_userDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDbUser_3__hSSS this (deref l_CUSTOMERDB) (deref l_CUSTOMERDBUSER) (deref l_CUSTOMERDBPASSWORD))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_USER this)) (deref l_CUSTOMERDBUSER)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_INVENTORYDB : i64 = (jm_getName_0 (InitDbCrypted__uget_inventoryDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_INVENTORYDBUSER : i64 = (jm_getUserName_0 (InitDbCrypted__uget_inventoryDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_INVENTORYDBPASSWORD : i64 = (jm_getPassword_0 (InitDbCrypted__uget_inventoryDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDbUser_3__hSSS this (deref l_INVENTORYDB) (deref l_INVENTORYDBUSER) (deref l_INVENTORYDBPASSWORD))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_USER this)) (deref l_INVENTORYDBUSER)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_HISTORYDB : i64 = (jm_getName_0 (InitDbCrypted__uget_historyDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_HISTORYDBUSER : i64 = (jm_getUserName_0 (InitDbCrypted__uget_historyDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_HISTORYDBPASSWORD : i64 = (jm_getPassword_0 (InitDbCrypted__uget_historyDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDbUser_3__hSSS this (deref l_HISTORYDB) (deref l_HISTORYDBUSER) (deref l_HISTORYDBPASSWORD))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_USER this)) (deref l_HISTORYDBUSER)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_STATICPAGESDB : i64 = (jm_getName_0 (InitDbCrypted__uget_staticpagesDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_STATICPAGESDBUSER : i64 = (jm_getUserName_0 (InitDbCrypted__uget_staticpagesDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_STATICPAGESDBPASSWORD : i64 = (jm_getPassword_0 (InitDbCrypted__uget_staticpagesDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDbUser_3__hSSS this (deref l_STATICPAGESDB) (deref l_STATICPAGESDBUSER) (deref l_STATICPAGESDBPASSWORD))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_USER this)) (deref l_STATICPAGESDBUSER)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_LOGDB : i64 = (jm_getName_0 (InitDbCrypted__uget_logDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_LOGDBUSER : i64 = (jm_getUserName_0 (InitDbCrypted__uget_logDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_LOGDBPASSWORD : i64 = (jm_getPassword_0 (InitDbCrypted__uget_logDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDbUser_3__hSSS this (deref l_LOGDB) (deref l_LOGDBUSER) (deref l_LOGDBPASSWORD))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_USER this)) (deref l_LOGDBUSER)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jgetf_END (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_USERS this))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (InitDbCrypted__uget_logUtil this) (jgetf_EXCEPTION (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_USERS this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDbCrypted__m_addDatabases_0 i64 -> i64
fn InitDbCrypted__m_addDatabases_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jgetf_START (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_userDbInitInfo this (UserDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_inventoryDbInitInfo this (InventoryDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_historyDbInitInfo this (HistoryDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_staticpagesDbInitInfo this (StaticPagesDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (InitDbCrypted__uset_logDbInitInfo this (LogDbInitInfo__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_CUSTOMERDB : i64 = (jm_getName_0 (InitDbCrypted__uget_userDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDb_1__hS this (deref l_CUSTOMERDB))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE this)) (deref l_CUSTOMERDB)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_INVENTORYDB : i64 = (jm_getName_0 (InitDbCrypted__uget_inventoryDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDb_1__hS this (deref l_INVENTORYDB))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE this)) (deref l_INVENTORYDB)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_HISTORYDB : i64 = (jm_getName_0 (InitDbCrypted__uget_historyDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDb_1__hS this (deref l_HISTORYDB))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE this)) (deref l_HISTORYDB)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_STATICPAGESDB : i64 = (jm_getName_0 (InitDbCrypted__uget_staticpagesDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDb_1__hS this (deref l_STATICPAGESDB))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE this)) (deref l_STATICPAGESDB)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_LOGDB : i64 = (jm_getName_0 (InitDbCrypted__uget_logDbInitInfo this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_addDb_1__hS this (deref l_LOGDB))))
            (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE this)) (deref l_LOGDB)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_file : i64 = (jm_getInstance_1__hS (FileFactory__s_getInstance_0) (InitDbCrypted__uget_SQL_FILE this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_createNewFile_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_idOutData : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeBytes_1__hS (deref l_idOutData) (jm_toString_0 (InitDbCrypted__uget_sqlCommandLog this)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (InitDbCrypted__uget_logUtil this) (jgetf_EXCEPTION (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_DATABASES this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDbCrypted__m_addTables_0 i64 -> i64
fn InitDbCrypted__m_addTables_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jgetf_START (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_TABLES this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (UserEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getInstance_1__hS (BillingAddressesEntityFactory__s_getInstance_0) (jgetf_EMPTY_STRING (InitDbCrypted__uget_stringUtil this)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getInstance_1__hS (ShippingAddressesEntityFactory__s_getInstance_0) (jgetf_EMPTY_STRING (InitDbCrypted__uget_stringUtil this)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (OrderHistoryEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (OrderItemsEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getTransactionEntityInstance_0 (TransactionEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getTransactionResultEntityInstance_0 (TransactionResultEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (PaymentGatewayEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (InitInfoEntity__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getLogTableEntityInstance_0 (LogTableEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (jm_getStaticPagesEntityInstance_0 (StaticPagesEntityFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_createTable_0 (TransformInfoEntityBuilder__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOU (InitDbCrypted__uget_logUtil this) (jr_concat (jr_strOf (InitDbCrypted__uget_ADD_TABLES_RESULTS_LABEL this)) (jm_toString_0 (deref l_stringBuffer))) this (InitDbCrypted__uget_METHOD_ADD_TABLES this))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (InitDbCrypted__uget_logUtil this) (jgetf_EXCEPTION (InitDbCrypted__uget_commonStrings this)) this (InitDbCrypted__uget_METHOD_ADD_TABLES this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


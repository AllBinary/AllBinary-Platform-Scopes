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
# jpackage org.allbinary.data.tables.transform.info
# jclass TransformInfoEntity extends AbSqlBean implements TransformInfoEntityInterface
# jfield TransformInfoEntity logUtil tableName abeClientInformation transformInfoFactoryInterface transformInfoObjectConfigAndManipulatorFactoryInterface transformInfoObjectConfigGeneratorFactoryInterface
global TransformInfoEntity__sinit = 0:i64
# jsig TransformInfoEntity__clinit -> i64
fn TransformInfoEntity__clinit ()
    returning i64
    if ((deref TransformInfoEntity__sinit) != 0:i64)
        return 0:i64
    TransformInfoEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig TransformInfoEntity__initFields i64 -> i64
fn TransformInfoEntity__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoEntity__uset_tableName this (jr_str "transforminfo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoEntity__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoEntity__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoEntity__init_3 (this p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoObjectConfigGeneratorFactoryInterface = (jI p_transformInfoObjectConfigGeneratorFactoryInterface)
    let p_transformInfoObjectConfigAndManipulatorFactoryInterface = (jI p_transformInfoObjectConfigAndManipulatorFactoryInterface)
    let p_transformInfoFactoryInterface = (jI p_transformInfoFactoryInterface)
    local l_transformInfoObjectConfigGeneratorFactoryInterface : i64 = p_transformInfoObjectConfigGeneratorFactoryInterface
    local l_transformInfoObjectConfigAndManipulatorFactoryInterface : i64 = p_transformInfoObjectConfigAndManipulatorFactoryInterface
    local l_transformInfoFactoryInterface : i64 = p_transformInfoFactoryInterface
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoEntity__initFields this)
    (jm_setTableName_1__hS this (TransformInfoEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoEntity__uset_transformInfoObjectConfigGeneratorFactoryInterface this (deref l_transformInfoObjectConfigGeneratorFactoryInterface))
    (TransformInfoEntity__uset_transformInfoObjectConfigAndManipulatorFactoryInterface this (deref l_transformInfoObjectConfigAndManipulatorFactoryInterface))
    (TransformInfoEntity__uset_transformInfoFactoryInterface this (deref l_transformInfoFactoryInterface))
    return 0:i64
# jsig TransformInfoEntity__new_3 i64 i64 i64 -> i64
fn TransformInfoEntity__new_3 (p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface)
    returning i64
    let p_transformInfoObjectConfigGeneratorFactoryInterface = (jI p_transformInfoObjectConfigGeneratorFactoryInterface)
    let p_transformInfoObjectConfigAndManipulatorFactoryInterface = (jI p_transformInfoObjectConfigAndManipulatorFactoryInterface)
    let p_transformInfoFactoryInterface = (jI p_transformInfoFactoryInterface)
    (TransformInfoEntity__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoEntity) (deref jsize_TransformInfoEntity))
    (TransformInfoEntity__init_3 (deref this) p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn TransformInfoEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (TransformInfoEntity__uget_logUtil this) (jgetf_SUCCESS (TransformInfoEntity__uget_commonStrings this)) this (TransformInfoEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (TransformInfoEntity__uget_logUtil this) (jgetf_FAILURE (TransformInfoEntity__uget_commonStrings this)) this (TransformInfoEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoEntity__m_delete_1__pS i64 i64 -> i64
fn TransformInfoEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_NAME (TransformInfoData__s_getInstance_0)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoEntity__uget_logUtil this) (jgetf_SUCCESS (TransformInfoEntity__uget_commonStrings this)) this (jgetf_delete (TransformInfoEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoEntity__uget_logUtil this) (jgetf_FAILURE (TransformInfoEntity__uget_commonStrings this)) this (jgetf_delete (TransformInfoEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoEntity__m_get_3__pSOO__xString_HashMap_PageContext i64 i64 i64 i64 -> i64
fn TransformInfoEntity__m_get_3__pSOO__xString_HashMap_PageContext (this p_name p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_name : i64 = p_name
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (deref l_transformInfoData)) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_hashMap) != 0:i64)))
        local l_anyType : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_anyType) != 0:i64)))
            local l_string : i64 = (deref l_anyType)
            (jm_put_2__hSO__xString_String (deref l_hashMap) (jgetf_OBJECTCONFIG (deref l_transformInfoData)) (jr_newString1 (Encoder__s_decode_1__hS (deref l_string))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_objectData : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_DATA (deref l_transformInfoData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_objectData) != 0:i64)))
            local l_string : i64 = (deref l_objectData)
            (jm_put_2__hSO__xString_String (deref l_hashMap) (jgetf_DATA (deref l_transformInfoData)) (jr_newString1 (Encoder__s_decode_1__hS (deref l_string))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jm_getInstance_3__hOOO__xHashMap_HashMap_PageContext (TransformInfoEntity__uget_transformInfoFactoryInterface this) (deref l_hashMap) (deref l_propertiesHashMap) (deref l_pageContext))
    else
        return 0:i64
# jsig TransformInfoEntity__m_getObjectConfigs_1__pS i64 i64 -> i64
fn TransformInfoEntity__m_getObjectConfigs_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    local l_objectConfigVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigColumnVector : i64 = (jm_getColumnWhere_3__hSSS this (jgetf_OBJECTCONFIG (TransformInfoData__s_getInstance_0)) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_objectConfigColumnVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N76870 : bool = true
    loop ()
        if (not (deref jfirst_N76870))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N76870 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_objectConfigString : i64 = (jm_get_1__hI (deref l_objectConfigColumnVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        l_objectConfigString = (jr_newString1 (Encoder__s_decode_1__hS (deref l_objectConfigString)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_objectConfigVector) (jm_getInstance_3__hOOU (TransformInfoEntity__uget_transformInfoObjectConfigAndManipulatorFactoryInterface this) (TransformInfoEntity__uget_abeClientInformation this) this (DomDocumentHelper__s_create_1__hS (deref l_objectConfigString))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_objectConfigVector)
# jsig TransformInfoEntity__m_getNames_1__pS i64 i64 -> i64
fn TransformInfoEntity__m_getNames_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    local l_viewNameVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnVector : i64 = (jm_getColumnWhere_3__hSSS this (jgetf_NAME (TransformInfoData__s_getInstance_0)) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_columnVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N77419 : bool = true
    loop ()
        if (not (deref jfirst_N77419))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N77419 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_viewNameString : i64 = (jm_get_1__hI (deref l_columnVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_viewNameVector) (deref l_viewNameString))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_viewNameVector)
# jsig TransformInfoEntity__m_createTableStatement_0 i64 -> i64
fn TransformInfoEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (TransformInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransformInfoEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (TransformInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_OBJECTFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_OBJECT (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_OBJECTCONFIG (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TEMPLATEFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TEMPLATE (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DATAFILENAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DATA (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (TransformInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (TransformInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (TransformInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransformInfoEntity__m_createTable_0 i64 -> i64
fn TransformInfoEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig TransformInfoEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn TransformInfoEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_NAME (TransformInfoData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_NAME (TransformInfoData__s_getInstance_0))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoEntity__m_dropTable_0 i64 -> i64
fn TransformInfoEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)


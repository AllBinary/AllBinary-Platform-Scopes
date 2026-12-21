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
# jpackage org.allbinary.data.tables.user.commerce.inventory.order
# jclass OrderItemsEntity extends AbSqlBean implements OrderItemsEntityInterface
# jfield OrderItemsEntity logUtil basicItemData tableName
global OrderItemsEntity__sinit = 0:i64
# jsig OrderItemsEntity__clinit -> i64
fn OrderItemsEntity__clinit ()
    returning i64
    if ((deref OrderItemsEntity__sinit) != 0:i64)
        return 0:i64
    OrderItemsEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig OrderItemsEntity__initFields i64 -> i64
fn OrderItemsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (OrderItemsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsEntity__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsEntity__uset_tableName this (jr_str "orderitems"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__init_0 i64 -> i64
fn OrderItemsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (HistoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsEntity__initFields this)
    (jm_setTableName_1__hS this (OrderItemsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__new_0 -> i64
fn OrderItemsEntity__new_0 ()
    returning i64
    (OrderItemsEntity__clinit)
    local this : i64 = (jnew (deref jcid_OrderItemsEntity) (deref jsize_OrderItemsEntity))
    (OrderItemsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderItemsEntity__m_insert_2__pSO__xString_OrderInterface i64 i64 i64 -> i64
fn OrderItemsEntity__m_insert_2__pSO__xString_OrderInterface (this p_userName p_order)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_order = (jI p_order)
    local l_userName : i64 = p_userName
    local l_order : i64 = p_order
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_basket : i64 = (jm_getBasket_0 (deref l_order))
        if ((deref jexc) != 0:i64)
            break;
        local l_items : i64 = (jm_getIds_0 (deref l_basket))
        if ((deref jexc) != 0:i64)
            break;
        local l_ZERO_STRING : i64 = (jgetf_ZERO_STRING (TableDataFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_itemsArray : i64 = (jm_toArray_0 (deref l_items))
        if ((deref jexc) != 0:i64)
            break;
        local l_itemsSize : i64 = (jr_alen (deref l_itemsArray))
        local l_i : i64 = 0:i64
        local jfirst_N79556 : bool = true
        loop ()
            if (not (deref jfirst_N79556))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N79556 = false
            if (not (jt (jb ((deref l_i) < (deref l_itemsSize)))))
                break;
            local l_item : i64 = (jr_aget (deref l_itemsArray) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_itemInterface : i64 = (jm_getItem_1__hS (deref l_inventoryEntity) (deref l_item))
            if ((deref jexc) != 0:i64)
                break;
            l_vector = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getNext_0 (OrderItemIdGenerator__new_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getId_0 (deref l_order)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jgetf_INTEGER_MAX_VALUE_STRING (TableDataFactory__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_userName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getStoreName_0 (deref l_order)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getId_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_toString_0 (jm_getNumberOf_1__hS (deref l_basket) (deref l_item))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getNewOrUsed_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getSummary_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getDistributor_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getIdUsedByDistributor_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getProducedBy_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getProductionDate_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getStartProductionDate_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getDescription_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getKeywords_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCategory_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hU (deref l_vector) (jm_getType_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getSmallImage_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getMediumImage_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getLargeImage_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getWeight_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_toString_0 (jm_getPrice_0 (deref l_itemInterface))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getComment_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCustoms_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getDownloads_0 (deref l_itemInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_EMPTY_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_ZERO_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_ZERO_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_ZERO_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_ZERO_STRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_insert_1__hO__xBasicArrayList this (deref l_vector))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (OrderItemsEntity__uget_logUtil this) (jr_concat (jr_str "Command Success Added: ") (jr_strOfLong (jm_size_0 (deref l_items)))) this (OrderItemsEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (OrderItemsEntity__uget_logUtil this) (jr_concat (jr_str "Command Failed: ") (jm_toString_0 (deref l_vector))) this (OrderItemsEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__m_setStatus_3__pSSS i64 i64 i64 i64 -> i64
fn OrderItemsEntity__m_setStatus_3__pSSS (this p_orderId p_groupId p_status)
    returning i64
    let this = (jI this)
    let p_orderId = (jI p_orderId)
    let p_groupId = (jI p_groupId)
    let p_status = (jI p_status)
    local l_orderId : i64 = p_orderId
    local l_groupId : i64 = p_groupId
    local l_status : i64 = p_status
    loop ()
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (OrderData__sget_ID) (deref l_orderId))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (ShippingMethodData__sget_GROUP) (deref l_groupId))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateHashMap) (OrderHistoryData__sget_STATUS) (deref l_status))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereHashMap) (deref l_updateHashMap))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderItemsEntity__uget_logUtil this) (jgetf_FAILURE (OrderItemsEntity__uget_commonStrings this)) this (jr_str "setStatus") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__m_isEverythingShipped_1__pS i64 i64 -> i64
fn OrderItemsEntity__m_isEverythingShipped_1__pS (this p_orderId)
    returning i64
    let this = (jI this)
    let p_orderId = (jI p_orderId)
    local l_orderId : i64 = p_orderId
    loop ()
        local l_itemStatusVector : i64 = (AbSqlBean__m_getColumnWhere_3__hSSS this (OrderHistoryData__sget_STATUS) (OrderData__sget_ID) (deref l_orderId))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_itemStatusVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N82396 : bool = true
        loop ()
            if (not (deref jfirst_N82396))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N82396 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_status : i64 = (jm_get_1__hI (deref l_itemStatusVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_SHIPPED)) != 0:i64)))
                return 0:i64
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderItemsEntity__uget_logUtil this) (jgetf_FAILURE (OrderItemsEntity__uget_commonStrings this)) this (jr_str "isEverythingShipped") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__m_getBasketReview_1__pS i64 i64 -> i64
fn OrderItemsEntity__m_getBasketReview_1__pS (this p_orderId)
    returning i64
    let this = (jI this)
    let p_orderId = (jI p_orderId)
    local l_orderId : i64 = p_orderId
    loop ()
        local l_basketReview : i64 = (BasketReview__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keyValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyValues) (OrderData__sget_ID) (deref l_orderId))
        if ((deref jexc) != 0:i64)
            break;
        local l_items : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keyValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_entryData : i64 = (EntryData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_items) != 0:i64))) and (jt (jb ((jm_size_0 (deref l_items)) > 0:i64))))))
            local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_itemsArray : i64 = (jm_toArray_0 (deref l_items))
            if ((deref jexc) != 0:i64)
                break;
            local l_itemsSize : i64 = (jr_alen (deref l_itemsArray))
            local l_i : i64 = 0:i64
            local jfirst_N83267 : bool = true
            loop ()
                if (not (deref jfirst_N83267))
                    l_i = (ji ((deref l_i) + 1:i64))
                    _;
                jfirst_N83267 = false
                if (not (jt (jb ((deref l_i) < (deref l_itemsSize)))))
                    break;
                local l_itemHashMap : i64 = (jr_aget (deref l_itemsArray) (deref l_i))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_INBASKETS (OrderItemsEntity__uget_basicItemData this)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_ENABLE (deref l_entryData)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_TIMECREATED (deref l_entryData)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_LASTMODIFIED (deref l_entryData)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_GROUPS (OrderItemsEntity__uget_basicItemData this)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_OPTIONS (OrderItemsEntity__uget_basicItemData this)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_PERMISSIONS (OrderItemsEntity__uget_basicItemData this)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_itemHashMap) (jgetf_SPECIALS (OrderItemsEntity__uget_basicItemData this)) (deref l_EMPTY_STRING))
                if ((deref jexc) != 0:i64)
                    break;
                local l_item : i64 = (Item__new_1 (deref l_itemHashMap))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addItem_1__hO__xItem (deref l_basketReview) (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_basketReview)
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderItemsEntity__uget_logUtil this) (jgetf_FAILURE (OrderItemsEntity__uget_commonStrings this)) this (jr_str "getBasketReview") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsEntity__m_createTableStatement_0 i64 -> i64
fn OrderItemsEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_entryData : i64 = (EntryData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CREATE TABLE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderItemsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " ("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_ID))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingMethodData__sget_GROUP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NUMBER (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEWORUSED (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SUMMARY (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DISTRIBUTOR (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_IDUSEDBYDISTRIBUTOR (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRODUCEDBY (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRODUCTIONDATE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_STARTPRODUCTIONDATE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DESCRIPTION (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_KEYWORDS (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jgetf_CATEGORY (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jgetf_TYPE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SMALLIMAGE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MEDIUMIMAGE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LARGEIMAGE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WEIGHT (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRICE (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(20) NOT NULL,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMENT (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CUSTOMS (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DOWNLOADS (OrderItemsEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingMethodData__sget_COST))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (OrderHistoryData__sget_TAX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_STREET))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_CITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_STATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_CODE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_COUNTRY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingMethodData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPECIAL (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_STATUS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_CANCELINFO))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_CANCELTYPE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_SHIPPEDDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_ORDERDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_TRANSDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_CANCELDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "PRIMARY KEY("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str ") )"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig OrderItemsEntity__m_createTable_0 i64 -> i64
fn OrderItemsEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig OrderItemsEntity__m_dropTable_0 i64 -> i64
fn OrderItemsEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig OrderItemsEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn OrderItemsEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


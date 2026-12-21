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
# jclass InventoryRequestHelper extends ModifyTable
# jfield InventoryRequestHelper logUtil basicItemData itemInterface
global InventoryRequestHelper__sinit = 0:i64
# jsig InventoryRequestHelper__clinit -> i64
fn InventoryRequestHelper__clinit ()
    returning i64
    if ((deref InventoryRequestHelper__sinit) != 0:i64)
        return 0:i64
    InventoryRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig InventoryRequestHelper__initFields i64 -> i64
fn InventoryRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryRequestHelper__init_2 i64 i64 i64 -> i64
fn InventoryRequestHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryRequestHelper__initFields this)
    local l_inventoryTag : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (AbTagData__sget_PARENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemView : i64 = (jm_getInventoryItemView_1__hO__xHelperTag (InventoryItemViewParentTagHelper__s_getInstance_0) (deref l_inventoryTag))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryRequestHelper__uset_itemInterface this (jm_getItemInterface_0 (deref l_itemView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryRequestHelper__new_2 i64 i64 -> i64
fn InventoryRequestHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (InventoryRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_InventoryRequestHelper) (deref jsize_InventoryRequestHelper))
    (InventoryRequestHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryRequestHelper__m_insert_0 i64 -> i64
fn InventoryRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dataMappingInterface : i64 = (jm_getItemInterface_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (jm_toVector_0 (deref l_dataMappingInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully Added Product")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add item to Inventory")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (InventoryRequestHelper__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryRequestHelper__m_delete_0 i64 -> i64
fn InventoryRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dataMappingInterface : i64 = (jm_getItemInterface_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_id : i64 = (jm_getKey_0 (deref l_dataMappingInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_deleteWhere_2__hSS (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (jgetf_ID (InventoryRequestHelper__uget_basicItemData this)) (deref l_id))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Successfully Removed the item with "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (InventoryRequestHelper__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "="))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_id))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " from to the Inventory table"))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryRequestHelper__uget_logUtil this) (deref l_success) this (jgetf_DO_START_TAG (InventoryRequestHelper__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to remove item with from Inventory")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (InventoryRequestHelper__uget_commonStrings this)) this (jgetf_DO_START_TAG (InventoryRequestHelper__uget_tagStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryRequestHelper__m_update_0 i64 -> i64
fn InventoryRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Item Successfully Updated")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed To Update Item")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (InventoryRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryRequestHelper__m_getItemInterface_0 i64 -> i64
fn InventoryRequestHelper__m_getItemInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryRequestHelper__uget_itemInterface this)


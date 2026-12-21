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
# jpackage views.generic.inventory
# jclass InventoryView extends HttpStoreComponentView implements DomNodeInterface
# jfield InventoryView logUtil
global InventoryView__sinit = 0:i64
# jsig InventoryView__clinit -> i64
fn InventoryView__clinit ()
    returning i64
    if ((deref InventoryView__sinit) != 0:i64)
        return 0:i64
    InventoryView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig InventoryView__initFields i64 -> i64
fn InventoryView__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryView__init_1 i64 i64 -> i64
fn InventoryView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryView__initFields this)
    return 0:i64
# jsig InventoryView__new_1 i64 -> i64
fn InventoryView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (InventoryView__clinit)
    local this : i64 = (jnew (deref jcid_InventoryView) (deref jsize_InventoryView))
    (InventoryView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn InventoryView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryView__uget_logUtil this) (jr_str "Starting") this (jr_str "toXmlNode"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_inventoryEntityInterface : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_inventoryNode : i64 = (jm_createElement_1__hS (deref l_document) (InventoryData__sget_INVENTORY))
        if ((deref jexc) != 0:i64)
            break;
        local l_itemVector : i64 = (jm_getItems_1__hU (deref l_inventoryEntityInterface) (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_inventoryNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE) (jm_toString_0 (Integer__new_1 (jm_size_0 (deref l_itemVector))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_itemVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N77122 : bool = true
        loop ()
            if (not (deref jfirst_N77122))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77122 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_itemInterface : i64 = (jm_get_1__hI (deref l_itemVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_itemInterface) != 0:i64)))
                local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (BasicItemView__new_2 (deref l_itemInterface) (BasicArrayListD__new_0)) (deref l_document))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hO__xNode (deref l_inventoryNode) (deref l_node))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (InventoryView__uget_logUtil this) (jr_str "Inventory") this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_inventoryNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryView__uget_logUtil this) (jgetf_FAILURE (InventoryView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig InventoryView__m_addDomNodeInterfaces_0 i64 -> i64
fn InventoryView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryView__m_view_0 i64 -> i64
fn InventoryView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view Inventory")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryView__uget_logUtil this) (jgetf_EXCEPTION (InventoryView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


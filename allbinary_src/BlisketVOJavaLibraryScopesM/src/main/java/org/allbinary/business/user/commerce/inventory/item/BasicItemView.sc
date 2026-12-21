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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass BasicItemView extends Object implements DomNodeInterface
# jfield BasicItemView logUtil commonStrings basicItemData itemInterface vector
global BasicItemView__sinit = 0:i64
# jsig BasicItemView__clinit -> i64
fn BasicItemView__clinit ()
    returning i64
    if ((deref BasicItemView__sinit) != 0:i64)
        return 0:i64
    BasicItemView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicItemView__initFields i64 -> i64
fn BasicItemView__initFields (this)
    returning i64
    let this = (jI this)
    (BasicItemView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemView__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItemView__init_2 i64 i64 i64 -> i64
fn BasicItemView__init_2 (this p_itemInterface p_vector)
    returning i64
    let this = (jI this)
    let p_itemInterface = (jI p_itemInterface)
    let p_vector = (jI p_vector)
    local l_itemInterface : i64 = p_itemInterface
    local l_vector : i64 = p_vector
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemView__initFields this)
    (BasicItemView__uset_itemInterface this (deref l_itemInterface))
    (BasicItemView__uset_vector this (deref l_vector))
    return 0:i64
# jsig BasicItemView__new_2 i64 i64 -> i64
fn BasicItemView__new_2 (p_itemInterface p_vector)
    returning i64
    let p_itemInterface = (jI p_itemInterface)
    let p_vector = (jI p_vector)
    (BasicItemView__clinit)
    local this : i64 = (jnew (deref jcid_BasicItemView) (deref jsize_BasicItemView))
    (BasicItemView__init_2 (deref this) p_itemInterface p_vector)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicItemView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicItemView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicItemView__uget_logUtil this) (jgetf_START (BasicItemView__uget_commonStrings this)) this (jr_str "toXmlNode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_hashMap : i64 = (jm_toHashMap_0 (BasicItemView__uget_itemInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_IMAGE (BasicItemView__uget_basicItemData this)) (deref l_EMPTY_STRING))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_ITEM (BasicItemView__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N72059 : bool = true
    loop ()
        if (not (deref jfirst_N72059))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72059 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        local l_name : i64 = (jr_aget (deref l_nameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_getNonNull_1__hS (deref l_stringUtil) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_TOTAL (BasicItemView__uget_basicItemData this)) (jm_toString_0 (jm_getTotal_0 (BasicItemView__uget_itemInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_totalNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (BasicItemView__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72548 : bool = true
    loop ()
        if (not (deref jfirst_N72548))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72548 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_domNodeInterface : i64 = (jm_get_1__hI (BasicItemView__uget_vector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_customNode : i64 = (jm_toXmlNode_1__hO__xDocument (deref l_domNodeInterface) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_customNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig BasicItemView__m_toXmlDoc_0 i64 -> i64
fn BasicItemView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicItemView__m_view_0 i64 -> i64
fn BasicItemView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


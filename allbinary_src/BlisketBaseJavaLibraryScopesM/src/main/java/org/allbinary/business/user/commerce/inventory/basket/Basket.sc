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
# jpackage org.allbinary.business.user.commerce.inventory.basket
# jclass Basket extends Object implements BasketInterface Serializable
# jfield Basket items
global Basket__sinit = 0:i64
# jsig Basket__clinit -> i64
fn Basket__clinit ()
    returning i64
    if ((deref Basket__sinit) != 0:i64)
        return 0:i64
    Basket__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Basket__initFields i64 -> i64
fn Basket__initFields (this)
    returning i64
    let this = (jI this)
    (Basket__uset_items this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Basket__init_0 i64 -> i64
fn Basket__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Basket__initFields this)
    return 0:i64
# jsig Basket__new_0 -> i64
fn Basket__new_0 ()
    returning i64
    (Basket__clinit)
    local this : i64 = (jnew (deref jcid_Basket) (deref jsize_Basket))
    (Basket__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Basket__m_addItem_2__pSS i64 i64 i64 -> i64
fn Basket__m_addItem_2__pSS (this p_id p_num)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_num = (jI p_num)
    local l_id : i64 = p_id
    local l_num : i64 = p_num
    if (jt (jm_containsKey_1__hS (Basket__uget_items this) (deref l_id)))
        local l_oldNumStr : i64 = (jr_newString1 (jm_get_1__hS (Basket__uget_items this) (deref l_id)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_oldNumInt : i64 = (Integer__s_valueOfString_1 (deref l_oldNumStr))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_numInt : i64 = (Integer__s_valueOfString_1 (deref l_num))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_newNumInt : i64 = (Integer__new_1 (ji ((jm_intValue_0 (deref l_oldNumInt)) + (jm_intValue_0 (deref l_numInt)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (Basket__uget_items this) (deref l_id) (jm_toString_0 (deref l_newNumInt)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_put_2__hSS (Basket__uget_items this) (deref l_id) (deref l_num))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Basket__m_removeItem_1__pS i64 i64 -> i64
fn Basket__m_removeItem_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (jm_remove_1__hS (Basket__uget_items this) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Basket__m_adjustItem_2__pSS i64 i64 i64 -> i64
fn Basket__m_adjustItem_2__pSS (this p_id p_num)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_num = (jI p_num)
    local l_id : i64 = p_id
    local l_num : i64 = p_num
    if (jt (jb ((jm_intValue_0 (Integer__s_valueOfString_1 (deref l_num))) > 0:i64)))
        (jm_put_2__hSS (Basket__uget_items this) (deref l_id) (deref l_num))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_remove_1__hS (Basket__uget_items this) (deref l_id))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Basket__m_getTotalWeight_0 i64 -> i64
fn Basket__m_getTotalWeight_0 (this)
    returning i64
    let this = (jI this)
    local l_itemsAndNumberInBasket : i64 = (jm_getItems_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalWeight : i64 = (Money__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_itemsAndNumberInBasket)) > 0:i64)))
        local l_items : i64 = (jm_keySet_0 (deref l_itemsAndNumberInBasket))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_product : i64 = 0:i64
        local l_weightFloat : i64 = 0:i64
        local l_itemArray : i64 = (jm_toArray_0 (deref l_items))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_itemArray))
        local l_index : i64 = 0:i64
        local jfirst_N73207 : bool = true
        loop ()
            if (not (deref jfirst_N73207))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73207 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_product = (jr_newString1 (jr_aget (deref l_itemArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            l_weightFloat = (Float__new_1 (jm_getWeight_1__hS (InventoryEntity__new_0) (deref l_product)))
            if ((deref jexc) != 0:i64)
                break;
            l_weightFloat = (Float__new_1 (jd2f (jd ((jf (jm_floatValue_0 (Basket__u_getNumberOf_1__hS this (deref l_product)))) * (jf (jm_floatValue_0 (deref l_weightFloat)))))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_totalWeight) (jm_toString_0 (deref l_weightFloat)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_totalWeight))
# jsig Basket__m_getNumberOfItems_0 i64 -> i64
fn Basket__m_getNumberOfItems_0 (this)
    returning i64
    let this = (jI this)
    return (Integer__new_1 (jm_size_0 (Basket__uget_items this)))
# jsig Basket__m_getIds_0 i64 -> i64
fn Basket__m_getIds_0 (this)
    returning i64
    let this = (jI this)
    local l_set : i64 = (jm_keySet_0 (Basket__uget_items this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_set)
# jsig Basket__m_getItems_0 i64 -> i64
fn Basket__m_getItems_0 (this)
    returning i64
    let this = (jI this)
    return (Basket__uget_items this)
# jsig Basket__m_getNumberOf_1__pS i64 i64 -> i64
fn Basket__m_getNumberOf_1__pS (this p_product)
    returning i64
    let this = (jI this)
    let p_product = (jI p_product)
    local l_product : i64 = p_product
    local l_numStr : i64 = (jm_get_1__hS (Basket__uget_items this) (deref l_product))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Integer__s_valueOfString_1 (deref l_numStr))
# jsig Basket__m_getSubTotal_0 i64 -> i64
fn Basket__m_getSubTotal_0 (this)
    returning i64
    let this = (jI this)
    local l_itemsAndNumberInBasket : i64 = (jm_getItems_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_subTotal : i64 = (Money__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_itemsAndNumberInBasket)) > 0:i64)))
        local l_items : i64 = (jm_keySet_0 (deref l_itemsAndNumberInBasket))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_inventoryEntityFactory : i64 = (InventoryEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (deref l_inventoryEntityFactory))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_itemArray : i64 = (jm_toArray_0 (deref l_items))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_itemArray))
        local l_index : i64 = 0:i64
        local jfirst_N74283 : bool = true
        loop ()
            if (not (deref jfirst_N74283))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74283 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_product : i64 = (jr_newString1 (jr_aget (deref l_itemArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_itemInterface : i64 = (jm_getItem_1__hS (deref l_inventoryEntity) (deref l_product))
            if ((deref jexc) != 0:i64)
                break;
            local l_productTotal : i64 = (jm_getPrice_0 (deref l_itemInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_multiply_1__hI (deref l_productTotal) (jm_intValue_0 (Basket__u_getNumberOf_1__hS this (deref l_product))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_subTotal) (jm_toString_0 (deref l_productTotal)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_subTotal)


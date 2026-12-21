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
# jpackage admin.tags
# jclass InventoryTag extends TableTag
# jfield InventoryTag storeName
global InventoryTag__sinit = 0:i64
# jsig InventoryTag__clinit -> i64
fn InventoryTag__clinit ()
    returning i64
    if ((deref InventoryTag__sinit) != 0:i64)
        return 0:i64
    InventoryTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig InventoryTag__initFields i64 -> i64
fn InventoryTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InventoryTag__init_0 i64 -> i64
fn InventoryTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xInventoryHelperFactory this (InventoryHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xInventoryRequestHelperFactory this (InventoryRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryTag__new_0 -> i64
fn InventoryTag__new_0 ()
    returning i64
    (InventoryTag__clinit)
    local this : i64 = (jnew (deref jcid_InventoryTag) (deref jsize_InventoryTag))
    (InventoryTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryTag__m_setStoreName_1__pS i64 i64 -> i64
fn InventoryTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (InventoryTag__uset_storeName this (deref l_value))
    return 0:i64
# jsig InventoryTag__m_doStartTag_0 i64 -> i64
fn InventoryTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_BACKUP)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_RESTORE)) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (InventoryTag__uget_commonStrings this))) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (InventoryTag__uget_commonStrings this))) != 0:i64))))))
                    local l_parentTag : i64 = (jm_getParent_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_isValid_2__hOO (ParentInventoryTagHelper__s_getInstance_0) this (deref l_parentTag))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSO__xString_Tag (jm_getPropertiesHashMap_0 this) (AbTagData__sget_PARENT) (deref l_parentTag))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (InventoryTag__uget_storeName this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (TableTag__m_doStartTag_0 this)
            _;
        return (InventoryTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (InventoryTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (InventoryTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


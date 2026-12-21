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
# jpackage org.allbinary.data.tree.category
# jclass CategoryModifierTree extends CategoryPrivateTree implements CategoryModifierTreeInterface
# jfield CategoryModifierTree logUtil commonStrings directory
global CategoryModifierTree__sinit = 0:i64
# jsig CategoryModifierTree__clinit -> i64
fn CategoryModifierTree__clinit ()
    returning i64
    if ((deref CategoryModifierTree__sinit) != 0:i64)
        return 0:i64
    CategoryModifierTree__sinit = 1:i64
    (CategoryPrivateTree__clinit)
    return 0:i64
# jsig CategoryModifierTree__initFields i64 -> i64
fn CategoryModifierTree__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryModifierTree__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryModifierTree__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryModifierTree__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryModifierTree__init_1 i64 i64 -> i64
fn CategoryModifierTree__init_1 (this p_categoryFactoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    local l_categoryFactoryInterface : i64 = p_categoryFactoryInterface
    (CategoryPrivateTree__init_1 this (deref l_categoryFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryModifierTree__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryModifierTree__uget_logUtil this) (jgetf_START (CategoryModifierTree__uget_commonStrings this)) this (jr_str "CategoryModifierTree(CategoryFactoryInterface categoryFactoryInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CategoryModifierTree__new_1 i64 -> i64
fn CategoryModifierTree__new_1 (p_categoryFactoryInterface)
    returning i64
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    (CategoryModifierTree__clinit)
    local this : i64 = (jnew (deref jcid_CategoryModifierTree) (deref jsize_CategoryModifierTree))
    (CategoryModifierTree__init_1 (deref this) p_categoryFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryModifierTree__m_insert_2__pOO__xCategoryInterface_CategoryInterface i64 i64 i64 -> i64
fn CategoryModifierTree__m_insert_2__pOO__xCategoryInterface_CategoryInterface (this p_parentCategoryInterface p_newChildCategoryInterface)
    returning i64
    let this = (jI this)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_newChildCategoryInterface = (jI p_newChildCategoryInterface)
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_newChildCategoryInterface : i64 = p_newChildCategoryInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryModifierTree__uget_logUtil this) (jr_str "Inserting") this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_booleanValue_0 (jm_isValid_0 (deref l_parentCategoryInterface))))
            (jm_addChild_1__hO__xCategoryInterface (deref l_parentCategoryInterface) (deref l_newChildCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_directoryToBeCreatedAbPath : i64 = (AbPath__new_2 (jr_concat (jm_toString_0 (jm_getRootFilePath_0 (deref l_newChildCategoryInterface))) (jm_toString_0 (jm_getPath_0 (deref l_newChildCategoryInterface)))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_create_1__hO__xAbPath (CategoryModifierTree__uget_directory this) (deref l_directoryToBeCreatedAbPath))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CategoryModifierTree__uget_logUtil this) (jr_str "Saving") this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_save_1__hO__xCategoryInterface this (deref l_parentCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_save_1__hO__xCategoryInterface this (deref l_newChildCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Will Not Add Null Category")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryModifierTree__uget_logUtil this) (jgetf_FAILURE (CategoryModifierTree__uget_commonStrings this)) this (jr_str "insert") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryModifierTree__m_delete_2__pOO__xCategoryInterface_CategoryInterface i64 i64 i64 -> i64
fn CategoryModifierTree__m_delete_2__pOO__xCategoryInterface_CategoryInterface (this p_parentCategoryInterface p_existingChildCategoryInterface)
    returning i64
    let this = (jI this)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_existingChildCategoryInterface = (jI p_existingChildCategoryInterface)
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_existingChildCategoryInterface : i64 = p_existingChildCategoryInterface
    loop ()
        if (jt (jm_booleanValue_0 (jm_isValid_0 (deref l_parentCategoryInterface))))
            (jm_addChild_1__hO__xCategoryInterface (deref l_parentCategoryInterface) (deref l_existingChildCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_directoryToBeDeletedAbPath : i64 = (AbPath__new_2 (jr_concat (jm_toString_0 (jm_getRootFilePath_0 (deref l_existingChildCategoryInterface))) (jm_toString_0 (jm_getPath_0 (deref l_existingChildCategoryInterface)))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_1__hO__xCategoryInterface this (deref l_existingChildCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeChild_1__hO__xCategoryInterface (deref l_parentCategoryInterface) (deref l_existingChildCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_save_1__hO__xCategoryInterface this (deref l_parentCategoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_remove_1__hO__xAbPath (CategoryModifierTree__uget_directory this) (deref l_directoryToBeDeletedAbPath))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Will Not Add Null Category")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryModifierTree__uget_logUtil this) (jgetf_FAILURE (CategoryModifierTree__uget_commonStrings this)) this (jgetf_delete (CategoryModifierTree__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


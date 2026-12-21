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
# jclass CategoryPrivateTree extends Object
# jfield CategoryPrivateTree logUtil categoryFactoryInterface
global CategoryPrivateTree__sinit = 0:i64
# jsig CategoryPrivateTree__clinit -> i64
fn CategoryPrivateTree__clinit ()
    returning i64
    if ((deref CategoryPrivateTree__sinit) != 0:i64)
        return 0:i64
    CategoryPrivateTree__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryPrivateTree__initFields i64 -> i64
fn CategoryPrivateTree__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryPrivateTree__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryPrivateTree__init_1 i64 i64 -> i64
fn CategoryPrivateTree__init_1 (this p_categoryFactoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    local l_categoryFactoryInterface : i64 = p_categoryFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPrivateTree__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (CategoryPrivateTree__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jr_str "CategoryPrivateTree(CategoryFactoryInterface categoryFactoryInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (CategoryPrivateTree__uset_categoryFactoryInterface this (deref l_categoryFactoryInterface))
    return 0:i64
# jsig CategoryPrivateTree__new_1 i64 -> i64
fn CategoryPrivateTree__new_1 (p_categoryFactoryInterface)
    returning i64
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    (CategoryPrivateTree__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPrivateTree) (deref jsize_CategoryPrivateTree))
    (CategoryPrivateTree__init_1 (deref this) p_categoryFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPrivateTree__m_save_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryPrivateTree__m_save_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryPrivateTree__uget_logUtil this) (jr_concat (jr_str "Saving Category File: ") (jr_strOf (jm_getFilePath_0 (deref l_categoryInterface)))) this (jr_str "save()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_document : i64 = (jm_toXmlDoc_0 (CategoryComponent__new_1 (deref l_categoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cryptFileWriter : i64 = (CryptFileWriter__new_2 (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hUO (deref l_cryptFileWriter) (jm_getFilePath_0 (deref l_categoryInterface)) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryPrivateTree__uget_logUtil this) (jr_str "end") this (jr_str "save()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CategoryPrivateTree__m_delete_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryPrivateTree__m_delete_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    if (jt (jm_isLeaf_0 (deref l_categoryInterface)))
        local l_categoryFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hU (jm_getFilePath_0 (deref l_categoryInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_delete_0 (deref l_categoryFile)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CategoryPrivateTree__uget_logUtil this) (jr_concat (jr_str "Removed: ") (jr_strOf (jm_getFilePath_0 (deref l_categoryInterface)))) this (jr_str "delete(CategoryInterface)"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryPrivateTree__uget_logUtil this) (jr_str "Not a leaf unable to remove") this (jr_str "delete(CategoryInterface)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64


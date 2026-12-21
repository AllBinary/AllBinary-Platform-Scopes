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
# jclass CategoryLoader extends CategoryModifierTree implements CategoryLoaderInterface
# jfield CategoryLoader logUtil
global CategoryLoader__sinit = 0:i64
# jsig CategoryLoader__clinit -> i64
fn CategoryLoader__clinit ()
    returning i64
    if ((deref CategoryLoader__sinit) != 0:i64)
        return 0:i64
    CategoryLoader__sinit = 1:i64
    (CategoryModifierTree__clinit)
    return 0:i64
# jsig CategoryLoader__initFields i64 -> i64
fn CategoryLoader__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryLoader__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__init_1 i64 i64 -> i64
fn CategoryLoader__init_1 (this p_categoryFactoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    local l_categoryFactoryInterface : i64 = p_categoryFactoryInterface
    (CategoryModifierTree__init_1 this (deref l_categoryFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryLoader__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryLoader__uget_logUtil this) (jgetf_START (CategoryLoader__uget_commonStrings this)) this (jr_str "CategoryLoader(CategoryFactoryInterface categoryFactoryInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CategoryLoader__new_1 i64 -> i64
fn CategoryLoader__new_1 (p_categoryFactoryInterface)
    returning i64
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    (CategoryLoader__clinit)
    local this : i64 = (jnew (deref jcid_CategoryLoader) (deref jsize_CategoryLoader))
    (CategoryLoader__init_1 (deref this) p_categoryFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryLoader__m_getDoc_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryLoader__m_getDoc_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    loop ()
        if (jt (jb ((jm_getPath_1__hU (jm_getProperties_0 (deref l_categoryInterface)) (jm_getHierarchy_0 (deref l_categoryInterface))) != 0:i64)))
            if (jt (jb ((jm_getLevel_0 (jm_getHierarchy_0 (deref l_categoryInterface))) == 1:i64)))
                local l_rootAbFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hU (jm_getRootFilePath_0 (deref l_categoryInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jnot (jm_isDirectory_0 (deref l_rootAbFile))))
                    (jm_mkdirs_0 (deref l_rootAbFile))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jnot (jm_isDirectory_0 (deref l_rootAbFile))))
                        (jthrow (Exception__new_1 (jr_str "Could Not Create Directory")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_save_1__hO__xCategoryInterface this (deref l_categoryInterface))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            local l_fileAbPath : i64 = (jm_getFilePath_0 (deref l_categoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptFileReader : i64 = (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (CategoryData__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            local l_document : i64 = (DomDocumentHelper__s_create_1__hU (jm_get_1__hO__xAbPath (deref l_cryptFileReader) (deref l_fileAbPath)))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_document)
        else
            (jthrow (Exception__new_1 (jr_str "Null Category")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            loop ()
                (jm_log_0 (deref l_categoryInterface))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e2 : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jr_str "Could Not Log Category") this (jr_str "getDoc") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jr_str "getDoc") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_get_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryLoader__m_get_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    loop ()
        local l_document : i64 = (jm_getDoc_1__hO__xCategoryInterface this (deref l_categoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (CategoryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_addProperties_2__hOU this (deref l_categoryInterface) (jm_getChildNodes_0 (deref l_categoryNode)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_get_1__pO__xDocument i64 i64 -> i64
fn CategoryLoader__m_get_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_categoryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (CategoryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        local l_loadedCategoryInterface : i64 = (jm_getRootInstanceFromNode_1__hO__xNode (CategoryLoader__uget_categoryFactoryInterface this) (deref l_categoryNode))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_addProperties_2__hOU this (deref l_loadedCategoryInterface) (jm_getChildNodes_0 (deref l_categoryNode)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_getAll_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryLoader__m_getAll_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    loop ()
        local l_document : i64 = (jm_getDoc_1__hO__xCategoryInterface this (deref l_categoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getAll_1__hO__xDocument this (deref l_document))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_getAll_1__pO__xDocument i64 i64 -> i64
fn CategoryLoader__m_getAll_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_categoryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (CategoryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        local l_loadedCategoryInterface : i64 = (jm_getRootInstanceFromNode_1__hO__xNode (CategoryLoader__uget_categoryFactoryInterface this) (deref l_categoryNode))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_addProperties_2__hOU this (deref l_loadedCategoryInterface) (jm_getChildNodes_0 (deref l_categoryNode)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_getAll_2__pOO__xCategoryInterface_NodeList i64 i64 i64 -> i64
fn CategoryLoader__m_getAll_2__pOO__xCategoryInterface_NodeList (this p_parentCategoryInterface p_categoryNodeList)
    returning i64
    let this = (jI this)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryNodeList = (jI p_categoryNodeList)
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryNodeList : i64 = p_categoryNodeList
    loop ()
        if (jt (jb ((deref l_categoryNodeList) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N75635 : bool = true
            loop ()
                if (not (deref jfirst_N75635))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N75635 = false
                if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_categoryNodeList))))))
                    break;
                local l_categoryNode : i64 = (jm_item_1__hI (deref l_categoryNodeList) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((deref l_categoryNode) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_categoryNode)) (jgetf_NAME (CategoryData__s_getInstance_0))) == 0:i64))))))
                    local l_categoryInterface : i64 = (jm_getInstance_3__hUOO (CategoryLoader__uget_categoryFactoryInterface this) (jm_getRoot_0 (jm_getHierarchy_0 (deref l_parentCategoryInterface))) (deref l_parentCategoryInterface) (deref l_categoryNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_addChild_1__hO__xCategoryInterface (deref l_parentCategoryInterface) (deref l_categoryInterface))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_parentCategoryInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryLoader__m_addProperties_2__pOO__xCategoryInterface_NodeList i64 i64 i64 -> i64
fn CategoryLoader__m_addProperties_2__pOO__xCategoryInterface_NodeList (this p_loadedCategoryInterface p_categoryNodeList)
    returning i64
    let this = (jI this)
    let p_loadedCategoryInterface = (jI p_loadedCategoryInterface)
    let p_categoryNodeList = (jI p_categoryNodeList)
    local l_loadedCategoryInterface : i64 = p_loadedCategoryInterface
    local l_categoryNodeList : i64 = p_categoryNodeList
    loop ()
        if (jt (jb ((deref l_categoryNodeList) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N76291 : bool = true
            loop ()
                if (not (deref jfirst_N76291))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N76291 = false
                if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_categoryNodeList))))))
                    break;
                local l_categoryNode : i64 = (jm_item_1__hI (deref l_categoryNodeList) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((deref l_categoryNode) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_categoryNode)) (jgetf_NAME (CategoryData__s_getInstance_0))) == 0:i64))))))
                    local l_categoryPropertiesInterface : i64 = (CategoryProperties__new_1 (deref l_categoryNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_addChildProperty_1__hO__xCategoryPropertiesInterface (deref l_loadedCategoryInterface) (deref l_categoryPropertiesInterface))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_loadedCategoryInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryLoader__uget_logUtil this) (jgetf_FAILURE (CategoryLoader__uget_commonStrings this)) this (jgetf_GET (CategoryLoader__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.business.category
# jclass Category extends Object implements CategoryInterface
# jfield Category logUtil commonStrings categoryHierarchyInterface categoryPropertiesInterface childCategoryVector typeVector PROPERTIES CATEGORY
global Category__sinit = 0:i64
global Category__sv_NOT_ROOT = 0:i64
# jsig Category__sget_NOT_ROOT -> i64
fn Category__sget_NOT_ROOT ()
    returning i64
    (Category__clinit)
    return (deref Category__sv_NOT_ROOT)
# jsig Category__sset_NOT_ROOT i64 -> i64
fn Category__sset_NOT_ROOT (v)
    returning i64
    let v = (jI v)
    (Category__clinit)
    Category__sv_NOT_ROOT = v
    return v
# jsig Category__clinit -> i64
fn Category__clinit ()
    returning i64
    if ((deref Category__sinit) != 0:i64)
        return 0:i64
    Category__sinit = 1:i64
    (Object__clinit)
    Category__sv_NOT_ROOT = (jr_str "This is not the root so it has no file path.")
    return 0:i64
# jsig Category__initFields i64 -> i64
fn Category__initFields (this)
    returning i64
    let this = (jI this)
    (Category__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_childCategoryVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_typeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_PROPERTIES this (Integer__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_CATEGORY this (Integer__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Category__init_1 i64 i64 -> i64
fn Category__init_1 (this p_categoryPropertiesFactoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (Category__uget_logUtil this) (jgetf_CONSTRUCTOR (Category__uget_commonStrings this)) this (jr_str "Category(CategoryPropertiesFactoryInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Category__uset_categoryPropertiesInterface this (jm_getInstance_0 (deref l_categoryPropertiesFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_categoryHierarchyInterface this (CategoryHierarchy__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Category__new_1 i64 -> i64
fn Category__new_1 (p_categoryPropertiesFactoryInterface)
    returning i64
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    (Category__clinit)
    local this : i64 = (jnew (deref jcid_Category) (deref jsize_Category))
    (Category__init_1 (deref this) p_categoryPropertiesFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Category__init_2 i64 i64 i64 -> i64
fn Category__init_2 (this p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    local l_level : i64 = p_level
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__initFields this)
    (Category__uset_categoryPropertiesInterface this (jm_getInstance_0 (deref l_categoryPropertiesFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_categoryHierarchyInterface this (CategoryHierarchy__new_3 this this (deref l_level)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Category__new_2 i64 i64 -> i64
fn Category__new_2 (p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    (Category__clinit)
    local this : i64 = (jnew (deref jcid_Category) (deref jsize_Category))
    (Category__init_2 (deref this) p_categoryPropertiesFactoryInterface p_level)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Category__init_3 i64 i64 i64 i64 -> i64
fn Category__init_3 (this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__initFields this)
    (Category__uset_categoryPropertiesInterface this (jm_getInstance_0 (deref l_categoryPropertiesFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Category__uset_categoryHierarchyInterface this (CategoryHierarchy__new_2 (deref l_rootCategoryInterface) (deref l_parentCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Category__new_3 i64 i64 i64 -> i64
fn Category__new_3 (p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    (Category__clinit)
    local this : i64 = (jnew (deref jcid_Category) (deref jsize_Category))
    (Category__init_3 (deref this) p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Category__m_getKey_0 i64 -> i64
fn Category__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getKey_0 (Category__uget_categoryPropertiesInterface this))
# jsig Category__m_getRootFilePath_0 i64 -> i64
fn Category__m_getRootFilePath_0 (this)
    returning i64
    let this = (jI this)
    local l_rootAbPath : i64 = (AbPath__new_2 (Category__uget_NOT_ROOT this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_categoryInterface : i64 = (jm_getRoot_0 (Category__uget_categoryHierarchyInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isRoot_0 (jm_getProperties_0 (deref l_categoryInterface))))
        local l_rootCategoryPropertiesInterface : i64 = (jm_getProperties_0 (deref l_categoryInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_rootAbPath = (jm_getRootFilePath_0 (deref l_rootCategoryPropertiesInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_rootAbPath)
# jsig Category__m_getFilePath_0 i64 -> i64
fn Category__m_getFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (AbPath__new_2 (jr_concat (jm_toString_0 (jm_getRootFilePath_0 this)) (jm_toString_0 (jm_getPath_1__hO (jm_getProperties_0 this) (jm_getHierarchy_0 this)))) (jm_getFileName_0 (jm_getProperties_0 this)))
# jsig Category__m_getWebAppPath_0 i64 -> i64
fn Category__m_getWebAppPath_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryInterface : i64 = (jm_getRoot_0 (Category__uget_categoryHierarchyInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getWebAppPath_0 (jm_getProperties_0 (deref l_categoryInterface)))
# jsig Category__m_getPath_0 i64 -> i64
fn Category__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPath_1__hO (Category__uget_categoryPropertiesInterface this) (Category__uget_categoryHierarchyInterface this))
# jsig Category__m_addChildProperty_1__pO__xCategoryPropertiesInterface i64 i64 -> i64
fn Category__m_addChildProperty_1__pO__xCategoryPropertiesInterface (this p_categoryPropertiesInterface)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    local l_categoryPropertiesInterface : i64 = p_categoryPropertiesInterface
    (jm_add_1__hO (Category__uget_typeVector this) (Category__uget_PROPERTIES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_add_1__hO__xCategoryPropertiesInterface (Category__uget_childCategoryVector this) (deref l_categoryPropertiesInterface))
# jsig Category__m_addChild_1__pO__xCategoryInterface i64 i64 -> i64
fn Category__m_addChild_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (jm_removeDuplicateChild_1__hO__xCategoryInterface this (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (Category__uget_logUtil this) (jr_str "adding") this (jr_str "addChild"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_childCategoryHierarchyInterface : i64 = (jm_getHierarchy_0 (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setParent_1__hO (deref l_childCategoryHierarchyInterface) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRoot_1__hU (deref l_childCategoryHierarchyInterface) (jm_getRoot_0 (jm_getHierarchy_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHierarchy_1__hO__xCategoryHierarchyInterface (deref l_categoryInterface) (deref l_childCategoryHierarchyInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (Category__uget_typeVector this) (Category__uget_CATEGORY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_add_1__hO__xCategoryInterface (Category__uget_childCategoryVector this) (deref l_categoryInterface))
# jsig Category__m_getChildNodes_0 i64 -> i64
fn Category__m_getChildNodes_0 (this)
    returning i64
    let this = (jI this)
    return (Category__uget_childCategoryVector this)
# jsig Category__m_removeChild_1__pO__xCategoryInterface i64 i64 -> i64
fn Category__m_removeChild_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    local l_removalVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bool_return : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (Category__uget_childCategoryVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75123 : bool = true
    loop ()
        if (not (deref jfirst_N75123))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75123 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((Category__uget_CATEGORY this) == (jm_get_1__hI (Category__uget_typeVector this) (deref l_index)))))
            local l_anyType : i64 = (jm_get_1__hI (Category__uget_childCategoryVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_currentCategoryInterface : i64 = (deref l_anyType)
            if (jt (jb ((jm_compareTo_1__hS (jm_getValue_0 (jm_getProperties_0 (deref l_currentCategoryInterface))) (jm_getValue_0 (jm_getProperties_0 (deref l_categoryInterface)))) == 0:i64)))
                (jm_add_1__hO__xCategoryInterface (deref l_removalVector) (deref l_currentCategoryInterface))
                if ((deref jexc) != 0:i64)
                    break;
                l_bool_return = 1:i64
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removal_1__hO__xBasicArrayList this (deref l_removalVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bool_return)
# jsig Category__m_removal_1__pO__xBasicArrayList i64 i64 -> i64
fn Category__m_removal_1__pO__xBasicArrayList (this p_removalVector)
    returning i64
    let this = (jI this)
    let p_removalVector = (jI p_removalVector)
    local l_removalVector : i64 = p_removalVector
    local l_removalSize : i64 = (jm_size_0 (deref l_removalVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75627 : bool = true
    loop ()
        if (not (deref jfirst_N75627))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75627 = false
        if (not (jt (jb ((deref l_index) < (deref l_removalSize)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_removalVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_objectIndex : i64 = (jm_indexOf_1__hO__xAny (Category__uget_childCategoryVector this) (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAt_1 (Category__uget_typeVector this) (deref l_objectIndex))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeAt_1 (Category__uget_childCategoryVector this) (deref l_objectIndex))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Category__m_removeDuplicateChild_1__pO__xCategoryInterface i64 i64 -> i64
fn Category__m_removeDuplicateChild_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    local l_removalVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bool_return : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (Category__uget_childCategoryVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76047 : bool = true
    loop ()
        if (not (deref jfirst_N76047))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76047 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (Category__uget_childCategoryVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((Category__uget_PROPERTIES this) == (jm_get_1__hI (Category__uget_typeVector this) (deref l_index)))))
            local l_categoryPropertiesInterface : i64 = (deref l_anyType)
            if (jt (jb ((jm_compareTo_1__hS (jm_getValue_0 (jm_getProperties_0 (deref l_categoryInterface))) (jm_getValue_0 (deref l_categoryPropertiesInterface))) == 0:i64)))
                (jm_add_1__hO__xCategoryPropertiesInterface (deref l_removalVector) (deref l_categoryPropertiesInterface))
                if ((deref jexc) != 0:i64)
                    break;
                l_bool_return = 1:i64
                break;
            _;
        else
            if (jt (jb ((Category__uget_CATEGORY this) == (jm_get_1__hI (Category__uget_typeVector this) (deref l_index)))))
                local l_existingCategoryInterface : i64 = (deref l_anyType)
                local l_categoryPropertiesInterface : i64 = (jm_getProperties_0 (deref l_existingCategoryInterface))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getValue_0 (jm_getProperties_0 (deref l_categoryInterface))) (jm_getValue_0 (deref l_categoryPropertiesInterface))) == 0:i64)))
                    (jm_add_1__hO__xCategoryInterface (deref l_removalVector) (deref l_existingCategoryInterface))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_bool_return = 1:i64
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removal_1__hO__xBasicArrayList this (deref l_removalVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bool_return)
# jsig Category__m_isLeaf_0 i64 -> i64
fn Category__m_isLeaf_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((Category__uget_childCategoryVector this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Category Error")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_size_0 (Category__uget_childCategoryVector this)) == 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig Category__m_getProperties_0 i64 -> i64
fn Category__m_getProperties_0 (this)
    returning i64
    let this = (jI this)
    return (Category__uget_categoryPropertiesInterface this)
# jsig Category__m_setProperties_1__pO__xCategoryPropertiesInterface i64 i64 -> i64
fn Category__m_setProperties_1__pO__xCategoryPropertiesInterface (this p_categoryPropertiesInterface)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    local l_categoryPropertiesInterface : i64 = p_categoryPropertiesInterface
    (Category__uset_categoryPropertiesInterface this (deref l_categoryPropertiesInterface))
    return 0:i64
# jsig Category__m_getHierarchy_0 i64 -> i64
fn Category__m_getHierarchy_0 (this)
    returning i64
    let this = (jI this)
    return (Category__uget_categoryHierarchyInterface this)
# jsig Category__m_setHierarchy_1__pO__xCategoryHierarchyInterface i64 i64 -> i64
fn Category__m_setHierarchy_1__pO__xCategoryHierarchyInterface (this p_categoryHierarchyInterface)
    returning i64
    let this = (jI this)
    let p_categoryHierarchyInterface = (jI p_categoryHierarchyInterface)
    local l_categoryHierarchyInterface : i64 = p_categoryHierarchyInterface
    (Category__uset_categoryHierarchyInterface this (deref l_categoryHierarchyInterface))
    return 0:i64
# jsig Category__m_isValid_0 i64 -> i64
fn Category__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (Category__uget_categoryPropertiesInterface this)))))
        return 0:i64
    local l_size : i64 = (jm_size_0 (Category__uget_childCategoryVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77269 : bool = true
    loop ()
        if (not (deref jfirst_N77269))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77269 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (Category__uget_childCategoryVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((Category__uget_PROPERTIES this) == (jm_get_1__hI (Category__uget_typeVector this) (deref l_index)))))
            local l_categoryPropertiesInterface : i64 = (deref l_anyType)
            if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (deref l_categoryPropertiesInterface)))))
                return 0:i64
            _;
        else
            if (jt (jb ((Category__uget_CATEGORY this) == (jm_get_1__hI (Category__uget_typeVector this) (deref l_index)))))
                local l_categoryInterface : i64 = (deref l_anyType)
                if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (deref l_categoryInterface)))))
                    return 0:i64
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig Category__m_toValidationInfoDoc_0 i64 -> i64
fn Category__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Category__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn Category__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig Category__m_validationInfo_0 i64 -> i64
fn Category__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Category__m_toHashMap_0 i64 -> i64
fn Category__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryHashMap : i64 = (jm_toHashMap_0 (Category__uget_categoryPropertiesInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryHashMap)
# jsig Category__m_toVector_0 i64 -> i64
fn Category__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryVector : i64 = (jm_toVector_0 (Category__uget_categoryPropertiesInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_categoryVector) (Category__uget_childCategoryVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryVector)
# jsig Category__m_log_0 i64 -> i64
fn Category__m_log_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Category Name: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getValue_0 (Category__uget_categoryPropertiesInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0APath = "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getPath_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AFile Path: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getFilePath_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (Category__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "log()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


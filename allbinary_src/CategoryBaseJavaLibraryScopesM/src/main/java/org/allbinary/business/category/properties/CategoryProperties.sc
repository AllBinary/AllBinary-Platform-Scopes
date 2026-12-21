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
# jpackage org.allbinary.business.category.properties
# jclass CategoryProperties extends Object implements CategoryPropertiesInterface
# jfield CategoryProperties logUtil category
global CategoryProperties__sinit = 0:i64
global CategoryProperties__sv_MAXDEPTH = 0:i64
# jsig CategoryProperties__sget_MAXDEPTH -> i64
fn CategoryProperties__sget_MAXDEPTH ()
    returning i64
    (CategoryProperties__clinit)
    return (deref CategoryProperties__sv_MAXDEPTH)
# jsig CategoryProperties__sset_MAXDEPTH i64 -> i64
fn CategoryProperties__sset_MAXDEPTH (v)
    returning i64
    let v = (jI v)
    (CategoryProperties__clinit)
    CategoryProperties__sv_MAXDEPTH = v
    return v
# jsig CategoryProperties__clinit -> i64
fn CategoryProperties__clinit ()
    returning i64
    if ((deref CategoryProperties__sinit) != 0:i64)
        return 0:i64
    CategoryProperties__sinit = 1:i64
    (Object__clinit)
    CategoryProperties__sv_MAXDEPTH = 100:i64
    return 0:i64
# jsig CategoryProperties__initFields i64 -> i64
fn CategoryProperties__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryProperties__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryProperties__init_1 i64 i64 -> i64
fn CategoryProperties__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryProperties__initFields this)
    (CategoryProperties__uset_category this (deref l_name))
    return 0:i64
# jsig CategoryProperties__new_1 i64 -> i64
fn CategoryProperties__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (CategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_CategoryProperties) (deref jsize_CategoryProperties))
    (CategoryProperties__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryProperties__init_b_1 i64 i64 -> i64
fn CategoryProperties__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryProperties__initFields this)
    (CategoryProperties__uset_category this (CategoryUtil__s_getNameFromNode_1__hO__xNode (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryProperties__new_b_1 i64 -> i64
fn CategoryProperties__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_CategoryProperties) (deref jsize_CategoryProperties))
    (CategoryProperties__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryProperties__init_c_1 i64 i64 -> i64
fn CategoryProperties__init_c_1 (this p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryProperties__initFields this)
    (CategoryProperties__uset_category this (jr_newString1 (jm_get_1__hS (deref l_categoryPropertiesHashMap) (jgetf_NAME (CategoryData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryProperties__new_c_1 i64 -> i64
fn CategoryProperties__new_c_1 (p_categoryPropertiesHashMap)
    returning i64
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (CategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_CategoryProperties) (deref jsize_CategoryProperties))
    (CategoryProperties__init_c_1 (deref this) p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryProperties__m_isRealRoot_0 i64 -> i64
fn CategoryProperties__m_isRealRoot_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryProperties__m_isRoot_0 i64 -> i64
fn CategoryProperties__m_isRoot_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryProperties__m_getKey_0 i64 -> i64
fn CategoryProperties__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getValue_0 this)
# jsig CategoryProperties__m_getValue_0 i64 -> i64
fn CategoryProperties__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryProperties__uget_category this)
# jsig CategoryProperties__m_getPath_1__pO__xCategoryHierarchyInterface i64 i64 -> i64
fn CategoryProperties__m_getPath_1__pO__xCategoryHierarchyInterface (this p_categoryHierarchyInterface)
    returning i64
    let this = (jI this)
    let p_categoryHierarchyInterface = (jI p_categoryHierarchyInterface)
    local l_categoryHierarchyInterface : i64 = p_categoryHierarchyInterface
    local l_abPathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextParentCategoryInterface : i64 = (jm_getParent_0 (deref l_categoryHierarchyInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (this != (jm_getProperties_0 (deref l_nextParentCategoryInterface)))))
        local l_depthIndex : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_nextParentCategoryInterface) != 0:i64)))
                if (jt (jm_isRealRoot_0 (jm_getProperties_0 (deref l_nextParentCategoryInterface))))
                    break;
                if (jt (jm_isRoot_0 (jm_getProperties_0 (deref l_nextParentCategoryInterface))))
                    (jm_addAt_2__hIS (deref l_list) 0:i64 (jm_toString_0 (jm_getPath_0 (deref l_nextParentCategoryInterface))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_delete_2__hII (deref l_pathStringBuffer) 0:i64 (jm_length_0 (deref l_pathStringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_addAt_2__hIS (deref l_list) 0:i64 (jm_toString_0 (jm_append_1__hU (jm_append_1__hS (deref l_pathStringBuffer) (jgetf_SEPARATOR (deref l_abPathData))) (jm_getValue_0 (jm_getProperties_0 (deref l_nextParentCategoryInterface))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jb ((deref l_nextParentCategoryInterface) == (jm_getParent_0 (jm_getHierarchy_0 (deref l_nextParentCategoryInterface))))))
                    break;
                l_nextParentCategoryInterface = (jm_getParent_0 (jm_getHierarchy_0 (deref l_nextParentCategoryInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                l_depthIndex = (ji ((deref l_depthIndex) + 1:i64))
                if (jt (jb ((deref l_depthIndex) > (CategoryProperties__sget_MAXDEPTH))))
                    (jthrow (Exception__new_1 (jr_str "Probably Major Error")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_delete_2__hII (deref l_pathStringBuffer) 0:i64 (jm_length_0 (deref l_pathStringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (jm_append_1__hS (deref l_pathStringBuffer) (jgetf_SEPARATOR (deref l_abPathData))) (jr_strOf (jm_getValue_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73755 : bool = true
    loop ()
        if (not (deref jfirst_N73755))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73755 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1 (deref l_pathStringBuffer) (jr_strOf (jm_get_1__hI (deref l_list) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_pathStringBuffer) (jgetf_SEPARATOR (deref l_abPathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryProperties__uget_logUtil this) (jr_concat (jr_str "path = ") (jm_toString_0 (deref l_pathStringBuffer))) this (jr_str "getPath"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AbPath__new_2 (jm_toString_0 (deref l_pathStringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig CategoryProperties__m_getFileName_0 i64 -> i64
fn CategoryProperties__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_concat (jr_strOf (jm_getValue_0 this)) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0)))
# jsig CategoryProperties__m_getWebAppPath_0 i64 -> i64
fn CategoryProperties__m_getWebAppPath_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jr_str "Not Root")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryProperties__m_setValue_1__pS i64 i64 -> i64
fn CategoryProperties__m_setValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (CategoryProperties__uset_category this (deref l_value))
    return 0:i64
# jsig CategoryProperties__m_isValid_0 i64 -> i64
fn CategoryProperties__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_returnBoolean : i64 = 0:i64
    if (jt (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (CategoryProperties__uget_category this) 1:i64 (AbSqlData__sget_MAXSTRING)))
        l_returnBoolean = 1:i64
        _;
    return (deref l_returnBoolean)
# jsig CategoryProperties__m_toHashMap_0 i64 -> i64
fn CategoryProperties__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_categoryHashMap) (jgetf_NAME (CategoryData__s_getInstance_0)) (CategoryProperties__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryHashMap)
# jsig CategoryProperties__m_toVector_0 i64 -> i64
fn CategoryProperties__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_categoryVector) (CategoryProperties__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryVector)
# jsig CategoryProperties__m_toValidationInfoDoc_0 i64 -> i64
fn CategoryProperties__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryProperties__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn CategoryProperties__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig CategoryProperties__m_validationInfo_0 i64 -> i64
fn CategoryProperties__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


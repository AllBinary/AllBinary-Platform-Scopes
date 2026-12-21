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
# jclass CategoryRequestHelper extends ModifyTable
# jfield CategoryRequestHelper logUtil pageContext hashMap request categoryLoaderInterface categoryInterface childCategoryInterface transformInfoInterface
global CategoryRequestHelper__sinit = 0:i64
global CategoryRequestHelper__sv_categoryRequest = 0:i64
# jsig CategoryRequestHelper__sget_categoryRequest -> i64
fn CategoryRequestHelper__sget_categoryRequest ()
    returning i64
    (CategoryRequestHelper__clinit)
    return (deref CategoryRequestHelper__sv_categoryRequest)
# jsig CategoryRequestHelper__sset_categoryRequest i64 -> i64
fn CategoryRequestHelper__sset_categoryRequest (v)
    returning i64
    let v = (jI v)
    (CategoryRequestHelper__clinit)
    CategoryRequestHelper__sv_categoryRequest = v
    return v
# jsig CategoryRequestHelper__clinit -> i64
fn CategoryRequestHelper__clinit ()
    returning i64
    if ((deref CategoryRequestHelper__sinit) != 0:i64)
        return 0:i64
    CategoryRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    CategoryRequestHelper__sv_categoryRequest = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "<")) (jgetf_REQUEST (CategoryData__s_getInstance_0))) (jr_str ">")))
    return 0:i64
# jsig CategoryRequestHelper__initFields i64 -> i64
fn CategoryRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__init_2 i64 i64 i64 -> i64
fn CategoryRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryRequestHelper__initFields this)
    loop ()
        (CategoryRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
        if ((deref jexc) != 0:i64)
            break;
        (CategoryRequestHelper__uset_pageContext this (deref l_pageContext))
        (CategoryRequestHelper__uset_hashMap this (deref l_hashMap))
        (jm_getXmlData_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "CategoryRequestHelper()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__new_2 i64 i64 -> i64
fn CategoryRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (CategoryRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_CategoryRequestHelper) (deref jsize_CategoryRequestHelper))
    (CategoryRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryRequestHelper__m_getXmlData_0 i64 -> i64
fn CategoryRequestHelper__m_getXmlData_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_map : i64 = (jm_getParameterMap_0 (CategoryRequestHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryData : i64 = (CategoryData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keys : i64 = (jm_keySet_0 (deref l_map))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_keys))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        if (jt (jb ((deref l_size) > 0:i64)))
            local l_xmlRequest : i64 = (jr_aget (deref l_keyArray) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 1:i64
            loop ()
                if (jt (jb ((jt (jb ((deref l_index) < (deref l_size)))) and (jt (jnot (jm_startsWith_1__hS (deref l_xmlRequest) (CategoryRequestHelper__sget_categoryRequest)))))))
                    l_xmlRequest = (jr_aget (deref l_keyArray) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_startsWith_1__hS (deref l_xmlRequest) (CategoryRequestHelper__sget_categoryRequest)))
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_xmlRequest) this (jr_str "getXmlData()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_xmlRequest))
            if ((deref jexc) != 0:i64)
                break;
            local l_requestNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_REQUEST (deref l_categoryData)) (jm_getChildNodes_0 (deref l_document)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document)) this (jr_str "getXmlData()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_setCategoryLoader_1__hO__xNode this (deref l_requestNode))
            if ((deref jexc) != 0:i64)
                break;
            local l_parentCategoryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_PARENT (deref l_categoryData)) (jm_getChildNodes_0 (deref l_requestNode)))
            if ((deref jexc) != 0:i64)
                break;
            local l_categoryNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (deref l_categoryData)) (jm_getChildNodes_0 (deref l_parentCategoryNode)))
            if ((deref jexc) != 0:i64)
                break;
            (CategoryRequestHelper__uset_categoryInterface this (jm_getRootInstanceFromNode_1__hO__xNode (StoreCategoryFactory__new_1 (CategoryRequestHelper__uget_transformInfoInterface this)) (deref l_categoryNode)))
            if ((deref jexc) != 0:i64)
                break;
            (CategoryRequestHelper__uset_categoryInterface this (jm_get_1__hO (CategoryRequestHelper__uget_categoryLoaderInterface this) (CategoryRequestHelper__uget_categoryInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_log_0 (CategoryRequestHelper__uget_categoryInterface this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (jr_str "Loaded Parent Category") this (jr_str "getXmlData()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_childCategoryNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (jgetf_NAME (deref l_categoryData)) (jm_getChildNodes_0 (deref l_requestNode)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_childCategoryNode) != 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (jr_str "Loading Child Category") this (jr_str "getXmlData()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (CategoryRequestHelper__uset_childCategoryInterface this (jm_getInstance_1__hO__xNode (StoreCategoryFactory__new_1 (CategoryRequestHelper__uget_transformInfoInterface this)) (deref l_childCategoryNode)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_log_0 (CategoryRequestHelper__uget_childCategoryInterface this))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (jr_str "Loaded Child Category") this (jr_str "getXmlData()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                (CategoryRequestHelper__uset_childCategoryInterface this (CategoryRequestHelper__uget_categoryInterface this))
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "getXmlData()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__m_setCategoryLoader_1__pO__xNode i64 i64 -> i64
fn CategoryRequestHelper__m_setCategoryLoader_1__pO__xNode (this p_requestNode)
    returning i64
    let this = (jI this)
    let p_requestNode = (jI p_requestNode)
    local l_requestNode : i64 = p_requestNode
    local l_storeNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (StoreFrontData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_requestNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeNameNode) != 0:i64)))
        local l_storeName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_storeNameNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_storeName) != 0:i64)))
            local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (CategoryRequestHelper__uset_transformInfoInterface this (TransformInfoBasic__new_3 (deref l_storeFrontInterface) (CategoryRequestHelper__uget_hashMap this) (CategoryRequestHelper__uget_pageContext this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((CategoryRequestHelper__uget_transformInfoInterface this) == 0:i64)))
                (jthrow (Exception__new_1 (jr_str "TransformInfo null")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            local l_storeCategoryFactory : i64 = (StoreCategoryFactory__new_1 (CategoryRequestHelper__uget_transformInfoInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (CategoryRequestHelper__uset_categoryLoaderInterface this (CategoryLoaderFactory__s_getInstance_1__hO__xStoreCategoryFactory (deref l_storeCategoryFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "Store Name Error: ") (deref l_storeName))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CategoryRequestHelper__m_insert_0 i64 -> i64
fn CategoryRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Added the following to the Category table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (jr_str "inserting") this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_insert_2__hOO (CategoryRequestHelper__uget_categoryLoaderInterface this) (CategoryRequestHelper__uget_categoryInterface this) (CategoryRequestHelper__uget_childCategoryInterface this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add item to Category")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__m_delete_0 i64 -> i64
fn CategoryRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Successfully Removed ") (jgetf_NAME (CategoryData__s_getInstance_0))) (jr_str "=")) (jr_strOf (jm_getPath_0 (CategoryRequestHelper__uget_childCategoryInterface this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (jr_str "Deleting") this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_delete_2__hOO (CategoryRequestHelper__uget_categoryLoaderInterface this) (CategoryRequestHelper__uget_categoryInterface this) (CategoryRequestHelper__uget_childCategoryInterface this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        loop ()
            local l_error : i64 = (jr_concat (jr_str "Failed to remove category: ") (jr_strOf (jm_getPath_0 (CategoryRequestHelper__uget_childCategoryInterface this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_error)
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to remove category and show the path of the failed category")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e2))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (deref l_error)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__m_viewCategory_0 i64 -> i64
fn CategoryRequestHelper__m_viewCategory_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_document : i64 = (jm_toXmlDoc_0 (CategoryComponent__new_1 (CategoryRequestHelper__uget_childCategoryInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_xmlString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_xmlString) this (jr_str "viewCategory()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_xmlString)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to get Category")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "viewCategory()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__m_viewCategories_0 i64 -> i64
fn CategoryRequestHelper__m_viewCategories_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "viewCategories()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view Categories table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "viewCategories()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryRequestHelper__m_update_0 i64 -> i64
fn CategoryRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "New Item Successfully added")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add Item")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CategoryRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


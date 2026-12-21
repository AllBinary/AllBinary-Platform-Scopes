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
# jpackage taghelpers.transform.info
# jclass TransformInfoRequestHelper extends ModifyTable
# jfield TransformInfoRequestHelper logUtil transformInfoInterface
global TransformInfoRequestHelper__sinit = 0:i64
# jsig TransformInfoRequestHelper__clinit -> i64
fn TransformInfoRequestHelper__clinit ()
    returning i64
    if ((deref TransformInfoRequestHelper__sinit) != 0:i64)
        return 0:i64
    TransformInfoRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig TransformInfoRequestHelper__initFields i64 -> i64
fn TransformInfoRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoRequestHelper__init_2 i64 i64 i64 -> i64
fn TransformInfoRequestHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoRequestHelper__initFields this)
    (TransformInfoRequestHelper__uset_transformInfoInterface this (TransformInfoHttpStoreNoManipulation__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoRequestHelper__new_2 i64 i64 -> i64
fn TransformInfoRequestHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoRequestHelper) (deref jsize_TransformInfoRequestHelper))
    (TransformInfoRequestHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoRequestHelper__m_update_0 i64 -> i64
fn TransformInfoRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Updated Successfully")
        local l_hashMapData : i64 = (jm_toHashMap_0 (TransformInfoRequestHelper__uget_transformInfoInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (TransformInfoEntityBuilder__s_getInstance_0) (deref l_hashMapData))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoRequestHelper__m_insert_0 i64 -> i64
fn TransformInfoRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Added TransformInfo Successfully")
        local l_values : i64 = (jm_toVector_0 (TransformInfoRequestHelper__uget_transformInfoInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (TransformInfoEntityBuilder__s_getInstance_0) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoRequestHelper__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoRequestHelper__m_delete_0 i64 -> i64
fn TransformInfoRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Delete Successfully")
        (jm_delete_1__hO__xString (TransformInfoEntityBuilder__s_getInstance_0) (jm_getKey_0 (TransformInfoRequestHelper__uget_transformInfoInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


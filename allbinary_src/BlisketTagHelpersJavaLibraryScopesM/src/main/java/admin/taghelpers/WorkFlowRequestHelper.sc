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
# jclass WorkFlowRequestHelper extends ModifyTable
# jfield WorkFlowRequestHelper logUtil abeClientInformation workFlowInterface
global WorkFlowRequestHelper__sinit = 0:i64
# jsig WorkFlowRequestHelper__clinit -> i64
fn WorkFlowRequestHelper__clinit ()
    returning i64
    if ((deref WorkFlowRequestHelper__sinit) != 0:i64)
        return 0:i64
    WorkFlowRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig WorkFlowRequestHelper__initFields i64 -> i64
fn WorkFlowRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (WorkFlowRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowRequestHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowRequestHelper__init_2 i64 i64 i64 -> i64
fn WorkFlowRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowRequestHelper__initFields this)
    (WorkFlowRequestHelper__uset_workFlowInterface this (jm_getInstance_3__hOOO (NewWorkFlowFactory__s_getInstance_0) (WorkFlowRequestHelper__uget_abeClientInformation this) (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowRequestHelper__new_2 i64 i64 -> i64
fn WorkFlowRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (WorkFlowRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowRequestHelper) (deref jsize_WorkFlowRequestHelper))
    (WorkFlowRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkFlowRequestHelper__m_delete_0 i64 -> i64
fn WorkFlowRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hSS (jm_create2_0 (WorkFlowEntityFactory__s_getInstance_0)) (jm_getName_0 (WorkFlowRequestHelper__uget_workFlowInterface this)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Successfully Removed the workflow with ") (jgetf_NAME (WorkFlowData__s_getInstance_0))) (jr_str "= ")) (jm_getName_0 (WorkFlowRequestHelper__uget_workFlowInterface this))) (jr_str " from "))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (WorkFlowRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        loop ()
            local l_error : i64 = (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Failed to remove workflow with ") (jgetf_NAME (WorkFlowData__s_getInstance_0))) (jr_str "= ")) (jm_getName_0 (WorkFlowRequestHelper__uget_workFlowInterface this))) (jr_str " from "))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (WorkFlowRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jthrow (Exception__new_1 (deref l_e)))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to get data from workflowinterface to set error string")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (WorkFlowRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e2))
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
# jsig WorkFlowRequestHelper__m_insert_0 i64 -> i64
fn WorkFlowRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "New User Successfully added to the Users Table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (WorkFlowRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "add()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add User")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowRequestHelper__uget_commonStrings this)) this (jr_str "add()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowRequestHelper__m_update_0 i64 -> i64
fn WorkFlowRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Updated WorkFlow Successfully")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (WorkFlowRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update WorkFlow")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


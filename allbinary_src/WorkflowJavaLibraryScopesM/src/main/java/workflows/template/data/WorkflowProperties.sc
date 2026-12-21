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
# jpackage workflows.template.data
# jclass WorkflowProperties extends Object
# jfield WorkflowProperties logUtil commonStrings propertiesHashMap
global WorkflowProperties__sinit = 0:i64
# jsig WorkflowProperties__clinit -> i64
fn WorkflowProperties__clinit ()
    returning i64
    if ((deref WorkflowProperties__sinit) != 0:i64)
        return 0:i64
    WorkflowProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WorkflowProperties__initFields i64 -> i64
fn WorkflowProperties__initFields (this)
    returning i64
    let this = (jI this)
    (WorkflowProperties__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkflowProperties__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkflowProperties__init_0 i64 -> i64
fn WorkflowProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkflowProperties__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (WorkflowProperties__uget_logUtil this) (jr_str "Start/Tag") this (jgetf_CONSTRUCTOR (WorkflowProperties__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (WorkflowProperties__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkflowProperties__new_0 -> i64
fn WorkflowProperties__new_0 ()
    returning i64
    (WorkflowProperties__clinit)
    local this : i64 = (jnew (deref jcid_WorkflowProperties) (deref jsize_WorkflowProperties))
    (WorkflowProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkflowProperties__m_getPropertiesHashMap_0 i64 -> i64
fn WorkflowProperties__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (WorkflowProperties__uget_propertiesHashMap this)
# jsig WorkflowProperties__m_doEndTag_0 i64 -> i64
fn WorkflowProperties__m_doEndTag_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (WorkflowProperties__uget_logUtil this) (jr_str "Tag Ended") this (jr_str "doEndTag"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (WorkflowProperties__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TagSupport__sget_EVAL_PAGE)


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
# jpackage org.allbinary.input.automation.actions.script.condition
# jclass TimeIntervalActionScriptCondition extends BasicProfileActionScriptCondition implements TimeIntervalActionScriptConditionInterface
# jfield TimeIntervalActionScriptCondition logUtil timeIntervalActionScriptConditionJPanel timeHelper
global TimeIntervalActionScriptCondition__sinit = 0:i64
global TimeIntervalActionScriptCondition__sv_NAME = 0:i64
# jsig TimeIntervalActionScriptCondition__sget_NAME -> i64
fn TimeIntervalActionScriptCondition__sget_NAME ()
    returning i64
    (TimeIntervalActionScriptCondition__clinit)
    return (deref TimeIntervalActionScriptCondition__sv_NAME)
# jsig TimeIntervalActionScriptCondition__sset_NAME i64 -> i64
fn TimeIntervalActionScriptCondition__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TimeIntervalActionScriptCondition__clinit)
    TimeIntervalActionScriptCondition__sv_NAME = v
    return v
# jsig TimeIntervalActionScriptCondition__clinit -> i64
fn TimeIntervalActionScriptCondition__clinit ()
    returning i64
    if ((deref TimeIntervalActionScriptCondition__sinit) != 0:i64)
        return 0:i64
    TimeIntervalActionScriptCondition__sinit = 1:i64
    (BasicProfileActionScriptCondition__clinit)
    TimeIntervalActionScriptCondition__sv_NAME = (jr_str "Time Interval")
    return 0:i64
# jsig TimeIntervalActionScriptCondition__initFields i64 -> i64
fn TimeIntervalActionScriptCondition__initFields (this)
    returning i64
    let this = (jI this)
    (TimeIntervalActionScriptCondition__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__init_1 i64 i64 -> i64
fn TimeIntervalActionScriptCondition__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptCondition__init_2 this (TimeIntervalActionScriptCondition__sget_NAME) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptCondition__initFields this)
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (TimeIntervalActionScriptConditionData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71645 : bool = true
        loop ()
            if (not (deref jfirst_N71645))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71645 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (TimeIntervalActionScriptConditionData__sget_TIME)) == 0:i64)))
                local l_interval : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setTimeDelayHelper_1__hO__xTimeDelayHelper this (TimeDelayHelper__new_1 (Integer__s_valueOfString_1 (deref l_interval))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jthrow (Exception__new_1 (jr_str "Time Interval Action Script Condition Unknown Node")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Time Interval Action Script Condition Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__new_1 i64 -> i64
fn TimeIntervalActionScriptCondition__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TimeIntervalActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptCondition) (deref jsize_TimeIntervalActionScriptCondition))
    (TimeIntervalActionScriptCondition__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeIntervalActionScriptCondition__init_0 i64 -> i64
fn TimeIntervalActionScriptCondition__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptCondition__init_1 this (TimeIntervalActionScriptCondition__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptCondition__initFields this)
    (jm_setTimeDelayHelper_1__hO__xTimeDelayHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__new_0 -> i64
fn TimeIntervalActionScriptCondition__new_0 ()
    returning i64
    (TimeIntervalActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptCondition) (deref jsize_TimeIntervalActionScriptCondition))
    (TimeIntervalActionScriptCondition__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeIntervalActionScriptCondition__m_init_0 i64 -> i64
fn TimeIntervalActionScriptCondition__m_init_0 (this)
    returning i64
    let this = (jI this)
    (TimeIntervalActionScriptCondition__uset_timeIntervalActionScriptConditionJPanel this (TimeIntervalActionScriptConditionJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__m_showDialog_0 i64 -> i64
fn TimeIntervalActionScriptCondition__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getTimeIntervalActionJDialog_0 (TimeIntervalActionScriptCondition__uget_timeIntervalActionScriptConditionJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__m_toHashMap_0 i64 -> i64
fn TimeIntervalActionScriptCondition__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (TimeIntervalActionScriptConditionData__sget_TIME) (jr_strOfLong (jgetf_delay (TimeIntervalActionScriptCondition__uget_timeHelper this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (TimeIntervalActionScriptCondition__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig TimeIntervalActionScriptCondition__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TimeIntervalActionScriptCondition__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptCondition__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (TimeIntervalActionScriptConditionData__sget_NAME) (jm_toHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig TimeIntervalActionScriptCondition__m_log_0 i64 -> i64
fn TimeIntervalActionScriptCondition__m_log_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (TimeIntervalActionScriptCondition__uget_logUtil this) (jr_concat (jr_str "Time Interval: ") (jr_strOfLong (jgetf_delay (TimeIntervalActionScriptCondition__uget_timeHelper this)))) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeIntervalActionScriptCondition__m_getTimeDelayHelper_0 i64 -> i64
fn TimeIntervalActionScriptCondition__m_getTimeDelayHelper_0 (this)
    returning i64
    let this = (jI this)
    return (TimeIntervalActionScriptCondition__uget_timeHelper this)
# jsig TimeIntervalActionScriptCondition__m_setTimeDelayHelper_1__pO__xTimeDelayHelper i64 i64 -> i64
fn TimeIntervalActionScriptCondition__m_setTimeDelayHelper_1__pO__xTimeDelayHelper (this p_timeHelper)
    returning i64
    let this = (jI this)
    let p_timeHelper = (jI p_timeHelper)
    local l_timeHelper : i64 = p_timeHelper
    (TimeIntervalActionScriptCondition__uset_timeHelper this (deref l_timeHelper))
    return 0:i64
# jsig TimeIntervalActionScriptCondition__m_shouldProcess_1__pO__xLong i64 i64 -> i64
fn TimeIntervalActionScriptCondition__m_shouldProcess_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_timeHelper : i64 = (jm_getTimeDelayHelper_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isTimeTNT_0 (deref l_timeHelper)))
        (jm_setStartTimeTNT_0 (deref l_timeHelper))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BasicProfileActionScriptCondition__m_shouldProcess_1__hO__xLong this (deref l_frame))
    return 0:i64


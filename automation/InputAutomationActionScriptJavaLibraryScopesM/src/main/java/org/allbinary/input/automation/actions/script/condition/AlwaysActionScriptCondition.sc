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
# jclass AlwaysActionScriptCondition extends BasicProfileActionScriptCondition implements AlwaysActionScriptConditionInterface
# jfield AlwaysActionScriptCondition logUtil alwaysActionScriptConditionJPanel isOn
global AlwaysActionScriptCondition__sinit = 0:i64
global AlwaysActionScriptCondition__sv_NAME = 0:i64
# jsig AlwaysActionScriptCondition__sget_NAME -> i64
fn AlwaysActionScriptCondition__sget_NAME ()
    returning i64
    (AlwaysActionScriptCondition__clinit)
    return (deref AlwaysActionScriptCondition__sv_NAME)
# jsig AlwaysActionScriptCondition__sset_NAME i64 -> i64
fn AlwaysActionScriptCondition__sset_NAME (v)
    returning i64
    let v = (jI v)
    (AlwaysActionScriptCondition__clinit)
    AlwaysActionScriptCondition__sv_NAME = v
    return v
# jsig AlwaysActionScriptCondition__clinit -> i64
fn AlwaysActionScriptCondition__clinit ()
    returning i64
    if ((deref AlwaysActionScriptCondition__sinit) != 0:i64)
        return 0:i64
    AlwaysActionScriptCondition__sinit = 1:i64
    (BasicProfileActionScriptCondition__clinit)
    AlwaysActionScriptCondition__sv_NAME = (jr_str "Always On/Off")
    return 0:i64
# jsig AlwaysActionScriptCondition__initFields i64 -> i64
fn AlwaysActionScriptCondition__initFields (this)
    returning i64
    let this = (jI this)
    (AlwaysActionScriptCondition__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptCondition__init_1 i64 i64 -> i64
fn AlwaysActionScriptCondition__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptCondition__init_2 this (AlwaysActionScriptCondition__sget_NAME) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptCondition__initFields this)
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (AlwaysActionScriptConditionData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71526 : bool = true
        loop ()
            if (not (deref jfirst_N71526))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71526 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (AlwaysActionScriptConditionData__sget_IS_ON)) == 0:i64)))
                local l_booleanString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setIsOn_1__hZ this (jm_booleanValue_0 (Boolean__new_1 (deref l_booleanString))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jthrow (Exception__new_1 (jr_str "Action Script Condition Unknown Node")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Action Script Condition Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptCondition__new_1 i64 -> i64
fn AlwaysActionScriptCondition__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (AlwaysActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_AlwaysActionScriptCondition) (deref jsize_AlwaysActionScriptCondition))
    (AlwaysActionScriptCondition__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysActionScriptCondition__init_0 i64 -> i64
fn AlwaysActionScriptCondition__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptCondition__init_1 this (AlwaysActionScriptCondition__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AlwaysActionScriptCondition__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptCondition__new_0 -> i64
fn AlwaysActionScriptCondition__new_0 ()
    returning i64
    (AlwaysActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_AlwaysActionScriptCondition) (deref jsize_AlwaysActionScriptCondition))
    (AlwaysActionScriptCondition__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysActionScriptCondition__m_init_0 i64 -> i64
fn AlwaysActionScriptCondition__m_init_0 (this)
    returning i64
    let this = (jI this)
    (AlwaysActionScriptCondition__uset_alwaysActionScriptConditionJPanel this (AlwaysActionScriptConditionJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptCondition__m_isIsOn_0 i64 -> i64
fn AlwaysActionScriptCondition__m_isIsOn_0 (this)
    returning i64
    let this = (jI this)
    return (AlwaysActionScriptCondition__uget_isOn this)
# jsig AlwaysActionScriptCondition__m_setIsOn_1__pZ i64 i64 -> i64
fn AlwaysActionScriptCondition__m_setIsOn_1__pZ (this p_isOn)
    returning i64
    let this = (jI this)
    let p_isOn = (jI p_isOn)
    local l_isOn : i64 = p_isOn
    (AlwaysActionScriptCondition__uset_isOn this (deref l_isOn))
    return 0:i64
# jsig AlwaysActionScriptCondition__m_showDialog_0 i64 -> i64
fn AlwaysActionScriptCondition__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getAlwaysActionJDialog_0 (AlwaysActionScriptCondition__uget_alwaysActionScriptConditionJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysActionScriptCondition__m_toHashMap_0 i64 -> i64
fn AlwaysActionScriptCondition__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (AlwaysActionScriptConditionData__sget_IS_ON) (jr_strOfBool (jm_isIsOn_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AlwaysActionScriptCondition__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig AlwaysActionScriptCondition__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn AlwaysActionScriptCondition__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptCondition__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (AlwaysActionScriptConditionData__sget_NAME) (jm_toHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig AlwaysActionScriptCondition__m_shouldProcess_1__pO__xLong i64 i64 -> i64
fn AlwaysActionScriptCondition__m_shouldProcess_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    if (jt (jm_isIsOn_0 this))
        return (BasicProfileActionScriptCondition__m_shouldProcess_1__hO__xLong this (deref l_frame))
    return 0:i64
# jsig AlwaysActionScriptCondition__m_log_0 i64 -> i64
fn AlwaysActionScriptCondition__m_log_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AlwaysActionScriptCondition__uget_logUtil this) (jr_concat (jr_str "Is On: ") (jr_strOfBool (jm_isIsOn_0 this))) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


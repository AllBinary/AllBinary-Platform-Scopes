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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass BasicProfileActionScriptInput extends BasicProfileActionScriptProcessor implements ProfileActionScriptInputInterface
# jfield BasicProfileActionScriptInput logUtil inputRobotInterface time
global BasicProfileActionScriptInput__sinit = 0:i64
# jsig BasicProfileActionScriptInput__clinit -> i64
fn BasicProfileActionScriptInput__clinit ()
    returning i64
    if ((deref BasicProfileActionScriptInput__sinit) != 0:i64)
        return 0:i64
    BasicProfileActionScriptInput__sinit = 1:i64
    (BasicProfileActionScriptProcessor__clinit)
    return 0:i64
# jsig BasicProfileActionScriptInput__initFields i64 -> i64
fn BasicProfileActionScriptInput__initFields (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptInput__init_2 i64 i64 i64 -> i64
fn BasicProfileActionScriptInput__init_2 (this p_label p_node)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    local l_label : i64 = p_label
    local l_node : i64 = p_node
    (BasicProfileActionScriptProcessor__init_2 this (deref l_label) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptInput__initFields this)
    (jm_putF_3__hSOS (BasicProfileActionScriptInput__uget_logUtil this) (jr_concat (jgetf_START (BasicProfileActionScriptInput__uget_commonStrings this)) (deref l_label)) this (jgetf_CONSTRUCTOR (BasicProfileActionScriptInput__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (GenericProfileActionScriptInputData__sget_TYPE) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputTypeString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_actionNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (GenericProfileActionScriptInputData__sget_DELAY) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_timeNode) != 0:i64)))
        local l_delayString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_timeNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setTime_1__hI this (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_delayString))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setTime_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setInputRobotInterface_1__hU this (jm_get_1__hS (InputRobotFactory__s_getInstance_0) (deref l_inputTypeString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptInput__new_2 i64 i64 -> i64
fn BasicProfileActionScriptInput__new_2 (p_label p_node)
    returning i64
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    (BasicProfileActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptInput) (deref jsize_BasicProfileActionScriptInput))
    (BasicProfileActionScriptInput__init_2 (deref this) p_label p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptInput__init_1 i64 i64 -> i64
fn BasicProfileActionScriptInput__init_1 (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    (BasicProfileActionScriptProcessor__init_1 this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptInput__initFields this)
    (jm_putF_3__hSOS (BasicProfileActionScriptInput__uget_logUtil this) (jr_concat (jgetf_START (BasicProfileActionScriptInput__uget_commonStrings this)) (deref l_label)) this (jgetf_CONSTRUCTOR (BasicProfileActionScriptInput__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputRobotFactory : i64 = (InputRobotFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_get_0 (deref l_inputRobotFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_iterator : i64 = (jm_iterator_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputRobotInterface_1__hU this (jm_get_1__hO__xString (deref l_inputRobotFactory) (jm_next_0 (deref l_iterator))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTime_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptInput__new_1 i64 -> i64
fn BasicProfileActionScriptInput__new_1 (p_label)
    returning i64
    let p_label = (jI p_label)
    (BasicProfileActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptInput) (deref jsize_BasicProfileActionScriptInput))
    (BasicProfileActionScriptInput__init_1 (deref this) p_label)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptInput__m_getTime_0 i64 -> i64
fn BasicProfileActionScriptInput__m_getTime_0 (this)
    returning i64
    let this = (jI this)
    return (BasicProfileActionScriptInput__uget_time this)
# jsig BasicProfileActionScriptInput__m_setTime_1__pI i64 i64 -> i64
fn BasicProfileActionScriptInput__m_setTime_1__pI (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (BasicProfileActionScriptInput__uset_time this (deref l_time))
    return 0:i64
# jsig BasicProfileActionScriptInput__m_BasicProfileActionScriptInput_toHashMap_0 i64 -> i64
fn BasicProfileActionScriptInput__m_BasicProfileActionScriptInput_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (GenericProfileActionScriptInputData__sget_TYPE) (jm_getName_0 (jm_getInputRobotInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (GenericProfileActionScriptInputData__sget_DELAY) (jr_strOfLong (jm_getTime_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BasicProfileActionScriptInput__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig BasicProfileActionScriptInput__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicProfileActionScriptInput__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (GenericProfileActionScriptInputData__sget_NAME) (jm_BasicProfileActionScriptInput_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig BasicProfileActionScriptInput__m_setInputRobotInterface_1__pO__xInputRobotInterface i64 i64 -> i64
fn BasicProfileActionScriptInput__m_setInputRobotInterface_1__pO__xInputRobotInterface (this p_inputRobotInterface)
    returning i64
    let this = (jI this)
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    (BasicProfileActionScriptInput__uset_inputRobotInterface this (deref l_inputRobotInterface))
    return 0:i64
# jsig BasicProfileActionScriptInput__m_getInputRobotInterface_0 i64 -> i64
fn BasicProfileActionScriptInput__m_getInputRobotInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicProfileActionScriptInput__uget_inputRobotInterface this)
# jsig BasicProfileActionScriptInput__m_toString_0 i64 -> i64
fn BasicProfileActionScriptInput__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BasicProfileActionScriptProcessor__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Input Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getInputRobotInterface_0 this) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getInputRobotInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NULL_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Time: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hI (deref l_stringBuffer) (jm_getTime_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


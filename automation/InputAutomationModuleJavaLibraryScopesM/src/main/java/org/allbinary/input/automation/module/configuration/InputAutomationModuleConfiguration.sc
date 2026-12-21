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
# jpackage org.allbinary.input.automation.module.configuration
# jclass InputAutomationModuleConfiguration extends Object
# jfield InputAutomationModuleConfiguration logUtil commonStrings className name inputAutomationModuleInterface
global InputAutomationModuleConfiguration__sinit = 0:i64
# jsig InputAutomationModuleConfiguration__clinit -> i64
fn InputAutomationModuleConfiguration__clinit ()
    returning i64
    if ((deref InputAutomationModuleConfiguration__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleConfiguration__initFields i64 -> i64
fn InputAutomationModuleConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfiguration__init_0 i64 -> i64
fn InputAutomationModuleConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__initFields this)
    return 0:i64
# jsig InputAutomationModuleConfiguration__new_0 -> i64
fn InputAutomationModuleConfiguration__new_0 ()
    returning i64
    (InputAutomationModuleConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfiguration) (deref jsize_InputAutomationModuleConfiguration))
    (InputAutomationModuleConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfiguration__init_2 i64 i64 i64 -> i64
fn InputAutomationModuleConfiguration__init_2 (this p_abeClientInformation p_node)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_node = (jI p_node)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__initFields this)
    (jm_init_2__hOO__xAbeClientInformationInterface_Node this (deref l_abeClientInformation) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfiguration__new_2 i64 i64 -> i64
fn InputAutomationModuleConfiguration__new_2 (p_abeClientInformation p_node)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_node = (jI p_node)
    (InputAutomationModuleConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfiguration) (deref jsize_InputAutomationModuleConfiguration))
    (InputAutomationModuleConfiguration__init_2 (deref this) p_abeClientInformation p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfiguration__init_3 i64 i64 i64 i64 -> i64
fn InputAutomationModuleConfiguration__init_3 (this p_abeClientInformation p_name p_className)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_name = (jI p_name)
    let p_className = (jI p_className)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_name : i64 = p_name
    local l_className : i64 = p_className
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setClassName_1__hS this (deref l_className))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfiguration__new_3 i64 i64 i64 -> i64
fn InputAutomationModuleConfiguration__new_3 (p_abeClientInformation p_name p_className)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_name = (jI p_name)
    let p_className = (jI p_className)
    (InputAutomationModuleConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfiguration) (deref jsize_InputAutomationModuleConfiguration))
    (InputAutomationModuleConfiguration__init_3 (deref this) p_abeClientInformation p_name p_className)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfiguration__init_1 i64 i64 -> i64
fn InputAutomationModuleConfiguration__init_1 (this p_inputAutomationModuleInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterface = (jI p_inputAutomationModuleInterface)
    local l_inputAutomationModuleInterface : i64 = p_inputAutomationModuleInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__initFields this)
    (jm_setInputAutomationModuleInterface_1__hO__xInputAutomationModuleFactoryInterface this (deref l_inputAutomationModuleInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setClassName_1__hS this (jr_classNameOf (InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfiguration__new_1 i64 -> i64
fn InputAutomationModuleConfiguration__new_1 (p_inputAutomationModuleInterface)
    returning i64
    let p_inputAutomationModuleInterface = (jI p_inputAutomationModuleInterface)
    (InputAutomationModuleConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleConfiguration) (deref jsize_InputAutomationModuleConfiguration))
    (InputAutomationModuleConfiguration__init_1 (deref this) p_inputAutomationModuleInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleConfiguration__m_init_2__pOO__xAbeClientInformationInterface_Node i64 i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_init_2__pOO__xAbeClientInformationInterface_Node (this p_abeClientInformation p_node)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_node = (jI p_node)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_node : i64 = p_node
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_nodeList) != 0:i64)))
        local l_classNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (DynamicObjectData__sget_NAME) (deref l_nodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_classNameNode) != 0:i64)))
            (jm_setClassName_1__hS this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_classNameNode)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_init_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_str "Class Node Null") this (jgetf_INIT (InputAutomationModuleConfiguration__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (InputAutomationData__sget_NAME) (jr_str " Node Has No Children")) this (jr_str "Contructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputAutomationModuleConfiguration__m_init_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_init_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    loop ()
        (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (jr_str "Name: ") (InputAutomationModuleConfiguration__u_getName_0 this)) this (jgetf_INIT (InputAutomationModuleConfiguration__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (jr_str "ClassName: ") (InputAutomationModuleConfiguration__uget_className this)) this (jgetf_INIT (InputAutomationModuleConfiguration__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setInputAutomationModuleInterface_1__hO__xInputAutomationModuleFactoryInterface this (jm_getInstance_2__hOO (jm_getInstance_0 (AbeFactory__s_getInstance_0)) (deref l_abeClientInformation) (InputAutomationModuleConfiguration__u_getClassName_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationModuleConfiguration__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationModuleConfiguration__uget_commonStrings this)) this (jgetf_INIT (InputAutomationModuleConfiguration__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleConfiguration__m_toDomNode_1__pO__xDocument i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_toDomNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (InputAutomationModuleData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_classNameNode : i64 = (ModDomHelper__s_createTextNode_3__hOSO (deref l_document) (DynamicObjectData__sget_NAME) (jm_getClassName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_classNameNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig InputAutomationModuleConfiguration__m_getName_0 i64 -> i64
fn InputAutomationModuleConfiguration__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleConfiguration__uget_name this)
# jsig InputAutomationModuleConfiguration__m_setName_1__pS i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (jr_str "Name: ") (deref l_name)) this (jr_str "setName"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__uset_name this (deref l_name))
    return 0:i64
# jsig InputAutomationModuleConfiguration__m_getClassName_0 i64 -> i64
fn InputAutomationModuleConfiguration__m_getClassName_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleConfiguration__uget_className this)
# jsig InputAutomationModuleConfiguration__m_setClassName_1__pS i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_setClassName_1__pS (this p_className)
    returning i64
    let this = (jI this)
    let p_className = (jI p_className)
    local l_className : i64 = p_className
    (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (jr_str "ClassName : ") (deref l_className)) this (jr_str "setClassName"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__uset_className this (deref l_className))
    return 0:i64
# jsig InputAutomationModuleConfiguration__m_getInputAutomationModuleInterface_0 i64 -> i64
fn InputAutomationModuleConfiguration__m_getInputAutomationModuleInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface this)
# jsig InputAutomationModuleConfiguration__m_setInputAutomationModuleInterface_1__pO__xInputAutomationModuleFactoryInterface i64 i64 -> i64
fn InputAutomationModuleConfiguration__m_setInputAutomationModuleInterface_1__pO__xInputAutomationModuleFactoryInterface (this p_inputAutomationModuleInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterface = (jI p_inputAutomationModuleInterface)
    local l_inputAutomationModuleInterface : i64 = p_inputAutomationModuleInterface
    (jm_putF_3__hSOS (InputAutomationModuleConfiguration__uget_logUtil this) (jr_concat (jr_str "InputAutomationModuleFactoryInterface : ") (jr_strOf (deref l_inputAutomationModuleInterface))) this (jr_str "setInputAutomationModuleInterface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleConfiguration__uset_inputAutomationModuleInterface this (deref l_inputAutomationModuleInterface))
    (jm_setName_1__hS this (jm_getName_0 (InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


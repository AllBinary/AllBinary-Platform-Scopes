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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
# jclass GenericProfileActionScript extends DefaultMutableTreeNode implements ProfileActionScriptNodeInterface
# jfield GenericProfileActionScript logUtil commonStrings genericProfileActionJPanel profileActionConditionInterfaceVector
global GenericProfileActionScript__sinit = 0:i64
global GenericProfileActionScript__sv_NAME = 0:i64
# jsig GenericProfileActionScript__sget_NAME -> i64
fn GenericProfileActionScript__sget_NAME ()
    returning i64
    (GenericProfileActionScript__clinit)
    return (deref GenericProfileActionScript__sv_NAME)
# jsig GenericProfileActionScript__sset_NAME i64 -> i64
fn GenericProfileActionScript__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScript__clinit)
    GenericProfileActionScript__sv_NAME = v
    return v
# jsig GenericProfileActionScript__clinit -> i64
fn GenericProfileActionScript__clinit ()
    returning i64
    if ((deref GenericProfileActionScript__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScript__sinit = 1:i64
    (DefaultMutableTreeNode__clinit)
    GenericProfileActionScript__sv_NAME = (jr_str "Root")
    return 0:i64
# jsig GenericProfileActionScript__initFields i64 -> i64
fn GenericProfileActionScript__initFields (this)
    returning i64
    let this = (jI this)
    (GenericProfileActionScript__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScript__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScript__init_2 i64 i64 i64 -> i64
fn GenericProfileActionScript__init_2 (this p_genericProfileActionJPanel p_node)
    returning i64
    let this = (jI this)
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_node = (jI p_node)
    local l_genericProfileActionJPanel : i64 = p_genericProfileActionJPanel
    local l_node : i64 = p_node
    (DefaultMutableTreeNode__init_1 this (GenericProfileActionScript__uget_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScript__initFields this)
    (GenericProfileActionScript__uset_genericProfileActionJPanel this (deref l_genericProfileActionJPanel))
    (jm_setProfileActionConditionInterfaceVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionScriptNode : i64 = (DomSearchHelper__s_getNode_2__hSU (GenericProfileActionData__sget_SCRIPT) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionScriptNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionScriptNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71719 : bool = true
        loop ()
            if (not (deref jfirst_N71719))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71719 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_actionConditionNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getNodeType_0 (deref l_actionConditionNode)) == (Node__sget_ELEMENT_NODE))))
                (jm_addCondition_1__hU this (ProfileActionScriptConditionFactory__s_getInstance_1__hO__xNode (deref l_actionConditionNode)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Profile Action Script Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericProfileActionScript__new_2 i64 i64 -> i64
fn GenericProfileActionScript__new_2 (p_genericProfileActionJPanel p_node)
    returning i64
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    let p_node = (jI p_node)
    (GenericProfileActionScript__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScript) (deref jsize_GenericProfileActionScript))
    (GenericProfileActionScript__init_2 (deref this) p_genericProfileActionJPanel p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionScript__init_1 i64 i64 -> i64
fn GenericProfileActionScript__init_1 (this p_genericProfileActionJPanel)
    returning i64
    let this = (jI this)
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    local l_genericProfileActionJPanel : i64 = p_genericProfileActionJPanel
    (DefaultMutableTreeNode__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScript__initFields this)
    (GenericProfileActionScript__uset_genericProfileActionJPanel this (deref l_genericProfileActionJPanel))
    (jm_setProfileActionConditionInterfaceVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScript__new_1 i64 -> i64
fn GenericProfileActionScript__new_1 (p_genericProfileActionJPanel)
    returning i64
    let p_genericProfileActionJPanel = (jI p_genericProfileActionJPanel)
    (GenericProfileActionScript__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScript) (deref jsize_GenericProfileActionScript))
    (GenericProfileActionScript__init_1 (deref this) p_genericProfileActionJPanel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileActionScript__m_addCondition_1__pO__xProfileActionScriptNodeInterface i64 i64 -> i64
fn GenericProfileActionScript__m_addCondition_1__pO__xProfileActionScriptNodeInterface (this p_profileActionScriptNodeInterface)
    returning i64
    let this = (jI this)
    let p_profileActionScriptNodeInterface = (jI p_profileActionScriptNodeInterface)
    local l_profileActionScriptNodeInterface : i64 = p_profileActionScriptNodeInterface
    (jm_putF_3__hSOS (GenericProfileActionScript__uget_logUtil this) (jgetf_START (GenericProfileActionScript__uget_commonStrings this)) this (jr_str "addCondition"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptNodeInterface (jm_getProfileActionConditionInterfaceVector_0 this) (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptNodeInterface this (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScript__m_removeCondition_1__pO__xProfileActionScriptNodeInterface i64 i64 -> i64
fn GenericProfileActionScript__m_removeCondition_1__pO__xProfileActionScriptNodeInterface (this p_profileActionScriptNodeInterface)
    returning i64
    let this = (jI this)
    let p_profileActionScriptNodeInterface = (jI p_profileActionScriptNodeInterface)
    local l_profileActionScriptNodeInterface : i64 = p_profileActionScriptNodeInterface
    (jm_putF_3__hSOS (GenericProfileActionScript__uget_logUtil this) (jgetf_START (GenericProfileActionScript__uget_commonStrings this)) this (jr_str "removeCondition"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptNodeInterface (jm_getProfileActionConditionInterfaceVector_0 this) (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptNodeInterface this (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileActionScript__m_toHashMap_0 i64 -> i64
fn GenericProfileActionScript__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GenericProfileActionScript__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig GenericProfileActionScript__m_getProfileActionConditionInterfaceVector_0 i64 -> i64
fn GenericProfileActionScript__m_getProfileActionConditionInterfaceVector_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileActionScript__uget_profileActionConditionInterfaceVector this)
# jsig GenericProfileActionScript__m_setProfileActionConditionInterfaceVector_1__pO__xBasicArrayList i64 i64 -> i64
fn GenericProfileActionScript__m_setProfileActionConditionInterfaceVector_1__pO__xBasicArrayList (this p_profileActionConditionInterfaceVector)
    returning i64
    let this = (jI this)
    let p_profileActionConditionInterfaceVector = (jI p_profileActionConditionInterfaceVector)
    local l_profileActionConditionInterfaceVector : i64 = p_profileActionConditionInterfaceVector
    (GenericProfileActionScript__uset_profileActionConditionInterfaceVector this (deref l_profileActionConditionInterfaceVector))
    return 0:i64
# jsig GenericProfileActionScript__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfileActionScript__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionData__sget_SCRIPT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getProfileActionConditionInterfaceVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72868 : bool = true
    loop ()
        if (not (deref jfirst_N72868))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72868 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_profileActionConditionInterface : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_profileActionConditionInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)


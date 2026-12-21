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
# jclass BasicProfileActionScriptCondition extends ProfileActionScriptItem implements ProfileActionScriptConditionInterface
# jfield BasicProfileActionScriptCondition logUtil profileActionProcessorInterfaceVector profileActionConditionInterfaceVector
global BasicProfileActionScriptCondition__sinit = 0:i64
# jsig BasicProfileActionScriptCondition__clinit -> i64
fn BasicProfileActionScriptCondition__clinit ()
    returning i64
    if ((deref BasicProfileActionScriptCondition__sinit) != 0:i64)
        return 0:i64
    BasicProfileActionScriptCondition__sinit = 1:i64
    (ProfileActionScriptItem__clinit)
    return 0:i64
# jsig BasicProfileActionScriptCondition__initFields i64 -> i64
fn BasicProfileActionScriptCondition__initFields (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptCondition__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__init_2 i64 i64 i64 -> i64
fn BasicProfileActionScriptCondition__init_2 (this p_label p_node)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    local l_label : i64 = p_label
    local l_node : i64 = p_node
    (ProfileActionScriptItem__init_2 this (deref l_label) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptCondition__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73433 : bool = true
    loop ()
        if (not (deref jfirst_N73433))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73433 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_actionItemNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getNodeType_0 (deref l_actionItemNode)) == (Node__sget_ELEMENT_NODE))))
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_actionItemNode)) (GenericProfileActionScriptConditionData__sget_NAME)) == 0:i64)))
                (jm_addCondition_1__hU this (ProfileActionScriptConditionFactory__s_getInstance_1__hO__xNode (deref l_actionItemNode)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_actionItemNode)) (GenericProfileActionScriptInputData__sget_NAME)) == 0:i64)))
                    (jm_addProcessor_1__hU this (ProfileActionScriptInputFactory__s_getInstance_1__hO__xNode (deref l_actionItemNode)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_actionItemNode)) (GenericProfileActionScriptOutputData__sget_NAME)) == 0:i64)))
                        (jm_addProcessor_1__hU this (ProfileActionScriptOutputFactory__s_getInstance_1__hO__xNode (deref l_actionItemNode)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__new_2 i64 i64 -> i64
fn BasicProfileActionScriptCondition__new_2 (p_label p_node)
    returning i64
    let p_label = (jI p_label)
    let p_node = (jI p_node)
    (BasicProfileActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptCondition) (deref jsize_BasicProfileActionScriptCondition))
    (BasicProfileActionScriptCondition__init_2 (deref this) p_label p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptCondition__m_addProcessorNodes_1__pO__xNode i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_addProcessorNodes_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74058 : bool = true
    loop ()
        if (not (deref jfirst_N74058))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74058 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_processorActionItemNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_processorActionItemNode)) (GenericProfileActionScriptInputData__sget_NAME)) == 0:i64)))
            (jm_addProcessor_1__hU this (ProfileActionScriptInputFactory__s_getInstance_1__hO__xNode (deref l_processorActionItemNode)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_processorActionItemNode)) (GenericProfileActionScriptOutputData__sget_NAME)) == 0:i64)))
                (jm_addProcessor_1__hU this (ProfileActionScriptOutputFactory__s_getInstance_1__hO__xNode (deref l_processorActionItemNode)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__init_1 i64 i64 -> i64
fn BasicProfileActionScriptCondition__init_1 (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    (ProfileActionScriptItem__init_1 this (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicProfileActionScriptCondition__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__new_1 i64 -> i64
fn BasicProfileActionScriptCondition__new_1 (p_label)
    returning i64
    let p_label = (jI p_label)
    (BasicProfileActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_BasicProfileActionScriptCondition) (deref jsize_BasicProfileActionScriptCondition))
    (BasicProfileActionScriptCondition__init_1 (deref this) p_label)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProfileActionScriptCondition__m_init_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setProfileActionProcessorInterfaceVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setProfileActionConditionInterfaceVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (jm_getJPopupMenu_0 this) (jm_getConditionJPopupMenu_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (jm_getJPopupMenu_0 this) (jm_getInputJPopupMenu_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (jm_getJPopupMenu_0 this) (jm_getOutputJPopupMenu_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_getConditionJPopupMenu_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_getConditionJPopupMenu_0 (this)
    returning i64
    let this = (jI this)
    local l_jMenu : i64 = (JMenu__new_1 (BasicProfileActionScriptCondition__uget_NEW_CONDITION this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemColorAt : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_COLOR_AT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemAlways : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_ALWAYS this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemTimeInterval : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_TIME_INTERVAL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemColorAt) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemAlways) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemTimeInterval) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemColorAt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemAlways))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemTimeInterval))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_jMenu)
# jsig BasicProfileActionScriptCondition__m_getInputJPopupMenu_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_getInputJPopupMenu_0 (this)
    returning i64
    let this = (jI this)
    local l_jMenu : i64 = (JMenu__new_1 (BasicProfileActionScriptCondition__uget_NEW_INPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemKey : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_KEY_INPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemMouse : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_MOUSE_INPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemJoystick : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_JOYSTICK_INPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemKey) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemMouse) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemJoystick) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemMouse))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemJoystick))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_jMenu)
# jsig BasicProfileActionScriptCondition__m_getOutputJPopupMenu_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_getOutputJPopupMenu_0 (this)
    returning i64
    let this = (jI this)
    local l_jMenu : i64 = (JMenu__new_1 (BasicProfileActionScriptCondition__uget_NEW_OUTPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jMenuItemImage : i64 = (JMenuItem__new_1 (BasicProfileActionScriptCondition__uget_NEW_IMAGE_OUTPUT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO (deref l_jMenuItemImage) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJMenuItem (deref l_jMenu) (deref l_jMenuItemImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_jMenu)
# jsig BasicProfileActionScriptCondition__m_addProcessor_1__pO__xProfileActionScriptProcessorInterface i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_addProcessor_1__pO__xProfileActionScriptProcessorInterface (this p_profileActionProcessorInterface)
    returning i64
    let this = (jI this)
    let p_profileActionProcessorInterface = (jI p_profileActionProcessorInterface)
    local l_profileActionProcessorInterface : i64 = p_profileActionProcessorInterface
    (jm_putF_3__hSOS (BasicProfileActionScriptCondition__uget_logUtil this) (jgetf_START (BasicProfileActionScriptCondition__uget_commonStrings this)) this (jr_str "addInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptProcessorInterface (jm_getProfileActionProcessorInterfaceVector_0 this) (deref l_profileActionProcessorInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptProcessorInterface this (deref l_profileActionProcessorInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_removeProcessor_1__pO__xProfileActionScriptProcessorInterface i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_removeProcessor_1__pO__xProfileActionScriptProcessorInterface (this p_profileActionProcessorInterface)
    returning i64
    let this = (jI this)
    let p_profileActionProcessorInterface = (jI p_profileActionProcessorInterface)
    local l_profileActionProcessorInterface : i64 = p_profileActionProcessorInterface
    (jm_putF_3__hSOS (BasicProfileActionScriptCondition__uget_logUtil this) (jgetf_START (BasicProfileActionScriptCondition__uget_commonStrings this)) this (jr_str "removeInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptProcessorInterface (jm_getProfileActionProcessorInterfaceVector_0 this) (deref l_profileActionProcessorInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptProcessorInterface this (deref l_profileActionProcessorInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_removeCondition_1__pO__xProfileActionScriptNodeInterface i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_removeCondition_1__pO__xProfileActionScriptNodeInterface (this p_profileActionScriptNodeInterface)
    returning i64
    let this = (jI this)
    let p_profileActionScriptNodeInterface = (jI p_profileActionScriptNodeInterface)
    local l_profileActionScriptNodeInterface : i64 = p_profileActionScriptNodeInterface
    (jm_putF_3__hSOS (BasicProfileActionScriptCondition__uget_logUtil this) (jgetf_START (BasicProfileActionScriptCondition__uget_commonStrings this)) this (jr_str "removeCondition"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptNodeInterface (jm_getProfileActionConditionInterfaceVector_0 this) (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xProfileActionScriptNodeInterface this (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_addCondition_1__pO__xProfileActionScriptNodeInterface i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_addCondition_1__pO__xProfileActionScriptNodeInterface (this p_profileActionScriptNodeInterface)
    returning i64
    let this = (jI this)
    let p_profileActionScriptNodeInterface = (jI p_profileActionScriptNodeInterface)
    local l_profileActionScriptNodeInterface : i64 = p_profileActionScriptNodeInterface
    (jm_putF_3__hSOS (BasicProfileActionScriptCondition__uget_logUtil this) (jgetf_START (BasicProfileActionScriptCondition__uget_commonStrings this)) this (jr_str "addCondition"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptNodeInterface (jm_getProfileActionConditionInterfaceVector_0 this) (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xProfileActionScriptNodeInterface this (deref l_profileActionScriptNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GenericProfileActionScriptConditionData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_profileActionConditionInterfaceVector : i64 = (jm_getProfileActionConditionInterfaceVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_profileActionConditionInterfaceVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76545 : bool = true
    loop ()
        if (not (deref jfirst_N76545))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76545 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_profileActionConditionInterface : i64 = (jm_get_1__hI (deref l_profileActionConditionInterfaceVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_profileActionConditionInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_profileActionProcessorInterfaceVector : i64 = (jm_getProfileActionProcessorInterfaceVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (deref l_profileActionProcessorInterfaceVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76826 : bool = true
    loop ()
        if (not (deref jfirst_N76826))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76826 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        local l_profileActionProcessorInterface : i64 = (jm_get_1__hI (deref l_profileActionProcessorInterfaceVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_profileActionProcessorInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig BasicProfileActionScriptCondition__m_getProfileActionConditionInterfaceVector_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_getProfileActionConditionInterfaceVector_0 (this)
    returning i64
    let this = (jI this)
    return (BasicProfileActionScriptCondition__uget_profileActionConditionInterfaceVector this)
# jsig BasicProfileActionScriptCondition__m_setProfileActionConditionInterfaceVector_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_setProfileActionConditionInterfaceVector_1__pO__xBasicArrayList (this p_profileActionConditionInterfaceVector)
    returning i64
    let this = (jI this)
    let p_profileActionConditionInterfaceVector = (jI p_profileActionConditionInterfaceVector)
    local l_profileActionConditionInterfaceVector : i64 = p_profileActionConditionInterfaceVector
    (BasicProfileActionScriptCondition__uset_profileActionConditionInterfaceVector this (deref l_profileActionConditionInterfaceVector))
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_actionPerformed_1__pO__xActionEvent (this p_actionEvent)
    returning i64
    let this = (jI this)
    let p_actionEvent = (jI p_actionEvent)
    local l_actionEvent : i64 = p_actionEvent
    loop ()
        (ProfileActionScriptItem__m_actionPerformed_1__hO__xActionEvent this (deref l_actionEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_DELETE this)) == 0:i64)))
            if (jt (jb (jisa (jclass (jm_getParent_0 this)) (deref jcid_ProfileActionScriptNodeInterface))))
                local l_profileActionScriptNodeInterface : i64 = (jm_getParent_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeCondition_1__hO (deref l_profileActionScriptNodeInterface) this)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_updateJTree_0 (jm_getJTreeInterface_0 (JTreeInterfaceFactory__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_COLOR_AT this)) == 0:i64)))
                (jm_addCondition_1__hO__xColorAtActionScriptCondition this (ColorAtActionScriptCondition__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_updateTree_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_ALWAYS this)) == 0:i64)))
                    (jm_addCondition_1__hO__xAlwaysActionScriptCondition this (AlwaysActionScriptCondition__new_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_updateTree_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_TIME_INTERVAL this)) == 0:i64)))
                        (jm_addCondition_1__hO__xTimeIntervalActionScriptCondition this (TimeIntervalActionScriptCondition__new_0))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_updateTree_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_KEY_INPUT this)) == 0:i64)))
                            (jm_addProcessor_1__hO__xKeyboardActionScriptInput this (KeyboardActionScriptInput__new_0))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_updateTree_0 this)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_MOUSE_INPUT this)) == 0:i64)))
                                (jm_addProcessor_1__hO__xMouseActionScriptInput this (MouseActionScriptInput__new_0))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_updateTree_0 this)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hU (jm_getActionCommand_0 (deref l_actionEvent)) (BasicProfileActionScriptCondition__uget_NEW_IMAGE_OUTPUT this)) == 0:i64)))
                                    (jm_addProcessor_1__hO__xImageActionScriptOutput this (ImageActionScriptOutput__new_0))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_updateTree_0 this)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BasicProfileActionScriptCondition__uget_logUtil this) (jr_str "Error") this (jr_str "actionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_getProfileActionProcessorInterfaceVector_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_getProfileActionProcessorInterfaceVector_0 (this)
    returning i64
    let this = (jI this)
    return (BasicProfileActionScriptCondition__uget_profileActionProcessorInterfaceVector this)
# jsig BasicProfileActionScriptCondition__m_setProfileActionProcessorInterfaceVector_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_setProfileActionProcessorInterfaceVector_1__pO__xBasicArrayList (this p_profileActionProcessorInterfaceVector)
    returning i64
    let this = (jI this)
    let p_profileActionProcessorInterfaceVector = (jI p_profileActionProcessorInterfaceVector)
    local l_profileActionProcessorInterfaceVector : i64 = p_profileActionProcessorInterfaceVector
    (BasicProfileActionScriptCondition__uset_profileActionProcessorInterfaceVector this (deref l_profileActionProcessorInterfaceVector))
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_updateTree_0 i64 -> i64
fn BasicProfileActionScriptCondition__m_updateTree_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateJTree_0 (jm_getJTreeInterface_0 (JTreeInterfaceFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_treePath : i64 = (TreePath__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_expandPath_1__hO__xTreePath (jm_getActionScriptJTree_0 (jm_getJTreeInterface_0 (JTreeInterfaceFactory__s_getInstance_0))) (deref l_treePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicProfileActionScriptCondition__m_shouldProcess_1__pO__xLong i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_shouldProcess_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_profileActionConditionInterfaceVector : i64 = (jm_getProfileActionConditionInterfaceVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_profileActionConditionInterfaceVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78536 : bool = true
    loop ()
        if (not (deref jfirst_N78536))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78536 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_profileActionScriptConditionInterface : i64 = (jm_get_1__hI (deref l_profileActionConditionInterfaceVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_shouldProcess_1__hO__xLong (deref l_profileActionScriptConditionInterface) (deref l_frame))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig BasicProfileActionScriptCondition__m_process_1__pO__xLong i64 i64 -> i64
fn BasicProfileActionScriptCondition__m_process_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (jm_putF_3__hSOS (BasicProfileActionScriptCondition__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Start - Processing ")) (jm_size_0 (jm_getProfileActionProcessorInterfaceVector_0 this))) (jr_str " inputs"))) this (jgetf_PROCESS (BasicProfileActionScriptCondition__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_profileActionProcessorInterfaceVector : i64 = (jm_getProfileActionProcessorInterfaceVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_profileActionProcessorInterfaceVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79011 : bool = true
    loop ()
        if (not (deref jfirst_N79011))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79011 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_profileActionScriptProcessorInterface : i64 = (jm_get_1__hI (deref l_profileActionProcessorInterfaceVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_1__hO__xLong (deref l_profileActionScriptProcessorInterface) (deref l_frame))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


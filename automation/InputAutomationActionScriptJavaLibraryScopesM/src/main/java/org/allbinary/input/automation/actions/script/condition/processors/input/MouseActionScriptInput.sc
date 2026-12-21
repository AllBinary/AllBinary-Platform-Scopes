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
# jclass MouseActionScriptInput extends BasicProfileActionScriptInput implements MouseActionScriptInputInterface
# jfield MouseActionScriptInput logUtil point buttons mouseActionScriptInputJPanel
global MouseActionScriptInput__sinit = 0:i64
global MouseActionScriptInput__sv_NAME = 0:i64
# jsig MouseActionScriptInput__sget_NAME -> i64
fn MouseActionScriptInput__sget_NAME ()
    returning i64
    (MouseActionScriptInput__clinit)
    return (deref MouseActionScriptInput__sv_NAME)
# jsig MouseActionScriptInput__sset_NAME i64 -> i64
fn MouseActionScriptInput__sset_NAME (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInput__clinit)
    MouseActionScriptInput__sv_NAME = v
    return v
# jsig MouseActionScriptInput__clinit -> i64
fn MouseActionScriptInput__clinit ()
    returning i64
    if ((deref MouseActionScriptInput__sinit) != 0:i64)
        return 0:i64
    MouseActionScriptInput__sinit = 1:i64
    (BasicProfileActionScriptInput__clinit)
    MouseActionScriptInput__sv_NAME = (jr_str "Mouse")
    return 0:i64
# jsig MouseActionScriptInput__initFields i64 -> i64
fn MouseActionScriptInput__initFields (this)
    returning i64
    let this = (jI this)
    (MouseActionScriptInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInput__init_1 i64 i64 -> i64
fn MouseActionScriptInput__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptInput__init_2 this (MouseActionScriptInput__uget_NAME this) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInput__initFields this)
    (jm_putF_3__hSOS (MouseActionScriptInput__uget_logUtil this) (jgetf_START (MouseActionScriptInput__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (MouseActionScriptInput__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInput__uset_point this (Point__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (MouseActionScriptInputData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N72221 : bool = true
        loop ()
            if (not (deref jfirst_N72221))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72221 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (MouseActionScriptInputData__sget_BUTTONS)) == 0:i64)))
                local l_buttons : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setButtonClicks_1__hI this (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_buttons))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (MouseActionScriptInputData__sget_MOVE)) == 0:i64)))
                    local l_mouseXNode : i64 = (DomSearchHelper__s_getNode_2__hSU (MouseActionScriptInputData__sget_MOVE_X) (jm_getChildNodes_0 (deref l_childNode)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_mouseXString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_mouseXNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_mouseXInteger : i64 = (Integer__s_valueOfString_1 (deref l_mouseXString))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_mouseYNode : i64 = (DomSearchHelper__s_getNode_2__hSU (MouseActionScriptInputData__sget_MOVE_Y) (jm_getChildNodes_0 (deref l_childNode)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_mouseYString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_mouseYNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_mouseYInteger : i64 = (Integer__s_valueOfString_1 (deref l_mouseYString))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_newPoint : i64 = (Point__new_2 (jm_intValue_0 (deref l_mouseXInteger)) (jm_intValue_0 (deref l_mouseYInteger)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setPoint_1__hO__xPoint this (deref l_newPoint))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jthrow (Exception__new_1 (jr_str "Action Script Input Unknown Node")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Action Script Input Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setAllowsChildren_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInput__uset_mouseActionScriptInputJPanel this (MouseActionScriptInputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInput__new_1 i64 -> i64
fn MouseActionScriptInput__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (MouseActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInput) (deref jsize_MouseActionScriptInput))
    (MouseActionScriptInput__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInput__init_0 i64 -> i64
fn MouseActionScriptInput__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptInput__init_1 this (MouseActionScriptInput__uget_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInput__initFields this)
    (MouseActionScriptInput__uset_point this (Point__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAllowsChildren_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInput__uset_mouseActionScriptInputJPanel this (MouseActionScriptInputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInput__new_0 -> i64
fn MouseActionScriptInput__new_0 ()
    returning i64
    (MouseActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInput) (deref jsize_MouseActionScriptInput))
    (MouseActionScriptInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseActionScriptInput__m_setPoint_1__pO__xPoint i64 i64 -> i64
fn MouseActionScriptInput__m_setPoint_1__pO__xPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (MouseActionScriptInput__uset_point this (deref l_point))
    return 0:i64
# jsig MouseActionScriptInput__m_getPoint_0 i64 -> i64
fn MouseActionScriptInput__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (MouseActionScriptInput__uget_point this)
# jsig MouseActionScriptInput__m_getButtonClicks_0 i64 -> i64
fn MouseActionScriptInput__m_getButtonClicks_0 (this)
    returning i64
    let this = (jI this)
    return (MouseActionScriptInput__uget_buttons this)
# jsig MouseActionScriptInput__m_setButtonClicks_1__pI i64 i64 -> i64
fn MouseActionScriptInput__m_setButtonClicks_1__pI (this p_buttons)
    returning i64
    let this = (jI this)
    let p_buttons = (jI p_buttons)
    local l_buttons : i64 = p_buttons
    (MouseActionScriptInput__uset_buttons this (deref l_buttons))
    return 0:i64
# jsig MouseActionScriptInput__m_showDialog_0 i64 -> i64
fn MouseActionScriptInput__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getMouseActionJDialog_0 (MouseActionScriptInput__uget_mouseActionScriptInputJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInput__m_toHashMap_0 i64 -> i64
fn MouseActionScriptInput__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (MouseActionScriptInputData__sget_BUTTONS) (jr_strOfLong (jm_getButtonClicks_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MouseActionScriptInput__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig MouseActionScriptInput__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn MouseActionScriptInput__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptInput__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mouseNode : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (MouseActionScriptInputData__sget_NAME) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_mouseNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (MouseActionScriptInputData__sget_MOVE_X) (jr_strOfLong (jgetf_x (jm_getPoint_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (MouseActionScriptInputData__sget_MOVE_Y) (jr_strOfLong (jgetf_y (jm_getPoint_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_mouseNode) (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (MouseActionScriptInputData__sget_MOVE) (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig MouseActionScriptInput__m_process_1__pO__xLong i64 i64 -> i64
fn MouseActionScriptInput__m_process_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (MouseInputAutomationProcessor__s_process_1__hO this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseActionScriptInput__m_log_0 i64 -> i64
fn MouseActionScriptInput__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_buttonStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_buttonStringBuffer) (jr_str "1: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (((jm_getButtonClicks_0 this) & (InputEvent__sget_BUTTON1_MASK)) != 0:i64)))
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_TRUE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_FALSE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_buttonStringBuffer) (jr_str " 2: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (((jm_getButtonClicks_0 this) & (InputEvent__sget_BUTTON2_MASK)) != 0:i64)))
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_TRUE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_FALSE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_buttonStringBuffer) (jr_str " 3: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb (((jm_getButtonClicks_0 this) & (InputEvent__sget_BUTTON3_MASK)) != 0:i64)))
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_TRUE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_buttonStringBuffer) (jgetf_FALSE_STRING (deref l_booleanFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (MouseActionScriptInput__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Input Type: ") (jm_getName_0 (jm_getInputRobotInterface_0 this))) (jr_str " Point: ")) (jr_strOf (jm_getPoint_0 this))) (jr_str " Buttons Clicked: ")) (jm_toString_0 (deref l_buttonStringBuffer))) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


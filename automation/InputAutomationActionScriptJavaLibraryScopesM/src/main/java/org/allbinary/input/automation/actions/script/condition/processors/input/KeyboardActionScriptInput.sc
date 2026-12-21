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
# jclass KeyboardActionScriptInput extends BasicProfileActionScriptInput implements KeyboardActionScriptInputInterface
# jfield KeyboardActionScriptInput logUtil keyArray keyboardActionScriptInputJPanel press release delayBetweenKeys
global KeyboardActionScriptInput__sinit = 0:i64
global KeyboardActionScriptInput__sv_NAME = 0:i64
# jsig KeyboardActionScriptInput__sget_NAME -> i64
fn KeyboardActionScriptInput__sget_NAME ()
    returning i64
    (KeyboardActionScriptInput__clinit)
    return (deref KeyboardActionScriptInput__sv_NAME)
# jsig KeyboardActionScriptInput__sset_NAME i64 -> i64
fn KeyboardActionScriptInput__sset_NAME (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInput__clinit)
    KeyboardActionScriptInput__sv_NAME = v
    return v
# jsig KeyboardActionScriptInput__clinit -> i64
fn KeyboardActionScriptInput__clinit ()
    returning i64
    if ((deref KeyboardActionScriptInput__sinit) != 0:i64)
        return 0:i64
    KeyboardActionScriptInput__sinit = 1:i64
    (BasicProfileActionScriptInput__clinit)
    KeyboardActionScriptInput__sv_NAME = (jr_str "Keyboard")
    return 0:i64
# jsig KeyboardActionScriptInput__initFields i64 -> i64
fn KeyboardActionScriptInput__initFields (this)
    returning i64
    let this = (jI this)
    (KeyboardActionScriptInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardActionScriptInput__uset_keyArray this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (KeySingletonFactory__s_getInstance_1__hU (AwtKeyEvent__sget_VK_0))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__init_1 i64 i64 -> i64
fn KeyboardActionScriptInput__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptInput__init_2 this (KeyboardActionScriptInput__uget_NAME this) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardActionScriptInput__initFields this)
    (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jgetf_START (KeyboardActionScriptInput__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (KeyboardActionScriptInput__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (KeyboardActionScriptInputData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_vector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N72777 : bool = true
        loop ()
            if (not (deref jfirst_N72777))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72777 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_startsWith_1__hS (jm_getNodeName_0 (deref l_childNode)) (KeyboardActionScriptInputData__sget_KEY)))
                local l_keyString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hU (deref l_vector) (Integer__s_valueOfString_1 (deref l_keyString)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS)) == 0:i64)))
                    local l_time : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setDelayBetweenKeys_1__hI this (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_time))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (KeyboardActionScriptInputData__sget_PRESS)) == 0:i64)))
                        local l_value : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setPress_1__hU this (Boolean__s_valueOf_1__hS (deref l_value)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (KeyboardActionScriptInputData__sget_RELEASE)) == 0:i64)))
                            local l_value : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setRelease_1__hU this (Boolean__s_valueOf_1__hS (deref l_value)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            (jthrow (Exception__new_1 (jr_str "Action Script Input Unknown Node")))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setKeyArray_1__hA this (jm_toArrayType_1__hA__xIntegerA (deref l_vector) (jr_newArray (jm_size_0 (deref l_vector)))))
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
    if (jt (jb ((jt (jnot (jm_isPress_0 this))) and (jt (jnot (jm_isRelease_0 this))))))
        (jm_setNormal_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (KeyboardActionScriptInput__uset_keyboardActionScriptInputJPanel this (KeyboardActionScriptInputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__new_1 i64 -> i64
fn KeyboardActionScriptInput__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (KeyboardActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_KeyboardActionScriptInput) (deref jsize_KeyboardActionScriptInput))
    (KeyboardActionScriptInput__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyboardActionScriptInput__init_0 i64 -> i64
fn KeyboardActionScriptInput__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptInput__init_1 this (KeyboardActionScriptInput__uget_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardActionScriptInput__initFields this)
    if (jt (jb ((jt (jnot (jm_isPress_0 this))) and (jt (jnot (jm_isRelease_0 this))))))
        (jm_setNormal_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setAllowsChildren_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTime_1__hI this 120:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardActionScriptInput__uset_keyboardActionScriptInputJPanel this (KeyboardActionScriptInputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__new_0 -> i64
fn KeyboardActionScriptInput__new_0 ()
    returning i64
    (KeyboardActionScriptInput__clinit)
    local this : i64 = (jnew (deref jcid_KeyboardActionScriptInput) (deref jsize_KeyboardActionScriptInput))
    (KeyboardActionScriptInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyboardActionScriptInput__m_getDelayBetweenKeys_0 i64 -> i64
fn KeyboardActionScriptInput__m_getDelayBetweenKeys_0 (this)
    returning i64
    let this = (jI this)
    return (KeyboardActionScriptInput__uget_delayBetweenKeys this)
# jsig KeyboardActionScriptInput__m_setDelayBetweenKeys_1__pI i64 i64 -> i64
fn KeyboardActionScriptInput__m_setDelayBetweenKeys_1__pI (this p_delayBetweenKeys)
    returning i64
    let this = (jI this)
    let p_delayBetweenKeys = (jI p_delayBetweenKeys)
    local l_delayBetweenKeys : i64 = p_delayBetweenKeys
    (KeyboardActionScriptInput__uset_delayBetweenKeys this (deref l_delayBetweenKeys))
    return 0:i64
# jsig KeyboardActionScriptInput__m_isPress_0 i64 -> i64
fn KeyboardActionScriptInput__m_isPress_0 (this)
    returning i64
    let this = (jI this)
    return (KeyboardActionScriptInput__uget_press this)
# jsig KeyboardActionScriptInput__m_setPress_1__pZ i64 i64 -> i64
fn KeyboardActionScriptInput__m_setPress_1__pZ (this p_press)
    returning i64
    let this = (jI this)
    let p_press = (jI p_press)
    local l_press : i64 = p_press
    (KeyboardActionScriptInput__uset_press this (deref l_press))
    return 0:i64
# jsig KeyboardActionScriptInput__m_isRelease_0 i64 -> i64
fn KeyboardActionScriptInput__m_isRelease_0 (this)
    returning i64
    let this = (jI this)
    return (KeyboardActionScriptInput__uget_release this)
# jsig KeyboardActionScriptInput__m_setRelease_1__pZ i64 i64 -> i64
fn KeyboardActionScriptInput__m_setRelease_1__pZ (this p_release)
    returning i64
    let this = (jI this)
    let p_release = (jI p_release)
    local l_release : i64 = p_release
    (KeyboardActionScriptInput__uset_release this (deref l_release))
    return 0:i64
# jsig KeyboardActionScriptInput__m_isNormal_0 i64 -> i64
fn KeyboardActionScriptInput__m_isNormal_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((jt (jm_isRelease_0 this)) and (jt (jm_isPress_0 this))))
# jsig KeyboardActionScriptInput__m_setNormal_0 i64 -> i64
fn KeyboardActionScriptInput__m_setNormal_0 (this)
    returning i64
    let this = (jI this)
    (jm_setPress_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRelease_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__m_getKeyArray_0 i64 -> i64
fn KeyboardActionScriptInput__m_getKeyArray_0 (this)
    returning i64
    let this = (jI this)
    return (KeyboardActionScriptInput__uget_keyArray this)
# jsig KeyboardActionScriptInput__m_setKeyArray_1__pA__xIntegerA i64 i64 -> i64
fn KeyboardActionScriptInput__m_setKeyArray_1__pA__xIntegerA (this p_keyArray)
    returning i64
    let this = (jI this)
    let p_keyArray = (jI p_keyArray)
    local l_keyArray : i64 = p_keyArray
    if (jt (jb ((deref l_keyArray) != 0:i64)))
        (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (jr_strOfLong (jr_alen (deref l_keyArray)))) this (jr_str "setKeyArray"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (KeyboardActionScriptInput__uset_keyArray this (deref l_keyArray))
    return 0:i64
# jsig KeyboardActionScriptInput__m_showDialog_0 i64 -> i64
fn KeyboardActionScriptInput__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getKeyActionJDialog_0 (KeyboardActionScriptInput__uget_keyboardActionScriptInputJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__m_getText_0 i64 -> i64
fn KeyboardActionScriptInput__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getText_1__hA this (jm_getKeyArray_0 this))
# jsig KeyboardActionScriptInput__m_setText_1__pS i64 i64 -> i64
fn KeyboardActionScriptInput__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (deref l_text)) this (jr_str "setText"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_integerArray : i64 = (jm_integerArrayValue_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setKeyArray_1__hA__xIntegerA this (deref l_integerArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__s_getText_1__pA i64 -> i64
fn KeyboardActionScriptInput__s_getText_1__pA (p_integerArray)
    returning i64
    let p_integerArray = (jI p_integerArray)
    (KeyboardActionScriptInput__clinit)
    local l_integerArray : i64 = p_integerArray
    local l_index : i64 = 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jr_alen (deref l_integerArray)))))
            local l_nextInteger : i64 = (jr_aget (deref l_integerArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (KeyUtil__s_isNormallyDisplayed_1__hO__xInteger (deref l_nextInteger)))
                (jm_append_1__hU (deref l_stringBuffer) (AwtKeyEvent__s_getKeyText_1__hO__xInteger (deref l_nextInteger)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "&#") (jr_strOf (deref l_nextInteger))) (jr_str ";")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig KeyboardActionScriptInput__m_integerArrayValue_1__pS i64 i64 -> i64
fn KeyboardActionScriptInput__m_integerArrayValue_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (deref l_text)) this (jr_str "integerArrayValue"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_length_0 (deref l_text)))))
            local l_aChar : i64 = (jm_charAt_1__hI (deref l_text) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_aChar) == 38:i64)))
                if (jt (jb ((jm_charAt_1__hI (deref l_text) (ji ((deref l_index) + 1:i64))) == 35:i64)))
                    local l_endIndex : i64 = (String__m_indexOfChar_2 (deref l_text) 59:i64 (ji ((deref l_index) + 1:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_endIndex) != -1:i64)))
                        local l_nextCharString : i64 = (jm_substring_2__hII (deref l_text) (ji ((deref l_index) + 2:i64)) (deref l_endIndex))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jr_concat (jr_concat (jgetf_NEXT (CommonLabels__s_getInstance_0)) (jr_str " Char String: ")) (deref l_nextCharString)) this (jr_str "integerArrayValue"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_add_1__hU (deref l_vector) (Integer__s_valueOfString_1 (jm_substring_2__hII (deref l_nextCharString) (deref l_index) (jm_length_0 (deref l_nextCharString)))))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_index = (ji ((ji ((deref l_index) + (jm_length_0 (deref l_nextCharString)))) + 3:i64))
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    _;
                _;
            (jm_add_1__hU (deref l_vector) (jm_get_1__hS (KeySingletonFactory__s_getHashtable_0) (jr_strOfChar (deref l_aChar))))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_integerArray : i64 = (jm_toArrayType_1__hA__xIntegerA (deref l_vector) (jr_newArray (jm_size_0 (deref l_vector))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_integerArray)
# jsig KeyboardActionScriptInput__m_toHashMap_0 i64 -> i64
fn KeyboardActionScriptInput__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76463 : bool = true
    loop ()
        if (not (deref jfirst_N76463))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76463 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (jm_getKeyArray_0 this))))))
            break;
        (jm_put_2__hSS (deref l_hashMap) (jr_concat (KeyboardActionScriptInputData__sget_KEY) (jr_strOfLong (deref l_index))) (jr_strOfLong (jr_aget (jm_getKeyArray_0 this) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS) (jr_strOfLong (jm_getDelayBetweenKeys_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (KeyboardActionScriptInputData__sget_PRESS) (jr_strOfBool (jm_isPress_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (KeyboardActionScriptInputData__sget_RELEASE) (jr_strOfBool (jm_isRelease_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig KeyboardActionScriptInput__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn KeyboardActionScriptInput__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptInput__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (KeyboardActionScriptInputData__sget_NAME) (jm_toHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig KeyboardActionScriptInput__m_process_1__pO__xLong i64 i64 -> i64
fn KeyboardActionScriptInput__m_process_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (KeyboardInputAutomationProcessor__s_process_1__hO this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__m_log_0 i64 -> i64
fn KeyboardActionScriptInput__m_log_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (KeyboardActionScriptInput__uget_logUtil this) (jm_toString_0 this) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyboardActionScriptInput__m_toString_0 i64 -> i64
fn KeyboardActionScriptInput__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BasicProfileActionScriptInput__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Text: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getText_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isPress: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isPress_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isRelease: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isRelease_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Between Key Delay: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getDelayBetweenKeys_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


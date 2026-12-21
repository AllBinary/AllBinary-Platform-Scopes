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
# jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
# jclass ImageActionScriptOutput extends BasicProfileActionScriptOutput implements ImageActionScriptOutputInterface
# jfield ImageActionScriptOutput logUtil saved display imageTypes actionScriptOutputJPanel
global ImageActionScriptOutput__sinit = 0:i64
global ImageActionScriptOutput__sv_NAME = 0:i64
# jsig ImageActionScriptOutput__sget_NAME -> i64
fn ImageActionScriptOutput__sget_NAME ()
    returning i64
    (ImageActionScriptOutput__clinit)
    return (deref ImageActionScriptOutput__sv_NAME)
# jsig ImageActionScriptOutput__sset_NAME i64 -> i64
fn ImageActionScriptOutput__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutput__clinit)
    ImageActionScriptOutput__sv_NAME = v
    return v
# jsig ImageActionScriptOutput__clinit -> i64
fn ImageActionScriptOutput__clinit ()
    returning i64
    if ((deref ImageActionScriptOutput__sinit) != 0:i64)
        return 0:i64
    ImageActionScriptOutput__sinit = 1:i64
    (BasicProfileActionScriptOutput__clinit)
    ImageActionScriptOutput__sv_NAME = (jr_str "Captures")
    return 0:i64
# jsig ImageActionScriptOutput__initFields i64 -> i64
fn ImageActionScriptOutput__initFields (this)
    returning i64
    let this = (jI this)
    (ImageActionScriptOutput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__uset_saved this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__uset_display this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__init_1 i64 i64 -> i64
fn ImageActionScriptOutput__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptOutput__init_2 this (ImageActionScriptOutput__uget_NAME this) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__initFields this)
    (jm_putF_3__hSOS (ImageActionScriptOutput__uget_logUtil this) (jgetf_START (ImageActionScriptOutput__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ImageActionScriptOutput__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (ImageActionScriptOutputData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71757 : bool = true
        loop ()
            if (not (deref jfirst_N71757))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71757 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ImageActionScriptOutputData__sget_SAVE)) == 0:i64)))
                local l_booleanString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setSaved_1__hZ this (jm_booleanValue_0 (Boolean__new_1 (deref l_booleanString))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ImageActionScriptOutputData__sget_DISPLAY)) == 0:i64)))
                    local l_booleanString : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setSaved_1__hZ this (jm_booleanValue_0 (Boolean__new_1 (deref l_booleanString))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ImageActionScriptOutputData__sget_TYPES)) == 0:i64)))
                        (jm_setImageTypes_1__hO__xImageTypes this (ImageTypes__new_1 (deref l_childNode)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jthrow (Exception__new_1 (jr_str "Action Script Output Unknown Node")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Action Script Output Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setAllowsChildren_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__uset_actionScriptOutputJPanel this (ImageActionScriptOutputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__new_1 i64 -> i64
fn ImageActionScriptOutput__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (ImageActionScriptOutput__clinit)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutput) (deref jsize_ImageActionScriptOutput))
    (ImageActionScriptOutput__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutput__init_0 i64 -> i64
fn ImageActionScriptOutput__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptOutput__init_1 this (ImageActionScriptOutput__uget_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__initFields this)
    (jm_setImageTypes_1__hO__xImageTypes this (ImageTypes__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAllowsChildren_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutput__uset_actionScriptOutputJPanel this (ImageActionScriptOutputJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__new_0 -> i64
fn ImageActionScriptOutput__new_0 ()
    returning i64
    (ImageActionScriptOutput__clinit)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutput) (deref jsize_ImageActionScriptOutput))
    (ImageActionScriptOutput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutput__m_getActionScriptOutputJPanel_0 i64 -> i64
fn ImageActionScriptOutput__m_getActionScriptOutputJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (ImageActionScriptOutput__uget_actionScriptOutputJPanel this)
# jsig ImageActionScriptOutput__m_toHashMap_0 i64 -> i64
fn ImageActionScriptOutput__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ImageActionScriptOutputData__sget_DISPLAY) (jr_strOfBool (jm_isDisplay_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ImageActionScriptOutputData__sget_SAVE) (jr_strOfBool (jm_isSaved_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageActionScriptOutput__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig ImageActionScriptOutput__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ImageActionScriptOutput__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptOutput__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newNode : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (ImageActionScriptOutputData__sget_NAME) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_newNode) (jm_toXmlNode_1__hO__xDocument (jm_getImageTypes_0 this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_newNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig ImageActionScriptOutput__m_process_1__pO__xLong i64 i64 -> i64
fn ImageActionScriptOutput__m_process_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (ImageActionScriptOutputProcessor__s_process_2__hOO this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__m_showDialog_0 i64 -> i64
fn ImageActionScriptOutput__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getCapturedImageActionJDialog_0 (ImageActionScriptOutput__uget_actionScriptOutputJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__m_isSaved_0 i64 -> i64
fn ImageActionScriptOutput__m_isSaved_0 (this)
    returning i64
    let this = (jI this)
    return (ImageActionScriptOutput__uget_saved this)
# jsig ImageActionScriptOutput__m_setSaved_1__pZ i64 i64 -> i64
fn ImageActionScriptOutput__m_setSaved_1__pZ (this p_saved)
    returning i64
    let this = (jI this)
    let p_saved = (jI p_saved)
    local l_saved : i64 = p_saved
    (ImageActionScriptOutput__uset_saved this (deref l_saved))
    return 0:i64
# jsig ImageActionScriptOutput__m_isDisplay_0 i64 -> i64
fn ImageActionScriptOutput__m_isDisplay_0 (this)
    returning i64
    let this = (jI this)
    return (ImageActionScriptOutput__uget_display this)
# jsig ImageActionScriptOutput__m_setDisplay_1__pZ i64 i64 -> i64
fn ImageActionScriptOutput__m_setDisplay_1__pZ (this p_display)
    returning i64
    let this = (jI this)
    let p_display = (jI p_display)
    local l_display : i64 = p_display
    (ImageActionScriptOutput__uset_display this (deref l_display))
    return 0:i64
# jsig ImageActionScriptOutput__m_future_toString_0 i64 -> i64
fn ImageActionScriptOutput__m_future_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Is Save: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isSaved_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Is Display: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isDisplay_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getImageTypes_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ImageActionScriptOutput__m_log_0 i64 -> i64
fn ImageActionScriptOutput__m_log_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hOOS (ImageActionScriptOutput__uget_logUtil this) (jm_future_toString_0 this) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutput__m_getImageTypes_0 i64 -> i64
fn ImageActionScriptOutput__m_getImageTypes_0 (this)
    returning i64
    let this = (jI this)
    return (ImageActionScriptOutput__uget_imageTypes this)
# jsig ImageActionScriptOutput__m_setImageTypes_1__pO__xImageTypes i64 i64 -> i64
fn ImageActionScriptOutput__m_setImageTypes_1__pO__xImageTypes (this p_imageTypes)
    returning i64
    let this = (jI this)
    let p_imageTypes = (jI p_imageTypes)
    local l_imageTypes : i64 = p_imageTypes
    (ImageActionScriptOutput__uset_imageTypes this (deref l_imageTypes))
    return 0:i64


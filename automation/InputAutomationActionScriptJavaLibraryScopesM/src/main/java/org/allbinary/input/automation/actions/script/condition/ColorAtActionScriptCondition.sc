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
# jclass ColorAtActionScriptCondition extends BasicProfileActionScriptCondition implements ColorAtActionScriptConditionInterface
# jfield ColorAtActionScriptCondition logUtil colorAtActionScriptConditionJPanel point colorRangeInterface
global ColorAtActionScriptCondition__sinit = 0:i64
global ColorAtActionScriptCondition__sv_NAME = 0:i64
# jsig ColorAtActionScriptCondition__sget_NAME -> i64
fn ColorAtActionScriptCondition__sget_NAME ()
    returning i64
    (ColorAtActionScriptCondition__clinit)
    return (deref ColorAtActionScriptCondition__sv_NAME)
# jsig ColorAtActionScriptCondition__sset_NAME i64 -> i64
fn ColorAtActionScriptCondition__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ColorAtActionScriptCondition__clinit)
    ColorAtActionScriptCondition__sv_NAME = v
    return v
# jsig ColorAtActionScriptCondition__clinit -> i64
fn ColorAtActionScriptCondition__clinit ()
    returning i64
    if ((deref ColorAtActionScriptCondition__sinit) != 0:i64)
        return 0:i64
    ColorAtActionScriptCondition__sinit = 1:i64
    (BasicProfileActionScriptCondition__clinit)
    ColorAtActionScriptCondition__sv_NAME = (jr_str "If Color At")
    return 0:i64
# jsig ColorAtActionScriptCondition__initFields i64 -> i64
fn ColorAtActionScriptCondition__initFields (this)
    returning i64
    let this = (jI this)
    (ColorAtActionScriptCondition__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptCondition__uset_colorRangeInterface this (ColorRange__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__init_1 i64 i64 -> i64
fn ColorAtActionScriptCondition__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (BasicProfileActionScriptCondition__init_2 this (ColorAtActionScriptCondition__sget_NAME) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptCondition__initFields this)
    (ColorAtActionScriptCondition__uset_point this (Point__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_actionNode : i64 = (DomSearchHelper__s_getNode_2__hSU (ColorAtActionScriptConditionData__sget_NAME) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_actionNode) != 0:i64)))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_actionNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N73518 : bool = true
        loop ()
            if (not (deref jfirst_N73518))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73518 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_childNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_LOCATION_X)) == 0:i64)))
                local l_locationX : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                if ((deref jexc) != 0:i64)
                    break;
                (jsetf_x (ColorAtActionScriptCondition__uget_point this) (Integer__s_valueOfString_1 (deref l_locationX)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_LOCATION_Y)) == 0:i64)))
                    local l_locationY : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jsetf_y (ColorAtActionScriptCondition__uget_point this) (Integer__s_valueOfString_1 (deref l_locationY)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MIN_RED)) == 0:i64)))
                        local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setMinRed_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MAX_RED)) == 0:i64)))
                            local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setMaxRed_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MIN_GREEN)) == 0:i64)))
                                local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setMinGreen_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MAX_GREEN)) == 0:i64)))
                                    local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_setMaxGreen_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MIN_BLUE)) == 0:i64)))
                                        local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setMinBlue_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_childNode)) (ColorAtActionScriptConditionData__sget_MAX_BLUE)) == 0:i64)))
                                            local l_string : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_childNode))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            (jm_setMaxBlue_1__hU (jm_getColorRangeInterface_0 this) (Integer__s_valueOfString_1 (deref l_string)))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Color At Action Script Condition Node Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__new_1 i64 -> i64
fn ColorAtActionScriptCondition__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (ColorAtActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_ColorAtActionScriptCondition) (deref jsize_ColorAtActionScriptCondition))
    (ColorAtActionScriptCondition__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAtActionScriptCondition__init_0 i64 -> i64
fn ColorAtActionScriptCondition__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicProfileActionScriptCondition__init_1 this (ColorAtActionScriptCondition__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAtActionScriptCondition__initFields this)
    (ColorAtActionScriptCondition__uset_point this (Point__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__new_0 -> i64
fn ColorAtActionScriptCondition__new_0 ()
    returning i64
    (ColorAtActionScriptCondition__clinit)
    local this : i64 = (jnew (deref jcid_ColorAtActionScriptCondition) (deref jsize_ColorAtActionScriptCondition))
    (ColorAtActionScriptCondition__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAtActionScriptCondition__m_init_0 i64 -> i64
fn ColorAtActionScriptCondition__m_init_0 (this)
    returning i64
    let this = (jI this)
    (ColorAtActionScriptCondition__uset_colorAtActionScriptConditionJPanel this (ColorAtActionScriptConditionJPanel__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__m_getPoint_0 i64 -> i64
fn ColorAtActionScriptCondition__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptCondition__uget_point this)
# jsig ColorAtActionScriptCondition__m_setPoint_1__pO__xPoint i64 i64 -> i64
fn ColorAtActionScriptCondition__m_setPoint_1__pO__xPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (ColorAtActionScriptCondition__uset_point this (deref l_point))
    return 0:i64
# jsig ColorAtActionScriptCondition__m_showDialog_0 i64 -> i64
fn ColorAtActionScriptCondition__m_showDialog_0 (this)
    returning i64
    let this = (jI this)
    (jm_setVisible_1__hZ (jm_getColorAtActionJDialog_0 (ColorAtActionScriptCondition__uget_colorAtActionScriptConditionJPanel this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__m_toHashMap_0 i64 -> i64
fn ColorAtActionScriptCondition__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_LOCATION_X) (jr_strOfLong (jgetf_x (jm_getPoint_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_LOCATION_Y) (jr_strOfLong (jgetf_y (jm_getPoint_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MIN_RED) (jr_strOfLong (jm_getMinRed_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MAX_RED) (jr_strOfLong (jm_getMaxRed_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MIN_GREEN) (jr_strOfLong (jm_getMinGreen_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MAX_GREEN) (jr_strOfLong (jm_getMaxGreen_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MIN_BLUE) (jr_strOfLong (jm_getMinBlue_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (ColorAtActionScriptConditionData__sget_MAX_BLUE) (jr_strOfLong (jm_getMaxBlue_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ColorAtActionScriptCondition__uget_logUtil this) (jr_concat (jr_str "HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toHashMap()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig ColorAtActionScriptCondition__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ColorAtActionScriptCondition__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (BasicProfileActionScriptCondition__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNodeWithValueNodes_3__hOSO (deref l_document) (ColorAtActionScriptConditionData__sget_NAME) (jm_toHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig ColorAtActionScriptCondition__m_shouldProcess_1__pL i64 i64 -> i64
fn ColorAtActionScriptCondition__m_shouldProcess_1__pL (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_capturedBufferedImageCacheable : i64 = (jm_get_1__hU (CapturedBufferedImagesCacheSingleton__s_getInstance_0) (Long__s_valueOf_1__hL (deref l_frame)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = (jm_getBufferedImage_0 (deref l_capturedBufferedImageCacheable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_automaticCacheInterface : i64 = (ColorCacheFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorInteger : i64 = (Integer__s_valueOf_1__hU (jm_getRGB_2__hII (deref l_bufferedImage) (jgetf_x (jm_getPoint_0 this)) (jgetf_y (jm_getPoint_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorCacheable : i64 = (jm_get_1__hO__xInteger (deref l_automaticCacheInterface) (deref l_colorInteger))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_color : i64 = (jm_getColor_0 (deref l_colorCacheable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isInRange_1__hO__xColor (ColorAtActionScriptCondition__uget_colorRangeInterface this) (deref l_color)))
        return (BasicProfileActionScriptCondition__m_shouldProcess_1__hL this (deref l_frame))
    return 0:i64
# jsig ColorAtActionScriptCondition__m_log_0 i64 -> i64
fn ColorAtActionScriptCondition__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_message : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "getPoint(): ")) (jm_toString_0 (jm_getPoint_0 this))) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))) (jm_toString_0 (jm_getColorRangeInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ColorAtActionScriptCondition__uget_logUtil this) (deref l_message) this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAtActionScriptCondition__m_getColorRangeInterface_0 i64 -> i64
fn ColorAtActionScriptCondition__m_getColorRangeInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAtActionScriptCondition__uget_colorRangeInterface this)
# jsig ColorAtActionScriptCondition__m_setColorRangeInterface_1__pO__xColorRangeInterface i64 i64 -> i64
fn ColorAtActionScriptCondition__m_setColorRangeInterface_1__pO__xColorRangeInterface (this p_colorRangeInterface)
    returning i64
    let this = (jI this)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    (ColorAtActionScriptCondition__uset_colorRangeInterface this (deref l_colorRangeInterface))
    return 0:i64


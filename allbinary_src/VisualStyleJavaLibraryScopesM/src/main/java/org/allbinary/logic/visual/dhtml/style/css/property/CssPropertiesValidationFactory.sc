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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property
# jclass CssPropertiesValidationFactory extends Object
global CssPropertiesValidationFactory__sinit = 0:i64
# jsig CssPropertiesValidationFactory__clinit -> i64
fn CssPropertiesValidationFactory__clinit ()
    returning i64
    if ((deref CssPropertiesValidationFactory__sinit) != 0:i64)
        return 0:i64
    CssPropertiesValidationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssPropertiesValidationFactory__initFields i64 -> i64
fn CssPropertiesValidationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CssPropertiesValidationFactory__init_0 i64 -> i64
fn CssPropertiesValidationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertiesValidationFactory__initFields this)
    return 0:i64
# jsig CssPropertiesValidationFactory__new_0 -> i64
fn CssPropertiesValidationFactory__new_0 ()
    returning i64
    (CssPropertiesValidationFactory__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertiesValidationFactory) (deref jsize_CssPropertiesValidationFactory))
    (CssPropertiesValidationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertiesValidationFactory__s_getInstance_1__pO__xNodeList i64 -> i64
fn CssPropertiesValidationFactory__s_getInstance_1__pO__xNodeList (p_nodeList)
    returning i64
    let p_nodeList = (jI p_nodeList)
    (CssPropertiesValidationFactory__clinit)
    local l_nodeList : i64 = p_nodeList
    local l_propertiesVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69422 : bool = true
    loop ()
        if (not (deref jfirst_N69422))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69422 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (jgetf_NAME (CssPropertyData__s_getInstance_0))) == 0:i64)))
            local l_cssPropertyValidationInterface : i64 = (CssPropertyValidationFactory__s_getInstance_1__hO__xNode (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xValidationInterface (deref l_propertiesVector) (deref l_cssPropertyValidationInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_propertiesVector)
# jsig CssPropertiesValidationFactory__s_getInstance_1__pO__xHashMap i64 -> i64
fn CssPropertiesValidationFactory__s_getInstance_1__pO__xHashMap (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (CssPropertiesValidationFactory__clinit)
    local l_hashMap : i64 = p_hashMap
    local l_styles : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_styles)


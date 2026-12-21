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
# jpackage org.allbinary.business.category
# jclass CategoryUtil extends Object
global CategoryUtil__sinit = 0:i64
# jsig CategoryUtil__clinit -> i64
fn CategoryUtil__clinit ()
    returning i64
    if ((deref CategoryUtil__sinit) != 0:i64)
        return 0:i64
    CategoryUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryUtil__initFields i64 -> i64
fn CategoryUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryUtil__init_0 i64 -> i64
fn CategoryUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryUtil__initFields this)
    return 0:i64
# jsig CategoryUtil__new_0 -> i64
fn CategoryUtil__new_0 ()
    returning i64
    (CategoryUtil__clinit)
    local this : i64 = (jnew (deref jcid_CategoryUtil) (deref jsize_CategoryUtil))
    (CategoryUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryUtil__s_getPathLevel_1__pO i64 -> i64
fn CategoryUtil__s_getPathLevel_1__pO (p_categoryPath)
    returning i64
    let p_categoryPath = (jI p_categoryPath)
    (CategoryUtil__clinit)
    local l_categoryPath : i64 = p_categoryPath
    local l_count : i64 = (StringUtils__s_countMatches_2__hSS (jm_toString_0 (deref l_categoryPath)) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_count)
# jsig CategoryUtil__s_getNameFromNode_1__pO i64 -> i64
fn CategoryUtil__s_getNameFromNode_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (CategoryUtil__clinit)
    local l_node : i64 = p_node
    local l_attributes : i64 = (jm_getAttributes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attrNode : i64 = (jm_getNamedItem_1__hS (deref l_attributes) (jgetf_LABEL (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_attrNode) != 0:i64)))
        return (jm_getValue_0 (deref l_attrNode))
    else
        local l_labelNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (jgetf_LABEL (CategoryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_labelNode) != 0:i64)))
            return (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_labelNode))
        _;
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))


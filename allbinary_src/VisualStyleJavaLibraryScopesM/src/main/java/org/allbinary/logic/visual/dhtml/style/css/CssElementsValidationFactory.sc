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
# jpackage org.allbinary.logic.visual.dhtml.style.css
# jclass CssElementsValidationFactory extends Object
global CssElementsValidationFactory__sinit = 0:i64
# jsig CssElementsValidationFactory__clinit -> i64
fn CssElementsValidationFactory__clinit ()
    returning i64
    if ((deref CssElementsValidationFactory__sinit) != 0:i64)
        return 0:i64
    CssElementsValidationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssElementsValidationFactory__initFields i64 -> i64
fn CssElementsValidationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CssElementsValidationFactory__init_0 i64 -> i64
fn CssElementsValidationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementsValidationFactory__initFields this)
    return 0:i64
# jsig CssElementsValidationFactory__new_0 -> i64
fn CssElementsValidationFactory__new_0 ()
    returning i64
    (CssElementsValidationFactory__clinit)
    local this : i64 = (jnew (deref jcid_CssElementsValidationFactory) (deref jsize_CssElementsValidationFactory))
    (CssElementsValidationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssElementsValidationFactory__s_getInstance_1__pO__xBasicArrayList i64 -> i64
fn CssElementsValidationFactory__s_getInstance_1__pO__xBasicArrayList (p_cssElementStyleNodeList)
    returning i64
    let p_cssElementStyleNodeList = (jI p_cssElementStyleNodeList)
    (CssElementsValidationFactory__clinit)
    local l_cssElementStyleNodeList : i64 = p_cssElementStyleNodeList
    local l_styles : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_cssElementStyleNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cssElementStyleNode : i64 = 0:i64
    local l_cssValidationInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69471 : bool = true
    loop ()
        if (not (deref jfirst_N69471))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69471 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_cssElementStyleNode = (jm_get_1__hI (deref l_cssElementStyleNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_cssValidationInterface = (CssElementValidationFactory__s_getInstance_1__hO__xNode (deref l_cssElementStyleNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xValidationInterface (deref l_styles) (deref l_cssValidationInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_styles)
# jsig CssElementsValidationFactory__s_getInstance_1__pO__xHashMap i64 -> i64
fn CssElementsValidationFactory__s_getInstance_1__pO__xHashMap (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (CssElementsValidationFactory__clinit)
    local l_hashMap : i64 = p_hashMap
    local l_styles : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_styles)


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
# jpackage org.allbinary.graphics.form
# jclass CommandCurrentSelectionFormFactory extends Object
global CommandCurrentSelectionFormFactory__sinit = 0:i64
# jsig CommandCurrentSelectionFormFactory__clinit -> i64
fn CommandCurrentSelectionFormFactory__clinit ()
    returning i64
    if ((deref CommandCurrentSelectionFormFactory__sinit) != 0:i64)
        return 0:i64
    CommandCurrentSelectionFormFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CommandCurrentSelectionFormFactory__initFields i64 -> i64
fn CommandCurrentSelectionFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CommandCurrentSelectionFormFactory__init_0 i64 -> i64
fn CommandCurrentSelectionFormFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommandCurrentSelectionFormFactory__initFields this)
# jsig CommandCurrentSelectionFormFactory__new_0 -> i64
fn CommandCurrentSelectionFormFactory__new_0 ()
    returning i64
    (CommandCurrentSelectionFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_CommandCurrentSelectionFormFactory) (deref jsize_CommandCurrentSelectionFormFactory))
    (CommandCurrentSelectionFormFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandCurrentSelectionFormFactory__s_getInstance_8__pSAOOIZOO i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CommandCurrentSelectionFormFactory__s_getInstance_8__pSAOOIZOO (p_title p_items p_rectangle p_formType p_border p_moveForSmallScreen p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    let p_border = (jI p_border)
    let p_moveForSmallScreen = (jI p_moveForSmallScreen)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CommandCurrentSelectionFormFactory__clinit)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    local l_border : i64 = p_border
    local l_moveForSmallScreen : i64 = p_moveForSmallScreen
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_TOUCH_ENABLED (TouchFeatureFactory__s_getInstance_0))))
        local l_scrollSelectionForm : i64 = (CommandCurrentSelectionForm__new_6 (deref l_title) (deref l_items) (deref l_border) (deref l_moveForSmallScreen) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_2__hOO__xRectangle_FormType (deref l_scrollSelectionForm) (deref l_rectangle) (deref l_formType))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_scrollSelectionForm)
    else
        return (ScrollSelectionFormNoneFactory__s_getInstance_0)


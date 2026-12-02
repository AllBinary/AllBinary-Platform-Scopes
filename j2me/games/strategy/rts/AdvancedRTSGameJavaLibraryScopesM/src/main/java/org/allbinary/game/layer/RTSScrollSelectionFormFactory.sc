#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass RTSScrollSelectionFormFactory extends Object
global RTSScrollSelectionFormFactory__sinit = 0:i64
# jsig RTSScrollSelectionFormFactory__clinit -> i64
fn RTSScrollSelectionFormFactory__clinit ()
    returning i64
    if ((deref RTSScrollSelectionFormFactory__sinit) != 0:i64)
        return 0:i64
    RTSScrollSelectionFormFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RTSScrollSelectionFormFactory__initFields i64 -> i64
fn RTSScrollSelectionFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSScrollSelectionFormFactory__init_0 i64 -> i64
fn RTSScrollSelectionFormFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSScrollSelectionFormFactory__initFields this)
# jsig RTSScrollSelectionFormFactory__new_0 -> i64
fn RTSScrollSelectionFormFactory__new_0 ()
    returning i64
    (RTSScrollSelectionFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_RTSScrollSelectionFormFactory) (deref jsize_RTSScrollSelectionFormFactory))
    (RTSScrollSelectionFormFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSScrollSelectionFormFactory__s_getInstance_2__pSA i64 i64 -> i64
fn RTSScrollSelectionFormFactory__s_getInstance_2__pSA (p_formLabel p_items)
    returning i64
    let p_formLabel = (jI p_formLabel)
    let p_items = (jI p_items)
    (RTSScrollSelectionFormFactory__clinit)
    local l_formLabel : i64 = p_formLabel
    local l_items : i64 = p_items
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonLocationHelper : i64 = (TouchButtonLocationHelper__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_menuX : i64 = (ji ((jgetf_STANDARD_BUTTON_SIZE (CommonButtons__s_getInstance_0)) + (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (ji ((jm_getLastWidth_0 (deref l_displayInfo)) - (ji ((deref l_menuX) * 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_menuRectangle : i64 = (Rectangle__new_3 (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_menuX) 16:i64) (deref l_width) (jgetf_STANDARD_BUTTON_SIZE (CommonButtons__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MultipleScrollSelectionHorizontalForm__s_createForm_7__hSAOUIUU (deref l_formLabel) (deref l_items) (deref l_menuRectangle) (jgetf_HORIZONTAL_FORM (FormTypeFactory__s_getInstance_0)) 0:i64 (jgetf_BLACK (deref l_basicColorFactory)) (jgetf_WHITE (deref l_basicColorFactory)))


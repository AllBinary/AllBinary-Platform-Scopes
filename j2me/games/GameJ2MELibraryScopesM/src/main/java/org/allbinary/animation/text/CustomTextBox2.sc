#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.animation.text
# jclass CustomTextBox2 extends CustomTextBox
global CustomTextBox2__sinit = 0:i64
# jsig CustomTextBox2__clinit -> i64
fn CustomTextBox2__clinit ()
    returning i64
    if ((deref CustomTextBox2__sinit) != 0:i64)
        return 0:i64
    CustomTextBox2__sinit = 1:i64
    (CustomTextBox__clinit)
    return 0:i64
# jsig CustomTextBox2__initFields i64 -> i64
fn CustomTextBox2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomTextBox2__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTextBox2__init_8 (this p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    let p_maxSize = (jI p_maxSize)
    let p_constraints = (jI p_constraints)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_cmdListener : i64 = p_cmdListener
    local l_label : i64 = p_label
    local l_text : i64 = p_text
    local l_maxSize : i64 = p_maxSize
    local l_constraints : i64 = p_constraints
    local l_font : i64 = p_font
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CustomTextBox__init_8 this (deref l_cmdListener) (deref l_label) (deref l_text) (deref l_maxSize) (deref l_constraints) (deref l_font) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox2__initFields this)
    (jm_setFocus_1__hZ (jm_getTextFieldItem_0 this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBox2__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CustomTextBox2__new_8 (p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_label = (jI p_label)
    let p_text = (jI p_text)
    let p_maxSize = (jI p_maxSize)
    let p_constraints = (jI p_constraints)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CustomTextBox2__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextBox2) (deref jsize_CustomTextBox2))
    (CustomTextBox2__init_8 (deref this) p_cmdListener p_label p_text p_maxSize p_constraints p_font p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


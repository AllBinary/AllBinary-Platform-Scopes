#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.graphics.font
# jclass UpdateMyFontProcessor extends MyFontProcessor
# jfield UpdateMyFontProcessor updateMeasurementProcessor
global UpdateMyFontProcessor__sinit = 0:i64
# jsig UpdateMyFontProcessor__clinit -> i64
fn UpdateMyFontProcessor__clinit ()
    returning i64
    if ((deref UpdateMyFontProcessor__sinit) != 0:i64)
        return 0:i64
    UpdateMyFontProcessor__sinit = 1:i64
    (MyFontProcessor__clinit)
    return 0:i64
# jsig UpdateMyFontProcessor__initFields i64 -> i64
fn UpdateMyFontProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UpdateMyFontProcessor__init_1 i64 i64 -> i64
fn UpdateMyFontProcessor__init_1 (this p_keyValueDrawCharArray)
    returning i64
    let this = (jI this)
    let p_keyValueDrawCharArray = (jI p_keyValueDrawCharArray)
    local l_keyValueDrawCharArray : i64 = p_keyValueDrawCharArray
    (MyFontProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProcessor__initFields this)
    (UpdateMyFontProcessor__uset_updateMeasurementProcessor this (deref l_keyValueDrawCharArray))
    return 0:i64
# jsig UpdateMyFontProcessor__new_1 i64 -> i64
fn UpdateMyFontProcessor__new_1 (p_keyValueDrawCharArray)
    returning i64
    let p_keyValueDrawCharArray = (jI p_keyValueDrawCharArray)
    (UpdateMyFontProcessor__clinit)
    local this : i64 = (jnew (deref jcid_UpdateMyFontProcessor) (deref jsize_UpdateMyFontProcessor))
    (UpdateMyFontProcessor__init_1 (deref this) p_keyValueDrawCharArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpdateMyFontProcessor__m_process_1__pO__xGraphics i64 i64 -> i64
fn UpdateMyFontProcessor__m_process_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_updateMeasurement_1__hO__xGraphics (UpdateMyFontProcessor__uget_updateMeasurementProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


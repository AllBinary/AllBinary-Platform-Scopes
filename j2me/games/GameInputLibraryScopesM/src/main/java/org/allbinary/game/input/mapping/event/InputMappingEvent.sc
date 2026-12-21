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
# jpackage org.allbinary.game.input.mapping.event
# jclass InputMappingEvent extends AllBinaryEventObject
# jfield InputMappingEvent inputToGameKeyMapping
global InputMappingEvent__sinit = 0:i64
# jsig InputMappingEvent__clinit -> i64
fn InputMappingEvent__clinit ()
    returning i64
    if ((deref InputMappingEvent__sinit) != 0:i64)
        return 0:i64
    InputMappingEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig InputMappingEvent__initFields i64 -> i64
fn InputMappingEvent__initFields (this)
    returning i64
    let this = (jI this)
    (InputMappingEvent__uset_inputToGameKeyMapping this (InputToGameKeyMapping__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMappingEvent__init_1 i64 i64 -> i64
fn InputMappingEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingEvent__initFields this)
    return 0:i64
# jsig InputMappingEvent__new_1 i64 -> i64
fn InputMappingEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (InputMappingEvent__clinit)
    local this : i64 = (jnew (deref jcid_InputMappingEvent) (deref jsize_InputMappingEvent))
    (InputMappingEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputMappingEvent__m_setInputToGameKeyMapping_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn InputMappingEvent__m_setInputToGameKeyMapping_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    (InputMappingEvent__uset_inputToGameKeyMapping this (deref l_inputToGameKeyMapping))
    return 0:i64
# jsig InputMappingEvent__m_getInputToGameKeyMapping_0 i64 -> i64
fn InputMappingEvent__m_getInputToGameKeyMapping_0 (this)
    returning i64
    let this = (jI this)
    return (InputMappingEvent__uget_inputToGameKeyMapping this)


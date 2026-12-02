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
# jpackage org.allbinary.game.paint.help
# jclass UpdateMyFontProperties extends Object
# jfield UpdateMyFontProperties actionStringArray keymappingBeginWidthArray actionStringDeltaXArray inputDeltaXArray sepArray sepWidthArray charHeight
global UpdateMyFontProperties__sinit = 0:i64
# jsig UpdateMyFontProperties__clinit -> i64
fn UpdateMyFontProperties__clinit ()
    returning i64
    if ((deref UpdateMyFontProperties__sinit) != 0:i64)
        return 0:i64
    UpdateMyFontProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UpdateMyFontProperties__initFields i64 -> i64
fn UpdateMyFontProperties__initFields (this)
    returning i64
    let this = (jI this)
    (UpdateMyFontProperties__uset_actionStringArray this (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProperties__uset_keymappingBeginWidthArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProperties__uset_actionStringDeltaXArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProperties__uset_inputDeltaXArray this (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProperties__uset_sepArray this (jgetf_ONE_EMPTY_STRING_ARRAY_OF_ARRAYS (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateMyFontProperties__uset_sepWidthArray this (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateMyFontProperties__init_0 i64 -> i64
fn UpdateMyFontProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UpdateMyFontProperties__initFields this)
# jsig UpdateMyFontProperties__new_0 -> i64
fn UpdateMyFontProperties__new_0 ()
    returning i64
    (UpdateMyFontProperties__clinit)
    local this : i64 = (jnew (deref jcid_UpdateMyFontProperties) (deref jsize_UpdateMyFontProperties))
    (UpdateMyFontProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


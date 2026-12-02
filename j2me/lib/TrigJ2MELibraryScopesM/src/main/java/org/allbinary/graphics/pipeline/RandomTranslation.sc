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
# jpackage org.allbinary.graphics.pipeline
# jclass RandomTranslation extends Object
global RandomTranslation__sinit = 0:i64
# jsig RandomTranslation__clinit -> i64
fn RandomTranslation__clinit ()
    returning i64
    if ((deref RandomTranslation__sinit) != 0:i64)
        return 0:i64
    RandomTranslation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RandomTranslation__initFields i64 -> i64
fn RandomTranslation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RandomTranslation__init_0 i64 -> i64
fn RandomTranslation__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RandomTranslation__initFields this)
# jsig RandomTranslation__new_0 -> i64
fn RandomTranslation__new_0 ()
    returning i64
    (RandomTranslation__clinit)
    local this : i64 = (jnew (deref jcid_RandomTranslation) (deref jsize_RandomTranslation))
    (RandomTranslation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RandomTranslation__s_getInstance_2__pOI i64 i64 -> i64
fn RandomTranslation__s_getInstance_2__pOI (p_vector p_howMuch)
    returning i64
    let p_vector = (jI p_vector)
    let p_howMuch = (jI p_howMuch)
    (RandomTranslation__clinit)
    local l_vector : i64 = p_vector
    local l_howMuch : i64 = p_howMuch
    local l_myRandomFactory : i64 = (MyRandomFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (ji (0:i64 - (jm_getNextInt_1__hI (deref l_myRandomFactory) (deref l_howMuch))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getNextInt_1__hI (deref l_myRandomFactory) (deref l_howMuch))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsPipe : i64 = (BasicGraphicsPipeline__new_1 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createMatrix_0 (deref l_graphicsPipe))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_graphicsPipe) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getMatrix_0 (deref l_graphicsPipe))


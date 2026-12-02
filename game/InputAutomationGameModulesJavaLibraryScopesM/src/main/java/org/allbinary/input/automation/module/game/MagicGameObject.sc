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
# jpackage org.allbinary.input.automation.module.game
# jclass MagicGameObject extends MeteredGameObject implements MagicGameObjectInterface
# jfield MagicGameObject MP_LABEL
global MagicGameObject__sinit = 0:i64
# jsig MagicGameObject__clinit -> i64
fn MagicGameObject__clinit ()
    returning i64
    if ((deref MagicGameObject__sinit) != 0:i64)
        return 0:i64
    MagicGameObject__sinit = 1:i64
    (MeteredGameObject__clinit)
    return 0:i64
# jsig MagicGameObject__initFields i64 -> i64
fn MagicGameObject__initFields (this)
    returning i64
    let this = (jI this)
    (MagicGameObject__uset_MP_LABEL this (jr_str "MP:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MagicGameObject__init_4 i64 i64 i64 i64 i64 -> i64
fn MagicGameObject__init_4 (this p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_minX : i64 = p_minX
    local l_maxX : i64 = p_maxX
    local l_y : i64 = p_y
    (MeteredGameObject__init_4 this (deref l_bufferedImage) (deref l_minX) (deref l_maxX) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MagicGameObject__initFields this)
    return 0:i64
# jsig MagicGameObject__new_4 i64 i64 i64 i64 -> i64
fn MagicGameObject__new_4 (p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    (MagicGameObject__clinit)
    local this : i64 = (jnew (deref jcid_MagicGameObject) (deref jsize_MagicGameObject))
    (MagicGameObject__init_4 (deref this) p_bufferedImage p_minX p_maxX p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MagicGameObject__m_toString_0 i64 -> i64
fn MagicGameObject__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MagicGameObject__uget_MP_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MeteredGameObject__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


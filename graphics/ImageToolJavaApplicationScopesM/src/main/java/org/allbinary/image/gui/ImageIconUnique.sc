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
# jpackage org.allbinary.image.gui
# jclass ImageIconUnique extends ImageIcon
# jfield ImageIconUnique id
global ImageIconUnique__sinit = 0:i64
# jsig ImageIconUnique__clinit -> i64
fn ImageIconUnique__clinit ()
    returning i64
    if ((deref ImageIconUnique__sinit) != 0:i64)
        return 0:i64
    ImageIconUnique__sinit = 1:i64
    (ImageIcon__clinit)
    return 0:i64
# jsig ImageIconUnique__initFields i64 -> i64
fn ImageIconUnique__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageIconUnique__init_2 i64 i64 i64 -> i64
fn ImageIconUnique__init_2 (this p_bufferedImage p_index)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_index = (jI p_index)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_index : i64 = p_index
    (ImageIcon__init_1 this (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageIconUnique__initFields this)
    (jm_setId_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageIconUnique__new_2 i64 i64 -> i64
fn ImageIconUnique__new_2 (p_bufferedImage p_index)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_index = (jI p_index)
    (ImageIconUnique__clinit)
    local this : i64 = (jnew (deref jcid_ImageIconUnique) (deref jsize_ImageIconUnique))
    (ImageIconUnique__init_2 (deref this) p_bufferedImage p_index)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageIconUnique__m_getId_0 i64 -> i64
fn ImageIconUnique__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (ImageIconUnique__uget_id this)
# jsig ImageIconUnique__m_setId_1__pI i64 i64 -> i64
fn ImageIconUnique__m_setId_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (ImageIconUnique__uset_id this (deref l_id))
    return 0:i64


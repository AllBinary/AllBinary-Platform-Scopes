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
# jpackage org.allbinary.game.layer
# jclass SpriteFactory extends Object implements SpriteFactoryInterface
# jfield SpriteFactory logUtil
global SpriteFactory__sinit = 0:i64
global SpriteFactory__sv_instance = 0:i64
# jsig SpriteFactory__sget_instance -> i64
fn SpriteFactory__sget_instance ()
    returning i64
    (SpriteFactory__clinit)
    return (deref SpriteFactory__sv_instance)
# jsig SpriteFactory__sset_instance i64 -> i64
fn SpriteFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SpriteFactory__clinit)
    SpriteFactory__sv_instance = v
    return v
# jsig SpriteFactory__clinit -> i64
fn SpriteFactory__clinit ()
    returning i64
    if ((deref SpriteFactory__sinit) != 0:i64)
        return 0:i64
    SpriteFactory__sinit = 1:i64
    (Object__clinit)
    SpriteFactory__sv_instance = (SpriteFactory__new_0)
    return 0:i64
# jsig SpriteFactory__initFields i64 -> i64
fn SpriteFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SpriteFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteFactory__init_0 i64 -> i64
fn SpriteFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpriteFactory__initFields this)
# jsig SpriteFactory__new_0 -> i64
fn SpriteFactory__new_0 ()
    returning i64
    (SpriteFactory__clinit)
    local this : i64 = (jnew (deref jcid_SpriteFactory) (deref jsize_SpriteFactory))
    (SpriteFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteFactory__s_getInstance_0 -> i64
fn SpriteFactory__s_getInstance_0 ()
    returning i64
    (SpriteFactory__clinit)
    return (SpriteFactory__sget_instance)
# jsig SpriteFactory__m_createSprite_3__pOII__xImage_int_int i64 i64 i64 i64 -> i64
fn SpriteFactory__m_createSprite_3__pOII__xImage_int_int (this p_image p_frameWidth p_frameHeight)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_frameWidth = (jI p_frameWidth)
    let p_frameHeight = (jI p_frameHeight)
    local l_image : i64 = p_image
    local l_frameWidth : i64 = p_frameWidth
    local l_frameHeight : i64 = p_frameHeight
    return (Sprite__new_5 (deref l_image) (deref l_frameWidth) (deref l_frameHeight) (jidiv (jm_getWidth_0 (deref l_image)) (deref l_frameWidth)) (jidiv (jm_getHeight_0 (deref l_image)) (deref l_frameHeight)))


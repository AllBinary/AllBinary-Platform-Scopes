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
# jpackage org.allbinary.game.displayable.canvas
# jclass NullAllBinaryGameCanvas extends Object implements AllBinaryGameCanvasInterface
global NullAllBinaryGameCanvas__sinit = 0:i64
global NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS = 0:i64
# jsig NullAllBinaryGameCanvas__sget_NULL_ALLBINARY_GAME_CANVAS -> i64
fn NullAllBinaryGameCanvas__sget_NULL_ALLBINARY_GAME_CANVAS ()
    returning i64
    (NullAllBinaryGameCanvas__clinit)
    return (deref NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS)
# jsig NullAllBinaryGameCanvas__sset_NULL_ALLBINARY_GAME_CANVAS i64 -> i64
fn NullAllBinaryGameCanvas__sset_NULL_ALLBINARY_GAME_CANVAS (v)
    returning i64
    let v = (jI v)
    (NullAllBinaryGameCanvas__clinit)
    NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS = v
    return v
# jsig NullAllBinaryGameCanvas__clinit -> i64
fn NullAllBinaryGameCanvas__clinit ()
    returning i64
    if ((deref NullAllBinaryGameCanvas__sinit) != 0:i64)
        return 0:i64
    NullAllBinaryGameCanvas__sinit = 1:i64
    (Object__clinit)
    NullAllBinaryGameCanvas__sv_NULL_ALLBINARY_GAME_CANVAS = (NullAllBinaryGameCanvas__new_0)
    return 0:i64
# jsig NullAllBinaryGameCanvas__initFields i64 -> i64
fn NullAllBinaryGameCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAllBinaryGameCanvas__init_0 i64 -> i64
fn NullAllBinaryGameCanvas__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullAllBinaryGameCanvas__initFields this)
# jsig NullAllBinaryGameCanvas__new_0 -> i64
fn NullAllBinaryGameCanvas__new_0 ()
    returning i64
    (NullAllBinaryGameCanvas__clinit)
    local this : i64 = (jnew (deref jcid_NullAllBinaryGameCanvas) (deref jsize_NullAllBinaryGameCanvas))
    (NullAllBinaryGameCanvas__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullAllBinaryGameCanvas__m_getLayerManager_0 i64 -> i64
fn NullAllBinaryGameCanvas__m_getLayerManager_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAllBinaryGameCanvas__m_addCommand_1__pO__xCommand i64 i64 -> i64
fn NullAllBinaryGameCanvas__m_addCommand_1__pO__xCommand (this p_cmd)
    returning i64
    let this = (jI this)
    let p_cmd = (jI p_cmd)
    local l_cmd : i64 = p_cmd
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAllBinaryGameCanvas__m_getHeight_0 i64 -> i64
fn NullAllBinaryGameCanvas__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAllBinaryGameCanvas__m_getWidth_0 i64 -> i64
fn NullAllBinaryGameCanvas__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAllBinaryGameCanvas__m_removeCommand_1__pO__xCommand i64 i64 -> i64
fn NullAllBinaryGameCanvas__m_removeCommand_1__pO__xCommand (this p_cmd)
    returning i64
    let this = (jI this)
    let p_cmd = (jI p_cmd)
    local l_cmd : i64 = p_cmd
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAllBinaryGameCanvas__m_setCommandListener_1__pO__xCommandListener i64 i64 -> i64
fn NullAllBinaryGameCanvas__m_setCommandListener_1__pO__xCommandListener (this p_l)
    returning i64
    let this = (jI this)
    let p_l = (jI p_l)
    local l_l : i64 = p_l
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


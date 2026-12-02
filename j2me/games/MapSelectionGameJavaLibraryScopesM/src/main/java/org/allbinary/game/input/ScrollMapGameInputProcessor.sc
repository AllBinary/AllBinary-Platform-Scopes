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
# jpackage org.allbinary.game.input
# jclass ScrollMapGameInputProcessor extends GameInputProcessor
# jfield ScrollMapGameInputProcessor scrollMapPlayerGameInput
global ScrollMapGameInputProcessor__sinit = 0:i64
# jsig ScrollMapGameInputProcessor__clinit -> i64
fn ScrollMapGameInputProcessor__clinit ()
    returning i64
    if ((deref ScrollMapGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    ScrollMapGameInputProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig ScrollMapGameInputProcessor__initFields i64 -> i64
fn ScrollMapGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollMapGameInputProcessor__init_1 i64 i64 -> i64
fn ScrollMapGameInputProcessor__init_1 (this p_scrollMapPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_scrollMapPlayerGameInput = (jI p_scrollMapPlayerGameInput)
    local l_scrollMapPlayerGameInput : i64 = p_scrollMapPlayerGameInput
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapGameInputProcessor__initFields this)
    (ScrollMapGameInputProcessor__uset_scrollMapPlayerGameInput this (deref l_scrollMapPlayerGameInput))
    return 0:i64
# jsig ScrollMapGameInputProcessor__new_1 i64 -> i64
fn ScrollMapGameInputProcessor__new_1 (p_scrollMapPlayerGameInput)
    returning i64
    let p_scrollMapPlayerGameInput = (jI p_scrollMapPlayerGameInput)
    (ScrollMapGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ScrollMapGameInputProcessor) (deref jsize_ScrollMapGameInputProcessor))
    (ScrollMapGameInputProcessor__init_1 (deref this) p_scrollMapPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


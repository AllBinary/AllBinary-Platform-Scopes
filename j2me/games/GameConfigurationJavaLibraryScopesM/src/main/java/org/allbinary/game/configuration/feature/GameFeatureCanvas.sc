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
# jpackage org.allbinary.game.configuration.feature
# jclass GameFeatureCanvas extends Canvas
global GameFeatureCanvas__sinit = 0:i64
# jsig GameFeatureCanvas__clinit -> i64
fn GameFeatureCanvas__clinit ()
    returning i64
    if ((deref GameFeatureCanvas__sinit) != 0:i64)
        return 0:i64
    GameFeatureCanvas__sinit = 1:i64
    (Canvas__clinit)
    return 0:i64
# jsig GameFeatureCanvas__initFields i64 -> i64
fn GameFeatureCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameFeatureCanvas__init_0 i64 -> i64
fn GameFeatureCanvas__init_0 (this)
    returning i64
    let this = (jI this)
    (Canvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureCanvas__initFields this)
    return 0:i64
# jsig GameFeatureCanvas__new_0 -> i64
fn GameFeatureCanvas__new_0 ()
    returning i64
    (GameFeatureCanvas__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureCanvas) (deref jsize_GameFeatureCanvas))
    (GameFeatureCanvas__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameFeatureCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64


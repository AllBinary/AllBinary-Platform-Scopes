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
# jpackage org.allbinary.game.layer.pickup
# jclass IconLayerFactory extends Object
global IconLayerFactory__sinit = 0:i64
# jsig IconLayerFactory__clinit -> i64
fn IconLayerFactory__clinit ()
    returning i64
    if ((deref IconLayerFactory__sinit) != 0:i64)
        return 0:i64
    IconLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IconLayerFactory__initFields i64 -> i64
fn IconLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IconLayerFactory__init_0 i64 -> i64
fn IconLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (IconLayerFactory__initFields this)
# jsig IconLayerFactory__new_0 -> i64
fn IconLayerFactory__new_0 ()
    returning i64
    (IconLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_IconLayerFactory) (deref jsize_IconLayerFactory))
    (IconLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IconLayerFactory__s_getInstance_3__pOII i64 i64 i64 -> i64
fn IconLayerFactory__s_getInstance_3__pOII (p_animationInterface p_width p_height)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (IconLayerFactory__clinit)
    local l_animationInterface : i64 = p_animationInterface
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return (IconLayer__new_3 (deref l_animationInterface) (deref l_width) (deref l_height))


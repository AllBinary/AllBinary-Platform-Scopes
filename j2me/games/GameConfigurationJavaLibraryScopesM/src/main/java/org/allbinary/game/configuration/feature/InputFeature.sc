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
# jclass InputFeature extends Feature
global InputFeature__sinit = 0:i64
# jsig InputFeature__clinit -> i64
fn InputFeature__clinit ()
    returning i64
    if ((deref InputFeature__sinit) != 0:i64)
        return 0:i64
    InputFeature__sinit = 1:i64
    (Feature__clinit)
    return 0:i64
# jsig InputFeature__initFields i64 -> i64
fn InputFeature__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputFeature__init_1 i64 i64 -> i64
fn InputFeature__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Feature__init_1 this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeature__initFields this)
    return 0:i64
# jsig InputFeature__new_1 i64 -> i64
fn InputFeature__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (InputFeature__clinit)
    local this : i64 = (jnew (deref jcid_InputFeature) (deref jsize_InputFeature))
    (InputFeature__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


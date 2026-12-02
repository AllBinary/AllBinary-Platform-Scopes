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
# jpackage org.allbinary.media.graphics.geography.map.drop
# jclass NullDropCellPositionGenerator extends BaseDropCellPositionGenerator
global NullDropCellPositionGenerator__sinit = 0:i64
global NullDropCellPositionGenerator__sv_instance = 0:i64
# jsig NullDropCellPositionGenerator__sget_instance -> i64
fn NullDropCellPositionGenerator__sget_instance ()
    returning i64
    (NullDropCellPositionGenerator__clinit)
    return (deref NullDropCellPositionGenerator__sv_instance)
# jsig NullDropCellPositionGenerator__sset_instance i64 -> i64
fn NullDropCellPositionGenerator__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullDropCellPositionGenerator__clinit)
    NullDropCellPositionGenerator__sv_instance = v
    return v
# jsig NullDropCellPositionGenerator__clinit -> i64
fn NullDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref NullDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    NullDropCellPositionGenerator__sinit = 1:i64
    (BaseDropCellPositionGenerator__clinit)
    NullDropCellPositionGenerator__sv_instance = (NullDropCellPositionGenerator__new_0)
    return 0:i64
# jsig NullDropCellPositionGenerator__initFields i64 -> i64
fn NullDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullDropCellPositionGenerator__init_0 i64 -> i64
fn NullDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseDropCellPositionGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullDropCellPositionGenerator__initFields this)
# jsig NullDropCellPositionGenerator__new_0 -> i64
fn NullDropCellPositionGenerator__new_0 ()
    returning i64
    (NullDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_NullDropCellPositionGenerator) (deref jsize_NullDropCellPositionGenerator))
    (NullDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullDropCellPositionGenerator__s_getInstance_0 -> i64
fn NullDropCellPositionGenerator__s_getInstance_0 ()
    returning i64
    (NullDropCellPositionGenerator__clinit)
    return (NullDropCellPositionGenerator__sget_instance)


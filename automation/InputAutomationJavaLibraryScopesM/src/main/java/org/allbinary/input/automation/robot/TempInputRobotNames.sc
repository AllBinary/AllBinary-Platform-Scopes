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
# jpackage org.allbinary.input.automation.robot
# jclass TempInputRobotNames extends Object
global TempInputRobotNames__sinit = 0:i64
global TempInputRobotNames__sv_LOW_NAME = 0:i64
# jsig TempInputRobotNames__sget_LOW_NAME -> i64
fn TempInputRobotNames__sget_LOW_NAME ()
    returning i64
    (TempInputRobotNames__clinit)
    return (deref TempInputRobotNames__sv_LOW_NAME)
# jsig TempInputRobotNames__sset_LOW_NAME i64 -> i64
fn TempInputRobotNames__sset_LOW_NAME (v)
    returning i64
    let v = (jI v)
    (TempInputRobotNames__clinit)
    TempInputRobotNames__sv_LOW_NAME = v
    return v
global TempInputRobotNames__sv_SYS_NAME = 0:i64
# jsig TempInputRobotNames__sget_SYS_NAME -> i64
fn TempInputRobotNames__sget_SYS_NAME ()
    returning i64
    (TempInputRobotNames__clinit)
    return (deref TempInputRobotNames__sv_SYS_NAME)
# jsig TempInputRobotNames__sset_SYS_NAME i64 -> i64
fn TempInputRobotNames__sset_SYS_NAME (v)
    returning i64
    let v = (jI v)
    (TempInputRobotNames__clinit)
    TempInputRobotNames__sv_SYS_NAME = v
    return v
global TempInputRobotNames__sv_DX_NAME = 0:i64
# jsig TempInputRobotNames__sget_DX_NAME -> i64
fn TempInputRobotNames__sget_DX_NAME ()
    returning i64
    (TempInputRobotNames__clinit)
    return (deref TempInputRobotNames__sv_DX_NAME)
# jsig TempInputRobotNames__sset_DX_NAME i64 -> i64
fn TempInputRobotNames__sset_DX_NAME (v)
    returning i64
    let v = (jI v)
    (TempInputRobotNames__clinit)
    TempInputRobotNames__sv_DX_NAME = v
    return v
# jsig TempInputRobotNames__clinit -> i64
fn TempInputRobotNames__clinit ()
    returning i64
    if ((deref TempInputRobotNames__sinit) != 0:i64)
        return 0:i64
    TempInputRobotNames__sinit = 1:i64
    (Object__clinit)
    TempInputRobotNames__sv_LOW_NAME = (jr_str "Low Level")
    TempInputRobotNames__sv_SYS_NAME = (jr_str "System Drivers")
    TempInputRobotNames__sv_DX_NAME = (jr_str "DirectX")
    return 0:i64
# jsig TempInputRobotNames__initFields i64 -> i64
fn TempInputRobotNames__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TempInputRobotNames__init_0 i64 -> i64
fn TempInputRobotNames__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TempInputRobotNames__initFields this)
    return 0:i64
# jsig TempInputRobotNames__new_0 -> i64
fn TempInputRobotNames__new_0 ()
    returning i64
    (TempInputRobotNames__clinit)
    local this : i64 = (jnew (deref jcid_TempInputRobotNames) (deref jsize_TempInputRobotNames))
    (TempInputRobotNames__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


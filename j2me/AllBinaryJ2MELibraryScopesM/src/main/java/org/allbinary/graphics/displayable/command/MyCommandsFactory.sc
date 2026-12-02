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
# jpackage org.allbinary.graphics.displayable.command
# jclass MyCommandsFactory extends Object
# jfield MyCommandsFactory NO_COMMAND GAUGE_CHANGE SET_DISPLAYABLE PAUSE_COMMAND RESUME_COMMAND
global MyCommandsFactory__sinit = 0:i64
global MyCommandsFactory__sv_instance = 0:i64
# jsig MyCommandsFactory__sget_instance -> i64
fn MyCommandsFactory__sget_instance ()
    returning i64
    (MyCommandsFactory__clinit)
    return (deref MyCommandsFactory__sv_instance)
# jsig MyCommandsFactory__sset_instance i64 -> i64
fn MyCommandsFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MyCommandsFactory__clinit)
    MyCommandsFactory__sv_instance = v
    return v
# jsig MyCommandsFactory__clinit -> i64
fn MyCommandsFactory__clinit ()
    returning i64
    if ((deref MyCommandsFactory__sinit) != 0:i64)
        return 0:i64
    MyCommandsFactory__sinit = 1:i64
    (Object__clinit)
    MyCommandsFactory__sv_instance = (MyCommandsFactory__new_0)
    return 0:i64
# jsig MyCommandsFactory__initFields i64 -> i64
fn MyCommandsFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MyCommandsFactory__uset_NO_COMMAND this (Command__new_4 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) -1:i64 -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCommandsFactory__uset_GAUGE_CHANGE this (Command__new_4 (jr_str "GAUGE_CHANGE") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_ITEM) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCommandsFactory__uset_SET_DISPLAYABLE this (Command__new_4 (jr_str "Display") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCommandsFactory__uset_PAUSE_COMMAND this (Command__new_4 (jr_str "Pause") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCommandsFactory__uset_RESUME_COMMAND this (Command__new_4 (jr_str "Resume") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCommandsFactory__s_getInstance_0 -> i64
fn MyCommandsFactory__s_getInstance_0 ()
    returning i64
    (MyCommandsFactory__clinit)
    return (MyCommandsFactory__sget_instance)
# jsig MyCommandsFactory__init_0 i64 -> i64
fn MyCommandsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCommandsFactory__initFields this)
    return 0:i64
# jsig MyCommandsFactory__new_0 -> i64
fn MyCommandsFactory__new_0 ()
    returning i64
    (MyCommandsFactory__clinit)
    local this : i64 = (jnew (deref jcid_MyCommandsFactory) (deref jsize_MyCommandsFactory))
    (MyCommandsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


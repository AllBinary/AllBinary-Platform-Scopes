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
# jclass InputProcessorFactory extends Object
# jfield InputProcessorFactory inputProcessor
global InputProcessorFactory__sinit = 0:i64
global InputProcessorFactory__sv_instance = 0:i64
# jsig InputProcessorFactory__sget_instance -> i64
fn InputProcessorFactory__sget_instance ()
    returning i64
    (InputProcessorFactory__clinit)
    return (deref InputProcessorFactory__sv_instance)
# jsig InputProcessorFactory__sset_instance i64 -> i64
fn InputProcessorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputProcessorFactory__clinit)
    InputProcessorFactory__sv_instance = v
    return v
# jsig InputProcessorFactory__clinit -> i64
fn InputProcessorFactory__clinit ()
    returning i64
    if ((deref InputProcessorFactory__sinit) != 0:i64)
        return 0:i64
    InputProcessorFactory__sinit = 1:i64
    (Object__clinit)
    InputProcessorFactory__sv_instance = (InputProcessorFactory__new_0)
    return 0:i64
# jsig InputProcessorFactory__initFields i64 -> i64
fn InputProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputProcessorFactory__uset_inputProcessor this (InputProcessor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputProcessorFactory__init_0 i64 -> i64
fn InputProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputProcessorFactory__initFields this)
# jsig InputProcessorFactory__new_0 -> i64
fn InputProcessorFactory__new_0 ()
    returning i64
    (InputProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputProcessorFactory) (deref jsize_InputProcessorFactory))
    (InputProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputProcessorFactory__s_getInstance_0 -> i64
fn InputProcessorFactory__s_getInstance_0 ()
    returning i64
    (InputProcessorFactory__clinit)
    return (InputProcessorFactory__sget_instance)
# jsig InputProcessorFactory__m_getInputProcessor_0 i64 -> i64
fn InputProcessorFactory__m_getInputProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (InputProcessorFactory__uget_inputProcessor this)


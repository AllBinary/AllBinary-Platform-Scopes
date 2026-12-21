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
# jpackage org.allbinary.game.midlet
# jclass DemoSetup extends Object
global DemoSetup__sinit = 0:i64
# jsig DemoSetup__clinit -> i64
fn DemoSetup__clinit ()
    returning i64
    if ((deref DemoSetup__sinit) != 0:i64)
        return 0:i64
    DemoSetup__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DemoSetup__initFields i64 -> i64
fn DemoSetup__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoSetup__init_0 i64 -> i64
fn DemoSetup__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DemoSetup__initFields this)
# jsig DemoSetup__new_0 -> i64
fn DemoSetup__new_0 ()
    returning i64
    (DemoSetup__clinit)
    local this : i64 = (jnew (deref jcid_DemoSetup) (deref jsize_DemoSetup))
    (DemoSetup__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoSetup__m_init_1__pO__xGameMidlet i64 i64 -> i64
fn DemoSetup__m_init_1__pO__xGameMidlet (this p_gameMidlet)
    returning i64
    let this = (jI this)
    let p_gameMidlet = (jI p_gameMidlet)
    local l_gameMidlet : i64 = p_gameMidlet
    return 0:i64


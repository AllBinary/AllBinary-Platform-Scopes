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
# jclass TestInputExample extends Object implements TestInputInterface
# jfield TestInputExample testValue
global TestInputExample__sinit = 0:i64
# jsig TestInputExample__clinit -> i64
fn TestInputExample__clinit ()
    returning i64
    if ((deref TestInputExample__sinit) != 0:i64)
        return 0:i64
    TestInputExample__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TestInputExample__initFields i64 -> i64
fn TestInputExample__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputExample__init_0 i64 -> i64
fn TestInputExample__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TestInputExample__initFields this)
# jsig TestInputExample__new_0 -> i64
fn TestInputExample__new_0 ()
    returning i64
    (TestInputExample__clinit)
    local this : i64 = (jnew (deref jcid_TestInputExample) (deref jsize_TestInputExample))
    (TestInputExample__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestInputExample__m_up_0 i64 -> i64
fn TestInputExample__m_up_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputExample__m_down_0 i64 -> i64
fn TestInputExample__m_down_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputExample__m_left_0 i64 -> i64
fn TestInputExample__m_left_0 (this)
    returning i64
    let this = (jI this)
    (TestInputExample__uset_testValue this (ji ((TestInputExample__uget_testValue this) + 1:i64)))
    return 0:i64
# jsig TestInputExample__m_right_0 i64 -> i64
fn TestInputExample__m_right_0 (this)
    returning i64
    let this = (jI this)
    (TestInputExample__uset_testValue this (ji ((TestInputExample__uget_testValue this) - 1:i64)))
    return 0:i64
# jsig TestInputExample__m_strafeLeft_0 i64 -> i64
fn TestInputExample__m_strafeLeft_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputExample__m_strafeRight_0 i64 -> i64
fn TestInputExample__m_strafeRight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputExample__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TestInputExample__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig TestInputExample__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn TestInputExample__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64


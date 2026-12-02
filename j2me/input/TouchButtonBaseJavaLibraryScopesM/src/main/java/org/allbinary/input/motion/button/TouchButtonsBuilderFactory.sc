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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonsBuilderFactory extends Object
global TouchButtonsBuilderFactory__sinit = 0:i64
global TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY = 0:i64
# jsig TouchButtonsBuilderFactory__sget_NO_TOUCH_BUTTON_BUILDER_FACTORY -> i64
fn TouchButtonsBuilderFactory__sget_NO_TOUCH_BUTTON_BUILDER_FACTORY ()
    returning i64
    (TouchButtonsBuilderFactory__clinit)
    return (deref TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY)
# jsig TouchButtonsBuilderFactory__sset_NO_TOUCH_BUTTON_BUILDER_FACTORY i64 -> i64
fn TouchButtonsBuilderFactory__sset_NO_TOUCH_BUTTON_BUILDER_FACTORY (v)
    returning i64
    let v = (jI v)
    (TouchButtonsBuilderFactory__clinit)
    TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY = v
    return v
# jsig TouchButtonsBuilderFactory__clinit -> i64
fn TouchButtonsBuilderFactory__clinit ()
    returning i64
    if ((deref TouchButtonsBuilderFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonsBuilderFactory__sinit = 1:i64
    (Object__clinit)
    TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY = (TouchButtonsBuilderFactory__new_0)
    return 0:i64
# jsig TouchButtonsBuilderFactory__initFields i64 -> i64
fn TouchButtonsBuilderFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonsBuilderFactory__init_0 i64 -> i64
fn TouchButtonsBuilderFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonsBuilderFactory__initFields this)
# jsig TouchButtonsBuilderFactory__new_0 -> i64
fn TouchButtonsBuilderFactory__new_0 ()
    returning i64
    (TouchButtonsBuilderFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsBuilderFactory) (deref jsize_TouchButtonsBuilderFactory))
    (TouchButtonsBuilderFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsBuilderFactory__m_getInstance_0 i64 -> i64
fn TouchButtonsBuilderFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (NoButtonsTouchInputFactory__s_getInstance_0)


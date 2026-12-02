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
# jclass MotionJ2MEGameInputMapping extends J2MEGameInputMapping
global MotionJ2MEGameInputMapping__sinit = 0:i64
# jsig MotionJ2MEGameInputMapping__clinit -> i64
fn MotionJ2MEGameInputMapping__clinit ()
    returning i64
    if ((deref MotionJ2MEGameInputMapping__sinit) != 0:i64)
        return 0:i64
    MotionJ2MEGameInputMapping__sinit = 1:i64
    (J2MEGameInputMapping__clinit)
    return 0:i64
# jsig MotionJ2MEGameInputMapping__initFields i64 -> i64
fn MotionJ2MEGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionJ2MEGameInputMapping__init_0 i64 -> i64
fn MotionJ2MEGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (J2MEGameInputMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MotionJ2MEGameInputMapping__initFields this)
# jsig MotionJ2MEGameInputMapping__new_0 -> i64
fn MotionJ2MEGameInputMapping__new_0 ()
    returning i64
    (MotionJ2MEGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_MotionJ2MEGameInputMapping) (deref jsize_MotionJ2MEGameInputMapping))
    (MotionJ2MEGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionJ2MEGameInputMapping__m_getDefault_0 i64 -> i64
fn MotionJ2MEGameInputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getInputMapping_0 (MotionJ2MEDefaultGameInputMapping__new_0))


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
# jclass BaseTouchInput extends Object
# jfield BaseTouchInput commonStrings basicArrayListUtil
global BaseTouchInput__sinit = 0:i64
# jsig BaseTouchInput__clinit -> i64
fn BaseTouchInput__clinit ()
    returning i64
    if ((deref BaseTouchInput__sinit) != 0:i64)
        return 0:i64
    BaseTouchInput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseTouchInput__initFields i64 -> i64
fn BaseTouchInput__initFields (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseTouchInput__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseTouchInput__init_0 i64 -> i64
fn BaseTouchInput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseTouchInput__initFields this)
    return 0:i64
# jsig BaseTouchInput__new_0 -> i64
fn BaseTouchInput__new_0 ()
    returning i64
    (BaseTouchInput__clinit)
    local this : i64 = (jnew (deref jcid_BaseTouchInput) (deref jsize_BaseTouchInput))
    (BaseTouchInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseTouchInput__m_getList_0 i64 -> i64
fn BaseTouchInput__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getImmutableInstance_0 (BaseTouchInput__uget_basicArrayListUtil this))
# jsig BaseTouchInput__m_toString_0 i64 -> i64
fn BaseTouchInput__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)


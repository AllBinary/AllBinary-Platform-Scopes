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
# jclass BasicTouchButtonsBuilder extends BaseTouchInput
# jfield BasicTouchButtonsBuilder logUtil
global BasicTouchButtonsBuilder__sinit = 0:i64
global BasicTouchButtonsBuilder__sv_SINGLETON = 0:i64
# jsig BasicTouchButtonsBuilder__sget_SINGLETON -> i64
fn BasicTouchButtonsBuilder__sget_SINGLETON ()
    returning i64
    (BasicTouchButtonsBuilder__clinit)
    return (deref BasicTouchButtonsBuilder__sv_SINGLETON)
# jsig BasicTouchButtonsBuilder__sset_SINGLETON i64 -> i64
fn BasicTouchButtonsBuilder__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (BasicTouchButtonsBuilder__clinit)
    BasicTouchButtonsBuilder__sv_SINGLETON = v
    return v
# jsig BasicTouchButtonsBuilder__clinit -> i64
fn BasicTouchButtonsBuilder__clinit ()
    returning i64
    if ((deref BasicTouchButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    BasicTouchButtonsBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    BasicTouchButtonsBuilder__sv_SINGLETON = (BasicTouchButtonsBuilder__new_0)
    return 0:i64
# jsig BasicTouchButtonsBuilder__initFields i64 -> i64
fn BasicTouchButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTouchButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchButtonsBuilder__init_0 i64 -> i64
fn BasicTouchButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicTouchButtonsBuilder__initFields this)
# jsig BasicTouchButtonsBuilder__new_0 -> i64
fn BasicTouchButtonsBuilder__new_0 ()
    returning i64
    (BasicTouchButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_BasicTouchButtonsBuilder) (deref jsize_BasicTouchButtonsBuilder))
    (BasicTouchButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTouchButtonsBuilder__s_getInstance_0 -> i64
fn BasicTouchButtonsBuilder__s_getInstance_0 ()
    returning i64
    (BasicTouchButtonsBuilder__clinit)
    return (BasicTouchButtonsBuilder__sget_SINGLETON)
# jsig BasicTouchButtonsBuilder__m_getList_0 i64 -> i64
fn BasicTouchButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BasicTouchButtonsBuilder__uget_logUtil this) (jgetf_START (BasicTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (BasicTouchButtonsBuilder__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BasicTouchButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (BasicTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (BasicTouchButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


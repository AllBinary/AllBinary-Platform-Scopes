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
# jclass NoButtonsBuilder extends BaseTouchInput
# jfield NoButtonsBuilder logUtil
global NoButtonsBuilder__sinit = 0:i64
# jsig NoButtonsBuilder__clinit -> i64
fn NoButtonsBuilder__clinit ()
    returning i64
    if ((deref NoButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    NoButtonsBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    return 0:i64
# jsig NoButtonsBuilder__initFields i64 -> i64
fn NoButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (NoButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoButtonsBuilder__init_0 i64 -> i64
fn NoButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoButtonsBuilder__initFields this)
# jsig NoButtonsBuilder__new_0 -> i64
fn NoButtonsBuilder__new_0 ()
    returning i64
    (NoButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_NoButtonsBuilder) (deref jsize_NoButtonsBuilder))
    (NoButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoButtonsBuilder__m_getList_0 i64 -> i64
fn NoButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (NoButtonsBuilder__uget_logUtil this) (jgetf_START (NoButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (NoButtonsBuilder__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (NoButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (NoButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (NoButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


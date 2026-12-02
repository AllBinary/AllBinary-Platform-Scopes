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
# jpackage org.allbinary.logic.communication.log
# jclass ForcedLogUtil extends Object
global ForcedLogUtil__sinit = 0:i64
# jsig ForcedLogUtil__clinit -> i64
fn ForcedLogUtil__clinit ()
    returning i64
    if ((deref ForcedLogUtil__sinit) != 0:i64)
        return 0:i64
    ForcedLogUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ForcedLogUtil__initFields i64 -> i64
fn ForcedLogUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ForcedLogUtil__init_0 i64 -> i64
fn ForcedLogUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ForcedLogUtil__initFields this)
# jsig ForcedLogUtil__new_0 -> i64
fn ForcedLogUtil__new_0 ()
    returning i64
    (ForcedLogUtil__clinit)
    local this : i64 = (jnew (deref jcid_ForcedLogUtil) (deref jsize_ForcedLogUtil))
    (ForcedLogUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ForcedLogUtil__s_log_2__pSO i64 i64 -> i64
fn ForcedLogUtil__s_log_2__pSO (p_message p_anyType)
    returning i64
    let p_message = (jI p_message)
    let p_anyType = (jI p_anyType)
    (ForcedLogUtil__clinit)
    local l_message : i64 = p_message
    local l_anyType : i64 = p_anyType
    loop ()
        (jthrow (Exception__new_1 (deref l_message)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (CommonStrings__s_getInstance_0)) (deref l_anyType) (jr_str "log") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


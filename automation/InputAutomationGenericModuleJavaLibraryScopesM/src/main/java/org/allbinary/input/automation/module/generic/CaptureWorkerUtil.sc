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
# jpackage org.allbinary.input.automation.module.generic
# jclass CaptureWorkerUtil extends Object
# jfield CaptureWorkerUtil logUtil
global CaptureWorkerUtil__sinit = 0:i64
# jsig CaptureWorkerUtil__clinit -> i64
fn CaptureWorkerUtil__clinit ()
    returning i64
    if ((deref CaptureWorkerUtil__sinit) != 0:i64)
        return 0:i64
    CaptureWorkerUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CaptureWorkerUtil__initFields i64 -> i64
fn CaptureWorkerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CaptureWorkerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptureWorkerUtil__init_0 i64 -> i64
fn CaptureWorkerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptureWorkerUtil__initFields this)
    return 0:i64
# jsig CaptureWorkerUtil__new_0 -> i64
fn CaptureWorkerUtil__new_0 ()
    returning i64
    (CaptureWorkerUtil__clinit)
    local this : i64 = (jnew (deref jcid_CaptureWorkerUtil) (deref jsize_CaptureWorkerUtil))
    (CaptureWorkerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CaptureWorkerUtil__s_processProfileActionConditions_2__pOO i64 i64 -> i64
fn CaptureWorkerUtil__s_processProfileActionConditions_2__pOO (p_vector p_frame)
    returning i64
    let p_vector = (jI p_vector)
    let p_frame = (jI p_frame)
    (CaptureWorkerUtil__clinit)
    local l_vector : i64 = p_vector
    local l_frame : i64 = p_frame
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (jr_str "CaptureWorkerUtil") (jr_str "processProfileActionConditions"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68389 : bool = true
    loop ()
        if (not (deref jfirst_N68389))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68389 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_profileActionConditionInterface : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_shouldProcess_1__hO__xLong (deref l_profileActionConditionInterface) (deref l_frame)))
            (jm_process_1__hO__xLong (deref l_profileActionConditionInterface) (deref l_frame))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.midlet
# jclass ProgressMidlet extends AllBinaryMidlet
# jfield ProgressMidlet abeClientInformation
global ProgressMidlet__sinit = 0:i64
# jsig ProgressMidlet__clinit -> i64
fn ProgressMidlet__clinit ()
    returning i64
    if ((deref ProgressMidlet__sinit) != 0:i64)
        return 0:i64
    ProgressMidlet__sinit = 1:i64
    (AllBinaryMidlet__clinit)
    return 0:i64
# jsig ProgressMidlet__initFields i64 -> i64
fn ProgressMidlet__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressMidlet__init_1 i64 i64 -> i64
fn ProgressMidlet__init_1 (this p_clientInformationFactory)
    returning i64
    let this = (jI this)
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    local l_clientInformationFactory : i64 = p_clientInformationFactory
    (AllBinaryMidlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressMidlet__initFields this)
    (jm_init_2__hUS (Globals__s_getInstance_0) (jm_getClassClassLoader_1__hO (TsUtil__s_getInstance_0) this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_preInit_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressMidlet__uset_abeClientInformation this (jm_getInstance_0 (deref l_clientInformationFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressMidlet__new_1 i64 -> i64
fn ProgressMidlet__new_1 (p_clientInformationFactory)
    returning i64
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    (ProgressMidlet__clinit)
    local this : i64 = (jnew (deref jcid_ProgressMidlet) (deref jsize_ProgressMidlet))
    (ProgressMidlet__init_1 (deref this) p_clientInformationFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressMidlet__m_preInit_0 i64 -> i64
fn ProgressMidlet__m_preInit_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressMidlet__m_exitProgress_1__pZ i64 i64 -> i64
fn ProgressMidlet__m_exitProgress_1__pZ (this p_isProgress)
    returning i64
    let this = (jI this)
    let p_isProgress = (jI p_isProgress)
    local l_isProgress : i64 = p_isProgress
    local l_processor : i64 = (jm_getExitInstance_1__hO (MidletExitProcessorFactory__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_primaryThreadPool : i64 = (PrimaryThreadPool__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_runnable : i64 = (ExitRunnable__new_3 this (deref l_processor) (deref l_isProgress))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runTask_1__hO__xRunnable (deref l_primaryThreadPool) (deref l_runnable))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ProgressMidlet__uget_logUtil this) (jgetf_EXCEPTION (ProgressMidlet__uget_commonStrings this)) this (jr_str "exit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            (jm_process_0 (deref l_processor))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (ProgressMidlet__uget_logUtil this) (jgetf_EXCEPTION (ProgressMidlet__uget_commonStrings this)) this (jr_str "exit") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


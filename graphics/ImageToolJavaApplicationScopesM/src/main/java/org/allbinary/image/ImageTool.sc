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
# jpackage org.allbinary.image
# jclass ImageTool extends Object
# jfield ImageTool logUtil
global ImageTool__sinit = 0:i64
# jsig ImageTool__clinit -> i64
fn ImageTool__clinit ()
    returning i64
    if ((deref ImageTool__sinit) != 0:i64)
        return 0:i64
    ImageTool__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageTool__initFields i64 -> i64
fn ImageTool__initFields (this)
    returning i64
    let this = (jI this)
    (ImageTool__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageTool__init_0 i64 -> i64
fn ImageTool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTool__initFields this)
    return 0:i64
# jsig ImageTool__new_0 -> i64
fn ImageTool__new_0 ()
    returning i64
    (ImageTool__clinit)
    local this : i64 = (jnew (deref jcid_ImageTool) (deref jsize_ImageTool))
    (ImageTool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageTool__s_main_1__pA i64 -> i64
fn ImageTool__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (ImageTool__clinit)
    local l_args : i64 = p_args
    (EventQueue__s_invokeLater_1__hO__xARunnable (ImageTool_1__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageTool_1 extends ARunnable
# jfield ImageTool_1 jouter
# jouter ImageTool_1 ImageTool
# jsig ImageTool_1__clinit -> i64
fn ImageTool_1__clinit ()
    returning i64
    return 0:i64
# jsig ImageTool_1__initFields i64 -> i64
fn ImageTool_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageTool_1__new_1 i64 -> i64
fn ImageTool_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageTool_1) (deref jsize_ImageTool_1))
    (ImageTool_1__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageTool_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageTool_1__m_run_0 i64 -> i64
fn ImageTool_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_putF_3__hSOS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (ImageToolJFrame__new_0) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.thread
# jclass ThreadFactoryUtil extends Object
# jfield ThreadFactoryUtil logUtil
global ThreadFactoryUtil__sinit = 0:i64
global ThreadFactoryUtil__sv_instance = 0:i64
# jsig ThreadFactoryUtil__sget_instance -> i64
fn ThreadFactoryUtil__sget_instance ()
    returning i64
    (ThreadFactoryUtil__clinit)
    return (deref ThreadFactoryUtil__sv_instance)
# jsig ThreadFactoryUtil__sset_instance i64 -> i64
fn ThreadFactoryUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThreadFactoryUtil__clinit)
    ThreadFactoryUtil__sv_instance = v
    return v
# jsig ThreadFactoryUtil__clinit -> i64
fn ThreadFactoryUtil__clinit ()
    returning i64
    if ((deref ThreadFactoryUtil__sinit) != 0:i64)
        return 0:i64
    ThreadFactoryUtil__sinit = 1:i64
    (Object__clinit)
    ThreadFactoryUtil__sv_instance = (ThreadFactoryUtil__new_0)
    return 0:i64
# jsig ThreadFactoryUtil__initFields i64 -> i64
fn ThreadFactoryUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ThreadFactoryUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadFactoryUtil__init_0 i64 -> i64
fn ThreadFactoryUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreadFactoryUtil__initFields this)
# jsig ThreadFactoryUtil__new_0 -> i64
fn ThreadFactoryUtil__new_0 ()
    returning i64
    (ThreadFactoryUtil__clinit)
    local this : i64 = (jnew (deref jcid_ThreadFactoryUtil) (deref jsize_ThreadFactoryUtil))
    (ThreadFactoryUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreadFactoryUtil__s_getInstance_0 -> i64
fn ThreadFactoryUtil__s_getInstance_0 ()
    returning i64
    (ThreadFactoryUtil__clinit)
    return (ThreadFactoryUtil__sget_instance)
# jsig ThreadFactoryUtil__m_getInstanceGameCanvasRunnable_1__pO__xGameCanvasRunnableInterface i64 i64 -> i64
fn ThreadFactoryUtil__m_getInstanceGameCanvasRunnable_1__pO__xGameCanvasRunnableInterface (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    return (jm_getInstanceType_2__hOI__xGameCanvasRunnableInterface_int this (deref l_runnable) (jm_getType_0 (deref l_runnable)))
# jsig ThreadFactoryUtil__m_getInstanceForRunnable_1__pO__xABRunnable i64 i64 -> i64
fn ThreadFactoryUtil__m_getInstanceForRunnable_1__pO__xABRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    return (jm_getInstanceType_2__hOI__xABRunnable_int this (deref l_runnable) (jm_getType_0 (deref l_runnable)))
# jsig ThreadFactoryUtil__m_getInstanceType_2__pOI__xRunnable_int i64 i64 i64 -> i64
fn ThreadFactoryUtil__m_getInstanceType_2__pOI__xRunnable_int (this p_runnable p_type)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    let p_type = (jI p_type)
    local l_runnable : i64 = p_runnable
    local l_type : i64 = p_type
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (J2MEUtil__s_isHTML_0))
        if (jt (jb ((jt (jb ((deref l_type) == (DemoCanvas__sget_TYPE)))) or (jt (jb ((deref l_type) == (AllBinaryGameCanvas__sget_TYPE)))))))
            local l_demoGameSingleThreadStartRunnable : i64 = (RunnableCanvasSingleThreadStartRunnable__new_1 (deref l_runnable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Using Pseudo Thread for DemoCanvas/AllBinaryGameCanvas under PlayN/HTML5: ")) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_runnable)))) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_primaryThreadPool : i64 = (PrimaryThreadPool__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_runTask_1__hO__xRunnableCanvasSingleThreadStartRunnable (deref l_primaryThreadPool) (deref l_demoGameSingleThreadStartRunnable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Using Pseudo Thread for Runnable under PlayN/HTML5: ")) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_runnable)))) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_primaryThreadPool : i64 = (PrimaryThreadPool__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_runTask_1__hO__xRunnable (deref l_primaryThreadPool) (deref l_runnable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_thread : i64 = (Thread__new_2 (deref l_runnable) (jm_toString_0 (deref l_runnable)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ThreadFactoryUtil__uget_logUtil this) (jm_toString_0 (deref l_thread)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_thread)
# jsig ThreadFactoryUtil__m_start_1__pO__xThread i64 i64 -> i64
fn ThreadFactoryUtil__m_start_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    (jm_start_0 (deref l_thread))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


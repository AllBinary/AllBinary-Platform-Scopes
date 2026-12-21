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
# jpackage org.allbinary.graphics.opengles.renderer
# jclass EmulatorCustomRenderer extends Object
# jfield EmulatorCustomRenderer logUtil commonStrings renderStrings
global EmulatorCustomRenderer__sinit = 0:i64
# jsig EmulatorCustomRenderer__clinit -> i64
fn EmulatorCustomRenderer__clinit ()
    returning i64
    if ((deref EmulatorCustomRenderer__sinit) != 0:i64)
        return 0:i64
    EmulatorCustomRenderer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmulatorCustomRenderer__initFields i64 -> i64
fn EmulatorCustomRenderer__initFields (this)
    returning i64
    let this = (jI this)
    (EmulatorCustomRenderer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmulatorCustomRenderer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmulatorCustomRenderer__uset_renderStrings this (RendererStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmulatorCustomRenderer__init_0 i64 -> i64
fn EmulatorCustomRenderer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EmulatorCustomRenderer__initFields this)
# jsig EmulatorCustomRenderer__new_0 -> i64
fn EmulatorCustomRenderer__new_0 ()
    returning i64
    (EmulatorCustomRenderer__clinit)
    local this : i64 = (jnew (deref jcid_EmulatorCustomRenderer) (deref jsize_EmulatorCustomRenderer))
    (EmulatorCustomRenderer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmulatorCustomRenderer__m_onSurfaceCreated_2__pOO__xGL10_EGLConfig i64 i64 i64 -> i64
fn EmulatorCustomRenderer__m_onSurfaceCreated_2__pOO__xGL10_EGLConfig (this p_gl p_eglConfig)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_eglConfig = (jI p_eglConfig)
    local l_gl : i64 = p_gl
    local l_eglConfig : i64 = p_eglConfig
    (jm_putF_3__hSOS (EmulatorCustomRenderer__uget_logUtil this) (jgetf_START (EmulatorCustomRenderer__uget_commonStrings this)) this (jgetf_ON_SURFACE_CREATED (EmulatorCustomRenderer__uget_renderStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_initEmulatorFactory : i64 = (InitEmulatorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isInitEmulator_0 (deref l_initEmulatorFactory))))
        loop ()
            local l_WAIT_FOR_EMULATOR : i64 = (jr_str "Waiting on Emulator Initialization")
            loop ()
                if (jt (jnot (jm_isInitEmulator_0 (deref l_initEmulatorFactory))))
                    (PreLogUtil__s_put_3__hSOS (deref l_WAIT_FOR_EMULATOR) this (jgetf_ON_SURFACE_CREATED (EmulatorCustomRenderer__uget_renderStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 180:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (EmulatorCustomRenderer__uget_logUtil this) (jgetf_EXCEPTION (EmulatorCustomRenderer__uget_commonStrings this)) this (jgetf_ON_SURFACE_CREATED (EmulatorCustomRenderer__uget_renderStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64


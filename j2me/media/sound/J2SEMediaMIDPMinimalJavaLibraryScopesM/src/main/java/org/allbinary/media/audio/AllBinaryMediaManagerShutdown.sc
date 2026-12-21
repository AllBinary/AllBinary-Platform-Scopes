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
# jpackage org.allbinary.media.audio
# jclass AllBinaryMediaManagerShutdown extends Object
global AllBinaryMediaManagerShutdown__sinit = 0:i64
global AllBinaryMediaManagerShutdown__sv_instance = 0:i64
# jsig AllBinaryMediaManagerShutdown__sget_instance -> i64
fn AllBinaryMediaManagerShutdown__sget_instance ()
    returning i64
    (AllBinaryMediaManagerShutdown__clinit)
    return (deref AllBinaryMediaManagerShutdown__sv_instance)
# jsig AllBinaryMediaManagerShutdown__sset_instance i64 -> i64
fn AllBinaryMediaManagerShutdown__sset_instance (v)
    returning i64
    let v = (jI v)
    (AllBinaryMediaManagerShutdown__clinit)
    AllBinaryMediaManagerShutdown__sv_instance = v
    return v
# jsig AllBinaryMediaManagerShutdown__clinit -> i64
fn AllBinaryMediaManagerShutdown__clinit ()
    returning i64
    if ((deref AllBinaryMediaManagerShutdown__sinit) != 0:i64)
        return 0:i64
    AllBinaryMediaManagerShutdown__sinit = 1:i64
    (Object__clinit)
    AllBinaryMediaManagerShutdown__sv_instance = (AllBinaryMediaManagerShutdown__new_0)
    return 0:i64
# jsig AllBinaryMediaManagerShutdown__initFields i64 -> i64
fn AllBinaryMediaManagerShutdown__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryMediaManagerShutdown__init_0 i64 -> i64
fn AllBinaryMediaManagerShutdown__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryMediaManagerShutdown__initFields this)
# jsig AllBinaryMediaManagerShutdown__new_0 -> i64
fn AllBinaryMediaManagerShutdown__new_0 ()
    returning i64
    (AllBinaryMediaManagerShutdown__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryMediaManagerShutdown) (deref jsize_AllBinaryMediaManagerShutdown))
    (AllBinaryMediaManagerShutdown__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryMediaManagerShutdown__s_shutdown_1__pO i64 -> i64
fn AllBinaryMediaManagerShutdown__s_shutdown_1__pO (p_soundsFactoryInterface)
    returning i64
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    (AllBinaryMediaManagerShutdown__clinit)
    local l_soundsFactoryInterface : i64 = p_soundsFactoryInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS__xString_AllBinaryMediaManagerShutdown_String (deref l_logUtil) (jgetf_START (deref l_commonStrings)) (AllBinaryMediaManagerShutdown__uget_instance 0:i64) (jr_str "shutdown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMediaManager__s_shutdown_1__hO__xSoundsFactoryInterface (deref l_soundsFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


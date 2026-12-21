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
# jclass TestRemoteLogUtil extends Object
global TestRemoteLogUtil__sinit = 0:i64
global TestRemoteLogUtil__sv_PATH = 0:i64
# jsig TestRemoteLogUtil__sget_PATH -> i64
fn TestRemoteLogUtil__sget_PATH ()
    returning i64
    (TestRemoteLogUtil__clinit)
    return (deref TestRemoteLogUtil__sv_PATH)
# jsig TestRemoteLogUtil__sset_PATH i64 -> i64
fn TestRemoteLogUtil__sset_PATH (v)
    returning i64
    let v = (jI v)
    (TestRemoteLogUtil__clinit)
    TestRemoteLogUtil__sv_PATH = v
    return v
# jsig TestRemoteLogUtil__clinit -> i64
fn TestRemoteLogUtil__clinit ()
    returning i64
    if ((deref TestRemoteLogUtil__sinit) != 0:i64)
        return 0:i64
    TestRemoteLogUtil__sinit = 1:i64
    (Object__clinit)
    TestRemoteLogUtil__sv_PATH = (jr_str "G:\\mnt\\bc\\mydev\\work\\allbinary_src\\licensing\\data\\")
    return 0:i64
# jsig TestRemoteLogUtil__initFields i64 -> i64
fn TestRemoteLogUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestRemoteLogUtil__init_0 i64 -> i64
fn TestRemoteLogUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestRemoteLogUtil__initFields this)
    (jm_init_2__hUS (Globals__s_getInstance_0) (jm_getClassLoader_0 (jr_classNameOf this)) (TestRemoteLogUtil__sget_PATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "Test") (jr_str "TestClass") (Exception__new_1 (jr_str "Pretend Exception")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestRemoteLogUtil__new_0 -> i64
fn TestRemoteLogUtil__new_0 ()
    returning i64
    (TestRemoteLogUtil__clinit)
    local this : i64 = (jnew (deref jcid_TestRemoteLogUtil) (deref jsize_TestRemoteLogUtil))
    (TestRemoteLogUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestRemoteLogUtil__s_main_1__pA i64 -> i64
fn TestRemoteLogUtil__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (TestRemoteLogUtil__clinit)
    local l_args : i64 = p_args
    (TestRemoteLogUtil__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


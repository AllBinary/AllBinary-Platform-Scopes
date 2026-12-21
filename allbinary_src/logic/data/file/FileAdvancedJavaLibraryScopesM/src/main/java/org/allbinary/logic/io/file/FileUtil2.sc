#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.logic.io.file
# jclass FileUtil2 extends Object
# jfield FileUtil2 logUtil commonStrings streamUtil
global FileUtil2__sinit = 0:i64
global FileUtil2__sv_instance = 0:i64
# jsig FileUtil2__sget_instance -> i64
fn FileUtil2__sget_instance ()
    returning i64
    (FileUtil2__clinit)
    return (deref FileUtil2__sv_instance)
# jsig FileUtil2__sset_instance i64 -> i64
fn FileUtil2__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileUtil2__clinit)
    FileUtil2__sv_instance = v
    return v
# jsig FileUtil2__clinit -> i64
fn FileUtil2__clinit ()
    returning i64
    if ((deref FileUtil2__sinit) != 0:i64)
        return 0:i64
    FileUtil2__sinit = 1:i64
    (Object__clinit)
    FileUtil2__sv_instance = (FileUtil2__new_0)
    return 0:i64
# jsig FileUtil2__initFields i64 -> i64
fn FileUtil2__initFields (this)
    returning i64
    let this = (jI this)
    (FileUtil2__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil2__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil2__uset_streamUtil this (StreamUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil2__s_getInstance_0 -> i64
fn FileUtil2__s_getInstance_0 ()
    returning i64
    (FileUtil2__clinit)
    return (FileUtil2__sget_instance)
# jsig FileUtil2__init_0 i64 -> i64
fn FileUtil2__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil2__initFields this)
    return 0:i64
# jsig FileUtil2__new_0 -> i64
fn FileUtil2__new_0 ()
    returning i64
    (FileUtil2__clinit)
    local this : i64 = (jnew (deref jcid_FileUtil2) (deref jsize_FileUtil2))
    (FileUtil2__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileUtil2__m_loadFileAsList_3__pOIA__xAbFile_int_byteA i64 i64 i64 i64 -> i64
fn FileUtil2__m_loadFileAsList_3__pOIA__xAbFile_int_byteA (this p_file p_max p_byteArray1)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_max = (jI p_max)
    let p_byteArray1 = (jI p_byteArray1)
    local l_file : i64 = p_file
    local l_max : i64 = p_max
    local l_byteArray1 : i64 = p_byteArray1
    local l_inputStream : i64 = 0:i64
    loop ()
        l_inputStream = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (FileUtil2__uget_logUtil this) (jgetf_EXCEPTION (FileUtil2__uget_commonStrings this)) this (jgetf_ADD (FileUtil2__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_loadFileAsList_3__hOIA__xAbFileInputStream_int_byteA (SimpleFileUtil__s_getInstance_0) (deref l_inputStream) (deref l_max) (deref l_byteArray1))


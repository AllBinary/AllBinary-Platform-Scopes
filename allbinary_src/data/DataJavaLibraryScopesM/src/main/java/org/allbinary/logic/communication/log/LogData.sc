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
# jclass LogData extends Object
# jfield LogData MAX extension backupFileExt ALLBINARY NAME DESCRIPTION
global LogData__sinit = 0:i64
# jsig LogData__clinit -> i64
fn LogData__clinit ()
    returning i64
    if ((deref LogData__sinit) != 0:i64)
        return 0:i64
    LogData__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogData__initFields i64 -> i64
fn LogData__initFields (this)
    returning i64
    let this = (jI this)
    (LogData__uset_MAX this 5000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogData__uset_extension this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogData__uset_backupFileExt this (jr_concat (jr_concat (jr_concat (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)) (jr_str "bak")) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (jr_str "txt")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogData__uset_ALLBINARY this (jr_str "allbinary"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogData__uset_NAME this (jr_str "LOG_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogData__uset_DESCRIPTION this (jr_str "LOG_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogData__init_0 i64 -> i64
fn LogData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LogData__initFields this)
# jsig LogData__new_0 -> i64
fn LogData__new_0 ()
    returning i64
    (LogData__clinit)
    local this : i64 = (jnew (deref jcid_LogData) (deref jsize_LogData))
    (LogData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


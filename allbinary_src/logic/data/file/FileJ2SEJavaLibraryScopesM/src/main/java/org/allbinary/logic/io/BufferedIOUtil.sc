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
# jpackage org.allbinary.logic.io
# jclass BufferedIOUtil extends Object
global BufferedIOUtil__sinit = 0:i64
# jsig BufferedIOUtil__clinit -> i64
fn BufferedIOUtil__clinit ()
    returning i64
    if ((deref BufferedIOUtil__sinit) != 0:i64)
        return 0:i64
    BufferedIOUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BufferedIOUtil__initFields i64 -> i64
fn BufferedIOUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedIOUtil__init_0 i64 -> i64
fn BufferedIOUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BufferedIOUtil__initFields this)
# jsig BufferedIOUtil__new_0 -> i64
fn BufferedIOUtil__new_0 ()
    returning i64
    (BufferedIOUtil__clinit)
    local this : i64 = (jnew (deref jcid_BufferedIOUtil) (deref jsize_BufferedIOUtil))
    (BufferedIOUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedIOUtil__s_copy_2__pOO i64 i64 -> i64
fn BufferedIOUtil__s_copy_2__pOO (p_backupFile p_backupFileBak)
    returning i64
    let p_backupFile = (jI p_backupFile)
    let p_backupFileBak = (jI p_backupFileBak)
    (BufferedIOUtil__clinit)
    local l_backupFile : i64 = p_backupFile
    local l_backupFileBak : i64 = p_backupFileBak
    local l_line : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tmpOut : i64 = (BufferedWriter__new_1 (FileWriter__new_1 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_backupFileBak))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tmpIn : i64 = (BufferedReader__new_1 (FileReader__new_1 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_backupFile))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_ready_0 (deref l_tmpIn)))
            l_line = (jm_readLine_0 (deref l_tmpIn))
            if ((deref jexc) != 0:i64)
                break;
            (jm_write_3__hSII (deref l_tmpOut) (deref l_line) 0:i64 (jm_length_0 (deref l_line)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_newLine_0 (deref l_tmpOut))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_flush_0 (deref l_tmpOut))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


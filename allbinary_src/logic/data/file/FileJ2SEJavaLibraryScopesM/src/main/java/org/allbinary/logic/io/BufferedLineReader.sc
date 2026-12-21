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
# jclass BufferedLineReader extends Object
# jfield BufferedLineReader tmpIn
global BufferedLineReader__sinit = 0:i64
# jsig BufferedLineReader__clinit -> i64
fn BufferedLineReader__clinit ()
    returning i64
    if ((deref BufferedLineReader__sinit) != 0:i64)
        return 0:i64
    BufferedLineReader__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BufferedLineReader__initFields i64 -> i64
fn BufferedLineReader__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedLineReader__init_1 i64 i64 -> i64
fn BufferedLineReader__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedLineReader__initFields this)
    (BufferedLineReader__uset_tmpIn this (BufferedReader__new_1 (FileReader__new_1 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedLineReader__new_1 i64 -> i64
fn BufferedLineReader__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (BufferedLineReader__clinit)
    local this : i64 = (jnew (deref jcid_BufferedLineReader) (deref jsize_BufferedLineReader))
    (BufferedLineReader__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedLineReader__m_readUpToLines_1__pL i64 i64 -> i64
fn BufferedLineReader__m_readUpToLines_1__pL (this p_readAheadIndex)
    returning i64
    let this = (jI this)
    let p_readAheadIndex = (jI p_readAheadIndex)
    local l_readAheadIndex : i64 = p_readAheadIndex
    return 0:i64
# jsig BufferedLineReader__m_readLine_0 i64 -> i64
fn BufferedLineReader__m_readLine_0 (this)
    returning i64
    let this = (jI this)
    return (jm_readLine_0 (BufferedLineReader__uget_tmpIn this))
# jsig BufferedLineReader__m_ready_0 i64 -> i64
fn BufferedLineReader__m_ready_0 (this)
    returning i64
    let this = (jI this)
    return (jm_ready_0 (BufferedLineReader__uget_tmpIn this))
# jsig BufferedLineReader__m_getSize_0 i64 -> i64
fn BufferedLineReader__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedLineReader__m_getCurrent_0 i64 -> i64
fn BufferedLineReader__m_getCurrent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64


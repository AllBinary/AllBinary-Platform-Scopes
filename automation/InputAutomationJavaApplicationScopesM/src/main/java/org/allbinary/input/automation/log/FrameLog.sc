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
# jpackage org.allbinary.input.automation.log
# jclass FrameLog extends Object
# jfield FrameLog frame infoStringBuffer actionsStringBuffer
global FrameLog__sinit = 0:i64
global FrameLog__sv_frameBytes = 0:i64
# jsig FrameLog__sget_frameBytes -> i64
fn FrameLog__sget_frameBytes ()
    returning i64
    (FrameLog__clinit)
    return (deref FrameLog__sv_frameBytes)
# jsig FrameLog__sset_frameBytes i64 -> i64
fn FrameLog__sset_frameBytes (v)
    returning i64
    let v = (jI v)
    (FrameLog__clinit)
    FrameLog__sv_frameBytes = v
    return v
global FrameLog__sv_info = 0:i64
# jsig FrameLog__sget_info -> i64
fn FrameLog__sget_info ()
    returning i64
    (FrameLog__clinit)
    return (deref FrameLog__sv_info)
# jsig FrameLog__sset_info i64 -> i64
fn FrameLog__sset_info (v)
    returning i64
    let v = (jI v)
    (FrameLog__clinit)
    FrameLog__sv_info = v
    return v
global FrameLog__sv_actions = 0:i64
# jsig FrameLog__sget_actions -> i64
fn FrameLog__sget_actions ()
    returning i64
    (FrameLog__clinit)
    return (deref FrameLog__sv_actions)
# jsig FrameLog__sset_actions i64 -> i64
fn FrameLog__sset_actions (v)
    returning i64
    let v = (jI v)
    (FrameLog__clinit)
    FrameLog__sv_actions = v
    return v
# jsig FrameLog__clinit -> i64
fn FrameLog__clinit ()
    returning i64
    if ((deref FrameLog__sinit) != 0:i64)
        return 0:i64
    FrameLog__sinit = 1:i64
    (Object__clinit)
    FrameLog__sv_frameBytes = (jm_getBytes_0 (jr_newString1 (jr_str "Frame: ")))
    FrameLog__sv_info = (jm_getBytes_0 (jr_newString1 (jr_str "Info: \x0A")))
    FrameLog__sv_actions = (jm_getBytes_0 (jr_newString1 (jr_str "Actions: \x0A")))
    return 0:i64
# jsig FrameLog__initFields i64 -> i64
fn FrameLog__initFields (this)
    returning i64
    let this = (jI this)
    (FrameLog__uset_infoStringBuffer this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FrameLog__uset_actionsStringBuffer this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FrameLog__init_1 i64 i64 -> i64
fn FrameLog__init_1 (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FrameLog__initFields this)
    (FrameLog__uset_frame this (deref l_frame))
    return 0:i64
# jsig FrameLog__new_1 i64 -> i64
fn FrameLog__new_1 (p_frame)
    returning i64
    let p_frame = (jI p_frame)
    (FrameLog__clinit)
    local this : i64 = (jnew (deref jcid_FrameLog) (deref jsize_FrameLog))
    (FrameLog__init_1 (deref this) p_frame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FrameLog__m_addInfo_1__pS i64 i64 -> i64
fn FrameLog__m_addInfo_1__pS (this p_infoString)
    returning i64
    let this = (jI this)
    let p_infoString = (jI p_infoString)
    local l_infoString : i64 = p_infoString
    (jm_append_1__hS (FrameLog__uget_infoStringBuffer this) (deref l_infoString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FrameLog__m_addActions_1__pO__xBasicArrayList i64 i64 -> i64
fn FrameLog__m_addActions_1__pO__xBasicArrayList (this p_vectorOfStrings)
    returning i64
    let this = (jI this)
    let p_vectorOfStrings = (jI p_vectorOfStrings)
    local l_vectorOfStrings : i64 = p_vectorOfStrings
    local l_size : i64 = (jm_size_0 (deref l_vectorOfStrings))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67990 : bool = true
    loop ()
        if (not (deref jfirst_N67990))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67990 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_addAction_1__hO__xString this (jm_get_1__hI (deref l_vectorOfStrings) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FrameLog__m_addAction_1__pS i64 i64 -> i64
fn FrameLog__m_addAction_1__pS (this p_action)
    returning i64
    let this = (jI this)
    let p_action = (jI p_action)
    local l_action : i64 = p_action
    (jm_append_1__hS (FrameLog__uget_actionsStringBuffer this) (deref l_action))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (FrameLog__uget_actionsStringBuffer this) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FrameLog__m_write_0 i64 -> i64
fn FrameLog__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_filePathStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (ImageOutputData__sget_SAVE_PATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (LongUtil__s_fillIn_1__hS (jm_toString_0 (FrameLog__uget_frame this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (jr_str ".txt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePath : i64 = (jm_toString_0 (deref l_filePathStringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileOutputStream : i64 = (FileOutputStream__new_1 (File__new_1 (deref l_filePath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hA (deref l_fileOutputStream) (FrameLog__sget_frameBytes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hU (deref l_fileOutputStream) (jm_getBytes_0 (jm_toString_0 (FrameLog__u_getFrame_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hC (deref l_fileOutputStream) 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hA (deref l_fileOutputStream) (FrameLog__sget_info))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hU (deref l_fileOutputStream) (jm_getBytes_0 (jm_toString_0 (FrameLog__uget_infoStringBuffer this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hC (deref l_fileOutputStream) 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hA (deref l_fileOutputStream) (FrameLog__sget_actions))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_1__hU (deref l_fileOutputStream) (jm_getBytes_0 (jm_toString_0 (FrameLog__uget_actionsStringBuffer this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FrameLog__m_getFrame_0 i64 -> i64
fn FrameLog__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (FrameLog__uget_frame this)


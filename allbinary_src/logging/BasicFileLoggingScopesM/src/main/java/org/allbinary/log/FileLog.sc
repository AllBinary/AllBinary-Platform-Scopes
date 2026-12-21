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
# jpackage org.allbinary.log
# jclass FileLog extends Object
global FileLog__sinit = 0:i64
global FileLog__sv_stringUtil = 0:i64
# jsig FileLog__sget_stringUtil -> i64
fn FileLog__sget_stringUtil ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_stringUtil)
# jsig FileLog__sset_stringUtil i64 -> i64
fn FileLog__sset_stringUtil (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_stringUtil = v
    return v
global FileLog__sv_logLength = 0:i64
# jsig FileLog__sget_logLength -> i64
fn FileLog__sget_logLength ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_logLength)
# jsig FileLog__sset_logLength i64 -> i64
fn FileLog__sset_logLength (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_logLength = v
    return v
global FileLog__sv_logPath = 0:i64
# jsig FileLog__sget_logPath -> i64
fn FileLog__sget_logPath ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_logPath)
# jsig FileLog__sset_logPath i64 -> i64
fn FileLog__sset_logPath (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_logPath = v
    return v
global FileLog__sv_extension = 0:i64
# jsig FileLog__sget_extension -> i64
fn FileLog__sget_extension ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_extension)
# jsig FileLog__sset_extension i64 -> i64
fn FileLog__sset_extension (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_extension = v
    return v
global FileLog__sv_fileName = 0:i64
# jsig FileLog__sget_fileName -> i64
fn FileLog__sget_fileName ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_fileName)
# jsig FileLog__sset_fileName i64 -> i64
fn FileLog__sset_fileName (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_fileName = v
    return v
global FileLog__sv_backupFileName = 0:i64
# jsig FileLog__sget_backupFileName -> i64
fn FileLog__sget_backupFileName ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_backupFileName)
# jsig FileLog__sset_backupFileName i64 -> i64
fn FileLog__sset_backupFileName (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_backupFileName = v
    return v
global FileLog__sv_ORG_ALLBINARY = 0:i64
# jsig FileLog__sget_ORG_ALLBINARY -> i64
fn FileLog__sget_ORG_ALLBINARY ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_ORG_ALLBINARY)
# jsig FileLog__sset_ORG_ALLBINARY i64 -> i64
fn FileLog__sset_ORG_ALLBINARY (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_ORG_ALLBINARY = v
    return v
global FileLog__sv_firstTime = 0:i64
# jsig FileLog__sget_firstTime -> i64
fn FileLog__sget_firstTime ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_firstTime)
# jsig FileLog__sset_firstTime i64 -> i64
fn FileLog__sset_firstTime (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_firstTime = v
    return v
global FileLog__sv_logFile = 0:i64
# jsig FileLog__sget_logFile -> i64
fn FileLog__sget_logFile ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_logFile)
# jsig FileLog__sset_logFile i64 -> i64
fn FileLog__sset_logFile (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_logFile = v
    return v
global FileLog__sv_logFileBak = 0:i64
# jsig FileLog__sget_logFileBak -> i64
fn FileLog__sget_logFileBak ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_logFileBak)
# jsig FileLog__sset_logFileBak i64 -> i64
fn FileLog__sset_logFileBak (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_logFileBak = v
    return v
global FileLog__sv_fileOut = 0:i64
# jsig FileLog__sget_fileOut -> i64
fn FileLog__sget_fileOut ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_fileOut)
# jsig FileLog__sset_fileOut i64 -> i64
fn FileLog__sset_fileOut (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_fileOut = v
    return v
global FileLog__sv_backupIndex = 0:i64
# jsig FileLog__sget_backupIndex -> i64
fn FileLog__sget_backupIndex ()
    returning i64
    (FileLog__clinit)
    return (deref FileLog__sv_backupIndex)
# jsig FileLog__sset_backupIndex i64 -> i64
fn FileLog__sset_backupIndex (v)
    returning i64
    let v = (jI v)
    (FileLog__clinit)
    FileLog__sv_backupIndex = v
    return v
# jsig FileLog__clinit -> i64
fn FileLog__clinit ()
    returning i64
    if ((deref FileLog__sinit) != 0:i64)
        return 0:i64
    FileLog__sinit = 1:i64
    (Object__clinit)
    FileLog__sv_stringUtil = (StringUtil__s_getInstance_0)
    FileLog__sv_logLength = 33000000:i64
    FileLog__sv_logPath = (jr_str "g:\\log\\")
    FileLog__sv_extension = (jr_newString1 (jr_str "dat"))
    FileLog__sv_fileName = (jr_newString1 (jr_concat (jr_str "log.") (FileLog__sget_extension)))
    FileLog__sv_backupFileName = (jm_concat_1__hS (FileLog__sget_fileName) (jr_str ".bak"))
    FileLog__sv_ORG_ALLBINARY = (jr_str "org.allbinary: ")
    FileLog__sv_firstTime = 1:i64
    FileLog__sv_logFile = (File__new_2 (FileLog__sget_logPath) (FileLog__sget_fileName))
    return 0:i64
# jsig FileLog__initFields i64 -> i64
fn FileLog__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileLog__init_0 i64 -> i64
fn FileLog__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileLog__initFields this)
    return 0:i64
# jsig FileLog__new_0 -> i64
fn FileLog__new_0 ()
    returning i64
    (FileLog__clinit)
    local this : i64 = (jnew (deref jcid_FileLog) (deref jsize_FileLog))
    (FileLog__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileLog__s_createLogFile_0 -> i64
fn FileLog__s_createLogFile_0 ()
    returning i64
    (FileLog__clinit)
    loop ()
        (FileLog__sset_logFile (File__new_2 (FileLog__uget_logPath 0:i64) (FileLog__uget_fileName 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (FileLog__sget_firstTime)))
            (FileLog__sset_fileOut (BufferedWriter__new_1 (FileWriter__new_1 (FileLog__uget_logFile 0:i64))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (FileLog__sset_firstTime 0:i64)
            local l_raFile : i64 = (RandomAccessFile__new_2 (FileLog__uget_logFile 0:i64) (jr_str "rw"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_seek_1__hI (deref l_raFile) (jm_length_0 (deref l_raFile)))
            if ((deref jexc) != 0:i64)
                break;
            (FileLog__sset_fileOut (BufferedWriter__new_1 (FileWriter__new_1 (jm_getFD_0 (deref l_raFile)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_canWrite : i64 = (jm_canWrite_0 (FileLog__sget_logFile))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_canWrite)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jr_println (jr_concat (jr_str "Error Creating Log: ") (jr_strOf (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLog__s_createLogFileBackup_0 -> i64
fn FileLog__s_createLogFileBackup_0 ()
    returning i64
    (FileLog__clinit)
    loop ()
        local l_stringMaker : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (FileLog__sset_logFileBak (File__new_2 (FileLog__uget_logPath 0:i64) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (FileLog__uget_backupFileName 0:i64)) (jgetf_PERIOD (CommonSeps__s_getInstance_0))) (FileLog__uget_backupIndex 0:i64)))))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_isFile_0 (FileLog__sget_logFileBak)))
                (FileLog__sset_backupIndex (ji ((FileLog__sget_backupIndex) + 1:i64)))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                (FileLog__sset_logFileBak (File__new_2 (FileLog__uget_logPath 0:i64) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (FileLog__uget_backupFileName 0:i64)) (jgetf_PERIOD (CommonSeps__s_getInstance_0))) (FileLog__uget_backupIndex 0:i64)))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        local l_line : i64 = (jr_str "")
        if ((deref jexc) != 0:i64)
            break;
        local l_tmpOut : i64 = (BufferedWriter__new_1 (FileWriter__new_1 (FileLog__uget_logFileBak 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        local l_tmpIn : i64 = (BufferedReader__new_1 (FileReader__new_1 (FileLog__uget_logFile 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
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
            break;
        (jm_flush_0 (deref l_tmpOut))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_tmpOut))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_tmpIn))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_0 (FileLog__sget_logFile))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jr_println (jr_concat (jr_str "Error Creating Backup: ") (jr_strOf (deref l_e))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLog__s_put_3__pSOS i64 i64 i64 -> i64
fn FileLog__s_put_3__pSOS (p_specialMessage p_anyType p_functionName)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    (FileLog__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    return (FileLog__s_put_4__hSOSN (deref l_specialMessage) (deref l_anyType) (deref l_functionName) 0:i64)
# jsig FileLog__s_put_4__pSOSO i64 i64 i64 i64 -> i64
fn FileLog__s_put_4__pSOSO (p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (FileLog__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    loop ()
        if (jt (jb ((FileLog__sget_firstTime) == 1:i64)))
            (FileLog__s_createLogFileBackup_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((FileLog__s_createLogFile_0) == 0:i64)))
                return (jr_newString1 (jr_str "Log File Creation Error"))
            _;
        local l_length : i64 = (jm_length_0 (FileLog__sget_logFile))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_length) > (FileLog__sget_logLength))))
            if (jt (jb ((jt (jnot (FileLog__s_createLogFileBackup_0))) or (jt (jb ((FileLog__s_createLogFile_0) == 0:i64))))))
                return (jr_newString1 (jr_str "Couldn't Create a Backup file"))
            _;
        local l_className : i64 = (jr_newString1 (jgetf_NULL_STRING (FileLog__uget_stringUtil 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_functionName) == 0:i64)))
            l_functionName = (jr_newString1 (jgetf_NULL_STRING (FileLog__sget_stringUtil)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_specialMessage) == 0:i64)))
            l_specialMessage = (jr_newString1 (jgetf_NULL_STRING (FileLog__sget_stringUtil)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jr_classNameOf (deref l_anyType)) != 0:i64)))
            l_className = (jr_newString1 (jr_classNameOf (deref l_anyType)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Throwable (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_3__hSII (FileLog__sget_fileOut) (deref l_message) 0:i64 (jm_length_0 (deref l_message)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_newLine_0 (FileLog__sget_fileOut))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (FileLog__sget_fileOut))
        if ((deref jexc) != 0:i64)
            break;
        return (jr_newString1 (jr_concat (FileLog__sget_ORG_ALLBINARY) (deref l_message)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_newString1 (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLog__s_put_3__pSSS i64 i64 i64 -> i64
fn FileLog__s_put_3__pSSS (p_specialMessage p_className p_functionName)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    (FileLog__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    return (FileLog__s_put_4__hSSSN (deref l_specialMessage) (deref l_className) (deref l_functionName) 0:i64)
# jsig FileLog__s_put_4__pSSSO i64 i64 i64 i64 -> i64
fn FileLog__s_put_4__pSSSO (p_specialMessage p_className p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (FileLog__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    loop ()
        if (jt (jb ((FileLog__sget_firstTime) == 1:i64)))
            (FileLog__s_createLogFileBackup_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((FileLog__s_createLogFile_0) == 0:i64)))
                return (jr_newString1 (jr_str "Log File Creation Error"))
            _;
        local l_length : i64 = (jm_length_0 (FileLog__sget_logFile))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_length) > (FileLog__sget_logLength))))
            if (jt (jb ((jt (jnot (FileLog__s_createLogFileBackup_0))) or (jt (jb ((FileLog__s_createLogFile_0) == 0:i64))))))
                return (jr_newString1 (jr_str "Couldn't Create a Backup file"))
            _;
        if (jt (jb ((deref l_functionName) == 0:i64)))
            l_functionName = (jr_newString1 (jgetf_NULL_STRING (FileLog__sget_stringUtil)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_specialMessage) == 0:i64)))
            l_specialMessage = (jr_newString1 (jgetf_NULL_STRING (FileLog__sget_stringUtil)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Exception (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_3__hSII (FileLog__sget_fileOut) (deref l_message) 0:i64 (jm_length_0 (deref l_message)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_newLine_0 (FileLog__sget_fileOut))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (FileLog__sget_fileOut))
        if ((deref jexc) != 0:i64)
            break;
        return (jr_newString1 (jr_concat (FileLog__sget_ORG_ALLBINARY) (deref l_message)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_newString1 (jr_concat (jr_str "Error: ") (jr_strOf (deref l_e))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileLog__s_getFilePath_0 -> i64
fn FileLog__s_getFilePath_0 ()
    returning i64
    (FileLog__clinit)
    return (jr_concat (FileLog__sget_logPath) (FileLog__sget_fileName))


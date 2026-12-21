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
# jpackage org.allbinary.logic.io.file
# jclass FileUtil extends Object
# jfield FileUtil logUtil directory logConfigTypeFactory commonStrings streamUtil WRITE_LABEL DATA_LABEL WRITE_METHOD
global FileUtil__sinit = 0:i64
global FileUtil__sv_instance = 0:i64
# jsig FileUtil__sget_instance -> i64
fn FileUtil__sget_instance ()
    returning i64
    (FileUtil__clinit)
    return (deref FileUtil__sv_instance)
# jsig FileUtil__sset_instance i64 -> i64
fn FileUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileUtil__clinit)
    FileUtil__sv_instance = v
    return v
# jsig FileUtil__clinit -> i64
fn FileUtil__clinit ()
    returning i64
    if ((deref FileUtil__sinit) != 0:i64)
        return 0:i64
    FileUtil__sinit = 1:i64
    (Object__clinit)
    FileUtil__sv_instance = (FileUtil__new_0)
    return 0:i64
# jsig FileUtil__initFields i64 -> i64
fn FileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (FileUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_logConfigTypeFactory this (LogConfigTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_streamUtil this (StreamUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_WRITE_LABEL this (jr_str "Write file: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_DATA_LABEL this (jr_str " data: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__uset_WRITE_METHOD this (jr_str "write"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__s_getInstance_0 -> i64
fn FileUtil__s_getInstance_0 ()
    returning i64
    (FileUtil__clinit)
    return (FileUtil__sget_instance)
# jsig FileUtil__init_0 i64 -> i64
fn FileUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUtil__initFields this)
    return 0:i64
# jsig FileUtil__new_0 -> i64
fn FileUtil__new_0 ()
    returning i64
    (FileUtil__clinit)
    local this : i64 = (jnew (deref jcid_FileUtil) (deref jsize_FileUtil))
    (FileUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileUtil__m_write_2__pOO__xInputStream_AbFile i64 i64 i64 -> i64
fn FileUtil__m_write_2__pOO__xInputStream_AbFile (this p_inputStream p_file)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_file = (jI p_file)
    local l_inputStream : i64 = p_inputStream
    local l_file : i64 = p_file
    local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hOO__xInputStream_AbDataOutputStream this (deref l_inputStream) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_write_2__pOO__xInputStream_AbDataOutputStream i64 i64 i64 -> i64
fn FileUtil__m_write_2__pOO__xInputStream_AbDataOutputStream (this p_inputStream p_dataOutputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_dataOutputStream = (jI p_dataOutputStream)
    local l_inputStream : i64 = p_inputStream
    local l_dataOutputStream : i64 = p_dataOutputStream
    loop ()
        l_dataOutputStream = (jm_get_3__hOOA__xInputStream_AbDataOutputStream_byteA (StreamUtil__s_getInstance_0) (deref l_inputStream) (deref l_dataOutputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N73412 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73412)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_write_3__pOOA__xInputStream_AbDataOutputStream_byteA i64 i64 i64 i64 -> i64
fn FileUtil__m_write_3__pOOA__xInputStream_AbDataOutputStream_byteA (this p_inputStream p_dataOutputStream p_buffer)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_dataOutputStream = (jI p_dataOutputStream)
    let p_buffer = (jI p_buffer)
    local l_inputStream : i64 = p_inputStream
    local l_dataOutputStream : i64 = p_dataOutputStream
    local l_buffer : i64 = p_buffer
    loop ()
        l_dataOutputStream = (jm_get_3__hOOA__xInputStream_AbDataOutputStream_byteA (StreamUtil__s_getInstance_0) (deref l_inputStream) (deref l_dataOutputStream) (deref l_buffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N73653 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73653)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copy_2__pOO__xAbFileInputStream_AbDataOutputStream i64 i64 i64 -> i64
fn FileUtil__m_copy_2__pOO__xAbFileInputStream_AbDataOutputStream (this p_dataInputStream p_dataOutputStream)
    returning i64
    let this = (jI this)
    let p_dataInputStream = (jI p_dataInputStream)
    let p_dataOutputStream = (jI p_dataOutputStream)
    local l_dataInputStream : i64 = p_dataInputStream
    local l_dataOutputStream : i64 = p_dataOutputStream
    loop ()
        l_dataOutputStream = (jm_get_3__hOOA__xAbFileInputStream_AbDataOutputStream_byteA (StreamUtil__s_getInstance_0) (deref l_dataInputStream) (deref l_dataOutputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N73901 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xAbFileInputStream (StreamUtil__s_getInstance_0) (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73901)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_fixPath_4__pOOOS__xAbFile_AbPath_AbPath_String i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_fixPath_4__pOOOS__xAbFile_AbPath_AbPath_String (this p_file p_path p_realPath p_cloud)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_path = (jI p_path)
    let p_realPath = (jI p_realPath)
    let p_cloud = (jI p_cloud)
    local l_file : i64 = p_file
    local l_path : i64 = p_path
    local l_realPath : i64 = p_realPath
    local l_cloud : i64 = p_cloud
    local l_beginIndex : i64 = (ji ((jm_indexOf_1__hS (jm_getPath_0 (deref l_file)) (deref l_cloud)) + (jm_length_0 (deref l_cloud))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endIndex : i64 = (jm_indexOf_1__hS (jm_getPath_0 (deref l_file)) (jm_getName_0 (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fixedPathString : i64 = (jr_concat (jm_toFileSystemString_0 (deref l_realPath)) (jm_substring_2__hII (jm_getPath_0 (deref l_file)) (deref l_beginIndex) (deref l_endIndex)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fixedPath : i64 = (AbPath__new_2 (deref l_fixedPathString) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_create_1__hO__xAbPath (FileUtil__uget_directory this) (deref l_fixedPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_toFileSystemString_0 (deref l_fixedPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (deref l_string) this (jr_str "fixPath"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_outPath : i64 = (AbPath__new_2 (deref l_string) (jm_getName_0 (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_outPath)
# jsig FileUtil__m_copyToCloud_4__pOOOS__xAbFile_AbPath_AbPath_String i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyToCloud_4__pOOOS__xAbFile_AbPath_AbPath_String (this p_file p_path p_realPath p_cloud)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_path = (jI p_path)
    let p_realPath = (jI p_realPath)
    let p_cloud = (jI p_cloud)
    local l_file : i64 = p_file
    local l_path : i64 = p_path
    local l_realPath : i64 = p_realPath
    local l_cloud : i64 = p_cloud
    (jm_copyToCloud_6__hOOOSZZ__xAbFile_AbPath_AbPath_String_boolean_boolean this (deref l_file) (deref l_path) (deref l_realPath) (deref l_cloud) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyToCloud_6__pOOOSZZ__xAbFile_AbPath_AbPath_String_boolean_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyToCloud_6__pOOOSZZ__xAbFile_AbPath_AbPath_String_boolean_boolean (this p_file p_path p_realPath p_cloud p_overwriteNewer p_overwriteAll)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_path = (jI p_path)
    let p_realPath = (jI p_realPath)
    let p_cloud = (jI p_cloud)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    local l_file : i64 = p_file
    local l_path : i64 = p_path
    local l_realPath : i64 = p_realPath
    local l_cloud : i64 = p_cloud
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
    loop ()
        local l_outPath : i64 = (jm_fixPath_4__hOOOS__xAbFile_AbPath_AbPath_String this (deref l_file) (deref l_path) (deref l_realPath) (deref l_cloud))
        if ((deref jexc) != 0:i64)
            break;
        local l_outFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_outPath))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_copyPrepare_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_file) (deref l_outFile) (deref l_overwriteNewer) (deref l_overwriteAll))))
            return 0:i64
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Out File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_outFile)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " In File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " to cloud."))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyToCloud"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_outFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStream : i64 = (AbFileLocalInputStream__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        (jm_copy_2__hOO__xAbFileInputStream_AbDataOutputStream this (deref l_fileInputStream) (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILEERROR (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Copying File File: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_file)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to cloud."))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyToCloud") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyToCloud_2__pOO__xAbFile_AbFile i64 i64 i64 -> i64
fn FileUtil__m_copyToCloud_2__pOO__xAbFile_AbFile (this p_file p_outFile)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_outFile = (jI p_outFile)
    local l_file : i64 = p_file
    local l_outFile : i64 = p_outFile
    (jm_copyToCloud_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_file) (deref l_outFile) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyToCloud_4__pOOZZ__xAbFile_AbFile_boolean_boolean i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyToCloud_4__pOOZZ__xAbFile_AbFile_boolean_boolean (this p_file p_outFile p_overwriteNewer p_overwriteAll)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_outFile = (jI p_outFile)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    local l_file : i64 = p_file
    local l_outFile : i64 = p_outFile
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_copyPrepare_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_file) (deref l_outFile) (deref l_overwriteNewer) (deref l_overwriteAll))))
            return 0:i64
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Out File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_outFile)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " In File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " to cloud."))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyToCloud"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_outFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStream : i64 = (AbFileLocalInputStream__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        (jm_copy_2__hOO__xAbFileInputStream_AbDataOutputStream this (deref l_fileInputStream) (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILEERROR (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Copying File File: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_file)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to cloud."))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyToCloud") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyPrepare_4__pOOZZ__xAbFile_AbFile_boolean_boolean i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyPrepare_4__pOOZZ__xAbFile_AbFile_boolean_boolean (this p_fromFile p_toFile p_overwriteNewer p_overwriteAll)
    returning i64
    let this = (jI this)
    let p_fromFile = (jI p_fromFile)
    let p_toFile = (jI p_toFile)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    local l_fromFile : i64 = p_fromFile
    local l_toFile : i64 = p_toFile
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
    if (jt (jm_exists_0 (deref l_toFile)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (deref l_overwriteAll))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Overwriting File: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toFile)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyFile"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_delete_0 (deref l_toFile))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_createNewFile_0 (deref l_toFile))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jt (jb ((jm_lastModified_0 (deref l_toFile)) < (jm_lastModified_0 (deref l_fromFile))))) and (jt (deref l_overwriteNewer)))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Newer by: "))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_appendlong_1__hL (deref l_stringBuffer) (jlsub (jm_lastModified_0 (deref l_fromFile)) (jm_lastModified_0 (deref l_toFile))))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "ms "))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copying File: "))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toFile)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyFile"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                (jm_delete_0 (deref l_toFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_createNewFile_0 (deref l_toFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Already Exists"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (deref l_overwriteNewer))
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " And Is Not Older"))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " And Not A In Overwrite Mode"))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toFile)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyFile"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                return 0:i64
            _;
        _;
    else
        (jm_createNewFile_0 (deref l_toFile))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 1:i64
# jsig FileUtil__m_copyFile_2__pOO__xAbFile_AbFile i64 i64 i64 -> i64
fn FileUtil__m_copyFile_2__pOO__xAbFile_AbFile (this p_fromFile p_toFile)
    returning i64
    let this = (jI this)
    let p_fromFile = (jI p_fromFile)
    let p_toFile = (jI p_toFile)
    local l_fromFile : i64 = p_fromFile
    local l_toFile : i64 = p_toFile
    (jm_copyFile_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_fromFile) (deref l_toFile) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyFile_4__pOOZZ__xAbFile_AbFile_boolean_boolean i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyFile_4__pOOZZ__xAbFile_AbFile_boolean_boolean (this p_fromFile p_toFile p_overwriteNewer p_overwriteAll)
    returning i64
    let this = (jI this)
    let p_fromFile = (jI p_fromFile)
    let p_toFile = (jI p_toFile)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    local l_fromFile : i64 = p_fromFile
    local l_toFile : i64 = p_toFile
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copying "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendlong_1__hI (deref l_stringBuffer) (jm_length_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " bytes from File: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toFile)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyFile"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_copyPrepare_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_fromFile) (deref l_toFile) (deref l_overwriteNewer) (deref l_overwriteAll))))
            return 0:i64
        local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_toFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStream : i64 = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_fromFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_copy_2__hOO__xAbFileInputStream_AbDataOutputStream this (deref l_fileInputStream) (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILEERROR (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Copying File fromFile: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_toFile)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyFile") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__s_getNewDirectory_1__pO i64 -> i64
fn FileUtil__s_getNewDirectory_1__pO (p_fromFile)
    returning i64
    let p_fromFile = (jI p_fromFile)
    (FileUtil__clinit)
    local l_fromFile : i64 = p_fromFile
    local l_newDirectory : i64 = (jm_getPath_0 (deref l_fromFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_separatorChar : i64 = (jgetf_PATH_START (FilePathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isType_1__hS (AbIOSystem__s_getInstance_0) (jr_str "com.vobject.appengine.java.io")))
        l_separatorChar = (jgetf_SEPARATOR (AbPathData__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_lastIndex : i64 = (jm_lastIndexOf_1__hS (deref l_newDirectory) (deref l_separatorChar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_lastIndex) >= (jm_length_0 (deref l_newDirectory)))))
        l_newDirectory = (jm_substring_2__hII (deref l_newDirectory) 0:i64 (ji ((jm_length_0 (deref l_newDirectory)) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_lastIndex = (jm_lastIndexOf_1__hS (deref l_newDirectory) (deref l_separatorChar))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_substring_2__hII (deref l_newDirectory) (deref l_lastIndex) (jm_length_0 (deref l_newDirectory)))
# jsig FileUtil__m_copyDirectoryPortion_6__pOOZZII__xAbPath_AbPath_boolean_boolean_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn FileUtil__m_copyDirectoryPortion_6__pOOZZII__xAbPath_AbPath_boolean_boolean_int_int (this p_fromDirectoryAbPath p_toDirectoryAbPath p_overwriteNewer p_overwriteAll p_current p_total)
    returning i64
    let this = (jI this)
    let p_fromDirectoryAbPath = (jI p_fromDirectoryAbPath)
    let p_toDirectoryAbPath = (jI p_toDirectoryAbPath)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_fromDirectoryAbPath : i64 = p_fromDirectoryAbPath
    local l_toDirectoryAbPath : i64 = p_toDirectoryAbPath
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_fromDirectoryAbPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isDirectory_0 (deref l_file))))
        (jthrow (Exception__new_1 (jr_concat (jr_str "Not a directory: ") (jm_getPath_0 (deref l_file)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_fileList : i64 = (jm_search_2__hOZ__xAbFile_boolean (FileUtil__uget_directory this) (deref l_file) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_fileList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Searched: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Total: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_portion : i64 = (ji ((jidiv (deref l_size) (deref l_total)) + 1:i64))
    local l_start : i64 = (ji ((deref l_portion) * (deref l_current)))
    local l_end : i64 = (ji ((deref l_start) + (deref l_portion)))
    if (jt (jb ((deref l_end) > (deref l_size))))
        l_end = (deref l_size)
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Section: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_start))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " - "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_end))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copySomeFilesToDirectory()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_nextFile : i64 = 0:i64
    local l_index : i64 = (deref l_start)
    local jfirst_N81026 : bool = true
    loop ()
        if (not (deref jfirst_N81026))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81026 = false
        if (not (jt (jb ((deref l_index) < (deref l_end)))))
            break;
        l_nextFile = (jm_get_1__hI (deref l_fileList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDirectory_0 (deref l_nextFile)))
            _;
        else
            local l_path : i64 = (jm_getPath_0 (AbPath__new_2 (jm_getPath_0 (deref l_nextFile)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            local l_beginIndex : i64 = (jm_length_0 (jm_getPath_0 (deref l_fromDirectoryAbPath)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_indexOf_1__hS (deref l_path) (URLGLOBALS__s_getWebappPath_0)) < 0:i64)))
                l_beginIndex = (ji ((deref l_beginIndex) - (jm_length_0 (jm_getPath_0 (AbPath__new_2 (URLGLOBALS__s_getWebappPath_0) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_newPath : i64 = (jr_concat (jm_toFileSystemString_0 (deref l_toDirectoryAbPath)) (jm_substring_1__hI (deref l_path) (deref l_beginIndex)))
            if ((deref jexc) != 0:i64)
                break;
            local l_toFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (AbPath__new_2 (deref l_newPath) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_copyFile_4__hOOZZ__xAbFile_AbFile_boolean_boolean this (deref l_nextFile) (deref l_toFile) (deref l_overwriteNewer) (deref l_overwriteAll))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copyDirectory_2__pOO__xAbFile_AbFile i64 i64 i64 -> i64
fn FileUtil__m_copyDirectory_2__pOO__xAbFile_AbFile (this p_fromFile p_to)
    returning i64
    let this = (jI this)
    let p_fromFile = (jI p_fromFile)
    let p_to = (jI p_to)
    local l_fromFile : i64 = p_fromFile
    local l_to : i64 = p_to
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copying Directory from: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_to)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyDirectory"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_newDirectory : i64 = (FileUtil__s_getNewDirectory_1__hO__xAbFile (deref l_fromFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_newDirectoryAbPath : i64 = (AbPath__new_2 (jr_concat (jr_concat (jm_getPath_0 (deref l_to)) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))) (deref l_newDirectory)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_create_1__hO__xAbPath (FileUtil__uget_directory this) (deref l_newDirectoryAbPath))))
            (jthrow (Exception__new_1 (jr_concat (jr_str "Failed to create directory: ") (jr_strOf (deref l_newDirectoryAbPath)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_fileArray : i64 = (FileWrapperUtil__s_wrapFiles_1__hU (jm_listFiles_0 (deref l_fromFile)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_fileArray))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copying "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " files from: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_to)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyDirectory"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_file : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N82944 : bool = true
        loop ()
            if (not (deref jfirst_N82944))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N82944 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_file = (jr_aget (deref l_fileArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isFile_0 (deref l_file)))
                (jm_copyFile_2__hOU this (deref l_file) (AbFile__s_createAbFilePathAndName_2__hSS (jm_toString_0 (deref l_newDirectoryAbPath)) (jm_getName_0 (deref l_file))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jm_isDirectory_0 (deref l_file)))
                    (jm_copyDirectory_2__hOU this (deref l_file) (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_newDirectoryAbPath)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jthrow (Exception__new_1 (jr_str "File Copy Error")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILEERROR (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Copying Directory fromFile: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromFile)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_to)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (jr_str "copyDirectory") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_copy_2__pOO__xAbPath_AbPath i64 i64 i64 -> i64
fn FileUtil__m_copy_2__pOO__xAbPath_AbPath (this p_fromAbPath p_to)
    returning i64
    let this = (jI this)
    let p_fromAbPath = (jI p_fromAbPath)
    let p_to = (jI p_to)
    local l_fromAbPath : i64 = p_fromAbPath
    local l_to : i64 = p_to
    local l_COPY : i64 = (jr_str "copy")
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copying AbPaths from: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromAbPath)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_to)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (deref l_COPY))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_fromAbPath) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Cannot Copy From A Null Location")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_to) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Cannot Copy To A Null Location")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_fromLocationFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_fromAbPath))
        if ((deref jexc) != 0:i64)
            break;
        local l_toLocationFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_to))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFile_0 (deref l_fromLocationFile)))
            if (jt (jm_isDirectory_0 (deref l_toLocationFile)))
                local l_file : i64 = (AbFile__s_createAbFileWithChild_2__hOS__xAbFile_String (deref l_toLocationFile) (jm_getName_0 (deref l_fromLocationFile)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_copyFile_2__hOO__xAbFile_AbFile this (deref l_fromLocationFile) (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copied file="))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_fromLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " from: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_fromLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (deref l_COPY))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                (jm_copyFile_2__hOO__xAbFile_AbFile this (deref l_fromLocationFile) (deref l_toLocationFile))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Copied file with new name "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " from: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_fromLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_toLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (deref l_COPY))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        else
            if (jt (jb ((jt (jm_isDirectory_0 (deref l_fromLocationFile))) and (jt (jm_isDirectory_0 (deref l_toLocationFile))))))
                if (jt (jb ((jm_charAt_1__hI (jm_toFileSystemString_0 (deref l_fromAbPath)) (ji ((jm_length_0 (jm_toFileSystemString_0 (deref l_fromAbPath))) - 1:i64))) == (File__sget_separatorChar))))
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jr_str "Copying subdirectories") (FileUtil__s_getInstance_0) (deref l_COPY))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    local l_fileArray : i64 = (FileWrapperUtil__s_wrapFiles_1__hU (jm_listFiles_0 (deref l_fromLocationFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_index : i64 = 0:i64
                    local jfirst_N84834 : bool = true
                    loop ()
                        if (not (deref jfirst_N84834))
                            l_index = (ji ((deref l_index) + 1:i64))
                            _;
                        jfirst_N84834 = false
                        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_fileArray))))))
                            break;
                        local l_file : i64 = (jr_aget (deref l_fileArray) (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_isFile_0 (deref l_file)))
                            local l_aFile : i64 = (AbFile__s_createAbFileWithChild_2__hOS__xAbFile_String (deref l_toLocationFile) (jm_getName_0 (deref l_file)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_copyFile_2__hOO__xAbFile_AbFile this (deref l_file) (deref l_aFile))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jm_isDirectory_0 (deref l_file)))
                                (jm_copyDirectory_2__hOO__xAbFile_AbFile this (deref l_file) (deref l_toLocationFile))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                (jthrow (Exception__new_1 (jr_str "File Copy Error")))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jr_str "Copied subdirectories") (FileUtil__s_getInstance_0) (deref l_COPY))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jr_str "Copyinhg directory") (FileUtil__s_getInstance_0) (deref l_COPY))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_copyDirectory_2__hOO__xAbFile_AbFile this (deref l_fromLocationFile) (deref l_toLocationFile))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILE (FileUtil__uget_logConfigTypeFactory this))))
                        (jm_putF_3__hSOS (FileUtil__uget_logUtil this) (jr_str "Copied directory") (FileUtil__s_getInstance_0) (deref l_COPY))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FILEERROR (FileUtil__uget_logConfigTypeFactory this))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Copying fromAbPath: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fromAbPath)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_to)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (FileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (FileUtil__s_getInstance_0) (deref l_COPY) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_shouldSkip_2__pOA__xAbFile_StringA i64 i64 i64 -> i64
fn FileUtil__m_shouldSkip_2__pOA__xAbFile_StringA (this p_file p_skipFiles)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_skipFiles = (jI p_skipFiles)
    local l_file : i64 = p_file
    local l_skipFiles : i64 = p_skipFiles
    local l_size : i64 = (jr_alen (deref l_skipFiles))
    local l_skipFile : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N86683 : bool = true
    loop ()
        if (not (deref jfirst_N86683))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N86683 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_skipFile = (jr_aget (deref l_skipFiles) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getPath_0 (deref l_file)) (deref l_skipFile)) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_write_2__pSS i64 i64 i64 -> i64
fn FileUtil__m_write_2__pSS (this p_filePath p_string)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    let p_string = (jI p_string)
    local l_filePath : i64 = p_filePath
    local l_string : i64 = p_string
    local l_dataOutputStream : i64 = 0:i64
    loop ()
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (FileUtil__uget_WRITE_LABEL this)) (deref l_filePath)) (FileUtil__uget_DATA_LABEL this)) (deref l_string))) this (FileUtil__uget_WRITE_METHOD this))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileOutputStream : i64 = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        l_dataOutputStream = (AbDataOutputStream__new_1 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_3__hUII (deref l_dataOutputStream) (jm_getBytes_0 (deref l_string)) 0:i64 (jm_length_0 (deref l_string)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N87095 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N87095)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUtil__m_loadFileAsList_3__pOIA__xAbFile_int_byteA i64 i64 i64 i64 -> i64
fn FileUtil__m_loadFileAsList_3__pOIA__xAbFile_int_byteA (this p_file p_max p_byteArray1)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_max = (jI p_max)
    let p_byteArray1 = (jI p_byteArray1)
    local l_file : i64 = p_file
    local l_max : i64 = p_max
    local l_byteArray1 : i64 = p_byteArray1
    return (jm_loadFileAsList_3__hOIA__xAbFile_int_byteA (FileUtil2__s_getInstance_0) (deref l_file) (deref l_max) (deref l_byteArray1))


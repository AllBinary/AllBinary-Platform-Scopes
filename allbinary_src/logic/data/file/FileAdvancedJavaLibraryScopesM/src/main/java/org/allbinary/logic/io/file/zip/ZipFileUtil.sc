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
# jpackage org.allbinary.logic.io.file.zip
# jclass ZipFileUtil extends Object
# jfield ZipFileUtil logUtil commonStrings
global ZipFileUtil__sinit = 0:i64
global ZipFileUtil__sv_instance = 0:i64
# jsig ZipFileUtil__sget_instance -> i64
fn ZipFileUtil__sget_instance ()
    returning i64
    (ZipFileUtil__clinit)
    return (deref ZipFileUtil__sv_instance)
# jsig ZipFileUtil__sset_instance i64 -> i64
fn ZipFileUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ZipFileUtil__clinit)
    ZipFileUtil__sv_instance = v
    return v
# jsig ZipFileUtil__clinit -> i64
fn ZipFileUtil__clinit ()
    returning i64
    if ((deref ZipFileUtil__sinit) != 0:i64)
        return 0:i64
    ZipFileUtil__sinit = 1:i64
    (Object__clinit)
    ZipFileUtil__sv_instance = (ZipFileUtil__new_0)
    return 0:i64
# jsig ZipFileUtil__initFields i64 -> i64
fn ZipFileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ZipFileUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ZipFileUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ZipFileUtil__init_0 i64 -> i64
fn ZipFileUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ZipFileUtil__initFields this)
# jsig ZipFileUtil__new_0 -> i64
fn ZipFileUtil__new_0 ()
    returning i64
    (ZipFileUtil__clinit)
    local this : i64 = (jnew (deref jcid_ZipFileUtil) (deref jsize_ZipFileUtil))
    (ZipFileUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ZipFileUtil__s_getInstance_0 -> i64
fn ZipFileUtil__s_getInstance_0 ()
    returning i64
    (ZipFileUtil__clinit)
    return (ZipFileUtil__sget_instance)
# jsig ZipFileUtil__m_create_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn ZipFileUtil__m_create_2__pSO__xString_BasicArrayList (this p_outFilename p_fileBasicArrayList)
    returning i64
    let this = (jI this)
    let p_outFilename = (jI p_outFilename)
    let p_fileBasicArrayList = (jI p_fileBasicArrayList)
    local l_outFilename : i64 = p_outFilename
    local l_fileBasicArrayList : i64 = p_fileBasicArrayList
    loop ()
        local l_zipFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_outFilename))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_exists_0 (deref l_zipFile)))
            (jm_delete_0 (deref l_zipFile))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_createNewFile_0 (deref l_zipFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (ZipOutputStream__new_1 (AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile (deref l_zipFile)))
        if ((deref jexc) != 0:i64)
            break;
        local l_streamUtil : i64 = (StreamUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArray : i64 = (jr_newArray 16384:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStream : i64 = 0:i64
        local l_size : i64 = (jm_size_0 (deref l_fileBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        local l_current : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N72468 : bool = true
        loop ()
            if (not (deref jfirst_N72468))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N72468 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_file : i64 = (jm_get_1__hI (deref l_fileBasicArrayList) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isDirectory_0 (deref l_file)))
                _;
            else
                if (jt (jm_isFile_0 (deref l_file)))
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_current))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Creating Zip File Entry: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (ZipFileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "create()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    loop ()
                        l_fileInputStream = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_putNextEntry_1__hO__xZipEntry (deref l_outputStream) (ZipEntry__new_1 (jm_getPath_0 (deref l_file))))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_get_3__hOOA__xAbFileInputStream_ZipOutputStream_byteA (deref l_streamUtil) (deref l_fileInputStream) (deref l_outputStream) (deref l_byteArray))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_closeEntry_0 (deref l_outputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_close_1__hO__xAbFileInputStream (deref l_streamUtil) (deref l_fileInputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        break;
                    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                        local l_e : i64 = (deref jexc)
                        jexc = 0:i64
                        (jm_putF_3__hSOS (ZipFileUtil__uget_logUtil this) (jr_concat (jr_str "Skipping File (Probably Local): ") (jm_getPath_0 (deref l_file))) this (jr_str "create()"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            l_current = (ji ((deref l_current) + 1:i64))
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_1__hO__xZipOutputStream (deref l_streamUtil) (deref l_outputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ZipFileUtil__uget_logUtil this) (jgetf_EXCEPTION (ZipFileUtil__uget_commonStrings this)) this (jr_str "create") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ZipFileUtil__m_unzip_3__pSOS__xString_AbFile_String i64 i64 i64 i64 -> i64
fn ZipFileUtil__m_unzip_3__pSOS__xString_AbFile_String (this p_path p_zipFile p_fileName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_zipFile = (jI p_zipFile)
    let p_fileName = (jI p_fileName)
    local l_path : i64 = p_path
    local l_zipFile : i64 = p_zipFile
    local l_fileName : i64 = p_fileName
    local l_buffer : i64 = (jr_newArray 16384:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStream : i64 = 0:i64
    loop ()
        l_inputStream = (ZipInputStream__new_1 (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_zipFile)))
        if ((deref jexc) != 0:i64)
            break;
        local l_zipEntry : i64 = 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileUtil : i64 = (FileUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jb ((do (l_zipEntry = (jm_getNextEntry_0 (deref l_inputStream))) (deref l_zipEntry)) != 0:i64)))
                local l_entryName : i64 = (jm_getName_0 (deref l_zipEntry))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isDirectory_0 (deref l_zipEntry)))
                    _;
                else
                    local l_entryFile : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (deref l_path) (deref l_entryName)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "ZipEntry Name: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_entryName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isFile: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFile_0 (deref l_entryFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isDirectory: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isDirectory_0 (deref l_entryFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " getParent: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getParent_0 (deref l_entryFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (ZipFileUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "unzip"))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_entryFile))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_write_3__hOOA__xZipInputStream_AbDataOutputStream_byteA (deref l_fileUtil) (deref l_inputStream) (deref l_dataOutputStream) (deref l_buffer))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_closeEntry_0 (deref l_inputStream))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N73424 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xZipInputStream (StreamUtil__s_getInstance_0) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73424)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


# Generated Code Do Not Modify
# jpackage org.apache.commons.fileupload
# jclass FileItemUtil extends Object
# jfield FileItemUtil logUtil DEFAULT_CHARSET
global FileItemUtil__sinit = 0:i64
global FileItemUtil__sv_instance = 0:i64
# jsig FileItemUtil__sget_instance -> i64
fn FileItemUtil__sget_instance ()
    returning i64
    (FileItemUtil__clinit)
    return (deref FileItemUtil__sv_instance)
# jsig FileItemUtil__sset_instance i64 -> i64
fn FileItemUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileItemUtil__clinit)
    FileItemUtil__sv_instance = v
    return v
# jsig FileItemUtil__clinit -> i64
fn FileItemUtil__clinit ()
    returning i64
    if ((deref FileItemUtil__sinit) != 0:i64)
        return 0:i64
    FileItemUtil__sinit = 1:i64
    (Object__clinit)
    FileItemUtil__sv_instance = (FileItemUtil__new_0)
    return 0:i64
# jsig FileItemUtil__initFields i64 -> i64
fn FileItemUtil__initFields (this)
    returning i64
    let this = (jI this)
    (FileItemUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileItemUtil__uset_DEFAULT_CHARSET this (jr_str "ISO-8859-1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileItemUtil__init_0 i64 -> i64
fn FileItemUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileItemUtil__initFields this)
# jsig FileItemUtil__new_0 -> i64
fn FileItemUtil__new_0 ()
    returning i64
    (FileItemUtil__clinit)
    local this : i64 = (jnew (deref jcid_FileItemUtil) (deref jsize_FileItemUtil))
    (FileItemUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileItemUtil__s_getInstance_0 -> i64
fn FileItemUtil__s_getInstance_0 ()
    returning i64
    (FileItemUtil__clinit)
    return (FileItemUtil__sget_instance)
# jsig FileItemUtil__m_getString_1__pA__xbyteA i64 i64 -> i64
fn FileItemUtil__m_getString_1__pA__xbyteA (this p_byteArray)
    returning i64
    let this = (jI this)
    let p_byteArray = (jI p_byteArray)
    local l_byteArray : i64 = p_byteArray
    return (jr_newString1 (deref l_byteArray))
# jsig FileItemUtil__m_getString_1__pO__xFileItemStream i64 i64 -> i64
fn FileItemUtil__m_getString_1__pO__xFileItemStream (this p_fileItem)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    local l_fileItem : i64 = p_fileItem
    return (jr_newString1 (jm_getBytes_1__hO__xFileItemStream this (deref l_fileItem)))
# jsig FileItemUtil__m_getBytes_1__pO__xFileItemStream i64 i64 -> i64
fn FileItemUtil__m_getBytes_1__pO__xFileItemStream (this p_fileItem)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    local l_fileItem : i64 = p_fileItem
    local l_streamUtil : i64 = (StreamUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStream : i64 = 0:i64
    local l_outputStream : i64 = 0:i64
    loop ()
        l_inputStream = (jm_openStream_0 (deref l_fileItem))
        if ((deref jexc) != 0:i64)
            break;
        l_outputStream = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFormField_0 (deref l_fileItem)))
            (jm_putF_3__hSOS (FileItemUtil__uget_logUtil this) (jr_concat (jr_str "FileItemStream FieldName: ") (jr_strOf (jm_getFieldName_0 (deref l_fileItem)))) this (jr_str "write()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Uploaded File FieldName: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getFieldName_0 (deref l_fileItem)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " name = "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_fileItem)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (FileItemUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "write()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_outputStream = (jm_get_3__hOOA__xInputStream_ByteArrayOutputStream_byteA (deref l_streamUtil) (deref l_inputStream) (deref l_outputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toByteArray_0 (deref l_outputStream))
    local jsave_N70239 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream (deref l_streamUtil) (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xInputStream (deref l_streamUtil) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N70239)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileItemUtil__m_write_2__pOO__xFileItem_AbFile i64 i64 i64 -> i64
fn FileItemUtil__m_write_2__pOO__xFileItem_AbFile (this p_fileItem p_file)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    let p_file = (jI p_file)
    local l_fileItem : i64 = p_fileItem
    local l_file : i64 = p_file
    (jm_write_1__hU (deref l_fileItem) (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


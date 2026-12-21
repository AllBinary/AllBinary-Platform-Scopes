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
# jpackage org.allbinary.business.installer
# jclass DeleteCloud extends Object
# jfield DeleteCloud logUtil
global DeleteCloud__sinit = 0:i64
# jsig DeleteCloud__clinit -> i64
fn DeleteCloud__clinit ()
    returning i64
    if ((deref DeleteCloud__sinit) != 0:i64)
        return 0:i64
    DeleteCloud__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DeleteCloud__initFields i64 -> i64
fn DeleteCloud__initFields (this)
    returning i64
    let this = (jI this)
    (DeleteCloud__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteCloud__init_0 i64 -> i64
fn DeleteCloud__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteCloud__initFields this)
    return 0:i64
# jsig DeleteCloud__new_0 -> i64
fn DeleteCloud__new_0 ()
    returning i64
    (DeleteCloud__clinit)
    local this : i64 = (jnew (deref jcid_DeleteCloud) (deref jsize_DeleteCloud))
    (DeleteCloud__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DeleteCloud__m_delete_3__pSII i64 i64 i64 i64 -> i64
fn DeleteCloud__m_delete_3__pSII (this p_prePath p_current p_total)
    returning i64
    let this = (jI this)
    let p_prePath = (jI p_prePath)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_prePath : i64 = p_prePath
    local l_current : i64 = p_current
    local l_total : i64 = p_total
    loop ()
        if (jt (jm_isType_1__hS (AbIOSystem__s_getInstance_0) (jr_str "com.vobject.appengine.java.io")))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_prePath))
            if ((deref jexc) != 0:i64)
                break;
            local l_path : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_path))
            if ((deref jexc) != 0:i64)
                break;
            local l_fileBasicArrayList : i64 = (jm_search_2__hOZ__xAbFile_boolean (Directory__s_getInstance_0) (deref l_file) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_fileBasicArrayList))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Searched: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toFileSystemString_0 (deref l_path)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " BasicArrayList: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            local l_portion : i64 = (ji ((jidiv (deref l_size) (deref l_total)) + 1:i64))
            local l_start : i64 = (ji ((deref l_portion) * (deref l_current)))
            local l_end : i64 = (ji ((deref l_start) + (deref l_portion)))
            if (jt (jb ((deref l_end) > (deref l_size))))
                l_end = (deref l_size)
                _;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Section: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_start))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " - "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_end))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (DeleteCloud__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "initialize()"))
            if ((deref jexc) != 0:i64)
                break;
            local l_nextFile : i64 = 0:i64
            local l_index : i64 = (deref l_start)
            local jfirst_N70285 : bool = true
            loop ()
                if (not (deref jfirst_N70285))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N70285 = false
                if (not (jt (jb ((deref l_index) < (deref l_end)))))
                    break;
                l_nextFile = (jm_get_1__hI (deref l_fileBasicArrayList) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                loop ()
                    if (jt (jb ((jm_indexOf_1__hS (jm_getPath_0 (deref l_nextFile)) (jgetf_FILE (FileUploadData__s_getInstance_0))) < 0:i64)))
                        (jm_delete_0 (deref l_nextFile))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    break;
                if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                    local l_e : i64 = (deref jexc)
                    jexc = 0:i64
                    _;
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (DeleteCloud__uget_logUtil this) (jr_str "Deleted Files From Cloud") this (jr_str "initialize()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DeleteCloud__uget_logUtil this) (jr_str "Unable to copy installer files into cloud") this (jr_str "initialize()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


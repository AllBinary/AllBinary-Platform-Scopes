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
# jclass InitializeCloud extends Object
# jfield InitializeCloud logUtil
global InitializeCloud__sinit = 0:i64
global InitializeCloud__sv_CLOUD = 0:i64
# jsig InitializeCloud__sget_CLOUD -> i64
fn InitializeCloud__sget_CLOUD ()
    returning i64
    (InitializeCloud__clinit)
    return (deref InitializeCloud__sv_CLOUD)
# jsig InitializeCloud__sset_CLOUD i64 -> i64
fn InitializeCloud__sset_CLOUD (v)
    returning i64
    let v = (jI v)
    (InitializeCloud__clinit)
    InitializeCloud__sv_CLOUD = v
    return v
global InitializeCloud__sv_CLOUD_UPDATE = 0:i64
# jsig InitializeCloud__sget_CLOUD_UPDATE -> i64
fn InitializeCloud__sget_CLOUD_UPDATE ()
    returning i64
    (InitializeCloud__clinit)
    return (deref InitializeCloud__sv_CLOUD_UPDATE)
# jsig InitializeCloud__sset_CLOUD_UPDATE i64 -> i64
fn InitializeCloud__sset_CLOUD_UPDATE (v)
    returning i64
    let v = (jI v)
    (InitializeCloud__clinit)
    InitializeCloud__sv_CLOUD_UPDATE = v
    return v
# jsig InitializeCloud__clinit -> i64
fn InitializeCloud__clinit ()
    returning i64
    if ((deref InitializeCloud__sinit) != 0:i64)
        return 0:i64
    InitializeCloud__sinit = 1:i64
    (Object__clinit)
    InitializeCloud__sv_CLOUD = (jr_str "cloud/")
    InitializeCloud__sv_CLOUD_UPDATE = (jr_str "cloudupdate/")
    return 0:i64
# jsig InitializeCloud__initFields i64 -> i64
fn InitializeCloud__initFields (this)
    returning i64
    let this = (jI this)
    (InitializeCloud__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializeCloud__init_0 i64 -> i64
fn InitializeCloud__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializeCloud__initFields this)
    return 0:i64
# jsig InitializeCloud__new_0 -> i64
fn InitializeCloud__new_0 ()
    returning i64
    (InitializeCloud__clinit)
    local this : i64 = (jnew (deref jcid_InitializeCloud) (deref jsize_InitializeCloud))
    (InitializeCloud__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitializeCloud__m_initialize_5__pSZZII i64 i64 i64 i64 i64 i64 -> i64
fn InitializeCloud__m_initialize_5__pSZZII (this p_cloud p_overwriteNewer p_overwriteAll p_current p_total)
    returning i64
    let this = (jI this)
    let p_cloud = (jI p_cloud)
    let p_overwriteNewer = (jI p_overwriteNewer)
    let p_overwriteAll = (jI p_overwriteAll)
    let p_current = (jI p_current)
    let p_total = (jI p_total)
    local l_cloud : i64 = p_cloud
    local l_overwriteNewer : i64 = p_overwriteNewer
    local l_overwriteAll : i64 = p_overwriteAll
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
            (jm_append_1__hS (deref l_stringBuffer) (deref l_cloud))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_DATA_PATH (PATH_GLOBALS__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            local l_path : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_realPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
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
            (jm_putF_3__hSOS (InitializeCloud__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "initialize()"))
            if ((deref jexc) != 0:i64)
                break;
            local l_nextFile : i64 = 0:i64
            local l_index : i64 = (deref l_start)
            local jfirst_N71550 : bool = true
            loop ()
                if (not (deref jfirst_N71550))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N71550 = false
                if (not (jt (jb ((deref l_index) < (deref l_end)))))
                    break;
                l_nextFile = (jm_get_1__hI (deref l_fileBasicArrayList) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isDirectory_0 (deref l_nextFile)))
                    _;
                else
                    (jm_copyToCloud_6__hOOOSZZ__xAbFile_AbPath_AbPath_String_boolean_boolean (FileUtil__s_getInstance_0) (deref l_nextFile) (deref l_path) (deref l_realPath) (deref l_cloud) (deref l_overwriteNewer) (deref l_overwriteAll))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (InitializeCloud__uget_logUtil this) (jr_str "Copied Files To Cloud") this (jr_str "initialize()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InitializeCloud__uget_logUtil this) (jr_str "Unable to copy installer files into cloud") this (jr_str "initialize()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


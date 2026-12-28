#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.graphics.font.resource
# jclass SwtResourceFont extends Object
# jfield SwtResourceFont logUtil INSTALL
global SwtResourceFont__sinit = 0:i64
global SwtResourceFont__sv_instance = 0:i64
# jsig SwtResourceFont__sget_instance -> i64
fn SwtResourceFont__sget_instance ()
    returning i64
    (SwtResourceFont__clinit)
    return (deref SwtResourceFont__sv_instance)
# jsig SwtResourceFont__sset_instance i64 -> i64
fn SwtResourceFont__sset_instance (v)
    returning i64
    let v = (jI v)
    (SwtResourceFont__clinit)
    SwtResourceFont__sv_instance = v
    return v
# jsig SwtResourceFont__clinit -> i64
fn SwtResourceFont__clinit ()
    returning i64
    if ((deref SwtResourceFont__sinit) != 0:i64)
        return 0:i64
    SwtResourceFont__sinit = 1:i64
    (Object__clinit)
    SwtResourceFont__sv_instance = (SwtResourceFont__new_0)
    return 0:i64
# jsig SwtResourceFont__initFields i64 -> i64
fn SwtResourceFont__initFields (this)
    returning i64
    let this = (jI this)
    (SwtResourceFont__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SwtResourceFont__uset_INSTALL this (jr_str "install"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SwtResourceFont__s_getInstance_0 -> i64
fn SwtResourceFont__s_getInstance_0 ()
    returning i64
    (SwtResourceFont__clinit)
    return (SwtResourceFont__sget_instance)
# jsig SwtResourceFont__init_0 i64 -> i64
fn SwtResourceFont__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SwtResourceFont__initFields this)
    return 0:i64
# jsig SwtResourceFont__new_0 -> i64
fn SwtResourceFont__new_0 ()
    returning i64
    (SwtResourceFont__clinit)
    local this : i64 = (jnew (deref jcid_SwtResourceFont) (deref jsize_SwtResourceFont))
    (SwtResourceFont__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SwtResourceFont__m_install_2__pSS i64 i64 i64 -> i64
fn SwtResourceFont__m_install_2__pSS (this p_name p_resource)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_resource = (jI p_resource)
    local l_name : i64 = p_name
    local l_resource : i64 = p_resource
    loop ()
        local l_path : i64 = (jm_getPath_0 (jm_getFile_1__hS this (deref l_resource)))
        if ((deref jexc) != 0:i64)
            break;
        local l_loaded : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 0:i64) ja1)
        (SwtDeviceComponent__s_syncExec_1__hO__xRunnable (SwtResourceFont_1__new_3 this (deref l_loaded) (deref l_path)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jr_aget (deref l_loaded) 0:i64)))
            (jthrow (Exception__new_1 (deref l_path)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (SwtFontManager__s_setFaceName_1__hS (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_0 (jm_getFontManager_0 (DeviceFactory__s_getDevice_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SwtResourceFont__uget_logUtil this) (jgetf_EXCEPTION (CommonStrings__s_getInstance_0)) this (SwtResourceFont__uget_INSTALL this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SwtResourceFont__m_getFile_1__pS i64 i64 -> i64
fn SwtResourceFont__m_getFile_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (ResourceUtil__s_getInstance_0) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_buffer : i64 = (jr_newArray 8192:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_read_1__hA__xbyteA (deref l_inputStream) (deref l_buffer))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jb ((deref l_size) > 0:i64)))
                (jm_write_3__hAII__xbyteA_int_int (deref l_outputStream) (deref l_buffer) 0:i64 (deref l_size))
                if ((deref jexc) != 0:i64)
                    break;
                l_size = (jm_read_1__hA__xbyteA (deref l_inputStream) (deref l_buffer))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N88817 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_0 (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N88817)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fontAsBytes : i64 = (jm_toByteArray_0 (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (File__new_2 (System__s_getProperty_1__hS (jr_str "java.io.tmpdir")) (jr_concat (jr_concat (jr_str "allbinary_") (jm_substring_1__hI (deref l_resource) 1:i64)) (jr_str ".ttf")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_length_0 (deref l_file)) != (jr_alen (deref l_fontAsBytes)))))
        local l_fileOutputStream : i64 = (FileOutputStream__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            (jm_write_1__hA__xbyteA (deref l_fileOutputStream) (deref l_fontAsBytes))
            if ((deref jexc) != 0:i64)
                break;
            break;
        local jsave_N89340 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_0 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if ((deref jexc) == 0:i64)
            jexc = (deref jsave_N89340)
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_file)
# jclass SwtResourceFont_1 extends Runnable
# jfield SwtResourceFont_1 jouter c_loaded c_path
# jouter SwtResourceFont_1 SwtResourceFont
# jsig SwtResourceFont_1__clinit -> i64
fn SwtResourceFont_1__clinit ()
    returning i64
    return 0:i64
# jsig SwtResourceFont_1__initFields i64 -> i64
fn SwtResourceFont_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SwtResourceFont_1__new_3 i64 i64 i64 -> i64
fn SwtResourceFont_1__new_3 (p_jouter p_c_loaded p_c_path)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_loaded = (jI p_c_loaded)
    let p_c_path = (jI p_c_path)
    local this : i64 = (jnew (deref jcid_SwtResourceFont_1) (deref jsize_SwtResourceFont_1))
    (SwtResourceFont_1__uset_jouter (deref this) p_jouter)
    (SwtResourceFont_1__uset_c_loaded (deref this) p_c_loaded)
    (SwtResourceFont_1__uset_c_path (deref this) p_c_path)
    (Runnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SwtResourceFont_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SwtResourceFont_1__m_run_0 i64 -> i64
fn SwtResourceFont_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jr_aset (SwtResourceFont_1__uget_c_loaded this) 0:i64 (jm_loadFont_1__hS (EclipseDisplay__s_getCurrent_0) (SwtResourceFont_1__uget_c_path this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


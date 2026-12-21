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
# jpackage org.allbinary.business.init.db
# jclass DbInitInfo extends DbConnectionInfo
# jfield DbInitInfo commonStrings directory httpData GET_URL PACKAGE initFileName hasRead
global DbInitInfo__sinit = 0:i64
# jsig DbInitInfo__clinit -> i64
fn DbInitInfo__clinit ()
    returning i64
    if ((deref DbInitInfo__sinit) != 0:i64)
        return 0:i64
    DbInitInfo__sinit = 1:i64
    (DbConnectionInfo__clinit)
    return 0:i64
# jsig DbInitInfo__initFields i64 -> i64
fn DbInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    (DbInitInfo__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__uset_httpData this (HttpData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__uset_GET_URL this (jr_str "getUrl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__uset_PACKAGE this (jgetf_DBINITPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__uset_hasRead this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbInitInfo__init_2 i64 i64 i64 -> i64
fn DbInitInfo__init_2 (this p_initFileName p_read)
    returning i64
    let this = (jI this)
    let p_initFileName = (jI p_initFileName)
    let p_read = (jI p_read)
    local l_initFileName : i64 = p_initFileName
    local l_read : i64 = p_read
    (DbConnectionInfo__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbInitInfo__initFields this)
    (DbInitInfo__uset_initFileName this (deref l_initFileName))
    if (jt (deref l_read))
        (jm_updateIfNeeded_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setHasRead_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DbInitInfo__new_2 i64 i64 -> i64
fn DbInitInfo__new_2 (p_initFileName p_read)
    returning i64
    let p_initFileName = (jI p_initFileName)
    let p_read = (jI p_read)
    (DbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_DbInitInfo) (deref jsize_DbInitInfo))
    (DbInitInfo__init_2 (deref this) p_initFileName p_read)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DbInitInfo__m_getUrl_0 i64 -> i64
fn DbInitInfo__m_getUrl_0 (this)
    returning i64
    let this = (jI this)
    local l_url : i64 = (DbConnectionInfo__m_getUrl_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
        (PreLogUtil__s_put_3__hSOS (jr_concat (jgetf_URL_LABEL (DbInitInfo__uget_httpData this)) (deref l_url)) this (DbInitInfo__uget_GET_URL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_url)
# jsig DbInitInfo__m_write_0 i64 -> i64
fn DbInitInfo__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_PATH : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (DbInitInfo__uget_PACKAGE this)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_create_1__hO__xAbPath (DbInitInfo__uget_directory this) (deref l_PATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_FILEABPATH : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (DbInitInfo__uget_PACKAGE this)) (DbInitInfo__uget_initFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_newFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
        if ((deref jexc) != 0:i64)
            break;
        (jm_createNewFile_0 (deref l_newFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_newFile))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            local l_cryptedJdbcDriver : i64 = (jm_getBytes_0 (jm_encrypt_1__hU (WeakCrypt__new_1 1:i64) (jm_getJdbcDriver_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedName : i64 = (jm_getBytes_0 (jm_encrypt_1__hS (WeakCrypt__new_1 2:i64) (jm_getName_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedUserName : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 3:i64) (jm_getUserName_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedPassword : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 4:i64) (jm_getPassword_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedSchema : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 5:i64) (jm_getSchema_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedServer : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 6:i64) (jm_getServer_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_cryptedPort : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 7:i64) (jm_getPort_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedJdbcDriver)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedName)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedUserName)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedPassword)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedSchema)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedServer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedPort)))
            if ((deref jexc) != 0:i64)
                break;
            (DbInitInfo__uset_hasRead this 0:i64)
            break;
        local jsave_N73701 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        if ((deref jexc) == 0:i64)
            jexc = (deref jsave_N73701)
            _;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSOSU (jr_concat (jr_str "Failed Write: ") (jm_toString_0 (deref l_FILEABPATH))) this (jr_str "write") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbInitInfo__m_load_0 i64 -> i64
fn DbInitInfo__m_load_0 (this)
    returning i64
    let this = (jI this)
    local l_FILEABPATH : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (DbInitInfo__uget_PACKAGE this)) (DbInitInfo__uget_initFileName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFile_0 (deref l_file)))
            local l_iFile : i64 = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            local l_iData : i64 = (AbDataInputStream__new_1 (deref l_iFile))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                local l_decryptedJdbcDriver : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedName : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedUserName : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedPassword : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedSchema : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedServer : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_decryptedPort : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setJdbcDriver_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 1:i64) (deref l_decryptedJdbcDriver)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setName_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 2:i64) (deref l_decryptedName)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setUserName_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 3:i64) (deref l_decryptedUserName)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setPassword_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 4:i64) (deref l_decryptedPassword)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setSchema_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 5:i64) (deref l_decryptedSchema)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setServer_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 6:i64) (deref l_decryptedServer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setPort_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 7:i64) (deref l_decryptedPort)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                break;
            local jsave_N75381 : i64 = (deref jexc)
            jexc = 0:i64
            (jm_close_1__hO__xAbDataInputStream (StreamUtil__s_getInstance_0) (deref l_iData))
            if ((deref jexc) != 0:i64)
                break;
            if ((deref jexc) == 0:i64)
                jexc = (deref jsave_N75381)
                _;
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (DbInitInfo__uset_hasRead this 0:i64)
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Not a File - Failed Loading: ") (jm_toString_0 (deref l_FILEABPATH))) this (jgetf_LOAD (DbInitInfo__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSOSU (jr_concat (jr_str "Failed Loading: ") (jm_toString_0 (deref l_FILEABPATH))) this (jgetf_LOAD (DbInitInfo__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbInitInfo__m_setHasRead_1__pZ i64 i64 -> i64
fn DbInitInfo__m_setHasRead_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (DbInitInfo__uset_hasRead this (deref l_value))
    return 0:i64
# jsig DbInitInfo__m_updateIfNeeded_0 i64 -> i64
fn DbInitInfo__m_updateIfNeeded_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jnot (DbInitInfo__uget_hasRead this)))
            (DbInitInfo__uset_hasRead this 1:i64)
            (jm_load_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (DbInitInfo__uget_commonStrings this)) this (jr_str "updateIfNeeded") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbInitInfo__m_getName_0 i64 -> i64
fn DbInitInfo__m_getName_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Name: ") (DbConnectionInfo__m_getName_0 this)) this (jr_str "getName"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DbConnectionInfo__m_getName_0 this)
# jsig DbInitInfo__m_getUserName_0 i64 -> i64
fn DbInitInfo__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Name: ") (jr_strOf (DbConnectionInfo__m_getUserName_0 this))) this (jr_str "getUserName"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DbConnectionInfo__m_getUserName_0 this)
# jsig DbInitInfo__m_getPassword_0 i64 -> i64
fn DbInitInfo__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DbConnectionInfo__m_getPassword_0 this)
# jsig DbInitInfo__m_getSchema_0 i64 -> i64
fn DbInitInfo__m_getSchema_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DbConnectionInfo__m_getSchema_0 this)
# jsig DbInitInfo__m_getServer_0 i64 -> i64
fn DbInitInfo__m_getServer_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DbConnectionInfo__m_getServer_0 this)
# jsig DbInitInfo__m_getPort_0 i64 -> i64
fn DbInitInfo__m_getPort_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DbConnectionInfo__m_getPort_0 this)


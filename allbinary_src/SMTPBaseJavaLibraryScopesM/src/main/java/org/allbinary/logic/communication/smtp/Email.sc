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
# jpackage org.allbinary.logic.communication.smtp
# jclass Email extends Object implements EmailInterface
# jfield Email logUtil commonStrings msg properties bs isDebug
global Email__sinit = 0:i64
global Email__sv_DEBUG = 0:i64
# jsig Email__sget_DEBUG -> i64
fn Email__sget_DEBUG ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_DEBUG)
# jsig Email__sset_DEBUG i64 -> i64
fn Email__sset_DEBUG (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_DEBUG = v
    return v
global Email__sv_SMTP_HOST = 0:i64
# jsig Email__sget_SMTP_HOST -> i64
fn Email__sget_SMTP_HOST ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_SMTP_HOST)
# jsig Email__sset_SMTP_HOST i64 -> i64
fn Email__sset_SMTP_HOST (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_SMTP_HOST = v
    return v
global Email__sv_SMTP_PORT = 0:i64
# jsig Email__sget_SMTP_PORT -> i64
fn Email__sget_SMTP_PORT ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_SMTP_PORT)
# jsig Email__sset_SMTP_PORT i64 -> i64
fn Email__sset_SMTP_PORT (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_SMTP_PORT = v
    return v
global Email__sv_SMTP_USER = 0:i64
# jsig Email__sget_SMTP_USER -> i64
fn Email__sget_SMTP_USER ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_SMTP_USER)
# jsig Email__sset_SMTP_USER i64 -> i64
fn Email__sset_SMTP_USER (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_SMTP_USER = v
    return v
global Email__sv_SMTP_RETURN_ADDRESS = 0:i64
# jsig Email__sget_SMTP_RETURN_ADDRESS -> i64
fn Email__sget_SMTP_RETURN_ADDRESS ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_SMTP_RETURN_ADDRESS)
# jsig Email__sset_SMTP_RETURN_ADDRESS i64 -> i64
fn Email__sset_SMTP_RETURN_ADDRESS (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_SMTP_RETURN_ADDRESS = v
    return v
global Email__sv_SMTP_LOCAL_HOST = 0:i64
# jsig Email__sget_SMTP_LOCAL_HOST -> i64
fn Email__sget_SMTP_LOCAL_HOST ()
    returning i64
    (Email__clinit)
    return (deref Email__sv_SMTP_LOCAL_HOST)
# jsig Email__sset_SMTP_LOCAL_HOST i64 -> i64
fn Email__sset_SMTP_LOCAL_HOST (v)
    returning i64
    let v = (jI v)
    (Email__clinit)
    Email__sv_SMTP_LOCAL_HOST = v
    return v
# jsig Email__clinit -> i64
fn Email__clinit ()
    returning i64
    if ((deref Email__sinit) != 0:i64)
        return 0:i64
    Email__sinit = 1:i64
    (Object__clinit)
    Email__sv_DEBUG = (jr_str "mail.debug")
    Email__sv_SMTP_HOST = (jr_str "mail.smtp.host")
    Email__sv_SMTP_PORT = (jr_str "mail.smtp.port")
    Email__sv_SMTP_USER = (jr_str "mail.smtp.user")
    Email__sv_SMTP_RETURN_ADDRESS = (jr_str "mail.from")
    Email__sv_SMTP_LOCAL_HOST = (jr_str "mail.smtp.localhost")
    return 0:i64
# jsig Email__initFields i64 -> i64
fn Email__initFields (this)
    returning i64
    let this = (jI this)
    (Email__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Email__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Email__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__init_7 (this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase)
    returning i64
    let this = (jI this)
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_server = (jI p_server)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    local l_from : i64 = p_from
    local l_to : i64 = p_to
    local l_subject : i64 = p_subject
    local l_server : i64 = p_server
    local l_textBody : i64 = p_textBody
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Email__initFields this)
    (Email__uset_isDebug this 0:i64)
    (jm_init_7__hSSSSSSS this (deref l_from) (deref l_to) (deref l_subject) (deref l_server) (deref l_textBody) (deref l_htmlAttachment) (deref l_contentBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Email__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__new_7 (p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase)
    returning i64
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_server = (jI p_server)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    (Email__clinit)
    local this : i64 = (jnew (deref jcid_Email) (deref jsize_Email))
    (Email__init_7 (deref this) p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Email__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__init_8 (this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug)
    returning i64
    let this = (jI this)
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_server = (jI p_server)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    let p_isDebug = (jI p_isDebug)
    local l_from : i64 = p_from
    local l_to : i64 = p_to
    local l_subject : i64 = p_subject
    local l_server : i64 = p_server
    local l_textBody : i64 = p_textBody
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    local l_isDebug : i64 = p_isDebug
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Email__initFields this)
    (Email__uset_isDebug this (deref l_isDebug))
    (jm_init_7__hSSSSSSS this (deref l_from) (deref l_to) (deref l_subject) (deref l_server) (deref l_textBody) (deref l_htmlAttachment) (deref l_contentBase))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Email__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__new_8 (p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug)
    returning i64
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_server = (jI p_server)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    let p_isDebug = (jI p_isDebug)
    (Email__clinit)
    local this : i64 = (jnew (deref jcid_Email) (deref jsize_Email))
    (Email__init_8 (deref this) p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Email__m_init_7__pSSSSSSS i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__m_init_7__pSSSSSSS (this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase)
    returning i64
    let this = (jI this)
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_server = (jI p_server)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    local l_from : i64 = p_from
    local l_to : i64 = p_to
    local l_subject : i64 = p_subject
    local l_server : i64 = p_server
    local l_textBody : i64 = p_textBody
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    loop ()
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_mimeBodyParts : i64 = (jr_newArray (do (if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_htmlAttachment)))) 2:i64) (else 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_mimeBodyParts) 0:i64 (MimeBodyPart__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setText_1__hS (jr_aget (deref l_mimeBodyParts) 0:i64) (deref l_textBody))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_htmlAttachment))))
            local l_internetHeaders : i64 = (InternetHeaders__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_addHeader_2__hSS (deref l_internetHeaders) (jr_str "Content-Type") (jr_str "text/html"))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_contentBase))))
                (jm_addHeader_2__hSS (deref l_internetHeaders) (jr_str "Content-Base") (deref l_contentBase))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jr_aset (deref l_mimeBodyParts) 1:i64 (MimeBodyPart__new_2 (deref l_internetHeaders) (jm_getBytes_0 (deref l_htmlAttachment))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_init_8__hSOAAAASA this (deref l_server) 0:i64 (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (InternetAddress__new_1 (deref l_from))) ja1) (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (InternetAddress__new_1 (deref l_to))) ja2) 0:i64 0:i64 (deref l_subject) (deref l_mimeBodyParts))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (Email__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "emailConstructor") (deref l_e))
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
# jsig Email__m_init_8__pSOAAAASA__xString_Authenticator_InternetAddressA_InternetAddressA_InternetAddressA_InternetAddressA_String_MimeBodyPartA i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn Email__m_init_8__pSOAAAASA__xString_Authenticator_InternetAddressA_InternetAddressA_InternetAddressA_InternetAddressA_String_MimeBodyPartA (this p_server p_authenticator p_addresses_from p_addresses_to p_addresses_cc p_addresses_bcc p_subject p_mimeBodyParts)
    returning i64
    let this = (jI this)
    let p_server = (jI p_server)
    let p_authenticator = (jI p_authenticator)
    let p_addresses_from = (jI p_addresses_from)
    let p_addresses_to = (jI p_addresses_to)
    let p_addresses_cc = (jI p_addresses_cc)
    let p_addresses_bcc = (jI p_addresses_bcc)
    let p_subject = (jI p_subject)
    let p_mimeBodyParts = (jI p_mimeBodyParts)
    local l_server : i64 = p_server
    local l_authenticator : i64 = p_authenticator
    local l_addresses_from : i64 = p_addresses_from
    local l_addresses_to : i64 = p_addresses_to
    local l_addresses_cc : i64 = p_addresses_cc
    local l_addresses_bcc : i64 = p_addresses_bcc
    local l_subject : i64 = p_subject
    local l_mimeBodyParts : i64 = p_mimeBodyParts
    (Email__uset_properties this (Properties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (Email__uget_properties this) (Email__sget_SMTP_HOST) (deref l_server))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_hostName : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_hostName)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (Email__uget_logUtil this) (jr_str "Unable to get HostName so using fake") this (jr_str "init()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_put_2__hSS (Email__uget_properties this) (Email__sget_SMTP_LOCAL_HOST) (jr_str "FakeHostName"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (Email__uget_logUtil this) (jr_str "Continuing on Exception: Unable to get HostName") this (jr_str "init()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_put_2__hSS (Email__uget_properties this) (Email__sget_SMTP_LOCAL_HOST) (jr_str "FakeHostName"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (Email__uget_isDebug this))
        (jm_put_2__hSS (Email__uget_properties this) (Email__sget_DEBUG) (jr_str "true"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_session : i64 = (Session__s_getInstance_2__hOO (Email__uget_properties this) (deref l_authenticator))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (Email__uget_isDebug this))
        (jm_setDebug_1__hZ (deref l_session) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (Email__uset_bs this (ByteArrayOutputStream__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_printStream : i64 = (PrintStream__new_1 (Email__uget_bs this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setDebugOut_1__hO__xPrintStream (deref l_session) (deref l_printStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Email__uset_msg this (MimeMessage__new_1 (deref l_session)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addFrom_1__hA__xInternetAddressA (Email__uget_msg this) (deref l_addresses_from))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRecipients_2__hSA__xString_InternetAddressA (Email__uget_msg this) (jgetf_TO (Message__sget_RecipientType)) (deref l_addresses_to))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRecipients_2__hSA__xString_InternetAddressA (Email__uget_msg this) (jgetf_CC (Message__sget_RecipientType)) (deref l_addresses_cc))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRecipients_2__hSA__xString_InternetAddressA (Email__uget_msg this) (jgetf_BCC (Message__sget_RecipientType)) (deref l_addresses_bcc))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSubject_1__hS (Email__uget_msg this) (deref l_subject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mimeMultipart : i64 = (MimeMultipart__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N76150 : bool = true
    loop ()
        if (not (deref jfirst_N76150))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N76150 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_mimeBodyParts))))))
            break;
        (jm_addBodyPart_1__hO (deref l_mimeMultipart) (jr_aget (deref l_mimeBodyParts) (deref l_i)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setContent_1__hO__xMimeMultipart (Email__uget_msg this) (deref l_mimeMultipart))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Email__m_getMimeMessage_0 i64 -> i64
fn Email__m_getMimeMessage_0 (this)
    returning i64
    let this = (jI this)
    return (Email__uget_msg this)
# jsig Email__m_getDebugInfo_0 i64 -> i64
fn Email__m_getDebugInfo_0 (this)
    returning i64
    let this = (jI this)
    if (jt (Email__uget_isDebug this))
        return (jr_concat (jr_str "More Logging Before This To Standard Out: ") (jr_strOf (jr_newString1 (jm_toString_0 (Email__uget_bs this)))))
    else
        return (jr_str "Debugging Is Off")
# jsig Email__m_log_0 i64 -> i64
fn Email__m_log_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "\x0AHashMap: ") (jm_toString_0 (jm_toHashMap_0 this)))
# jsig Email__m_toHashMap_0 i64 -> i64
fn Email__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_hashMap) (EmailData__sget_SERVER) (jm_get_1__hS (Email__uget_properties this) (Email__sget_SMTP_HOST)))
        if ((deref jexc) != 0:i64)
            break;
        local l_addresses : i64 = (jm_getFrom_0 (Email__uget_msg this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addresses) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N76968 : bool = true
            loop ()
                if (not (deref jfirst_N76968))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N76968 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (deref l_addresses))))))
                    break;
                (jm_put_2__hSS (deref l_hashMap) (EmailData__sget_FROM) (jm_toString_0 (jr_aget (deref l_addresses) (deref l_index))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_addresses = (jm_getRecipients_1__hS (Email__uget_msg this) (jgetf_TO (Message__sget_RecipientType)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addresses) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N77207 : bool = true
            loop ()
                if (not (deref jfirst_N77207))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N77207 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (deref l_addresses))))))
                    break;
                (jm_put_2__hSS (deref l_hashMap) (EmailData__sget_TO) (jm_toString_0 (jr_aget (deref l_addresses) (deref l_index))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_addresses = (jm_getRecipients_1__hS (Email__uget_msg this) (jgetf_CC (Message__sget_RecipientType)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addresses) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N77446 : bool = true
            loop ()
                if (not (deref jfirst_N77446))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N77446 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (deref l_addresses))))))
                    break;
                (jm_put_2__hSS (deref l_hashMap) (EmailData__sget_CC) (jm_toString_0 (jr_aget (deref l_addresses) (deref l_index))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_addresses = (jm_getRecipients_1__hS (Email__uget_msg this) (jgetf_BCC (Message__sget_RecipientType)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addresses) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N77685 : bool = true
            loop ()
                if (not (deref jfirst_N77685))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N77685 = false
                if (not (jt (jb ((deref l_index) < (jr_alen (deref l_addresses))))))
                    break;
                (jm_put_2__hSS (deref l_hashMap) (EmailData__sget_BCC) (jm_toString_0 (jr_aget (deref l_addresses) (deref l_index))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_put_2__hSU (deref l_hashMap) (EmailData__sget_SUBJECT) (jm_getSubject_0 (Email__uget_msg this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_mimeMultipart : i64 = (jm_getContent_0 (Email__uget_msg this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_mimeMultipart) != 0:i64)))
            local l_index : i64 = 0:i64
            local jfirst_N77974 : bool = true
            loop ()
                if (not (deref jfirst_N77974))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N77974 = false
                if (not (jt (jb ((deref l_index) < (jm_getCount_0 (deref l_mimeMultipart))))))
                    break;
                local l_content : i64 = (jm_getContent_0 (jm_getBodyPart_1__hI (deref l_mimeMultipart) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_hashMap) (EmailData__sget_CONTENT) (deref l_content))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_hashMap)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (Email__uget_logUtil this) (jgetf_EXCEPTION (Email__uget_commonStrings this)) this (jr_str "toHashMap()") (deref l_e))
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
# jsig Email__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn Email__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO (deref l_document) (EmailData__sget_NAME) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig Email__m_toXmlDoc_0 i64 -> i64
fn Email__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


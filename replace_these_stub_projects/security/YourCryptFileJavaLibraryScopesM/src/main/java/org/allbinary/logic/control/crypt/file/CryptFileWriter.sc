# Generated Code Do Not Modify
# jpackage org.allbinary.logic.control.crypt.file
# jclass CryptFileWriter extends Object
global CryptFileWriter__sinit = 0:i64
# jsig CryptFileWriter__clinit -> i64
fn CryptFileWriter__clinit ()
    returning i64
    if ((deref CryptFileWriter__sinit) != 0:i64)
        return 0:i64
    CryptFileWriter__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CryptFileWriter__initFields i64 -> i64
fn CryptFileWriter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CryptFileWriter__init_2 i64 i64 i64 -> i64
fn CryptFileWriter__init_2 (this p_decryptedExtension p_encryptedExtension)
    returning i64
    let this = (jI this)
    let p_decryptedExtension = (jI p_decryptedExtension)
    let p_encryptedExtension = (jI p_encryptedExtension)
    local l_decryptedExtension : i64 = p_decryptedExtension
    local l_encryptedExtension : i64 = p_encryptedExtension
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CryptFileWriter__initFields this)
    return 0:i64
# jsig CryptFileWriter__new_2 i64 i64 -> i64
fn CryptFileWriter__new_2 (p_decryptedExtension p_encryptedExtension)
    returning i64
    let p_decryptedExtension = (jI p_decryptedExtension)
    let p_encryptedExtension = (jI p_encryptedExtension)
    (CryptFileWriter__clinit)
    local this : i64 = (jnew (deref jcid_CryptFileWriter) (deref jsize_CryptFileWriter))
    (CryptFileWriter__init_2 (deref this) p_decryptedExtension p_encryptedExtension)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CryptFileWriter__m_write_2__pOO__xAbPath_Document i64 i64 i64 -> i64
fn CryptFileWriter__m_write_2__pOO__xAbPath_Document (this p_fileAbPath p_document)
    returning i64
    let this = (jI this)
    let p_fileAbPath = (jI p_fileAbPath)
    let p_document = (jI p_document)
    local l_fileAbPath : i64 = p_fileAbPath
    local l_document : i64 = p_document
    return 0:i64


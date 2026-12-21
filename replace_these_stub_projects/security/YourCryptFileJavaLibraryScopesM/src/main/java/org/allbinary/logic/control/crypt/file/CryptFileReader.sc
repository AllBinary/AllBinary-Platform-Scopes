# Generated Code Do Not Modify
# jpackage org.allbinary.logic.control.crypt.file
# jclass CryptFileReader extends Object
global CryptFileReader__sinit = 0:i64
# jsig CryptFileReader__clinit -> i64
fn CryptFileReader__clinit ()
    returning i64
    if ((deref CryptFileReader__sinit) != 0:i64)
        return 0:i64
    CryptFileReader__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CryptFileReader__initFields i64 -> i64
fn CryptFileReader__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CryptFileReader__init_2 i64 i64 i64 -> i64
fn CryptFileReader__init_2 (this p_decryptedExtension p_encryptedExtension)
    returning i64
    let this = (jI this)
    let p_decryptedExtension = (jI p_decryptedExtension)
    let p_encryptedExtension = (jI p_encryptedExtension)
    local l_decryptedExtension : i64 = p_decryptedExtension
    local l_encryptedExtension : i64 = p_encryptedExtension
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CryptFileReader__initFields this)
    return 0:i64
# jsig CryptFileReader__new_2 i64 i64 -> i64
fn CryptFileReader__new_2 (p_decryptedExtension p_encryptedExtension)
    returning i64
    let p_decryptedExtension = (jI p_decryptedExtension)
    let p_encryptedExtension = (jI p_encryptedExtension)
    (CryptFileReader__clinit)
    local this : i64 = (jnew (deref jcid_CryptFileReader) (deref jsize_CryptFileReader))
    (CryptFileReader__init_2 (deref this) p_decryptedExtension p_encryptedExtension)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CryptFileReader__m_get_1__pO__xAbPath i64 i64 -> i64
fn CryptFileReader__m_get_1__pO__xAbPath (this p_fileAbPath)
    returning i64
    let this = (jI this)
    let p_fileAbPath = (jI p_fileAbPath)
    local l_fileAbPath : i64 = p_fileAbPath
    return 0:i64
# jsig CryptFileReader__m_getInputStream_1__pO__xAbPath i64 i64 -> i64
fn CryptFileReader__m_getInputStream_1__pO__xAbPath (this p_fileAbPath)
    returning i64
    let this = (jI this)
    let p_fileAbPath = (jI p_fileAbPath)
    local l_fileAbPath : i64 = p_fileAbPath
    return 0:i64


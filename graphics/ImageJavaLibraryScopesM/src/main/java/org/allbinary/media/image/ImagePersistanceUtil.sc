#
# * 
# * To change this license header, choose License Headers in Project Properties. 
# * To change this template file, choose Tools | Templates 
# * and open the template in the editor.  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.media.image
# jclass ImagePersistanceUtil extends Object
# jfield ImagePersistanceUtil logUtil commonStrings
global ImagePersistanceUtil__sinit = 0:i64
global ImagePersistanceUtil__sv_instance = 0:i64
# jsig ImagePersistanceUtil__sget_instance -> i64
fn ImagePersistanceUtil__sget_instance ()
    returning i64
    (ImagePersistanceUtil__clinit)
    return (deref ImagePersistanceUtil__sv_instance)
# jsig ImagePersistanceUtil__sset_instance i64 -> i64
fn ImagePersistanceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImagePersistanceUtil__clinit)
    ImagePersistanceUtil__sv_instance = v
    return v
# jsig ImagePersistanceUtil__clinit -> i64
fn ImagePersistanceUtil__clinit ()
    returning i64
    if ((deref ImagePersistanceUtil__sinit) != 0:i64)
        return 0:i64
    ImagePersistanceUtil__sinit = 1:i64
    (Object__clinit)
    ImagePersistanceUtil__sv_instance = (ImagePersistanceUtil__new_0)
    return 0:i64
# jsig ImagePersistanceUtil__initFields i64 -> i64
fn ImagePersistanceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImagePersistanceUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImagePersistanceUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImagePersistanceUtil__init_0 i64 -> i64
fn ImagePersistanceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImagePersistanceUtil__initFields this)
# jsig ImagePersistanceUtil__new_0 -> i64
fn ImagePersistanceUtil__new_0 ()
    returning i64
    (ImagePersistanceUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImagePersistanceUtil) (deref jsize_ImagePersistanceUtil))
    (ImagePersistanceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImagePersistanceUtil__s_getInstance_0 -> i64
fn ImagePersistanceUtil__s_getInstance_0 ()
    returning i64
    (ImagePersistanceUtil__clinit)
    return (ImagePersistanceUtil__sget_instance)
# jsig ImagePersistanceUtil__m_saveWithBatik_2__pOO__xAbFile_BufferedImage i64 i64 i64 -> i64
fn ImagePersistanceUtil__m_saveWithBatik_2__pOO__xAbFile_BufferedImage (this p_file p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_file : i64 = p_file
    local l_bufferedImage : i64 = p_bufferedImage
    local l_batikPNGImageWriter : i64 = (PNGImageWriter__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileOutputStream : i64 = (AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_writeImage_2__hOO__xBufferedImage_AbFileOutputStream (deref l_batikPNGImageWriter) (deref l_bufferedImage) (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N69347 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_flush_0 (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xAbFileOutputStream (StreamUtil__s_getInstance_0) (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N69347)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImagePersistanceUtil__uget_logUtil this) (jr_concat (jr_str "Wrote Image: ") (jm_getAbsolutePath_0 (deref l_file))) this (jgetf_SAVE (ImagePersistanceUtil__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImagePersistanceUtil__m_saveWithImageIO_2__pSO__xString_BufferedImage i64 i64 i64 -> i64
fn ImagePersistanceUtil__m_saveWithImageIO_2__pSO__xString_BufferedImage (this p_filePath p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_filePath : i64 = p_filePath
    local l_bufferedImage : i64 = p_bufferedImage
    (jm_saveWithImageIO_2__hOO__xFile_BufferedImage this (File__new_1 (deref l_filePath)) (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImagePersistanceUtil__m_saveWithImageIO_2__pOO__xFile_BufferedImage i64 i64 i64 -> i64
fn ImagePersistanceUtil__m_saveWithImageIO_2__pOO__xFile_BufferedImage (this p_file p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_file : i64 = p_file
    local l_bufferedImage : i64 = p_bufferedImage
    local l_writer : i64 = 0:i64
    local l_ios : i64 = 0:i64
    loop ()
        local l_iter : i64 = (ImageIO__s_getImageWritersByFormatName_1__hS (jr_str "jpeg"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_hasNext_0 (deref l_iter))))
            (jm_putF_3__hSOS (ImagePersistanceUtil__uget_logUtil this) (jr_str "Unable to save image to jpeg file type.") this (jgetf_SAVE (ImagePersistanceUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        l_writer = (jm_next_0 (deref l_iter))
        if ((deref jexc) != 0:i64)
            break;
        l_ios = (ImageIO__s_createImageOutputStream_1__hO__xFile (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setOutput_1__hO__xImageOutputStream (deref l_writer) (deref l_ios))
        if ((deref jexc) != 0:i64)
            break;
        local l_iwp : i64 = (jm_getDefaultWriteParam_0 (deref l_writer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCompressionMode_1__hU (deref l_iwp) (ImageWriteParam__sget_MODE_EXPLICIT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCompressionQuality_1__hD (deref l_iwp) (jd (bitcast 4606732058837280358:i64 f64)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_3__hNOO (deref l_writer) 0:i64 (IIOImage__new_3 (deref l_bufferedImage) 0:i64 0:i64) (deref l_iwp))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImagePersistanceUtil__uget_logUtil this) (jr_concat (jr_str "Wrote Image: ") (jm_getAbsolutePath_0 (deref l_file))) this (jgetf_SAVE (ImagePersistanceUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImagePersistanceUtil__uget_logUtil this) (jgetf_EXCEPTION (ImagePersistanceUtil__uget_commonStrings this)) this (jgetf_SAVE (ImagePersistanceUtil__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N69812 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_ios) != 0:i64)))
            (jm_flush_0 (deref l_ios))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jb ((deref l_ios) != 0:i64)))
                    (jm_putF_3__hSOS__xString_ImageOutputStream_String (ImagePersistanceUtil__uget_logUtil this) (jm_toString_0 (deref l_ios)) (deref l_ios) (jgetf_CLOSE (ImagePersistanceUtil__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_close_0 (deref l_ios))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (ImagePersistanceUtil__uget_logUtil this) (jgetf_EXCEPTION (ImagePersistanceUtil__uget_commonStrings this)) (deref l_ios) (jgetf_CLOSE (ImagePersistanceUtil__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_writer) != 0:i64)))
            (jm_dispose_0 (deref l_writer))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e2 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImagePersistanceUtil__uget_logUtil this) (jgetf_EXCEPTION (ImagePersistanceUtil__uget_commonStrings this)) this (jgetf_SAVE (ImagePersistanceUtil__uget_commonStrings this)) (deref l_e2))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N69812)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


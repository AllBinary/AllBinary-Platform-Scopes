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
# jpackage org.allbinary.image.opengles
# jclass OpenGLImageCache extends ImageCache
# jfield OpenGLImageCache imageCache preResourceImageUtil gl lock list renderer
global OpenGLImageCache__sinit = 0:i64
# jsig OpenGLImageCache__clinit -> i64
fn OpenGLImageCache__clinit ()
    returning i64
    if ((deref OpenGLImageCache__sinit) != 0:i64)
        return 0:i64
    OpenGLImageCache__sinit = 1:i64
    (ImageCache__clinit)
    return 0:i64
# jsig OpenGLImageCache__initFields i64 -> i64
fn OpenGLImageCache__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLImageCache__uset_imageCache this (ImageCacheFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__uset_preResourceImageUtil this (PreResourceImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__uset_gl this (NullGL10__sget_NULL_GL10))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__uset_lock this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__uset_renderer this (AllBinaryRendererBase3__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageCache__init_0 i64 -> i64
fn OpenGLImageCache__init_0 (this)
    returning i64
    let this = (jI this)
    (ImageCache__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageCache__initFields this)
    return 0:i64
# jsig OpenGLImageCache__new_0 -> i64
fn OpenGLImageCache__new_0 ()
    returning i64
    (OpenGLImageCache__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageCache) (deref jsize_OpenGLImageCache))
    (OpenGLImageCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageCache__m_addListener_1__pO__xAny i64 i64 -> i64
fn OpenGLImageCache__m_addListener_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    (OpenGLImageCache__uset_renderer this (deref l_renderer))
    return 0:i64
# jsig OpenGLImageCache__m_update_1__pO__xGL10 i64 i64 -> i64
fn OpenGLImageCache__m_update_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (OpenGLImageCache__uset_gl this (deref l_gl))
    local l_index : i64 = (ji ((jm_size_0 (OpenGLImageCache__uget_list this)) - 1:i64))
    local jfirst_N77576 : bool = true
    loop ()
        if (not (deref jfirst_N77576))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N77576 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_openGLESImage : i64 = (jr_aget (jgetf_objectArray (OpenGLImageCache__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_openGLESImage) != (OpenGLESImage__sget_NULL_OPENGL_IMAGE))))
            (jm_set_1__hO__xGL10 (deref l_openGLESImage) (deref l_gl))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageCache__m_createImage_3__pSII i64 i64 i64 i64 -> i64
fn OpenGLImageCache__m_createImage_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_textureSize : i64 = (deref l_width)
    if (jt (jb ((deref l_height) > (deref l_width))))
        l_textureSize = (deref l_height)
        _;
    loop ()
        if (jt (jb ((jirem (deref l_textureSize) 4:i64) != 0:i64)))
            l_textureSize = (ji ((deref l_textureSize) + 1:i64))
            repeat;
        else
            break;
    l_width = (deref l_textureSize)
    l_height = (deref l_textureSize)
    local l_image2 : i64 = (jm_get_3__hSII (OpenGLImageCache__uget_imageCache this) (deref l_caller) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_encapsulate_1__hO__xImage (OpenGLImageCache__uget_preResourceImageUtil this) (deref l_image2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) != (NullImage__sget_NULL_IMAGE))))
        (jm_add_1__hO__xImage (OpenGLImageCache__uget_list this) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig OpenGLImageCache__m_createImageFromInputStream_2__pOO__xAny_InputStream i64 i64 i64 -> i64
fn OpenGLImageCache__m_createImageFromInputStream_2__pOO__xAny_InputStream (this p_key p_inputStream)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_inputStream = (jI p_inputStream)
    local l_key : i64 = p_key
    local l_inputStream : i64 = p_inputStream
    local l_cachedImage : i64 = (jm_getWithKey_1__hO__xAny (OpenGLImageCache__uget_imageCache this) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_encapsulate_1__hO__xImage (OpenGLImageCache__uget_preResourceImageUtil this) (deref l_cachedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) != (NullImage__sget_NULL_IMAGE))))
        (jm_add_1__hO__xImage (OpenGLImageCache__uget_list this) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig OpenGLImageCache__m_getGlP_0 i64 -> i64
fn OpenGLImageCache__m_getGlP_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLImageCache__uget_gl this)
# jsig OpenGLImageCache__m_init_1__pO__xImage i64 i64 -> i64
fn OpenGLImageCache__m_init_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    loop ()
        if (jt (jm_contains_1__hO__xImage (OpenGLImageCache__uget_list this) (deref l_image)))
            (jthrow (RuntimeException__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_add_1__hO__xImage (OpenGLImageCache__uget_list this) (deref l_image))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xImage (OpenGLImageCache__uget_renderer this) (deref l_image))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OpenGLImageCache__uget_logUtil this) (jgetf_EXCEPTION (OpenGLImageCache__uget_commonStrings this)) this (jgetf_INIT (OpenGLImageCache__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


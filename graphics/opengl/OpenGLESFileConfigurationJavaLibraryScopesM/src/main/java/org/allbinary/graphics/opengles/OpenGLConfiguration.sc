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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLConfiguration extends Object
# jfield OpenGLConfiguration logUtil FILE commonStrings tsUtil opengl type imageColor color versionSelector
global OpenGLConfiguration__sinit = 0:i64
global OpenGLConfiguration__sv_instance = 0:i64
# jsig OpenGLConfiguration__sget_instance -> i64
fn OpenGLConfiguration__sget_instance ()
    returning i64
    (OpenGLConfiguration__clinit)
    return (deref OpenGLConfiguration__sv_instance)
# jsig OpenGLConfiguration__sset_instance i64 -> i64
fn OpenGLConfiguration__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLConfiguration__clinit)
    OpenGLConfiguration__sv_instance = v
    return v
# jsig OpenGLConfiguration__clinit -> i64
fn OpenGLConfiguration__clinit ()
    returning i64
    if ((deref OpenGLConfiguration__sinit) != 0:i64)
        return 0:i64
    OpenGLConfiguration__sinit = 1:i64
    (Object__clinit)
    OpenGLConfiguration__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig OpenGLConfiguration__initFields i64 -> i64
fn OpenGLConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_FILE this (jr_str "OpenGLConfiguration.dat"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_opengl this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_type this (jgetf_OPENGL_AS_GAME_THREAD (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_imageColor this (jgetf_IMAGE_COLOR_DEPTH_4444 (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_color this (jgetf_IMAGE_COLOR_DEPTH_4444 (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__uset_versionSelector this (jgetf_OPENGL_AUTO_SELECT (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLConfiguration__s_getInstance_0 -> i64
fn OpenGLConfiguration__s_getInstance_0 ()
    returning i64
    (OpenGLConfiguration__clinit)
    if (jt (jb ((OpenGLConfiguration__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (OpenGLConfiguration__sset_instance (OpenGLConfiguration__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (OpenGLConfiguration__sget_instance)
# jsig OpenGLConfiguration__init_0 i64 -> i64
fn OpenGLConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLConfiguration__initFields this)
    loop ()
        if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (OpenGLConfiguration__uget_FILE this)))
            (jm_read_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_write_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OpenGLConfiguration__uget_logUtil this) (jgetf_EXCEPTION (OpenGLConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (OpenGLConfiguration__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLConfiguration__new_0 -> i64
fn OpenGLConfiguration__new_0 ()
    returning i64
    (OpenGLConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLConfiguration) (deref jsize_OpenGLConfiguration))
    (OpenGLConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLConfiguration__m_read_0 i64 -> i64
fn OpenGLConfiguration__m_read_0 (this)
    returning i64
    let this = (jI this)
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileInputStream : i64 = (jm_getFileInputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (OpenGLConfiguration__uget_FILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataInputStream : i64 = (DataInputStream__new_1 (deref l_fileInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLValue : i64 = (jm_readInt_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_openGLValue) == 0:i64)))
        (jm_setOpenGL_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_openGLValue) == 1:i64)))
            (jm_setOpenGL_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Invalid OpenGL Setting")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_version : i64 = (jm_readUTF_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_version) (jm_getName_0 (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory)))) == 0:i64)))
        (jm_setVersionSelector_1__hU this (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_version) (jm_getName_0 (jgetf_OPENGL_MINIMUM (deref l_openGLFeatureFactory)))) == 0:i64)))
            (jm_setVersionSelector_1__hU this (jgetf_OPENGL_MINIMUM (deref l_openGLFeatureFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "OpenGLConfiguration: Error reading version selector: ") (deref l_version))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_type : i64 = (jm_readUTF_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_type) (jm_getName_0 (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory)))) == 0:i64)))
        (jm_setType_1__hU this (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_type) (jm_getName_0 (jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS (deref l_openGLFeatureFactory)))) == 0:i64)))
            (jm_setType_1__hU this (jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS (deref l_openGLFeatureFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "OpenGLConfiguration: Error reading image color")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_imageColor : i64 = (jm_readUTF_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_imageColor) (jm_getName_0 (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))) == 0:i64)))
        (jm_setImageColor_1__hU this (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_imageColor) (jm_getName_0 (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))) == 0:i64)))
            (jm_setImageColor_1__hU this (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_imageColor) (jm_getName_0 (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))) == 0:i64)))
                (jm_setImageColor_1__hU this (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "OpenGLConfiguration: Error reading image color: ") (deref l_imageColor))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    local l_color : i64 = (jm_readUTF_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_color) (jm_getName_0 (jgetf_OPENGL_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))) == 0:i64)))
        (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_color) (jm_getName_0 (jgetf_OPENGL_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))) == 0:i64)))
            (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jm_compareTo_2__hSS (OpenGLConfiguration__uget_tsUtil this) (deref l_color) (jm_getName_0 (jgetf_OPENGL_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory)))) == 0:i64)))
                (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "OpenGLConfiguration: Error reading color: ") (deref l_color))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Read Configuration: ") (jm_toString_0 this)) this (jr_str "read"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLConfiguration__m_write_0 i64 -> i64
fn OpenGLConfiguration__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_closeable : i64 = (NullCloseable__sget_NULL_CLOSEABLE)
    loop ()
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Write Configuration: ") (jm_toString_0 this)) this (jr_str "write"))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileOutputStream : i64 = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (OpenGLConfiguration__uget_FILE this))
        if ((deref jexc) != 0:i64)
            break;
        local l_dataOutputStream : i64 = (AbDataOutputStream__new_1 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        l_closeable = (deref l_dataOutputStream)
        if (jt (jm_isOpenGL_0 this))
            (jm_writeInt_1__hI (deref l_dataOutputStream) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_writeInt_1__hI (deref l_dataOutputStream) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (jm_getName_0 (jm_getVersionSelector_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (jm_getName_0 (jm_getType_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (jm_getName_0 (jm_getImageColor_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (jm_getName_0 (jm_getColor_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N75197 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xCloseable (StreamUtil__s_getInstance_0) (deref l_closeable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N75197)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLConfiguration__m_init_0 i64 -> i64
fn OpenGLConfiguration__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_STATIC (MainFeatureFactory__s_getInstance_0))))
        local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isOpenGL_0 this))
            if (jt (jb ((jt (jb ((jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_2D (deref l_openGLFeatureFactory)))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_3D (deref l_openGLFeatureFactory))))))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_2D_AND_3D (deref l_openGLFeatureFactory)))))))
                if (jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))))
                    (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_str "Turning on OpenGL as Default") this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_addDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_concat (jr_str "Using OpenGL Type Feature: ") (jr_strOf (jm_getType_0 this))) this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_addDefault_1__hO (deref l_features) (jm_getType_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_concat (jr_str "Using OpenGL ImageColor Feature: ") (jr_strOf (jm_getImageColor_0 this))) this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_addDefault_1__hO (deref l_features) (jm_getImageColor_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_concat (jr_str "Using OpenGL Color Feature: ") (jr_strOf (jm_getColor_0 this))) this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_addDefault_1__hO (deref l_features) (jm_getColor_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_concat (jr_str "Using OpenGL Version Selector Feature: ") (jr_strOf (jm_getVersionSelector_0 this))) this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_addDefault_1__hO (deref l_features) (jm_getVersionSelector_0 this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_str "OpenGL is enabled, but this game does not support OpenGL (Probably from installing with the same package name from a game that had OpenGL available)") this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_putF_3__hSOS (OpenGLConfiguration__uget_logUtil this) (jr_str "OpenGL is Off") this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((jt (jm_isOpenGL_0 this)) and (jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))))))
            (PreLogUtil__s_put_3__hSOS (jr_str "OpenGL is set but not Enabled since statics where not cleared (Reboot or Complete exit is Required)") this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 this) this (jgetf_INIT (OpenGLConfiguration__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLConfiguration__m_update_2__pOZ__xFeature_boolean i64 i64 i64 -> i64
fn OpenGLConfiguration__m_update_2__pOZ__xFeature_boolean (this p_gameFeature p_colorLocked)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    let p_colorLocked = (jI p_colorLocked)
    local l_gameFeature : i64 = p_gameFeature
    local l_colorLocked : i64 = p_colorLocked
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_modified : i64 = 0:i64
    if (jt (jb ((deref l_gameFeature) == (jgetf_OPENGL (deref l_openGLFeatureFactory)))))
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            if (jt (jnot (jm_isOpenGL_0 this)))
                (jm_setOpenGL_1__hZ this 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_modified = 1:i64
                _;
            _;
        else
            if (jt (jm_isOpenGL_0 this))
                (jm_setOpenGL_1__hZ this 0:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_modified = 1:i64
                _;
            _;
        _;
    if (jt (jb ((jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS (deref l_openGLFeatureFactory))))) or (jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_AS_GAME_THREAD (deref l_openGLFeatureFactory))))))))
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            if (jt (jb ((deref l_gameFeature) != (jm_getType_0 this))))
                (jm_setType_1__hO__xOpenGLFeature this (deref l_gameFeature))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_modified = 1:i64
                _;
            _;
        _;
    if (jt (jb ((jt (jb ((jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory))))) or (jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))))))) or (jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory))))))))
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            if (jt (jb ((jm_getImageColor_0 this) != (deref l_gameFeature))))
                (jm_setImageColor_1__hO__xOpenGLFeature this (deref l_gameFeature))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (deref l_colorLocked))
                    if (jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))))
                        (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        if (jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))))
                            (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        else
                            if (jt (jb ((deref l_gameFeature) == (jgetf_IMAGE_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory)))))
                                (jm_setColor_1__hU this (jgetf_OPENGL_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory)))
                                if ((deref jexc) != 0:i64)
                                    return 0:i64
                                _;
                            _;
                        _;
                    _;
                l_modified = 1:i64
                _;
            _;
        _;
    if (jt (jb ((jt (jb ((jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory))))) or (jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_COLOR_DEPTH_565 (deref l_openGLFeatureFactory)))))))) or (jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory))))))))
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            if (jt (jb ((jm_getColor_0 this) != (deref l_gameFeature))))
                (jm_setColor_1__hO__xOpenGLFeature this (deref l_gameFeature))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_modified = 1:i64
                _;
            _;
        _;
    if (jt (jb ((jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory))))) or (jt (jb ((deref l_gameFeature) == (jgetf_OPENGL_MINIMUM (deref l_openGLFeatureFactory))))))))
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            (jm_setVersionSelector_1__hO__xOpenGLFeature this (deref l_gameFeature))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        l_modified = 1:i64
        _;
    if (jt (deref l_modified))
        (jm_write_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLConfiguration__m_setOpenGL_1__pZ i64 i64 -> i64
fn OpenGLConfiguration__m_setOpenGL_1__pZ (this p_opengl)
    returning i64
    let this = (jI this)
    let p_opengl = (jI p_opengl)
    local l_opengl : i64 = p_opengl
    (OpenGLConfiguration__uset_opengl this (deref l_opengl))
    return 0:i64
# jsig OpenGLConfiguration__m_isOpenGL_0 i64 -> i64
fn OpenGLConfiguration__m_isOpenGL_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLConfiguration__uget_opengl this)
# jsig OpenGLConfiguration__m_setImageColor_1__pO__xOpenGLFeature i64 i64 -> i64
fn OpenGLConfiguration__m_setImageColor_1__pO__xOpenGLFeature (this p_imageColor)
    returning i64
    let this = (jI this)
    let p_imageColor = (jI p_imageColor)
    local l_imageColor : i64 = p_imageColor
    (OpenGLConfiguration__uset_imageColor this (deref l_imageColor))
    return 0:i64
# jsig OpenGLConfiguration__m_getImageColor_0 i64 -> i64
fn OpenGLConfiguration__m_getImageColor_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLConfiguration__uget_imageColor this)
# jsig OpenGLConfiguration__m_setColor_1__pO__xOpenGLFeature i64 i64 -> i64
fn OpenGLConfiguration__m_setColor_1__pO__xOpenGLFeature (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (OpenGLConfiguration__uset_color this (deref l_color))
    return 0:i64
# jsig OpenGLConfiguration__m_getColor_0 i64 -> i64
fn OpenGLConfiguration__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLConfiguration__uget_color this)
# jsig OpenGLConfiguration__m_setVersionSelector_1__pO__xOpenGLFeature i64 i64 -> i64
fn OpenGLConfiguration__m_setVersionSelector_1__pO__xOpenGLFeature (this p_versionSelector)
    returning i64
    let this = (jI this)
    let p_versionSelector = (jI p_versionSelector)
    local l_versionSelector : i64 = p_versionSelector
    (OpenGLConfiguration__uset_versionSelector this (deref l_versionSelector))
    return 0:i64
# jsig OpenGLConfiguration__m_getVersionSelector_0 i64 -> i64
fn OpenGLConfiguration__m_getVersionSelector_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLConfiguration__uget_versionSelector this)
# jsig OpenGLConfiguration__m_setType_1__pO__xOpenGLFeature i64 i64 -> i64
fn OpenGLConfiguration__m_setType_1__pO__xOpenGLFeature (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    (OpenGLConfiguration__uset_type this (deref l_type))
    return 0:i64
# jsig OpenGLConfiguration__m_getType_0 i64 -> i64
fn OpenGLConfiguration__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLConfiguration__uget_type this)
# jsig OpenGLConfiguration__m_toString_0 i64 -> i64
fn OpenGLConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isOpenGL: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isOpenGL_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VersionSelector: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (jm_getVersionSelector_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (jm_getType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Image Color: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (jm_getImageColor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Color: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (jm_getColor_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


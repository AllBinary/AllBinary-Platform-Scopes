# Generated Code Do Not Modify
# jpackage org.allbinary.configuration
# jclass ApplicationConfiguration extends Object
# jfield ApplicationConfiguration logUtil fullscreen showTitleBar progressBarView FILE
global ApplicationConfiguration__sinit = 0:i64
global ApplicationConfiguration__sv_instance = 0:i64
# jsig ApplicationConfiguration__sget_instance -> i64
fn ApplicationConfiguration__sget_instance ()
    returning i64
    (ApplicationConfiguration__clinit)
    return (deref ApplicationConfiguration__sv_instance)
# jsig ApplicationConfiguration__sset_instance i64 -> i64
fn ApplicationConfiguration__sset_instance (v)
    returning i64
    let v = (jI v)
    (ApplicationConfiguration__clinit)
    ApplicationConfiguration__sv_instance = v
    return v
# jsig ApplicationConfiguration__clinit -> i64
fn ApplicationConfiguration__clinit ()
    returning i64
    if ((deref ApplicationConfiguration__sinit) != 0:i64)
        return 0:i64
    ApplicationConfiguration__sinit = 1:i64
    (Object__clinit)
    ApplicationConfiguration__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig ApplicationConfiguration__initFields i64 -> i64
fn ApplicationConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (ApplicationConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ApplicationConfiguration__uset_fullscreen this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ApplicationConfiguration__uset_showTitleBar this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ApplicationConfiguration__uset_progressBarView this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ApplicationConfiguration__uset_FILE this (jr_str "ReloadConfiguration.dat"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ApplicationConfiguration__s_getInstance_0 -> i64
fn ApplicationConfiguration__s_getInstance_0 ()
    returning i64
    (ApplicationConfiguration__clinit)
    if (jt (jb ((ApplicationConfiguration__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ApplicationConfiguration__sset_instance (ApplicationConfiguration__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ApplicationConfiguration__sget_instance)
# jsig ApplicationConfiguration__init_0 i64 -> i64
fn ApplicationConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ApplicationConfiguration__initFields this)
    loop ()
        if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (ApplicationConfiguration__uget_FILE this)))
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
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ApplicationConfiguration__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ApplicationConfiguration__new_0 -> i64
fn ApplicationConfiguration__new_0 ()
    returning i64
    (ApplicationConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_ApplicationConfiguration) (deref jsize_ApplicationConfiguration))
    (ApplicationConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ApplicationConfiguration__m_read_0 i64 -> i64
fn ApplicationConfiguration__m_read_0 (this)
    returning i64
    let this = (jI this)
    local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileInputStream : i64 = (jm_getFileInputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (ApplicationConfiguration__uget_FILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataInputStream : i64 = (AbDataInputStream__new_1 (deref l_fileInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullScreen : i64 = (jm_readInt_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_fullScreen) == 0:i64)))
        (jm_setFullscreen_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_fullScreen) == 1:i64)))
            (jm_setFullscreen_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Invalid FullScreen ActivityConfiguration")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_progressBarView : i64 = (jm_readInt_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_progressBarView) == 0:i64)))
        (jm_setProgressBarView_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_progressBarView) == 1:i64)))
            (jm_setProgressBarView_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Invalid ProgressBarView ActivityConfiguration")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_showTitleBar : i64 = (jm_readInt_0 (deref l_dataInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_showTitleBar) == 0:i64)))
        (jm_setShowTitleBar_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_showTitleBar) == 1:i64)))
            (jm_setShowTitleBar_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_str "Invalid ShowTitleBar ActivityConfiguration")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_putF_3__hSOS (ApplicationConfiguration__uget_logUtil this) (jr_concat (jr_str "Read Configuration: ") (jm_toString_0 this)) this (jr_str "read"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ApplicationConfiguration__m_write_0 i64 -> i64
fn ApplicationConfiguration__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_closeable : i64 = (NullCloseable__sget_NULL_CLOSEABLE)
    loop ()
        (jm_putF_3__hSOS (ApplicationConfiguration__uget_logUtil this) (jr_concat (jr_str "Write Configuration: ") (jm_toString_0 this)) this (jr_str "write"))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileOutputStream : i64 = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (ApplicationConfiguration__uget_FILE this))
        if ((deref jexc) != 0:i64)
            break;
        local l_dataOutputStream : i64 = (AbDataOutputStream__new_1 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        l_closeable = (deref l_dataOutputStream)
        if (jt (jm_isFullscreen_0 this))
            (jm_writeInt_1__hI (deref l_dataOutputStream) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_writeInt_1__hI (deref l_dataOutputStream) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_isProgressBarView_0 this))
            (jm_writeInt_1__hI (deref l_dataOutputStream) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_writeInt_1__hI (deref l_dataOutputStream) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_isShowTitleBar_0 this))
            (jm_writeInt_1__hI (deref l_dataOutputStream) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_writeInt_1__hI (deref l_dataOutputStream) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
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
    local jsave_N73196 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xCloseable (StreamUtil__s_getInstance_0) (deref l_closeable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73196)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ApplicationConfiguration__m_update_1__pO__xFeature i64 i64 -> i64
fn ApplicationConfiguration__m_update_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    if (jt (jb ((deref l_gameFeature) == (jgetf_FULL_SCREEN (MainFeatureFactory__s_getInstance_0)))))
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            if (jt (jnot (jm_isFullscreen_0 this)))
                (jm_setFullscreen_1__hZ this 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_write_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            if (jt (jm_isFullscreen_0 this))
                (jm_setFullscreen_1__hZ this 0:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_write_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig ApplicationConfiguration__m_setFullscreen_1__pZ i64 i64 -> i64
fn ApplicationConfiguration__m_setFullscreen_1__pZ (this p_fullscreen)
    returning i64
    let this = (jI this)
    let p_fullscreen = (jI p_fullscreen)
    local l_fullscreen : i64 = p_fullscreen
    (ApplicationConfiguration__uset_fullscreen this (deref l_fullscreen))
    return 0:i64
# jsig ApplicationConfiguration__m_isFullscreen_0 i64 -> i64
fn ApplicationConfiguration__m_isFullscreen_0 (this)
    returning i64
    let this = (jI this)
    return (ApplicationConfiguration__uget_fullscreen this)
# jsig ApplicationConfiguration__m_setShowTitleBar_1__pZ i64 i64 -> i64
fn ApplicationConfiguration__m_setShowTitleBar_1__pZ (this p_showTitleBar)
    returning i64
    let this = (jI this)
    let p_showTitleBar = (jI p_showTitleBar)
    local l_showTitleBar : i64 = p_showTitleBar
    (ApplicationConfiguration__uset_showTitleBar this (deref l_showTitleBar))
    return 0:i64
# jsig ApplicationConfiguration__m_isShowTitleBar_0 i64 -> i64
fn ApplicationConfiguration__m_isShowTitleBar_0 (this)
    returning i64
    let this = (jI this)
    return (ApplicationConfiguration__uget_showTitleBar this)
# jsig ApplicationConfiguration__m_setProgressBarView_1__pZ i64 i64 -> i64
fn ApplicationConfiguration__m_setProgressBarView_1__pZ (this p_progressBarView)
    returning i64
    let this = (jI this)
    let p_progressBarView = (jI p_progressBarView)
    local l_progressBarView : i64 = p_progressBarView
    (ApplicationConfiguration__uset_progressBarView this (deref l_progressBarView))
    return 0:i64
# jsig ApplicationConfiguration__m_isProgressBarView_0 i64 -> i64
fn ApplicationConfiguration__m_isProgressBarView_0 (this)
    returning i64
    let this = (jI this)
    return (ApplicationConfiguration__uget_progressBarView this)
# jsig ApplicationConfiguration__m_toString_0 i64 -> i64
fn ApplicationConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "isFullscreen: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFullscreen_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isProgressBarView: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isProgressBarView_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " isShowTitleBar: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isShowTitleBar_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


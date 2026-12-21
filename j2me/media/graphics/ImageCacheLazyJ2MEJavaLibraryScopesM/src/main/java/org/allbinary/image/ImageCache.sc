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
# jpackage org.allbinary.image
# jclass ImageCache extends ImageCacheBase
# jfield ImageCache tsUtil concurrentImageLoadingProcessor commonStrings commonSeps resourceUtil gameGlobalsFactory gdResources loadNowList loadSoonList loadList loadAfterList lock firstTime totalLoaded progressEnded hasAnyLazyAnimationFactories processor endProcessor LOAD_IMAGE_FOR_ANIMATION
global ImageCache__sinit = 0:i64
global ImageCache__sv_NULL_IMAGE_CACHE = 0:i64
# jsig ImageCache__sget_NULL_IMAGE_CACHE -> i64
fn ImageCache__sget_NULL_IMAGE_CACHE ()
    returning i64
    (ImageCache__clinit)
    return (deref ImageCache__sv_NULL_IMAGE_CACHE)
# jsig ImageCache__sset_NULL_IMAGE_CACHE i64 -> i64
fn ImageCache__sset_NULL_IMAGE_CACHE (v)
    returning i64
    let v = (jI v)
    (ImageCache__clinit)
    ImageCache__sv_NULL_IMAGE_CACHE = v
    return v
# jsig ImageCache__clinit -> i64
fn ImageCache__clinit ()
    returning i64
    if ((deref ImageCache__sinit) != 0:i64)
        return 0:i64
    ImageCache__sinit = 1:i64
    (ImageCacheBase__clinit)
    ImageCache__sv_NULL_IMAGE_CACHE = (ImageCache__new_0)
    return 0:i64
# jsig ImageCache__initFields i64 -> i64
fn ImageCache__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCache__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_concurrentImageLoadingProcessor this (ConcurrentImageLoadingProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_resourceUtil this (ResourceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_gameGlobalsFactory this (GameGlobalsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_gdResources this (GDResources__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_loadNowList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_loadSoonList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_loadList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_loadAfterList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_lock this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_firstTime this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_totalLoaded this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_progressEnded this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_hasAnyLazyAnimationFactories this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_processor this (FirstProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_endProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__uset_LOAD_IMAGE_FOR_ANIMATION this (jr_str "Load Image Animation"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__init_0 i64 -> i64
fn ImageCache__init_0 (this)
    returning i64
    let this = (jI this)
    (ImageCacheBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCache__initFields this)
    return 0:i64
# jsig ImageCache__new_0 -> i64
fn ImageCache__new_0 ()
    returning i64
    (ImageCache__clinit)
    local this : i64 = (jnew (deref jcid_ImageCache) (deref jsize_ImageCache))
    (ImageCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCache__m_firstProcess_0 i64 -> i64
fn ImageCache__m_firstProcess_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isHTML : i64 = (J2MEUtil__s_isHTML_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isHTML))
        (ImageCache__uset_processor this (Processor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ImageCache__uset_endProcessor this (HTMLEndProcessor__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (ImageCache__uset_processor this (NotHTMLProcessor__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ImageCache__uset_endProcessor this (NotHTMLEndProcessor__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            (jm_runTask_0 this)
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_putF_3__hSOS (deref l_logUtil) (jgetf_EXCEPTION (ImageCache__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (ImageCache__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageCache__m_addListener_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_addListener_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64
# jsig ImageCache__m_waitForLoadNow_0 i64 -> i64
fn ImageCache__m_waitForLoadNow_0 (this)
    returning i64
    let this = (jI this)
    if (jt (ImageCache__uget_firstTime this))
        local l_abToGBUtil : i64 = (ABToGBUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_abCanvas : i64 = (jgetf_abCanvas (deref l_abToGBUtil))
        loop ()
            if (jt (jb ((jt (jb ((jt (jm_isEmpty_0 (ImageCache__uget_loadNowList this))) and (jt (jb ((jt (jnot (jm_isInitialized_0 (deref l_abCanvas)))) or (jt (jb ((jt (jm_isInitialized_0 (deref l_abCanvas))) and (jt (ImageCache__uget_hasAnyLazyAnimationFactories this))))))))))) and (jt (jnot (ImageCache__uget_progressEnded this))))))
                (Thread__s_sleep_1__hI 120:i64)
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ImageCache__uset_firstTime this 0:i64)
        _;
    return 0:i64
# jsig ImageCache__m_loadImageForAnimation_0 i64 -> i64
fn ImageCache__m_loadImageForAnimation_0 (this)
    returning i64
    let this = (jI this)
    local l_lazyImageRotationAnimation : i64 = 0:i64
    if (jt (jm_isEmpty_0 (ImageCache__uget_loadNowList this)))
        (jm_process_0 (ImageCache__uget_endProcessor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isEmpty_0 (ImageCache__uget_loadSoonList this)))
            if (jt (jm_isEmpty_0 (ImageCache__uget_loadAfterList this)))
                if (jt (ImageCache__uget_firstTime this))
                    _;
                else
                    if (jt (jgetf_newCanvas (ImageCache__uget_gameGlobalsFactory this)))
                        _;
                    else
                        (jm_loadNextImage_0 this)
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                return 0:i64
            else
                l_lazyImageRotationAnimation = (jm_get_1__hI (ImageCache__uget_loadAfterList this) 0:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jm_loadImageForLazyAnimation_1__hO__xLazyImageRotationAnimation this (deref l_lazyImageRotationAnimation)))
                    (jm_remove_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadAfterList this) (deref l_lazyImageRotationAnimation))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        else
            l_lazyImageRotationAnimation = (jm_get_1__hI (ImageCache__uget_loadSoonList this) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_loadImageForLazyAnimation_1__hO__xLazyImageRotationAnimation this (deref l_lazyImageRotationAnimation)))
                (jm_remove_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadSoonList this) (deref l_lazyImageRotationAnimation))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        return 0:i64
    l_lazyImageRotationAnimation = (jm_get_1__hI (ImageCache__uget_loadNowList this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_loadImageForLazyAnimation_1__hO__xLazyImageRotationAnimation this (deref l_lazyImageRotationAnimation)))
        (jm_remove_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadNowList this) (deref l_lazyImageRotationAnimation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jgetf_layoutIndex (deref l_lazyImageRotationAnimation)) != 0:i64)))
            local l_list : i64 = (jm_getAssociated_1__hO__xLazyImageRotationAnimation this (deref l_lazyImageRotationAnimation))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_size : i64 = (jm_size_0 (deref l_list))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_size) > 0:i64)))
                (jm_addAllList_1__hO__xBasicArrayList (ImageCache__uget_loadSoonList this) (deref l_list))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_isHTML : i64 = (J2MEUtil__s_isHTML_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jm_isEmpty_0 (ImageCache__uget_loadNowList this))) and (jt (jb ((jt (jnot (deref l_isHTML))) or (jt (ImageCache__uget_firstTime this))))))))
            (jm_endFromInitialLazyLoadingComplete_0 (deref l_progressCanvas))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jirem (ImageCache__uget_totalLoaded this) 10:i64) == 0:i64)))
                (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 1:i64 (ImageCache__uget_LOAD_IMAGE_FOR_ANIMATION this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig ImageCache__m_loadImages_0 i64 -> i64
fn ImageCache__m_loadImages_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadList this)))) or (jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadNowList this)))))))
            (jm_loadImageForAnimations_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_loadNextImage_0 this)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_loadImageForAnimations_0 i64 -> i64
fn ImageCache__m_loadImageForAnimations_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadNowList this))))
            (jm_loadImageForAnimation_0 this)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_loadRemainingAnimations_0 i64 -> i64
fn ImageCache__m_loadRemainingAnimations_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadAfterList this)))) or (jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadNowList this)))))))
            loop ()
                if (jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadNowList this))))
                    (jm_loadImageForAnimation_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            local l_lazyImageRotationAnimation : i64 = 0:i64
            if (jt (jnot (jm_isEmpty_0 (ImageCache__uget_loadAfterList this))))
                l_lazyImageRotationAnimation = (jm_removeAt_1__hI (ImageCache__uget_loadAfterList this) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((deref l_lazyImageRotationAnimation) != 0:i64)))
                (jm_loadImageForLazyAnimation_1__hO__xLazyImageRotationAnimation this (deref l_lazyImageRotationAnimation))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_loadImageForLazyAnimation_1__pO__xLazyImageRotationAnimation i64 i64 -> i64
fn ImageCache__m_loadImageForLazyAnimation_1__pO__xLazyImageRotationAnimation (this p_lazyImageRotationAnimation)
    returning i64
    let this = (jI this)
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    local l_lazyImageRotationAnimation : i64 = p_lazyImageRotationAnimation
    local l_image : i64 = (jm_getImage_0 (jgetf_animationInterfaceFactoryInterface (deref l_lazyImageRotationAnimation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_loadImage_1__hO__xImage this (deref l_image)))
        (jm_setRealAnimation_0 (deref l_lazyImageRotationAnimation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    return 0:i64
# jsig ImageCache__m_loadNextImage_0 i64 -> i64
fn ImageCache__m_loadNextImage_0 (this)
    returning i64
    let this = (jI this)
    local l_image : i64 = 0:i64
    if (jt (jb ((jm_size_0 (ImageCache__uget_loadList this)) == 0:i64)))
        return 0:i64
    l_image = (jm_removeAt_1__hI (ImageCache__uget_loadList this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_loadImage_1__hO__xImage this (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_loadImage_1__pO__xImage i64 i64 -> i64
fn ImageCache__m_loadImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    if (jt (jm_isReady_0 (deref l_image)))
        return 1:i64
    else
        if (jt (jb ((jm_getImage_0 (deref l_image)) != 0:i64)))
            if (jt (jm_setReady_0 (deref l_image)))
                if (jt (jm_isReady_0 (deref l_image)))
                    (ImageCache__uset_totalLoaded this (ji ((ImageCache__uget_totalLoaded this) + 1:i64)))
                    return 1:i64
                _;
            _;
        else
            local l_key : i64 = (jm_getName_0 (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_image2 : i64 = (jm_creatImage_1__hS this (deref l_key))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isReady_0 (deref l_image2)))
                (jm_init_2__hOO__xImage_Image this (deref l_image) (deref l_image2))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 1:i64
            else
                (jm_setImage_1__hU (deref l_image) (jm_getImage_0 (deref l_image2)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig ImageCache__m_init_2__pOO__xImage_Image i64 i64 i64 -> i64
fn ImageCache__m_init_2__pOO__xImage_Image (this p_image p_image2)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_image2 = (jI p_image2)
    local l_image : i64 = p_image
    local l_image2 : i64 = p_image2
    (jm_init_1__hU (deref l_image) (jm_getImage_0 (deref l_image2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_creatImage_1__pS i64 i64 -> i64
fn ImageCache__m_creatImage_1__pS (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (ImageCache__uget_resourceUtil this) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_createImageFromInputStream_1__hO__xInputStream (ImageFactory__s_getInstance_0) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_image) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageCache__m_get_3__pSII i64 i64 i64 i64 -> i64
fn ImageCache__m_get_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_foundIndex : i64 = (jm_getIndexWH_2__hII this (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_getFromAvailable_3__hIII this (deref l_foundIndex) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) == (NullImage__sget_NULL_IMAGE))))
        (ImageCache__uset_volume this (jladd (ImageCache__uget_volume this) (ji ((deref l_width) * (deref l_height)))))
        if (jt (jb ((ImageCache__uget_volume this) > 32000:i64)))
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (ImageCache__uset_volume this 0:i64)
            _;
        l_image = (jm_createImage_3__hSII this (deref l_caller) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((ImageCache__uget_nextIndex this) > (ji ((jr_alen (ImageCache__uget_widths this)) - 1:i64)))))
            if (jt (jb ((deref l_foundIndex) == -1:i64)))
                l_foundIndex = (ImageCache__uget_nextIndex this)
                (jr_aset (ImageCache__uget_widths this) (ImageCache__uget_nextIndex this) (deref l_width))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jr_aset (ImageCache__uget_heights this) (ImageCache__uget_nextIndex this) (deref l_height))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (ImageCache__uset_nextIndex this (ji ((ImageCache__uget_nextIndex this) + 1:i64)))
                _;
            (jm_add_1__hO__xImage (jr_aget (ImageCache__uget_listOfList this) (deref l_foundIndex)) (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_image)
# jsig ImageCache__m_getWithKey_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_getWithKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_image : i64 = (jm_getImage_1__hO__xAny this (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) == (NullImage__sget_NULL_IMAGE))))
        local l_inputStream : i64 = 0:i64
        loop ()
            l_image = (jm_createImageFromInputStream_2__hOO__xAny_InputStream this (deref l_key) (deref l_inputStream))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (ImageCache__uget_logUtil this) (jr_str "Exception: Trying Again After GC") this (jgetf_GET (ImageCache__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "InputStream: ")) (jm_toString_1__hO__xInputStream (StringUtil__s_getInstance_0) (deref l_inputStream)))) this (jgetf_GET (ImageCache__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_gc_0 (ImageCache__uget_tsUtil this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (Memory__s_getInfo_0) this (jgetf_GET (ImageCache__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (Thread__s_sleep_1__hI 100:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_image = (jm_createImageFromInputStream_2__hOO__xAny_InputStream this (deref l_key) (deref l_inputStream))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xAny_Image (ImageCache__uget_hashtable this) (deref l_key) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig ImageCache__m_getIndex_1__pO__xAny i64 i64 -> i64
fn ImageCache__m_getIndex_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_gdResources : i64 = (GDResources__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceStringArray : i64 = (jgetf_resourceStringArray (deref l_gdResources))
    local l_size : i64 = (jr_alen (deref l_resourceStringArray))
    local l_index : i64 = 0:i64
    local jfirst_N99486 : bool = true
    loop ()
        if (not (deref jfirst_N99486))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N99486 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (deref l_resourceStringArray) (deref l_index)) == (deref l_key))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageCache__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "unable to find key: ")) (jm_toString_1__hO__xAny (StringUtil__s_getInstance_0) (deref l_key)))) this (jgetf_RUN (ImageCache__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_createImageFromInputStream_2__pOO__xAny_InputStream i64 i64 i64 -> i64
fn ImageCache__m_createImageFromInputStream_2__pOO__xAny_InputStream (this p_key p_inputStream)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_inputStream = (jI p_inputStream)
    local l_key : i64 = p_key
    local l_inputStream : i64 = p_inputStream
    local l_gdLazyResources : i64 = (GDLazyResources__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceStringArray : i64 = (jgetf_requiredResourcesBeforeLoadingArray (deref l_gdLazyResources))
    local l_size : i64 = (jr_alen (deref l_resourceStringArray))
    local l_index : i64 = 0:i64
    local jfirst_N99958 : bool = true
    loop ()
        if (not (deref jfirst_N99958))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N99958 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((deref l_key) == (jr_aget (deref l_resourceStringArray) (deref l_index)))))
            return (jm_creatImage_1__hO__xString this (deref l_key))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_runTask_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getIndex_1__hO__xAny this (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jr_aget (jgetf_imageResourceWidthArray (deref l_gdLazyResources)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jr_aget (jgetf_imageResourceHeightArray (deref l_gdLazyResources)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_createImageLater_3__hOII__xString_int_int this (deref l_key) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xImage (ImageCache__uget_loadList this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageCache__m_createImageLater_3__pSII i64 i64 i64 i64 -> i64
fn ImageCache__m_createImageLater_3__pSII (this p_key p_width p_height)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_key : i64 = p_key
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return (Image__s_createImageLater_3__hSII (deref l_key) (deref l_width) (deref l_height))
# jsig ImageCache__m_getAssociated_1__pO__xLazyImageRotationAnimation i64 i64 -> i64
fn ImageCache__m_getAssociated_1__pO__xLazyImageRotationAnimation (this p_lazyImageRotationAnimation)
    returning i64
    let this = (jI this)
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    local l_lazyImageRotationAnimation : i64 = p_lazyImageRotationAnimation
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lazyImageRotationAnimation2 : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (ImageCache__uget_loadAfterList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N100852 : bool = true
    loop ()
        if (not (deref jfirst_N100852))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N100852 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_lazyImageRotationAnimation2 = (jm_get_1__hI (ImageCache__uget_loadAfterList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jgetf_instanceId (deref l_lazyImageRotationAnimation2)) == (jgetf_instanceId (deref l_lazyImageRotationAnimation)))))
            (jm_add_1__hO__xLazyImageRotationAnimation (deref l_list) (deref l_lazyImageRotationAnimation2))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N101110 : bool = true
    loop ()
        if (not (deref jfirst_N101110))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N101110 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_remove_1__hU (ImageCache__uget_loadAfterList this) (jm_get_1__hI (deref l_list) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig ImageCache__m_add_1__pO__xLazyImageRotationAnimation i64 i64 -> i64
fn ImageCache__m_add_1__pO__xLazyImageRotationAnimation (this p_lazyImageRotationAnimation)
    returning i64
    let this = (jI this)
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    local l_lazyImageRotationAnimation : i64 = p_lazyImageRotationAnimation
    (jm_add_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadAfterList this) (deref l_lazyImageRotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_insertFirst_1__pO__xLazyImageRotationAnimation i64 i64 -> i64
fn ImageCache__m_insertFirst_1__pO__xLazyImageRotationAnimation (this p_lazyImageRotationAnimation)
    returning i64
    let this = (jI this)
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    local l_lazyImageRotationAnimation : i64 = p_lazyImageRotationAnimation
    if (jt (jm_contains_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadNowList this) (deref l_lazyImageRotationAnimation)))
        _;
    else
        (jm_add_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadNowList this) (deref l_lazyImageRotationAnimation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hO__xLazyImageRotationAnimation (ImageCache__uget_loadAfterList this) (deref l_lazyImageRotationAnimation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_runTask_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_progressEnded_0 i64 -> i64
fn ImageCache__m_progressEnded_0 (this)
    returning i64
    let this = (jI this)
    (ImageCache__uset_progressEnded this 1:i64)
    return 0:i64
# jsig ImageCache__m_runTask_0 i64 -> i64
fn ImageCache__m_runTask_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (ImageCache__uget_processor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCache__m_initProgress_0 i64 -> i64
fn ImageCache__m_initProgress_0 (this)
    returning i64
    let this = (jI this)
    if (jt (ImageCache__uget_firstTime this))
        (ImageCache__uset_firstTime this 0:i64)
        _;
    return 0:i64
# jsig ImageCache__m_isLazy_0 i64 -> i64
fn ImageCache__m_isLazy_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jclass NotHTMLProcessor extends Processor
# jfield NotHTMLProcessor jouter
# jouter NotHTMLProcessor ImageCache
global NotHTMLProcessor__sinit = 0:i64
# jsig NotHTMLProcessor__clinit -> i64
fn NotHTMLProcessor__clinit ()
    returning i64
    if ((deref NotHTMLProcessor__sinit) != 0:i64)
        return 0:i64
    NotHTMLProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig NotHTMLProcessor__initFields i64 -> i64
fn NotHTMLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NotHTMLProcessor__init_1 i64 i64 -> i64
fn NotHTMLProcessor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (NotHTMLProcessor__uset_jouter this p_jouter)
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NotHTMLProcessor__initFields this)
# jsig NotHTMLProcessor__new_1 i64 -> i64
fn NotHTMLProcessor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (NotHTMLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NotHTMLProcessor) (deref jsize_NotHTMLProcessor))
    (NotHTMLProcessor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NotHTMLProcessor__m_process_0 i64 -> i64
fn NotHTMLProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_runTask_0 (NotHTMLProcessor__uget_concurrentImageLoadingProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass NotHTMLEndProcessor extends Processor
# jfield NotHTMLEndProcessor jouter
# jouter NotHTMLEndProcessor ImageCache
global NotHTMLEndProcessor__sinit = 0:i64
# jsig NotHTMLEndProcessor__clinit -> i64
fn NotHTMLEndProcessor__clinit ()
    returning i64
    if ((deref NotHTMLEndProcessor__sinit) != 0:i64)
        return 0:i64
    NotHTMLEndProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig NotHTMLEndProcessor__initFields i64 -> i64
fn NotHTMLEndProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NotHTMLEndProcessor__init_1 i64 i64 -> i64
fn NotHTMLEndProcessor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (NotHTMLEndProcessor__uset_jouter this p_jouter)
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NotHTMLEndProcessor__initFields this)
# jsig NotHTMLEndProcessor__new_1 i64 -> i64
fn NotHTMLEndProcessor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (NotHTMLEndProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NotHTMLEndProcessor) (deref jsize_NotHTMLEndProcessor))
    (NotHTMLEndProcessor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NotHTMLEndProcessor__m_process_0 i64 -> i64
fn NotHTMLEndProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_endIfPaintedSinceStart_0 (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass HTMLEndProcessor extends Processor
# jfield HTMLEndProcessor jouter
# jouter HTMLEndProcessor ImageCache
global HTMLEndProcessor__sinit = 0:i64
# jsig HTMLEndProcessor__clinit -> i64
fn HTMLEndProcessor__clinit ()
    returning i64
    if ((deref HTMLEndProcessor__sinit) != 0:i64)
        return 0:i64
    HTMLEndProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig HTMLEndProcessor__initFields i64 -> i64
fn HTMLEndProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HTMLEndProcessor__init_1 i64 i64 -> i64
fn HTMLEndProcessor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (HTMLEndProcessor__uset_jouter this p_jouter)
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HTMLEndProcessor__initFields this)
# jsig HTMLEndProcessor__new_1 i64 -> i64
fn HTMLEndProcessor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (HTMLEndProcessor__clinit)
    local this : i64 = (jnew (deref jcid_HTMLEndProcessor) (deref jsize_HTMLEndProcessor))
    (HTMLEndProcessor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HTMLEndProcessor__m_process_0 i64 -> i64
fn HTMLEndProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jgetf_currentLayoutRequiredTotal (HTMLEndProcessor__uget_gdResources this))
    if (jt (jb ((deref l_size) == 0:i64)))
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_endIfPaintedSinceStart_0 (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((HTMLEndProcessor__uget_totalLoaded this) > (jidiv (deref l_size) 12:i64))))
            local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_endIfPaintedSinceStart_0 (deref l_progressCanvas))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (HTMLEndProcessor__uset_endProcessor this (NotHTMLEndProcessor__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jclass FirstProcessor extends Processor
# jfield FirstProcessor jouter
# jouter FirstProcessor ImageCache
global FirstProcessor__sinit = 0:i64
# jsig FirstProcessor__clinit -> i64
fn FirstProcessor__clinit ()
    returning i64
    if ((deref FirstProcessor__sinit) != 0:i64)
        return 0:i64
    FirstProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig FirstProcessor__initFields i64 -> i64
fn FirstProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FirstProcessor__init_1 i64 i64 -> i64
fn FirstProcessor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (FirstProcessor__uset_jouter this p_jouter)
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FirstProcessor__initFields this)
# jsig FirstProcessor__new_1 i64 -> i64
fn FirstProcessor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (FirstProcessor__clinit)
    local this : i64 = (jnew (deref jcid_FirstProcessor) (deref jsize_FirstProcessor))
    (FirstProcessor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FirstProcessor__m_process_0 i64 -> i64
fn FirstProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_firstProcess_0 (FirstProcessor__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


# Generated Code Do Not Modify
# jpackage org.allbinary.layer
# jclass LayerManager extends Object
# jfield LayerManager logUtil commonStrings systemWrapper tsUtil layerManagerLogging list anyType
global LayerManager__sinit = 0:i64
# jsig LayerManager__clinit -> i64
fn LayerManager__clinit ()
    returning i64
    if ((deref LayerManager__sinit) != 0:i64)
        return 0:i64
    LayerManager__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerManager__initFields i64 -> i64
fn LayerManager__initFields (this)
    returning i64
    let this = (jI this)
    (LayerManager__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_systemWrapper this (ABSystemWrapper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_anyType this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__init_1 i64 i64 -> i64
fn LayerManager__init_1 (this p_layerManagerLogging)
    returning i64
    let this = (jI this)
    let p_layerManagerLogging = (jI p_layerManagerLogging)
    local l_layerManagerLogging : i64 = p_layerManagerLogging
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__initFields this)
    (jm_putF_3__hSOS (LayerManager__uget_logUtil this) (jgetf_START (LayerManager__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (LayerManager__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__uset_layerManagerLogging this (deref l_layerManagerLogging))
    return 0:i64
# jsig LayerManager__new_1 i64 -> i64
fn LayerManager__new_1 (p_layerManagerLogging)
    returning i64
    let p_layerManagerLogging = (jI p_layerManagerLogging)
    (LayerManager__clinit)
    local this : i64 = (jnew (deref jcid_LayerManager) (deref jsize_LayerManager))
    (LayerManager__init_1 (deref this) p_layerManagerLogging)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManager__m_contains_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManager__m_contains_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return (jm_contains_1__hO__xAllBinaryLayer (LayerManager__uget_list this) (deref l_layerInterface))
# jsig LayerManager__m_update_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManager__m_update_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_had : i64 = (jm_remove_1__hO__xAllBinaryLayer (LayerManager__uget_list this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_had))
        local l_nextLayerInterface : i64 = 0:i64
        local l_size : i64 = (jm_size_0 (LayerManager__uget_list this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71534 : bool = true
        loop ()
            if (not (deref jfirst_N71534))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71534 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_nextLayerInterface = (jm_get_1__hI (LayerManager__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getZP_0 (deref l_layerInterface)) > (jm_getZP_0 (deref l_nextLayerInterface)))))
                (jm_addAt_2__hIO__xint_AllBinaryLayer (LayerManager__uget_list this) (deref l_index) (deref l_layerInterface))
                if ((deref jexc) != 0:i64)
                    break;
                return 0:i64
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xAllBinaryLayer (LayerManager__uget_list this) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LayerManager__m_insert_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManager__m_insert_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_nextLayerInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (LayerManager__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71936 : bool = true
    loop ()
        if (not (deref jfirst_N71936))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71936 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextLayerInterface = (jm_get_1__hI (LayerManager__uget_list this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getZP_0 (deref l_layerInterface)) > (jm_getZP_0 (deref l_nextLayerInterface)))))
            (jm_appendAt_2__hOI__xAllBinaryLayer_int this (deref l_layerInterface) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hO__xAllBinaryLayer this (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__m_append_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManager__m_append_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_append_1__hO__xAllBinaryLayer (LayerManager__uget_layerManagerLogging this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xAllBinaryLayer (LayerManager__uget_list this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__m_appendAt_2__pOI__xAllBinaryLayer_int i64 i64 i64 -> i64
fn LayerManager__m_appendAt_2__pOI__xAllBinaryLayer_int (this p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    (jm_appendAt_2__hOI__xAllBinaryLayer_int (LayerManager__uget_layerManagerLogging this) (deref l_layerInterface) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAt_2__hIO__xint_AllBinaryLayer (LayerManager__uget_list this) (deref l_index) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__m_remove_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManager__m_remove_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_remove_1__hO__xAllBinaryLayer (LayerManager__uget_layerManagerLogging this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jm_remove_1__hO__xAllBinaryLayer (LayerManager__uget_list this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeResult_3__hOOZ (LayerManager__uget_layerManagerLogging this) this (deref l_layerInterface) (deref l_result))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__m_getLayerAt_1__pI i64 i64 -> i64
fn LayerManager__m_getLayerAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (jgetf_objectArray (LayerManager__uget_list this)) (deref l_index))
# jsig LayerManager__m_getSize_0 i64 -> i64
fn LayerManager__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (LayerManager__uget_list this))
# jsig LayerManager__m_cleanup_0 i64 -> i64
fn LayerManager__m_cleanup_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (LayerManager__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (LayerManager__uget_layerManagerLogging this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (LayerManager__uget_tsUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (LayerManager__uget_tsUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManager__m_paint_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn LayerManager__m_paint_3__pOII__xGraphics_int_int (this p_g p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_comp : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (LayerManager__uget_list this))
    local jfirst_N73107 : bool = true
    loop ()
        jfirst_N73107 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_comp = (jr_aget (jgetf_objectArray (LayerManager__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_comp) != 0:i64))) and (jt (jm_isVisible_0 (deref l_comp))))))
            (jm_paint_1__hO__xGraphics (deref l_comp) (deref l_g))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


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
# jpackage org.allbinary.media.graphics.geography.map
# jclass BasicGeographicMapCellPositionFactory extends Object
# jfield BasicGeographicMapCellPositionFactory logUtil geographicMapCellPositionArray geographicMapInterface geographicMapCellPositionFactoryInterface columns rows tiledLayer
global BasicGeographicMapCellPositionFactory__sinit = 0:i64
# jsig BasicGeographicMapCellPositionFactory__clinit -> i64
fn BasicGeographicMapCellPositionFactory__clinit ()
    returning i64
    if ((deref BasicGeographicMapCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMapCellPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicGeographicMapCellPositionFactory__initFields i64 -> i64
fn BasicGeographicMapCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGeographicMapCellPositionFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapCellPositionFactory__init_1 i64 i64 -> i64
fn BasicGeographicMapCellPositionFactory__init_1 (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapCellPositionFactory__initFields this)
    (BasicGeographicMapCellPositionFactory__uset_geographicMapInterface this (deref l_geographicMapInterface))
    (BasicGeographicMapCellPositionFactory__uset_geographicMapCellPositionFactoryInterface this (jm_getGeographicMapCellPositionFactoryInterface_0 (BasicGeographicMapCellPositionFactory__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapCellPositionFactory__uset_tiledLayer this (jm_getAllBinaryTiledLayer_0 (BasicGeographicMapCellPositionFactory__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapCellPositionFactory__uset_columns this (jm_getColumns_0 (BasicGeographicMapCellPositionFactory__uget_tiledLayer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapCellPositionFactory__uset_rows this (jm_getRows_0 (BasicGeographicMapCellPositionFactory__uget_tiledLayer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapCellPositionFactory__uset_geographicMapCellPositionArray this (jr_newArray2 (BasicGeographicMapCellPositionFactory__uget_rows this) (BasicGeographicMapCellPositionFactory__uget_columns this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapCellPositionFactory__new_1 i64 -> i64
fn BasicGeographicMapCellPositionFactory__new_1 (p_geographicMapInterface)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    (BasicGeographicMapCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMapCellPositionFactory) (deref jsize_BasicGeographicMapCellPositionFactory))
    (BasicGeographicMapCellPositionFactory__init_1 (deref this) p_geographicMapInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMapCellPositionFactory__m_init_0 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_tiledLayer : i64 = (BasicGeographicMapCellPositionFactory__uget_tiledLayer this)
    local l_columns : i64 = (jm_getColumns_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rows : i64 = (jm_getRows_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getCellWidth_0 (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getCellHeight_0 (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = 0:i64
    local jfirst_N70566 : bool = true
    loop ()
        if (not (deref jfirst_N70566))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N70566 = false
        if (not (jt (jb ((deref l_column) < (deref l_columns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N70574 : bool = true
        loop ()
            if (not (deref jfirst_N70574))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N70574 = false
            if (not (jt (jb ((deref l_row) < (deref l_rows)))))
                break;
            (jm_createInstance_4__hIIII this (deref l_column) (deref l_row) (deref l_width) (deref l_height))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapCellPositionFactory__m_visit_1__pO__xGeographicMapCellPositionFactoryInitVisitorInterface i64 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_visit_1__pO__xGeographicMapCellPositionFactoryInitVisitorInterface (this p_geographicMapCelPositionFactoryInitVisitorInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapCelPositionFactoryInitVisitorInterface = (jI p_geographicMapCelPositionFactoryInitVisitorInterface)
    local l_geographicMapCelPositionFactoryInitVisitorInterface : i64 = p_geographicMapCelPositionFactoryInitVisitorInterface
    local l_tiledLayer : i64 = (BasicGeographicMapCellPositionFactory__uget_tiledLayer this)
    local l_columns : i64 = (jm_getColumns_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rows : i64 = (jm_getRows_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_cellPosition : i64 = 0:i64
        local l_column : i64 = 0:i64
        local jfirst_N70970 : bool = true
        loop ()
            if (not (deref jfirst_N70970))
                l_column = (ji ((deref l_column) + 1:i64))
                _;
            jfirst_N70970 = false
            if (not (jt (jb ((deref l_column) < (deref l_columns)))))
                break;
            local l_row : i64 = 0:i64
            local jfirst_N70978 : bool = true
            loop ()
                if (not (deref jfirst_N70978))
                    l_row = (ji ((deref l_row) + 1:i64))
                    _;
                jfirst_N70978 = false
                if (not (jt (jb ((deref l_row) < (deref l_rows)))))
                    break;
                l_cellPosition = (jm_getAt_2__hII this (deref l_column) (deref l_row))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_visit_2__hOO__xAllBinaryTiledLayer_GeographicMapCellPosition (deref l_geographicMapCelPositionFactoryInitVisitorInterface) (deref l_tiledLayer) (deref l_cellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (BasicGeographicMapCellPositionFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_BRACKET_OPEN (deref l_commonSeps))) (deref l_rows)) (jgetf_BRACKET_CLOSE (deref l_commonSeps))) (jgetf_BRACKET_OPEN (deref l_commonSeps))) (deref l_columns)) (jgetf_BRACKET_CLOSE (deref l_commonSeps)))) this (jr_str "visit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapCellPositionFactory__m_getAt_2__pII i64 i64 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_getAt_2__pII (this p_i_column p_i_row)
    returning i64
    let this = (jI this)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    return (jr_aget (jr_aget (BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray this) (deref l_i_row)) (deref l_i_column))
# jsig BasicGeographicMapCellPositionFactory__m_getInstance_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_getInstance_1__pO__xGeographicMapCellPosition (this p_anotherMapGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_anotherMapGeographicMapCellPosition = (jI p_anotherMapGeographicMapCellPosition)
    local l_anotherMapGeographicMapCellPosition : i64 = p_anotherMapGeographicMapCellPosition
    return (jm_getAt_2__hII this (jm_getColumn_0 (deref l_anotherMapGeographicMapCellPosition)) (jm_getRow_0 (deref l_anotherMapGeographicMapCellPosition)))
# jsig BasicGeographicMapCellPositionFactory__m_createInstance_4__pIIII i64 i64 i64 i64 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_createInstance_4__pIIII (this p_i_column p_i_row p_width p_height)
    returning i64
    let this = (jI this)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_cellPositionCanBeNull : i64 = (jr_aget (jr_aget (BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray this) (deref l_i_row)) (deref l_i_column))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cellPositionCanBeNull) == 0:i64)))
        l_cellPositionCanBeNull = (jm_getInstance_7__hOIIIIII (BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionFactoryInterface this) (BasicGeographicMapCellPositionFactory__uget_geographicMapInterface this) (deref l_i_column) (deref l_i_row) (BasicGeographicMapCellPositionFactory__uget_columns this) (BasicGeographicMapCellPositionFactory__uget_rows this) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (jr_aget (BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray this) (deref l_i_row)) (deref l_i_column) (deref l_cellPositionCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_cellPositionCanBeNull)
# jsig BasicGeographicMapCellPositionFactory__m_getColumns_0 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_getColumns_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMapCellPositionFactory__uget_columns this)
# jsig BasicGeographicMapCellPositionFactory__m_getRows_0 i64 -> i64
fn BasicGeographicMapCellPositionFactory__m_getRows_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMapCellPositionFactory__uget_rows this)


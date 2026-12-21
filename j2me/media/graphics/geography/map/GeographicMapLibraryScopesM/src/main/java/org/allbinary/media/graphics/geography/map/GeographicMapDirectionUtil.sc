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
# jclass GeographicMapDirectionUtil extends Object
# jfield GeographicMapDirectionUtil MESSAGE ERROR EQUAL
global GeographicMapDirectionUtil__sinit = 0:i64
global GeographicMapDirectionUtil__sv_instance = 0:i64
# jsig GeographicMapDirectionUtil__sget_instance -> i64
fn GeographicMapDirectionUtil__sget_instance ()
    returning i64
    (GeographicMapDirectionUtil__clinit)
    return (deref GeographicMapDirectionUtil__sv_instance)
# jsig GeographicMapDirectionUtil__sset_instance i64 -> i64
fn GeographicMapDirectionUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeographicMapDirectionUtil__clinit)
    GeographicMapDirectionUtil__sv_instance = v
    return v
# jsig GeographicMapDirectionUtil__clinit -> i64
fn GeographicMapDirectionUtil__clinit ()
    returning i64
    if ((deref GeographicMapDirectionUtil__sinit) != 0:i64)
        return 0:i64
    GeographicMapDirectionUtil__sinit = 1:i64
    (Object__clinit)
    GeographicMapDirectionUtil__sv_instance = (GeographicMapDirectionUtil__new_0)
    return 0:i64
# jsig GeographicMapDirectionUtil__initFields i64 -> i64
fn GeographicMapDirectionUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapDirectionUtil__uset_MESSAGE this (jr_str "Cell Position should have been cached!!!"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapDirectionUtil__uset_ERROR this (jr_str "Error: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapDirectionUtil__uset_EQUAL this (jr_str " == "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapDirectionUtil__s_getInstance_0 -> i64
fn GeographicMapDirectionUtil__s_getInstance_0 ()
    returning i64
    (GeographicMapDirectionUtil__clinit)
    return (GeographicMapDirectionUtil__sget_instance)
# jsig GeographicMapDirectionUtil__init_0 i64 -> i64
fn GeographicMapDirectionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapDirectionUtil__initFields this)
    return 0:i64
# jsig GeographicMapDirectionUtil__new_0 -> i64
fn GeographicMapDirectionUtil__new_0 ()
    returning i64
    (GeographicMapDirectionUtil__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapDirectionUtil) (deref jsize_GeographicMapDirectionUtil))
    (GeographicMapDirectionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapDirectionUtil__m_getDirectionFromCellPositionToAdjacentCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn GeographicMapDirectionUtil__m_getDirectionFromCellPositionToAdjacentCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_fromGeographicMapCellPosition = (jI p_fromGeographicMapCellPosition)
    let p_toGeographicMapCellPosition = (jI p_toGeographicMapCellPosition)
    local l_fromGeographicMapCellPosition : i64 = p_fromGeographicMapCellPosition
    local l_toGeographicMapCellPosition : i64 = p_toGeographicMapCellPosition
    local l_fromColumn : i64 = (jm_getColumn_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fromRow : i64 = (jm_getRow_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goColumn : i64 = (jm_getColumn_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goRow : i64 = (jm_getRow_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((deref l_fromColumn) - 1:i64)) == (deref l_goColumn))))
        return (jgetf_LEFT (deref l_directionFactory))
    else
        if (jt (jb ((ji ((deref l_fromColumn) + 1:i64)) == (deref l_goColumn))))
            return (jgetf_RIGHT (deref l_directionFactory))
        else
            if (jt (jb ((ji ((deref l_fromRow) - 1:i64)) == (deref l_goRow))))
                return (jgetf_UP (deref l_directionFactory))
            else
                if (jt (jb ((ji ((deref l_fromRow) + 1:i64)) == (deref l_goRow))))
                    return (jgetf_DOWN (deref l_directionFactory))
                else
                    if (jt (jb ((deref l_fromGeographicMapCellPosition) == (deref l_toGeographicMapCellPosition))))
                        return (jgetf_NO_DIRECTION (deref l_directionFactory))
                    else
                        if (jt (jb ((jt (jb ((deref l_fromRow) == (deref l_goRow)))) and (jt (jb ((deref l_fromColumn) == (deref l_goColumn)))))))
                            (jthrow (Exception__new_1 (GeographicMapDirectionUtil__uget_MESSAGE this)))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return (jgetf_NOT_BORDERED_WITH (deref l_directionFactory))
# jsig GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToAdjacentCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToAdjacentCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_fromGeographicMapCellPosition = (jI p_fromGeographicMapCellPosition)
    let p_toGeographicMapCellPosition = (jI p_toGeographicMapCellPosition)
    local l_fromGeographicMapCellPosition : i64 = p_fromGeographicMapCellPosition
    local l_toGeographicMapCellPosition : i64 = p_toGeographicMapCellPosition
    local l_fromColumn : i64 = (jm_getColumn_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fromRow : i64 = (jm_getRow_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goColumn : i64 = (jm_getColumn_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goRow : i64 = (jm_getRow_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_fromRow) == (deref l_goRow))))
        if (jt (jb ((ji ((deref l_fromColumn) - 1:i64)) == (deref l_goColumn))))
            return (jgetf_LEFT (deref l_directionFactory))
        else
            if (jt (jb ((ji ((deref l_fromColumn) + 1:i64)) == (deref l_goColumn))))
                return (jgetf_RIGHT (deref l_directionFactory))
            _;
        _;
    else
        if (jt (jb ((ji ((deref l_fromRow) - 1:i64)) == (deref l_goRow))))
            if (jt (jb ((deref l_fromColumn) == (deref l_goColumn))))
                return (jgetf_UP (deref l_directionFactory))
            if (jt (jb ((ji ((deref l_fromColumn) - 1:i64)) == (deref l_goColumn))))
                return (jgetf_UP_LEFT (deref l_directionFactory))
            else
                if (jt (jb ((ji ((deref l_fromColumn) + 1:i64)) == (deref l_goColumn))))
                    return (jgetf_UP_RIGHT (deref l_directionFactory))
                _;
            _;
        else
            if (jt (jb ((ji ((deref l_fromRow) + 1:i64)) == (deref l_goRow))))
                if (jt (jb ((deref l_fromColumn) == (deref l_goColumn))))
                    return (jgetf_DOWN (deref l_directionFactory))
                if (jt (jb ((ji ((deref l_fromColumn) - 1:i64)) == (deref l_goColumn))))
                    return (jgetf_DOWN_LEFT (deref l_directionFactory))
                else
                    if (jt (jb ((ji ((deref l_fromColumn) + 1:i64)) == (deref l_goColumn))))
                        return (jgetf_DOWN_RIGHT (deref l_directionFactory))
                    _;
                _;
            else
                if (jt (jb ((deref l_fromGeographicMapCellPosition) == (deref l_toGeographicMapCellPosition))))
                    return (jgetf_NO_DIRECTION (deref l_directionFactory))
                else
                    if (jt (jb ((jt (jb ((deref l_fromRow) == (deref l_goRow)))) and (jt (jb ((deref l_fromColumn) == (deref l_goColumn)))))))
                        (jthrow (Exception__new_1 (GeographicMapDirectionUtil__uget_MESSAGE this)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                _;
            _;
        _;
    return (jgetf_NOT_BORDERED_WITH (deref l_directionFactory))
# jsig GeographicMapDirectionUtil__m_getDirectionFromCellPositionToCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn GeographicMapDirectionUtil__m_getDirectionFromCellPositionToCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_fromGeographicMapCellPosition = (jI p_fromGeographicMapCellPosition)
    let p_toGeographicMapCellPosition = (jI p_toGeographicMapCellPosition)
    local l_fromGeographicMapCellPosition : i64 = p_fromGeographicMapCellPosition
    local l_toGeographicMapCellPosition : i64 = p_toGeographicMapCellPosition
    local l_fromColumn : i64 = (jm_getColumn_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fromRow : i64 = (jm_getRow_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goColumn : i64 = (jm_getColumn_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goRow : i64 = (jm_getRow_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_fromColumn) > (deref l_goColumn))))
        return (jgetf_LEFT (deref l_directionFactory))
    else
        if (jt (jb ((deref l_fromColumn) < (deref l_goColumn))))
            return (jgetf_RIGHT (deref l_directionFactory))
        else
            if (jt (jb ((deref l_fromRow) > (deref l_goRow))))
                return (jgetf_UP (deref l_directionFactory))
            else
                if (jt (jb ((deref l_fromRow) < (deref l_goRow))))
                    return (jgetf_DOWN (deref l_directionFactory))
                _;
            _;
        _;
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition (deref l_fromGeographicMapCellPosition))) (jr_str " == ")) (CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition (deref l_toGeographicMapCellPosition))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jr_str "Error: ")) (deref l_string)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_fromGeographicMapCellPosition = (jI p_fromGeographicMapCellPosition)
    let p_toGeographicMapCellPosition = (jI p_toGeographicMapCellPosition)
    local l_fromGeographicMapCellPosition : i64 = p_fromGeographicMapCellPosition
    local l_toGeographicMapCellPosition : i64 = p_toGeographicMapCellPosition
    local l_fromColumn : i64 = (jm_getColumn_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fromRow : i64 = (jm_getRow_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goColumn : i64 = (jm_getColumn_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goRow : i64 = (jm_getRow_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_fromGeographicMapCellPosition) == (deref l_toGeographicMapCellPosition))))
        return (jgetf_NO_DIRECTION (deref l_directionFactory))
    else
        if (jt (jb ((deref l_fromRow) == (deref l_goRow))))
            if (jt (jb ((deref l_fromColumn) > (deref l_goColumn))))
                return (jgetf_LEFT (deref l_directionFactory))
            else
                if (jt (jb ((deref l_fromColumn) < (deref l_goColumn))))
                    return (jgetf_RIGHT (deref l_directionFactory))
                _;
            _;
        else
            if (jt (jb ((deref l_fromRow) > (deref l_goRow))))
                if (jt (jb ((deref l_fromColumn) > (deref l_goColumn))))
                    return (jgetf_UP_LEFT (deref l_directionFactory))
                else
                    if (jt (jb ((deref l_fromColumn) < (deref l_goColumn))))
                        return (jgetf_UP_RIGHT (deref l_directionFactory))
                    else
                        if (jt (jb ((deref l_fromColumn) == (deref l_goColumn))))
                            return (jgetf_UP (deref l_directionFactory))
                        _;
                    _;
                _;
            else
                if (jt (jb ((deref l_fromRow) < (deref l_goRow))))
                    if (jt (jb ((deref l_fromColumn) > (deref l_goColumn))))
                        return (jgetf_DOWN_LEFT (deref l_directionFactory))
                    else
                        if (jt (jb ((deref l_fromColumn) < (deref l_goColumn))))
                            return (jgetf_DOWN_RIGHT (deref l_directionFactory))
                        else
                            if (jt (jb ((deref l_fromColumn) == (deref l_goColumn))))
                                return (jgetf_DOWN (deref l_directionFactory))
                            _;
                        _;
                    _;
                _;
            _;
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GeographicMapDirectionUtil__uget_ERROR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition (deref l_fromGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GeographicMapDirectionUtil__uget_EQUAL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition (deref l_toGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


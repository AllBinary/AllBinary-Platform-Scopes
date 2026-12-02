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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonLocationHelper extends Object
# jfield TouchButtonLocationHelper totalColumns totalRows columnsRemainder rowsRemainder columnsRemainderHalf rowsRemainderHalf
global TouchButtonLocationHelper__sinit = 0:i64
# jsig TouchButtonLocationHelper__clinit -> i64
fn TouchButtonLocationHelper__clinit ()
    returning i64
    if ((deref TouchButtonLocationHelper__sinit) != 0:i64)
        return 0:i64
    TouchButtonLocationHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchButtonLocationHelper__initFields i64 -> i64
fn TouchButtonLocationHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonLocationHelper__init_0 i64 -> i64
fn TouchButtonLocationHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__initFields this)
    local l_buttonSize : i64 = (jgetf_STANDARD_BUTTON_SIZE (CommonButtons__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__uset_totalColumns this (Math__s_roundFloat_1 (jd2f (jd ((jf (jd2f (jl2d (jm_getLastWidth_0 (deref l_displayInfo))))) / (jf (jd2f (jl2d (deref l_buttonSize)))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__uset_totalRows this (Math__s_roundFloat_1 (jd2f (jd ((jf (jd2f (jl2d (jm_getLastHeight_0 (deref l_displayInfo))))) / (jf (jd2f (jl2d (deref l_buttonSize)))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__uset_columnsRemainder this (jirem (jm_getLastWidth_0 (deref l_displayInfo)) (deref l_buttonSize)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__uset_columnsRemainderHalf this (jishr (TouchButtonLocationHelper__uget_columnsRemainder this) 1:i64))
    (TouchButtonLocationHelper__uset_rowsRemainder this (jirem (jm_getLastHeight_0 (deref l_displayInfo)) (deref l_buttonSize)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonLocationHelper__uset_rowsRemainderHalf this (jishr (TouchButtonLocationHelper__uget_rowsRemainder this) 1:i64))
    return 0:i64
# jsig TouchButtonLocationHelper__new_0 -> i64
fn TouchButtonLocationHelper__new_0 ()
    returning i64
    (TouchButtonLocationHelper__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonLocationHelper) (deref jsize_TouchButtonLocationHelper))
    (TouchButtonLocationHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonLocationHelper__m_getTotalColumns_0 i64 -> i64
fn TouchButtonLocationHelper__m_getTotalColumns_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_totalColumns this)
# jsig TouchButtonLocationHelper__m_getTotalRows_0 i64 -> i64
fn TouchButtonLocationHelper__m_getTotalRows_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_totalRows this)
# jsig TouchButtonLocationHelper__m_getColumnsRemainder_0 i64 -> i64
fn TouchButtonLocationHelper__m_getColumnsRemainder_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_columnsRemainder this)
# jsig TouchButtonLocationHelper__m_getRowsRemainder_0 i64 -> i64
fn TouchButtonLocationHelper__m_getRowsRemainder_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_rowsRemainder this)
# jsig TouchButtonLocationHelper__m_getColumnsRemainderHalf_0 i64 -> i64
fn TouchButtonLocationHelper__m_getColumnsRemainderHalf_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_columnsRemainderHalf this)
# jsig TouchButtonLocationHelper__m_getRowsRemainderHalf_0 i64 -> i64
fn TouchButtonLocationHelper__m_getRowsRemainderHalf_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonLocationHelper__uget_rowsRemainderHalf this)
# jsig TouchButtonLocationHelper__m_toString_0 i64 -> i64
fn TouchButtonLocationHelper__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "totalColumns: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_totalColumns this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " totalRows: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_totalRows this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " columnsRemainder: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_columnsRemainder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " rowsRemainder: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_rowsRemainder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " columnsRemainderHalf: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_columnsRemainderHalf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " rowsRemainderHalf: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (TouchButtonLocationHelper__uget_rowsRemainderHalf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))


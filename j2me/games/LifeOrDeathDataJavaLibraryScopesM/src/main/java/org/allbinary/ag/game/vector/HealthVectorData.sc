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
# jpackage org.allbinary.ag.game.vector
# jclass HealthVectorData extends Object
global HealthVectorData__sinit = 0:i64
global HealthVectorData__sv_points = 0:i64
# jsig HealthVectorData__sget_points -> i64
fn HealthVectorData__sget_points ()
    returning i64
    (HealthVectorData__clinit)
    return (deref HealthVectorData__sv_points)
# jsig HealthVectorData__sset_points i64 -> i64
fn HealthVectorData__sset_points (v)
    returning i64
    let v = (jI v)
    (HealthVectorData__clinit)
    HealthVectorData__sv_points = v
    return v
# jsig HealthVectorData__clinit -> i64
fn HealthVectorData__clinit ()
    returning i64
    if ((deref HealthVectorData__sinit) != 0:i64)
        return 0:i64
    HealthVectorData__sinit = 1:i64
    (Object__clinit)
    HealthVectorData__sv_points = (do (let ja23 = (jr_newArray 1:i64)) (jr_aput ja23 0:i64 (do (let ja22 = (jr_newArray 21:i64)) (jr_aput ja22 0:i64 (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 2:i64) (jr_aput ja1 1:i64 1:i64) ja1)) (jr_aput ja22 1:i64 (do (let ja2 = (jr_newArray 2:i64)) (jr_aput ja2 0:i64 3:i64) (jr_aput ja2 1:i64 2:i64) ja2)) (jr_aput ja22 2:i64 (do (let ja3 = (jr_newArray 2:i64)) (jr_aput ja3 0:i64 3:i64) (jr_aput ja3 1:i64 2:i64) ja3)) (jr_aput ja22 3:i64 (do (let ja4 = (jr_newArray 2:i64)) (jr_aput ja4 0:i64 4:i64) (jr_aput ja4 1:i64 1:i64) ja4)) (jr_aput ja22 4:i64 (do (let ja5 = (jr_newArray 2:i64)) (jr_aput ja5 0:i64 4:i64) (jr_aput ja5 1:i64 1:i64) ja5)) (jr_aput ja22 5:i64 (do (let ja6 = (jr_newArray 2:i64)) (jr_aput ja6 0:i64 5:i64) (jr_aput ja6 1:i64 1:i64) ja6)) (jr_aput ja22 6:i64 (do (let ja7 = (jr_newArray 2:i64)) (jr_aput ja7 0:i64 5:i64) (jr_aput ja7 1:i64 1:i64) ja7)) (jr_aput ja22 7:i64 (do (let ja8 = (jr_newArray 2:i64)) (jr_aput ja8 0:i64 6:i64) (jr_aput ja8 1:i64 2:i64) ja8)) (jr_aput ja22 8:i64 (do (let ja9 = (jr_newArray 2:i64)) (jr_aput ja9 0:i64 6:i64) (jr_aput ja9 1:i64 2:i64) ja9)) (jr_aput ja22 9:i64 (do (let ja10 = (jr_newArray 2:i64)) (jr_aput ja10 0:i64 6:i64) (jr_aput ja10 1:i64 3:i64) ja10)) (jr_aput ja22 10:i64 (do (let ja11 = (jr_newArray 2:i64)) (jr_aput ja11 0:i64 6:i64) (jr_aput ja11 1:i64 3:i64) ja11)) (jr_aput ja22 11:i64 (do (let ja12 = (jr_newArray 2:i64)) (jr_aput ja12 0:i64 3:i64) (jr_aput ja12 1:i64 6:i64) ja12)) (jr_aput ja22 12:i64 (do (let ja13 = (jr_newArray 2:i64)) (jr_aput ja13 0:i64 3:i64) (jr_aput ja13 1:i64 6:i64) ja13)) (jr_aput ja22 13:i64 (do (let ja14 = (jr_newArray 2:i64)) (jr_aput ja14 0:i64 0:i64) (jr_aput ja14 1:i64 3:i64) ja14)) (jr_aput ja22 14:i64 (do (let ja15 = (jr_newArray 2:i64)) (jr_aput ja15 0:i64 0:i64) (jr_aput ja15 1:i64 3:i64) ja15)) (jr_aput ja22 15:i64 (do (let ja16 = (jr_newArray 2:i64)) (jr_aput ja16 0:i64 0:i64) (jr_aput ja16 1:i64 2:i64) ja16)) (jr_aput ja22 16:i64 (do (let ja17 = (jr_newArray 2:i64)) (jr_aput ja17 0:i64 0:i64) (jr_aput ja17 1:i64 2:i64) ja17)) (jr_aput ja22 17:i64 (do (let ja18 = (jr_newArray 2:i64)) (jr_aput ja18 0:i64 1:i64) (jr_aput ja18 1:i64 1:i64) ja18)) (jr_aput ja22 18:i64 (do (let ja19 = (jr_newArray 2:i64)) (jr_aput ja19 0:i64 1:i64) (jr_aput ja19 1:i64 1:i64) ja19)) (jr_aput ja22 19:i64 (do (let ja20 = (jr_newArray 2:i64)) (jr_aput ja20 0:i64 2:i64) (jr_aput ja20 1:i64 1:i64) ja20)) (jr_aput ja22 20:i64 (do (let ja21 = (jr_newArray 2:i64)) (jr_aput ja21 0:i64 1000:i64) (jr_aput ja21 1:i64 1000:i64) ja21)) ja22)) ja23)
    return 0:i64
# jsig HealthVectorData__initFields i64 -> i64
fn HealthVectorData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthVectorData__init_0 i64 -> i64
fn HealthVectorData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HealthVectorData__initFields this)
# jsig HealthVectorData__new_0 -> i64
fn HealthVectorData__new_0 ()
    returning i64
    (HealthVectorData__clinit)
    local this : i64 = (jnew (deref jcid_HealthVectorData) (deref jsize_HealthVectorData))
    (HealthVectorData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)


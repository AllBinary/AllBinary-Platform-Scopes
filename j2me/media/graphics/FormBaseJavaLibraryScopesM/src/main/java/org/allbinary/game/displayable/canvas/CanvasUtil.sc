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
# jpackage org.allbinary.game.displayable.canvas
# jclass CanvasUtil extends Object
global CanvasUtil__sinit = 0:i64
# jsig CanvasUtil__clinit -> i64
fn CanvasUtil__clinit ()
    returning i64
    if ((deref CanvasUtil__sinit) != 0:i64)
        return 0:i64
    CanvasUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CanvasUtil__initFields i64 -> i64
fn CanvasUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasUtil__init_0 i64 -> i64
fn CanvasUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasUtil__initFields this)
    return 0:i64
# jsig CanvasUtil__new_0 -> i64
fn CanvasUtil__new_0 ()
    returning i64
    (CanvasUtil__clinit)
    local this : i64 = (jnew (deref jcid_CanvasUtil) (deref jsize_CanvasUtil))
    (CanvasUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasUtil__s_getKeyName_1__pI i64 -> i64
fn CanvasUtil__s_getKeyName_1__pI (p_key)
    returning i64
    let p_key = (jI p_key)
    (CanvasUtil__clinit)
    local l_key : i64 = p_key
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_key) == (Canvas__sget_UP))))
        return (jgetf_UP (deref l_commonPhoneStrings))
    else
        if (jt (jb ((deref l_key) == (Canvas__sget_DOWN))))
            return (jgetf_DOWN (deref l_commonPhoneStrings))
        else
            if (jt (jb ((deref l_key) == (Canvas__sget_RIGHT))))
                return (jgetf_RIGHT (deref l_commonPhoneStrings))
            else
                if (jt (jb ((deref l_key) == (Canvas__sget_LEFT))))
                    return (jgetf_LEFT (deref l_commonPhoneStrings))
                else
                    if (jt (jb ((deref l_key) == (Canvas__sget_FIRE))))
                        return (jgetf_FIRE (deref l_commonPhoneStrings))
                    _;
                _;
            _;
        _;
    return (jr_str "UNKNOWN KEY")


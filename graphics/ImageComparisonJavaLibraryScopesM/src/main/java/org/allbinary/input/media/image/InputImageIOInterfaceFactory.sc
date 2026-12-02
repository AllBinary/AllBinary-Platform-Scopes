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
# jpackage org.allbinary.input.media.image
# jclass InputImageIOInterfaceFactory extends Object
global InputImageIOInterfaceFactory__sinit = 0:i64
# jsig InputImageIOInterfaceFactory__clinit -> i64
fn InputImageIOInterfaceFactory__clinit ()
    returning i64
    if ((deref InputImageIOInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    InputImageIOInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputImageIOInterfaceFactory__initFields i64 -> i64
fn InputImageIOInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputImageIOInterfaceFactory__init_0 i64 -> i64
fn InputImageIOInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputImageIOInterfaceFactory__initFields this)
    return 0:i64
# jsig InputImageIOInterfaceFactory__new_0 -> i64
fn InputImageIOInterfaceFactory__new_0 ()
    returning i64
    (InputImageIOInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputImageIOInterfaceFactory) (deref jsize_InputImageIOInterfaceFactory))
    (InputImageIOInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputImageIOInterfaceFactory__s_getInstance_1__pO i64 -> i64
fn InputImageIOInterfaceFactory__s_getInstance_1__pO (p_imageType)
    returning i64
    let p_imageType = (jI p_imageType)
    (InputImageIOInterfaceFactory__clinit)
    local l_imageType : i64 = p_imageType
    if (jt (jb ((deref l_imageType) == (InputImageType__sget_CAPTURE))))
        return (CapturedImageInputOutput__new_0)
    else
        if (jt (jb ((deref l_imageType) == (InputImageType__sget_COMPARISON))))
            return (ComparisonImageInputOutput__new_0)
        else
            if (jt (jb ((deref l_imageType) == (InputImageType__sget_MOTION))))
                return (MotionRectanglesImageInputOutput__new_0)
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "No ImageIOInterface for: ") (jm_toString_0 (deref l_imageType)))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64


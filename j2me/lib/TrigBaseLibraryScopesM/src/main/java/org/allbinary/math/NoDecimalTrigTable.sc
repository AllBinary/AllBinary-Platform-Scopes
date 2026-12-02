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
# jpackage org.allbinary.math
# jclass NoDecimalTrigTable extends Object
# jfield NoDecimalTrigTable mathUtil noDecimalSin noDecimalCos noDecimalTan SCALE
global NoDecimalTrigTable__sinit = 0:i64
global NoDecimalTrigTable__sv_instance = 0:i64
# jsig NoDecimalTrigTable__sget_instance -> i64
fn NoDecimalTrigTable__sget_instance ()
    returning i64
    (NoDecimalTrigTable__clinit)
    return (deref NoDecimalTrigTable__sv_instance)
# jsig NoDecimalTrigTable__sset_instance i64 -> i64
fn NoDecimalTrigTable__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoDecimalTrigTable__clinit)
    NoDecimalTrigTable__sv_instance = v
    return v
# jsig NoDecimalTrigTable__clinit -> i64
fn NoDecimalTrigTable__clinit ()
    returning i64
    if ((deref NoDecimalTrigTable__sinit) != 0:i64)
        return 0:i64
    NoDecimalTrigTable__sinit = 1:i64
    (Object__clinit)
    NoDecimalTrigTable__sv_instance = (NoDecimalTrigTable__new_0)
    return 0:i64
# jsig NoDecimalTrigTable__initFields i64 -> i64
fn NoDecimalTrigTable__initFields (this)
    returning i64
    let this = (jI this)
    (NoDecimalTrigTable__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoDecimalTrigTable__uset_SCALE this 10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoDecimalTrigTable__s_getInstance_0 -> i64
fn NoDecimalTrigTable__s_getInstance_0 ()
    returning i64
    (NoDecimalTrigTable__clinit)
    return (NoDecimalTrigTable__sget_instance)
# jsig NoDecimalTrigTable__init_0 i64 -> i64
fn NoDecimalTrigTable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoDecimalTrigTable__initFields this)
    local l_TOTAL_ANGLE : i64 = (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_MAX_VALUE : i64 = (Integer__sget_MAX_VALUE)
    (NoDecimalTrigTable__uset_noDecimalSin this (jr_newArray (deref l_TOTAL_ANGLE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoDecimalTrigTable__uset_noDecimalCos this (jr_newArray (deref l_TOTAL_ANGLE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoDecimalTrigTable__uset_noDecimalTan this (jr_newArray (ji ((deref l_TOTAL_ANGLE) + 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 1:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 2:i64 348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 3:i64 523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 4:i64 697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 5:i64 871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 6:i64 1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 7:i64 1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 8:i64 1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 9:i64 1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 10:i64 1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 11:i64 1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 12:i64 2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 13:i64 2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 14:i64 2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 15:i64 2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 16:i64 2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 17:i64 2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 18:i64 3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 19:i64 3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 20:i64 3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 21:i64 3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 22:i64 3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 23:i64 3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 24:i64 4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 25:i64 4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 26:i64 4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 27:i64 4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 28:i64 4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 29:i64 4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 30:i64 4999:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 31:i64 5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 32:i64 5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 33:i64 5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 34:i64 5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 35:i64 5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 36:i64 5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 37:i64 6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 38:i64 6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 39:i64 6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 40:i64 6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 41:i64 6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 42:i64 6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 43:i64 6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 44:i64 6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 45:i64 7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 46:i64 7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 47:i64 7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 48:i64 7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 49:i64 7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 50:i64 7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 51:i64 7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 52:i64 7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 53:i64 7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 54:i64 8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 55:i64 8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 56:i64 8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 57:i64 8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 58:i64 8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 59:i64 8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 60:i64 8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 61:i64 8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 62:i64 8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 63:i64 8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 64:i64 8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 65:i64 9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 66:i64 9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 67:i64 9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 68:i64 9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 69:i64 9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 70:i64 9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 71:i64 9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 72:i64 9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 73:i64 9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 74:i64 9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 75:i64 9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 76:i64 9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 77:i64 9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 78:i64 9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 79:i64 9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 80:i64 9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 81:i64 9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 82:i64 9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 83:i64 9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 84:i64 9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 85:i64 9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 86:i64 9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 87:i64 9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 88:i64 9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 89:i64 9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 90:i64 10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 91:i64 9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 92:i64 9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 93:i64 9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 94:i64 9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 95:i64 9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 96:i64 9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 97:i64 9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 98:i64 9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 99:i64 9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 100:i64 9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 101:i64 9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 102:i64 9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 103:i64 9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 104:i64 9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 105:i64 9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 106:i64 9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 107:i64 9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 108:i64 9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 109:i64 9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 110:i64 9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 111:i64 9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 112:i64 9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 113:i64 9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 114:i64 9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 115:i64 9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 116:i64 8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 117:i64 8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 118:i64 8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 119:i64 8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 120:i64 8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 121:i64 8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 122:i64 8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 123:i64 8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 124:i64 8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 125:i64 8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 126:i64 8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 127:i64 7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 128:i64 7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 129:i64 7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 130:i64 7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 131:i64 7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 132:i64 7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 133:i64 7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 134:i64 7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 135:i64 7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 136:i64 6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 137:i64 6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 138:i64 6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 139:i64 6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 140:i64 6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 141:i64 6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 142:i64 6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 143:i64 6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 144:i64 5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 145:i64 5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 146:i64 5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 147:i64 5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 148:i64 5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 149:i64 5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 150:i64 4999:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 151:i64 4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 152:i64 4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 153:i64 4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 154:i64 4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 155:i64 4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 156:i64 4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 157:i64 3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 158:i64 3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 159:i64 3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 160:i64 3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 161:i64 3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 162:i64 3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 163:i64 2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 164:i64 2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 165:i64 2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 166:i64 2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 167:i64 2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 168:i64 2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 169:i64 1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 170:i64 1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 171:i64 1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 172:i64 1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 173:i64 1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 174:i64 1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 175:i64 871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 176:i64 697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 177:i64 523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 178:i64 348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 179:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 180:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 181:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 182:i64 -348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 183:i64 -523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 184:i64 -697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 185:i64 -871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 186:i64 -1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 187:i64 -1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 188:i64 -1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 189:i64 -1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 190:i64 -1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 191:i64 -1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 192:i64 -2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 193:i64 -2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 194:i64 -2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 195:i64 -2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 196:i64 -2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 197:i64 -2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 198:i64 -3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 199:i64 -3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 200:i64 -3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 201:i64 -3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 202:i64 -3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 203:i64 -3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 204:i64 -4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 205:i64 -4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 206:i64 -4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 207:i64 -4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 208:i64 -4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 209:i64 -4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 210:i64 -5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 211:i64 -5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 212:i64 -5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 213:i64 -5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 214:i64 -5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 215:i64 -5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 216:i64 -5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 217:i64 -6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 218:i64 -6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 219:i64 -6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 220:i64 -6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 221:i64 -6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 222:i64 -6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 223:i64 -6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 224:i64 -6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 225:i64 -7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 226:i64 -7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 227:i64 -7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 228:i64 -7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 229:i64 -7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 230:i64 -7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 231:i64 -7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 232:i64 -7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 233:i64 -7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 234:i64 -8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 235:i64 -8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 236:i64 -8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 237:i64 -8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 238:i64 -8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 239:i64 -8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 240:i64 -8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 241:i64 -8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 242:i64 -8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 243:i64 -8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 244:i64 -8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 245:i64 -9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 246:i64 -9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 247:i64 -9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 248:i64 -9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 249:i64 -9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 250:i64 -9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 251:i64 -9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 252:i64 -9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 253:i64 -9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 254:i64 -9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 255:i64 -9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 256:i64 -9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 257:i64 -9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 258:i64 -9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 259:i64 -9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 260:i64 -9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 261:i64 -9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 262:i64 -9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 263:i64 -9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 264:i64 -9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 265:i64 -9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 266:i64 -9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 267:i64 -9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 268:i64 -9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 269:i64 -9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 270:i64 -10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 271:i64 -9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 272:i64 -9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 273:i64 -9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 274:i64 -9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 275:i64 -9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 276:i64 -9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 277:i64 -9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 278:i64 -9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 279:i64 -9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 280:i64 -9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 281:i64 -9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 282:i64 -9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 283:i64 -9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 284:i64 -9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 285:i64 -9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 286:i64 -9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 287:i64 -9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 288:i64 -9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 289:i64 -9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 290:i64 -9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 291:i64 -9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 292:i64 -9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 293:i64 -9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 294:i64 -9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 295:i64 -9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 296:i64 -8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 297:i64 -8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 298:i64 -8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 299:i64 -8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 300:i64 -8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 301:i64 -8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 302:i64 -8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 303:i64 -8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 304:i64 -8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 305:i64 -8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 306:i64 -8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 307:i64 -7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 308:i64 -7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 309:i64 -7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 310:i64 -7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 311:i64 -7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 312:i64 -7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 313:i64 -7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 314:i64 -7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 315:i64 -7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 316:i64 -6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 317:i64 -6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 318:i64 -6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 319:i64 -6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 320:i64 -6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 321:i64 -6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 322:i64 -6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 323:i64 -6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 324:i64 -5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 325:i64 -5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 326:i64 -5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 327:i64 -5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 328:i64 -5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 329:i64 -5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 330:i64 -5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 331:i64 -4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 332:i64 -4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 333:i64 -4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 334:i64 -4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 335:i64 -4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 336:i64 -4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 337:i64 -3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 338:i64 -3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 339:i64 -3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 340:i64 -3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 341:i64 -3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 342:i64 -3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 343:i64 -2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 344:i64 -2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 345:i64 -2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 346:i64 -2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 347:i64 -2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 348:i64 -2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 349:i64 -1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 350:i64 -1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 351:i64 -1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 352:i64 -1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 353:i64 -1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 354:i64 -1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 355:i64 -871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 356:i64 -697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 357:i64 -523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 358:i64 -348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalSin this) 359:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 0:i64 10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 1:i64 9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 2:i64 9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 3:i64 9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 4:i64 9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 5:i64 9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 6:i64 9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 7:i64 9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 8:i64 9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 9:i64 9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 10:i64 9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 11:i64 9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 12:i64 9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 13:i64 9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 14:i64 9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 15:i64 9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 16:i64 9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 17:i64 9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 18:i64 9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 19:i64 9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 20:i64 9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 21:i64 9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 22:i64 9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 23:i64 9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 24:i64 9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 25:i64 9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 26:i64 8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 27:i64 8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 28:i64 8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 29:i64 8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 30:i64 8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 31:i64 8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 32:i64 8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 33:i64 8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 34:i64 8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 35:i64 8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 36:i64 8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 37:i64 7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 38:i64 7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 39:i64 7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 40:i64 7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 41:i64 7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 42:i64 7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 43:i64 7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 44:i64 7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 45:i64 7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 46:i64 6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 47:i64 6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 48:i64 6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 49:i64 6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 50:i64 6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 51:i64 6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 52:i64 6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 53:i64 6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 54:i64 5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 55:i64 5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 56:i64 5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 57:i64 5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 58:i64 5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 59:i64 5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 60:i64 5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 61:i64 4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 62:i64 4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 63:i64 4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 64:i64 4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 65:i64 4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 66:i64 4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 67:i64 3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 68:i64 3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 69:i64 3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 70:i64 3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 71:i64 3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 72:i64 3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 73:i64 2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 74:i64 2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 75:i64 2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 76:i64 2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 77:i64 2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 78:i64 2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 79:i64 1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 80:i64 1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 81:i64 1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 82:i64 1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 83:i64 1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 84:i64 1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 85:i64 871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 86:i64 697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 87:i64 523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 88:i64 348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 89:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 90:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 91:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 92:i64 -348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 93:i64 -523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 94:i64 -697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 95:i64 -871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 96:i64 -1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 97:i64 -1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 98:i64 -1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 99:i64 -1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 100:i64 -1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 101:i64 -1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 102:i64 -2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 103:i64 -2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 104:i64 -2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 105:i64 -2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 106:i64 -2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 107:i64 -2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 108:i64 -3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 109:i64 -3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 110:i64 -3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 111:i64 -3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 112:i64 -3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 113:i64 -3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 114:i64 -4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 115:i64 -4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 116:i64 -4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 117:i64 -4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 118:i64 -4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 119:i64 -4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 120:i64 -4999:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 121:i64 -5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 122:i64 -5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 123:i64 -5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 124:i64 -5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 125:i64 -5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 126:i64 -5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 127:i64 -6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 128:i64 -6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 129:i64 -6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 130:i64 -6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 131:i64 -6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 132:i64 -6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 133:i64 -6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 134:i64 -6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 135:i64 -7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 136:i64 -7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 137:i64 -7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 138:i64 -7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 139:i64 -7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 140:i64 -7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 141:i64 -7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 142:i64 -7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 143:i64 -7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 144:i64 -8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 145:i64 -8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 146:i64 -8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 147:i64 -8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 148:i64 -8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 149:i64 -8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 150:i64 -8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 151:i64 -8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 152:i64 -8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 153:i64 -8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 154:i64 -8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 155:i64 -9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 156:i64 -9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 157:i64 -9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 158:i64 -9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 159:i64 -9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 160:i64 -9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 161:i64 -9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 162:i64 -9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 163:i64 -9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 164:i64 -9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 165:i64 -9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 166:i64 -9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 167:i64 -9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 168:i64 -9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 169:i64 -9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 170:i64 -9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 171:i64 -9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 172:i64 -9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 173:i64 -9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 174:i64 -9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 175:i64 -9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 176:i64 -9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 177:i64 -9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 178:i64 -9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 179:i64 -9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 180:i64 -10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 181:i64 -9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 182:i64 -9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 183:i64 -9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 184:i64 -9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 185:i64 -9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 186:i64 -9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 187:i64 -9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 188:i64 -9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 189:i64 -9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 190:i64 -9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 191:i64 -9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 192:i64 -9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 193:i64 -9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 194:i64 -9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 195:i64 -9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 196:i64 -9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 197:i64 -9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 198:i64 -9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 199:i64 -9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 200:i64 -9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 201:i64 -9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 202:i64 -9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 203:i64 -9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 204:i64 -9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 205:i64 -9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 206:i64 -8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 207:i64 -8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 208:i64 -8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 209:i64 -8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 210:i64 -8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 211:i64 -8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 212:i64 -8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 213:i64 -8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 214:i64 -8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 215:i64 -8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 216:i64 -8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 217:i64 -7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 218:i64 -7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 219:i64 -7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 220:i64 -7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 221:i64 -7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 222:i64 -7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 223:i64 -7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 224:i64 -7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 225:i64 -7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 226:i64 -6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 227:i64 -6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 228:i64 -6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 229:i64 -6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 230:i64 -6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 231:i64 -6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 232:i64 -6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 233:i64 -6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 234:i64 -5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 235:i64 -5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 236:i64 -5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 237:i64 -5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 238:i64 -5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 239:i64 -5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 240:i64 -5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 241:i64 -4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 242:i64 -4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 243:i64 -4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 244:i64 -4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 245:i64 -4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 246:i64 -4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 247:i64 -3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 248:i64 -3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 249:i64 -3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 250:i64 -3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 251:i64 -3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 252:i64 -3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 253:i64 -2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 254:i64 -2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 255:i64 -2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 256:i64 -2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 257:i64 -2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 258:i64 -2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 259:i64 -1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 260:i64 -1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 261:i64 -1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 262:i64 -1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 263:i64 -1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 264:i64 -1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 265:i64 -871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 266:i64 -697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 267:i64 -523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 268:i64 -348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 269:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 270:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 271:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 272:i64 348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 273:i64 523:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 274:i64 697:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 275:i64 871:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 276:i64 1045:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 277:i64 1218:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 278:i64 1391:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 279:i64 1564:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 280:i64 1736:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 281:i64 1908:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 282:i64 2079:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 283:i64 2249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 284:i64 2419:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 285:i64 2588:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 286:i64 2756:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 287:i64 2923:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 288:i64 3090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 289:i64 3255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 290:i64 3420:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 291:i64 3583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 292:i64 3746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 293:i64 3907:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 294:i64 4067:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 295:i64 4226:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 296:i64 4383:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 297:i64 4539:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 298:i64 4694:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 299:i64 4848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 300:i64 5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 301:i64 5150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 302:i64 5299:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 303:i64 5446:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 304:i64 5591:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 305:i64 5735:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 306:i64 5877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 307:i64 6018:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 308:i64 6156:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 309:i64 6293:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 310:i64 6427:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 311:i64 6560:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 312:i64 6691:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 313:i64 6819:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 314:i64 6946:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 315:i64 7071:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 316:i64 7193:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 317:i64 7313:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 318:i64 7431:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 319:i64 7547:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 320:i64 7660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 321:i64 7771:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 322:i64 7880:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 323:i64 7986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 324:i64 8090:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 325:i64 8191:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 326:i64 8290:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 327:i64 8386:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 328:i64 8480:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 329:i64 8571:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 330:i64 8660:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 331:i64 8746:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 332:i64 8829:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 333:i64 8910:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 334:i64 8987:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 335:i64 9063:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 336:i64 9135:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 337:i64 9205:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 338:i64 9271:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 339:i64 9335:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 340:i64 9396:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 341:i64 9455:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 342:i64 9510:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 343:i64 9563:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 344:i64 9612:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 345:i64 9659:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 346:i64 9702:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 347:i64 9743:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 348:i64 9781:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 349:i64 9816:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 350:i64 9848:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 351:i64 9876:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 352:i64 9902:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 353:i64 9925:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 354:i64 9945:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 355:i64 9961:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 356:i64 9975:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 357:i64 9986:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 358:i64 9993:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalCos this) 359:i64 9998:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 1:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 2:i64 349:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 3:i64 524:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 4:i64 699:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 5:i64 874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 6:i64 1051:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 7:i64 1227:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 8:i64 1405:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 9:i64 1583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 10:i64 1763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 11:i64 1943:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 12:i64 2125:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 13:i64 2308:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 14:i64 2493:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 15:i64 2679:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 16:i64 2867:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 17:i64 3057:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 18:i64 3249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 19:i64 3443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 20:i64 3639:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 21:i64 3838:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 22:i64 4040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 23:i64 4244:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 24:i64 4452:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 25:i64 4663:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 26:i64 4877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 27:i64 5095:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 28:i64 5317:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 29:i64 5543:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 30:i64 5773:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 31:i64 6008:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 32:i64 6248:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 33:i64 6494:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 34:i64 6745:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 35:i64 7002:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 36:i64 7265:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 37:i64 7535:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 38:i64 7812:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 39:i64 8097:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 40:i64 8390:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 41:i64 8692:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 42:i64 9004:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 43:i64 9325:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 44:i64 9656:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 45:i64 9999:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 46:i64 10355:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 47:i64 10723:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 48:i64 11106:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 49:i64 11503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 50:i64 11917:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 51:i64 12348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 52:i64 12799:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 53:i64 13270:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 54:i64 13763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 55:i64 14281:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 56:i64 14825:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 57:i64 15398:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 58:i64 16003:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 59:i64 16642:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 60:i64 17320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 61:i64 18040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 62:i64 18807:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 63:i64 19626:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 64:i64 20503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 65:i64 21445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 66:i64 22460:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 67:i64 23558:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 68:i64 24750:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 69:i64 26050:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 70:i64 27474:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 71:i64 29042:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 72:i64 30776:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 73:i64 32708:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 74:i64 34874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 75:i64 37320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 76:i64 40107:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 77:i64 43314:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 78:i64 47046:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 79:i64 51445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 80:i64 56712:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 81:i64 63137:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 82:i64 71153:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 83:i64 81443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 84:i64 95143:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 85:i64 114300:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 86:i64 143006:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 87:i64 190811:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 88:i64 286362:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 89:i64 572899:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 90:i64 (deref l_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 91:i64 -572899:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 92:i64 -286362:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 93:i64 -190811:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 94:i64 -143006:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 95:i64 -114300:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 96:i64 -95143:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 97:i64 -81443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 98:i64 -71153:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 99:i64 -63137:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 100:i64 -56712:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 101:i64 -51445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 102:i64 -47046:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 103:i64 -43314:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 104:i64 -40107:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 105:i64 -37320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 106:i64 -34874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 107:i64 -32708:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 108:i64 -30776:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 109:i64 -29042:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 110:i64 -27474:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 111:i64 -26050:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 112:i64 -24750:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 113:i64 -23558:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 114:i64 -22460:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 115:i64 -21445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 116:i64 -20503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 117:i64 -19626:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 118:i64 -18807:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 119:i64 -18040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 120:i64 -17320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 121:i64 -16642:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 122:i64 -16003:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 123:i64 -15398:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 124:i64 -14825:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 125:i64 -14281:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 126:i64 -13763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 127:i64 -13270:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 128:i64 -12799:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 129:i64 -12348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 130:i64 -11917:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 131:i64 -11503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 132:i64 -11106:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 133:i64 -10723:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 134:i64 -10355:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 135:i64 -10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 136:i64 -9656:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 137:i64 -9325:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 138:i64 -9004:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 139:i64 -8692:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 140:i64 -8390:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 141:i64 -8097:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 142:i64 -7812:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 143:i64 -7535:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 144:i64 -7265:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 145:i64 -7002:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 146:i64 -6745:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 147:i64 -6494:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 148:i64 -6248:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 149:i64 -6008:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 150:i64 -5773:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 151:i64 -5543:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 152:i64 -5317:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 153:i64 -5095:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 154:i64 -4877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 155:i64 -4663:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 156:i64 -4452:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 157:i64 -4244:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 158:i64 -4040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 159:i64 -3838:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 160:i64 -3639:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 161:i64 -3443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 162:i64 -3249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 163:i64 -3057:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 164:i64 -2867:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 165:i64 -2679:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 166:i64 -2493:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 167:i64 -2308:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 168:i64 -2125:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 169:i64 -1943:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 170:i64 -1763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 171:i64 -1583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 172:i64 -1405:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 173:i64 -1227:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 174:i64 -1051:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 175:i64 -874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 176:i64 -699:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 177:i64 -524:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 178:i64 -349:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 179:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 180:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 181:i64 174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 182:i64 349:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 183:i64 524:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 184:i64 699:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 185:i64 874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 186:i64 1051:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 187:i64 1227:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 188:i64 1405:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 189:i64 1583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 190:i64 1763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 191:i64 1943:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 192:i64 2125:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 193:i64 2308:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 194:i64 2493:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 195:i64 2679:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 196:i64 2867:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 197:i64 3057:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 198:i64 3249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 199:i64 3443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 200:i64 3639:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 201:i64 3838:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 202:i64 4040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 203:i64 4244:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 204:i64 4452:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 205:i64 4663:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 206:i64 4877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 207:i64 5095:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 208:i64 5317:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 209:i64 5543:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 210:i64 5773:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 211:i64 6008:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 212:i64 6248:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 213:i64 6494:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 214:i64 6745:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 215:i64 7002:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 216:i64 7265:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 217:i64 7535:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 218:i64 7812:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 219:i64 8097:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 220:i64 8390:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 221:i64 8692:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 222:i64 9004:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 223:i64 9325:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 224:i64 9656:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 225:i64 9999:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 226:i64 10355:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 227:i64 10723:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 228:i64 11106:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 229:i64 11503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 230:i64 11917:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 231:i64 12348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 232:i64 12799:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 233:i64 13270:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 234:i64 13763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 235:i64 14281:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 236:i64 14825:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 237:i64 15398:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 238:i64 16003:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 239:i64 16642:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 240:i64 17320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 241:i64 18040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 242:i64 18807:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 243:i64 19626:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 244:i64 20503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 245:i64 21445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 246:i64 22460:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 247:i64 23558:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 248:i64 24750:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 249:i64 26050:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 250:i64 27474:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 251:i64 29042:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 252:i64 30776:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 253:i64 32708:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 254:i64 34874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 255:i64 37320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 256:i64 40107:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 257:i64 43314:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 258:i64 47046:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 259:i64 51445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 260:i64 56712:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 261:i64 63137:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 262:i64 71153:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 263:i64 81443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 264:i64 95143:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 265:i64 114300:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 266:i64 143006:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 267:i64 190811:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 268:i64 286362:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 269:i64 572899:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 270:i64 (deref l_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 271:i64 -572899:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 272:i64 -286362:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 273:i64 -190811:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 274:i64 -143006:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 275:i64 -114300:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 276:i64 -95143:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 277:i64 -81443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 278:i64 -71153:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 279:i64 -63137:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 280:i64 -56712:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 281:i64 -51445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 282:i64 -47046:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 283:i64 -43314:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 284:i64 -40107:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 285:i64 -37320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 286:i64 -34874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 287:i64 -32708:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 288:i64 -30776:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 289:i64 -29042:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 290:i64 -27474:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 291:i64 -26050:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 292:i64 -24750:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 293:i64 -23558:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 294:i64 -22460:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 295:i64 -21445:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 296:i64 -20503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 297:i64 -19626:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 298:i64 -18807:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 299:i64 -18040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 300:i64 -17320:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 301:i64 -16642:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 302:i64 -16003:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 303:i64 -15398:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 304:i64 -14825:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 305:i64 -14281:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 306:i64 -13763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 307:i64 -13270:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 308:i64 -12799:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 309:i64 -12348:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 310:i64 -11917:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 311:i64 -11503:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 312:i64 -11106:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 313:i64 -10723:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 314:i64 -10355:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 315:i64 -10000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 316:i64 -9656:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 317:i64 -9325:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 318:i64 -9004:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 319:i64 -8692:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 320:i64 -8390:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 321:i64 -8097:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 322:i64 -7812:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 323:i64 -7535:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 324:i64 -7265:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 325:i64 -7002:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 326:i64 -6745:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 327:i64 -6494:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 328:i64 -6248:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 329:i64 -6008:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 330:i64 -5773:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 331:i64 -5543:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 332:i64 -5317:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 333:i64 -5095:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 334:i64 -4877:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 335:i64 -4663:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 336:i64 -4452:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 337:i64 -4244:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 338:i64 -4040:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 339:i64 -3838:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 340:i64 -3639:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 341:i64 -3443:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 342:i64 -3249:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 343:i64 -3057:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 344:i64 -2867:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 345:i64 -2679:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 346:i64 -2493:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 347:i64 -2308:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 348:i64 -2125:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 349:i64 -1943:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 350:i64 -1763:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 351:i64 -1583:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 352:i64 -1405:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 353:i64 -1227:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 354:i64 -1051:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 355:i64 -874:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 356:i64 -699:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 357:i64 -524:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 358:i64 -349:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 359:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (NoDecimalTrigTable__uget_noDecimalTan this) 0:i64 -174:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoDecimalTrigTable__new_0 -> i64
fn NoDecimalTrigTable__new_0 ()
    returning i64
    (NoDecimalTrigTable__clinit)
    local this : i64 = (jnew (deref jcid_NoDecimalTrigTable) (deref jsize_NoDecimalTrigTable))
    (NoDecimalTrigTable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoDecimalTrigTable__m_sin_1__pI i64 i64 -> i64
fn NoDecimalTrigTable__m_sin_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    return (jr_aget (NoDecimalTrigTable__uget_noDecimalSin this) (deref l_angle))
# jsig NoDecimalTrigTable__m_cos_1__pI i64 i64 -> i64
fn NoDecimalTrigTable__m_cos_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    return (jr_aget (NoDecimalTrigTable__uget_noDecimalCos this) (deref l_angle))
# jsig NoDecimalTrigTable__m_tan_1__pI i64 i64 -> i64
fn NoDecimalTrigTable__m_tan_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    return (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (deref l_angle))
# jsig NoDecimalTrigTable__m_antiTan_2__pII i64 i64 i64 -> i64
fn NoDecimalTrigTable__m_antiTan_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_MAX_VALUE : i64 = (Integer__sget_MAX_VALUE)
    local l_MIN_VALUE : i64 = (Integer__sget_MIN_VALUE)
    local l_ratio : i64 = (jlsub (deref l_MAX_VALUE) 1:i64)
    if (jt (jb ((deref l_dy) != 0:i64)))
        local l_dxl : i64 = (deref l_dx)
        l_ratio = (jldiv (jlmul (NoDecimalTrigTable__uget_SCALE this) (deref l_dxl)) (deref l_dy))
        if (jt (jb ((jt (jb ((deref l_dx) <= 0:i64))) and (jt (jb ((deref l_dy) < 0:i64))))))
            l_ratio = (jm_abslong_1__hL (NoDecimalTrigTable__uget_mathUtil this) (deref l_ratio))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jb ((jt (jb ((deref l_dx) >= 0:i64))) and (jt (jb ((deref l_dy) < 0:i64))))))
        local l_index : i64 = 180:i64
        local jfirst_N106635 : bool = true
        loop ()
            if (not (deref jfirst_N106635))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N106635 = false
            if (not (jt (jb ((deref l_index) > 90:i64))))
                break;
            if (jt (jb ((deref l_ratio) <= (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (deref l_index)))))
                if (jt (jb ((deref l_ratio) > (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64))))))
                    return (jr_i16 (deref l_index))
                else
                    if (jt (jb ((jt (jb ((jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64))) == (deref l_MAX_VALUE)))) and (jt (jb ((deref l_ratio) > (deref l_MIN_VALUE)))))))
                        return (jr_i16 (deref l_index))
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jt (jb ((deref l_dx) < 0:i64))) and (jt (jb ((deref l_dy) <= 0:i64))))))
            local l_index : i64 = 270:i64
            local jfirst_N106432 : bool = true
            loop ()
                if (not (deref jfirst_N106432))
                    l_index = (ji ((deref l_index) - 1:i64))
                    _;
                jfirst_N106432 = false
                if (not (jt (jb ((deref l_index) > 180:i64))))
                    break;
                if (jt (jb ((jt (jb ((deref l_ratio) < (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (deref l_index))))) and (jt (jb ((deref l_ratio) >= (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64)))))))))
                    return (jr_i16 (deref l_index))
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jt (jb ((deref l_dx) < 0:i64))) and (jt (jb ((deref l_dy) > 0:i64))))))
                local l_index : i64 = (ji ((jr_alen (NoDecimalTrigTable__uget_noDecimalTan this)) - 1:i64))
                local jfirst_N106089 : bool = true
                loop ()
                    if (not (deref jfirst_N106089))
                        l_index = (ji ((deref l_index) - 1:i64))
                        _;
                    jfirst_N106089 = false
                    if (not (jt (jb ((deref l_index) > 270:i64))))
                        break;
                    if (jt (jb ((deref l_ratio) < (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (deref l_index)))))
                        if (jt (jb ((deref l_ratio) >= (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64))))))
                            return (jr_i16 (deref l_index))
                        else
                            if (jt (jb ((jt (jb ((jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64))) == (deref l_MAX_VALUE)))) and (jt (jb ((deref l_ratio) >= (deref l_MIN_VALUE)))))))
                                return (jr_i16 (deref l_index))
                            _;
                        _;
                    repeat;
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((jt (jb ((deref l_dx) >= 0:i64))) and (jt (jb ((deref l_dy) >= 0:i64))))))
                    local l_index : i64 = 90:i64
                    local jfirst_N105886 : bool = true
                    loop ()
                        if (not (deref jfirst_N105886))
                            l_index = (ji ((deref l_index) - 1:i64))
                            _;
                        jfirst_N105886 = false
                        if (not (jt (jb ((deref l_index) > 0:i64))))
                            break;
                        if (jt (jb ((jt (jb ((deref l_ratio) < (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (deref l_index))))) and (jt (jb ((deref l_ratio) >= (jr_aget (NoDecimalTrigTable__uget_noDecimalTan this) (ji ((deref l_index) - 1:i64)))))))))
                            return (jr_i16 (deref l_index))
                        repeat;
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Invalid Ratio: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_ratio))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoDecimalTrigTable__m_antiTanDebug_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NoDecimalTrigTable__m_antiTanDebug_4__pIIII (this p_screenX p_screenY p_targetX p_targetY)
    returning i64
    let this = (jI this)
    let p_screenX = (jI p_screenX)
    let p_screenY = (jI p_screenY)
    let p_targetX = (jI p_targetX)
    let p_targetY = (jI p_targetY)
    local l_screenX : i64 = p_screenX
    local l_screenY : i64 = p_screenY
    local l_targetX : i64 = p_targetX
    local l_targetY : i64 = p_targetY
    local l_METHOD_NAME : i64 = (jr_str "antiTanDebug")
    local l_TARGET_ANGLE : i64 = (jr_str " Targeting angle: ")
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (deref l_stringMaker) (jr_str "screenX: ")) (deref l_screenX)) (jr_str " screenY: ")) (deref l_screenY)) (jr_str " targetX: ")) (deref l_targetX)) (jr_str " targetY: ")) (deref l_targetY))) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_targetX2 : i64 = (ji (0:i64 - (deref l_targetX)))
    local l_targetY2 : i64 = (ji (0:i64 - (deref l_targetY)))
    local l_screenX2 : i64 = (ji (0:i64 - (deref l_screenX)))
    local l_screenY2 : i64 = (ji (0:i64 - (deref l_screenY)))
    local l_dx : i64 = (jr_newArray 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dx) 0:i64 (ji ((deref l_screenX) - (deref l_targetX))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dx) 1:i64 (ji ((deref l_screenX) - (deref l_targetX2))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dx) 2:i64 (ji ((deref l_screenX2) - (deref l_targetX))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dx) 3:i64 (ji ((deref l_screenX2) - (deref l_targetX2))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (jr_newArray 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dy) 0:i64 (ji ((deref l_screenY) - (deref l_targetY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dy) 1:i64 (ji ((deref l_screenY) - (deref l_targetY2))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dy) 2:i64 (ji ((deref l_screenY2) - (deref l_targetY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_dy) 3:i64 (ji ((deref l_screenY2) - (deref l_targetY2))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleOfTarget : i64 = 0:i64
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N108493 : bool = true
    loop ()
        if (not (deref jfirst_N108493))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N108493 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_dx))))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N108501 : bool = true
        loop ()
            if (not (deref jfirst_N108501))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N108501 = false
            if (not (jt (jb ((deref l_index2) < (jr_alen (deref l_dy))))))
                break;
            l_angleOfTarget = (jm_antiTan_2__hII this (jr_aget (deref l_dx) (deref l_index)) (jr_aget (deref l_dy) (deref l_index2)))
            if ((deref jexc) != 0:i64)
                break;
            l_angle = (jm_getAt_1__hI (deref l_angleFactory) (deref l_angleOfTarget))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendshort_1__hI (jm_append_1__hS (jm_appendshort_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (deref l_stringMaker) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0))) (deref l_index)) (jr_str " index2: ")) (deref l_index2)) (jgetf_DX_LABEL (PositionStrings__s_getInstance_0))) (jr_aget (deref l_dx) (deref l_index))) (jgetf_DY_LABEL (PositionStrings__s_getInstance_0))) (jr_aget (deref l_dy) (deref l_index2))) (deref l_TARGET_ANGLE)) (deref l_angleOfTarget)) (jgetf_EQUALS (CommonSeps__s_getInstance_0))) (jm_getValue_0 (deref l_angle)))) this (deref l_METHOD_NAME))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_angleOfTarget = (jm_antiTan_2__hII this (jr_aget (deref l_dx) 0:i64) (jr_aget (deref l_dy) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_angleOfTarget)


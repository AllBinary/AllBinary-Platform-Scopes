#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage javax.microedition.lcdui
# jclass ChoiceGroupImageFactory extends Object
# jfield ChoiceGroupImageFactory multiOff multiOn radioOff radioOn midpUtil imgMultiOffO imgMultiOnO imgRadioOffO imgRadioOnO imgMultiOff imgMultiOn imgRadioOff imgRadioOn imageArray
global ChoiceGroupImageFactory__sinit = 0:i64
global ChoiceGroupImageFactory__sv_instance = 0:i64
# jsig ChoiceGroupImageFactory__sget_instance -> i64
fn ChoiceGroupImageFactory__sget_instance ()
    returning i64
    (ChoiceGroupImageFactory__clinit)
    return (deref ChoiceGroupImageFactory__sv_instance)
# jsig ChoiceGroupImageFactory__sset_instance i64 -> i64
fn ChoiceGroupImageFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ChoiceGroupImageFactory__clinit)
    ChoiceGroupImageFactory__sv_instance = v
    return v
# jsig ChoiceGroupImageFactory__clinit -> i64
fn ChoiceGroupImageFactory__clinit ()
    returning i64
    if ((deref ChoiceGroupImageFactory__sinit) != 0:i64)
        return 0:i64
    ChoiceGroupImageFactory__sinit = 1:i64
    (Object__clinit)
    ChoiceGroupImageFactory__sv_instance = (ChoiceGroupImageFactory__new_0)
    return 0:i64
# jsig ChoiceGroupImageFactory__initFields i64 -> i64
fn ChoiceGroupImageFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ChoiceGroupImageFactory__uset_multiOff this (do (let ja1 = (jr_newArray 105:i64)) (jr_aput ja1 0:i64 (jr_i8 -119:i64)) (jr_aput ja1 1:i64 80:i64) (jr_aput ja1 2:i64 78:i64) (jr_aput ja1 3:i64 71:i64) (jr_aput ja1 4:i64 13:i64) (jr_aput ja1 5:i64 10:i64) (jr_aput ja1 6:i64 26:i64) (jr_aput ja1 7:i64 10:i64) (jr_aput ja1 8:i64 0:i64) (jr_aput ja1 9:i64 0:i64) (jr_aput ja1 10:i64 0:i64) (jr_aput ja1 11:i64 13:i64) (jr_aput ja1 12:i64 73:i64) (jr_aput ja1 13:i64 72:i64) (jr_aput ja1 14:i64 68:i64) (jr_aput ja1 15:i64 82:i64) (jr_aput ja1 16:i64 0:i64) (jr_aput ja1 17:i64 0:i64) (jr_aput ja1 18:i64 0:i64) (jr_aput ja1 19:i64 10:i64) (jr_aput ja1 20:i64 0:i64) (jr_aput ja1 21:i64 0:i64) (jr_aput ja1 22:i64 0:i64) (jr_aput ja1 23:i64 11:i64) (jr_aput ja1 24:i64 2:i64) (jr_aput ja1 25:i64 3:i64) (jr_aput ja1 26:i64 0:i64) (jr_aput ja1 27:i64 0:i64) (jr_aput ja1 28:i64 0:i64) (jr_aput ja1 29:i64 59:i64) (jr_aput ja1 30:i64 0:i64) (jr_aput ja1 31:i64 (jr_i8 -12:i64)) (jr_aput ja1 32:i64 (jr_i8 -117:i64)) (jr_aput ja1 33:i64 0:i64) (jr_aput ja1 34:i64 0:i64) (jr_aput ja1 35:i64 0:i64) (jr_aput ja1 36:i64 6:i64) (jr_aput ja1 37:i64 80:i64) (jr_aput ja1 38:i64 76:i64) (jr_aput ja1 39:i64 84:i64) (jr_aput ja1 40:i64 69:i64) (jr_aput ja1 41:i64 (jr_i8 -1:i64)) (jr_aput ja1 42:i64 (jr_i8 -1:i64)) (jr_aput ja1 43:i64 (jr_i8 -1:i64)) (jr_aput ja1 44:i64 (jr_i8 -69:i64)) (jr_aput ja1 45:i64 (jr_i8 -69:i64)) (jr_aput ja1 46:i64 (jr_i8 -69:i64)) (jr_aput ja1 47:i64 (jr_i8 -57:i64)) (jr_aput ja1 48:i64 75:i64) (jr_aput ja1 49:i64 (jr_i8 -33:i64)) (jr_aput ja1 50:i64 (jr_i8 -8:i64)) (jr_aput ja1 51:i64 0:i64) (jr_aput ja1 52:i64 0:i64) (jr_aput ja1 53:i64 0:i64) (jr_aput ja1 54:i64 30:i64) (jr_aput ja1 55:i64 73:i64) (jr_aput ja1 56:i64 68:i64) (jr_aput ja1 57:i64 65:i64) (jr_aput ja1 58:i64 84:i64) (jr_aput ja1 59:i64 120:i64) (jr_aput ja1 60:i64 (jr_i8 -38:i64)) (jr_aput ja1 61:i64 99:i64) (jr_aput ja1 62:i64 96:i64) (jr_aput ja1 63:i64 96:i64) (jr_aput ja1 64:i64 96:i64) (jr_aput ja1 65:i64 96:i64) (jr_aput ja1 66:i64 12:i64) (jr_aput ja1 67:i64 101:i64) (jr_aput ja1 68:i64 (jr_i8 -8:i64)) (jr_aput ja1 69:i64 (jr_i8 -51:i64)) (jr_aput ja1 70:i64 (jr_i8 -32:i64)) (jr_aput ja1 71:i64 (jr_i8 -64:i64)) (jr_aput ja1 72:i64 32:i64) (jr_aput ja1 73:i64 (jr_i8 -64:i64)) (jr_aput ja1 74:i64 (jr_i8 -60:i64)) (jr_aput ja1 75:i64 (jr_i8 -64:i64)) (jr_aput ja1 76:i64 (jr_i8 -64:i64)) (jr_aput ja1 77:i64 (jr_i8 -128:i64)) (jr_aput ja1 78:i64 11:i64) (jr_aput ja1 79:i64 51:i64) (jr_aput ja1 80:i64 (jr_i8 -122:i64)) (jr_aput ja1 81:i64 50:i64) (jr_aput ja1 82:i64 (jr_i8 -4:i64)) (jr_aput ja1 83:i64 6:i64) (jr_aput ja1 84:i64 0:i64) (jr_aput ja1 85:i64 63:i64) (jr_aput ja1 86:i64 116:i64) (jr_aput ja1 87:i64 3:i64) (jr_aput ja1 88:i64 1:i64) (jr_aput ja1 89:i64 53:i64) (jr_aput ja1 90:i64 (jr_i8 -108:i64)) (jr_aput ja1 91:i64 39:i64) (jr_aput ja1 92:i64 (jr_i8 -26:i64)) (jr_aput ja1 93:i64 0:i64) (jr_aput ja1 94:i64 0:i64) (jr_aput ja1 95:i64 0:i64) (jr_aput ja1 96:i64 0:i64) (jr_aput ja1 97:i64 73:i64) (jr_aput ja1 98:i64 69:i64) (jr_aput ja1 99:i64 78:i64) (jr_aput ja1 100:i64 68:i64) (jr_aput ja1 101:i64 (jr_i8 -82:i64)) (jr_aput ja1 102:i64 66:i64) (jr_aput ja1 103:i64 96:i64) (jr_aput ja1 104:i64 (jr_i8 -126:i64)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_multiOn this (do (let ja2 = (jr_newArray 134:i64)) (jr_aput ja2 0:i64 (jr_i8 -119:i64)) (jr_aput ja2 1:i64 80:i64) (jr_aput ja2 2:i64 78:i64) (jr_aput ja2 3:i64 71:i64) (jr_aput ja2 4:i64 13:i64) (jr_aput ja2 5:i64 10:i64) (jr_aput ja2 6:i64 26:i64) (jr_aput ja2 7:i64 10:i64) (jr_aput ja2 8:i64 0:i64) (jr_aput ja2 9:i64 0:i64) (jr_aput ja2 10:i64 0:i64) (jr_aput ja2 11:i64 13:i64) (jr_aput ja2 12:i64 73:i64) (jr_aput ja2 13:i64 72:i64) (jr_aput ja2 14:i64 68:i64) (jr_aput ja2 15:i64 82:i64) (jr_aput ja2 16:i64 0:i64) (jr_aput ja2 17:i64 0:i64) (jr_aput ja2 18:i64 0:i64) (jr_aput ja2 19:i64 10:i64) (jr_aput ja2 20:i64 0:i64) (jr_aput ja2 21:i64 0:i64) (jr_aput ja2 22:i64 0:i64) (jr_aput ja2 23:i64 11:i64) (jr_aput ja2 24:i64 2:i64) (jr_aput ja2 25:i64 3:i64) (jr_aput ja2 26:i64 0:i64) (jr_aput ja2 27:i64 0:i64) (jr_aput ja2 28:i64 0:i64) (jr_aput ja2 29:i64 59:i64) (jr_aput ja2 30:i64 0:i64) (jr_aput ja2 31:i64 (jr_i8 -12:i64)) (jr_aput ja2 32:i64 (jr_i8 -117:i64)) (jr_aput ja2 33:i64 0:i64) (jr_aput ja2 34:i64 0:i64) (jr_aput ja2 35:i64 0:i64) (jr_aput ja2 36:i64 12:i64) (jr_aput ja2 37:i64 80:i64) (jr_aput ja2 38:i64 76:i64) (jr_aput ja2 39:i64 84:i64) (jr_aput ja2 40:i64 69:i64) (jr_aput ja2 41:i64 (jr_i8 -1:i64)) (jr_aput ja2 42:i64 (jr_i8 -1:i64)) (jr_aput ja2 43:i64 (jr_i8 -1:i64)) (jr_aput ja2 44:i64 (jr_i8 -69:i64)) (jr_aput ja2 45:i64 (jr_i8 -69:i64)) (jr_aput ja2 46:i64 (jr_i8 -69:i64)) (jr_aput ja2 47:i64 106:i64) (jr_aput ja2 48:i64 106:i64) (jr_aput ja2 49:i64 106:i64) (jr_aput ja2 50:i64 2:i64) (jr_aput ja2 51:i64 2:i64) (jr_aput ja2 52:i64 2:i64) (jr_aput ja2 53:i64 106:i64) (jr_aput ja2 54:i64 (jr_i8 -103:i64)) (jr_aput ja2 55:i64 14:i64) (jr_aput ja2 56:i64 (jr_i8 -47:i64)) (jr_aput ja2 57:i64 0:i64) (jr_aput ja2 58:i64 0:i64) (jr_aput ja2 59:i64 0:i64) (jr_aput ja2 60:i64 53:i64) (jr_aput ja2 61:i64 73:i64) (jr_aput ja2 62:i64 68:i64) (jr_aput ja2 63:i64 65:i64) (jr_aput ja2 64:i64 84:i64) (jr_aput ja2 65:i64 120:i64) (jr_aput ja2 66:i64 (jr_i8 -38:i64)) (jr_aput ja2 67:i64 99:i64) (jr_aput ja2 68:i64 96:i64) (jr_aput ja2 69:i64 96:i64) (jr_aput ja2 70:i64 124:i64) (jr_aput ja2 71:i64 (jr_i8 -64:i64)) (jr_aput ja2 72:i64 (jr_i8 -16:i64)) (jr_aput ja2 73:i64 (jr_i8 -1:i64)) (jr_aput ja2 74:i64 (jr_i8 -77:i64)) (jr_aput ja2 75:i64 3:i64) (jr_aput ja2 76:i64 (jr_i8 -45:i64)) (jr_aput ja2 77:i64 65:i64) (jr_aput ja2 78:i64 (jr_i8 -111:i64)) (jr_aput ja2 79:i64 15:i64) (jr_aput ja2 80:i64 76:i64) (jr_aput ja2 81:i64 12:i64) (jr_aput ja2 82:i64 108:i64) (jr_aput ja2 83:i64 12:i64) (jr_aput ja2 84:i64 76:i64) (jr_aput ja2 85:i64 12:i64) (jr_aput ja2 86:i64 (jr_i8 -4:i64)) (jr_aput ja2 87:i64 12:i64) (jr_aput ja2 88:i64 76:i64) (jr_aput ja2 89:i64 12:i64) (jr_aput ja2 90:i64 18:i64) (jr_aput ja2 91:i64 12:i64) (jr_aput ja2 92:i64 76:i64) (jr_aput ja2 93:i64 (jr_i8 -68:i64)) (jr_aput ja2 94:i64 127:i64) (jr_aput ja2 95:i64 24:i64) (jr_aput ja2 96:i64 (jr_i8 -104:i64)) (jr_aput ja2 97:i64 126:i64) (jr_aput ja2 98:i64 45:i64) (jr_aput ja2 99:i64 96:i64) (jr_aput ja2 100:i64 96:i64) (jr_aput ja2 101:i64 (jr_i8 -7:i64)) (jr_aput ja2 102:i64 (jr_i8 -11:i64)) (jr_aput ja2 103:i64 (jr_i8 -109:i64)) (jr_aput ja2 104:i64 (jr_i8 -127:i64)) (jr_aput ja2 105:i64 (jr_i8 -23:i64)) (jr_aput ja2 106:i64 (jr_i8 -65:i64)) (jr_aput ja2 107:i64 3:i64) (jr_aput ja2 108:i64 3:i64) (jr_aput ja2 109:i64 (jr_i8 -29:i64)) (jr_aput ja2 110:i64 127:i64) (jr_aput ja2 111:i64 (jr_i8 -122:i64)) (jr_aput ja2 112:i64 (jr_i8 -113:i64)) (jr_aput ja2 113:i64 0:i64) (jr_aput ja2 114:i64 5:i64) (jr_aput ja2 115:i64 37:i64) (jr_aput ja2 116:i64 12:i64) (jr_aput ja2 117:i64 (jr_i8 -34:i64)) (jr_aput ja2 118:i64 1:i64) (jr_aput ja2 119:i64 (jr_i8 -99:i64)) (jr_aput ja2 120:i64 (jr_i8 -83:i64)) (jr_aput ja2 121:i64 100:i64) (jr_aput ja2 122:i64 0:i64) (jr_aput ja2 123:i64 0:i64) (jr_aput ja2 124:i64 0:i64) (jr_aput ja2 125:i64 0:i64) (jr_aput ja2 126:i64 73:i64) (jr_aput ja2 127:i64 69:i64) (jr_aput ja2 128:i64 78:i64) (jr_aput ja2 129:i64 68:i64) (jr_aput ja2 130:i64 (jr_i8 -82:i64)) (jr_aput ja2 131:i64 66:i64) (jr_aput ja2 132:i64 96:i64) (jr_aput ja2 133:i64 (jr_i8 -126:i64)) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_radioOff this (do (let ja3 = (jr_newArray 120:i64)) (jr_aput ja3 0:i64 (jr_i8 -119:i64)) (jr_aput ja3 1:i64 80:i64) (jr_aput ja3 2:i64 78:i64) (jr_aput ja3 3:i64 71:i64) (jr_aput ja3 4:i64 13:i64) (jr_aput ja3 5:i64 10:i64) (jr_aput ja3 6:i64 26:i64) (jr_aput ja3 7:i64 10:i64) (jr_aput ja3 8:i64 0:i64) (jr_aput ja3 9:i64 0:i64) (jr_aput ja3 10:i64 0:i64) (jr_aput ja3 11:i64 13:i64) (jr_aput ja3 12:i64 73:i64) (jr_aput ja3 13:i64 72:i64) (jr_aput ja3 14:i64 68:i64) (jr_aput ja3 15:i64 82:i64) (jr_aput ja3 16:i64 0:i64) (jr_aput ja3 17:i64 0:i64) (jr_aput ja3 18:i64 0:i64) (jr_aput ja3 19:i64 11:i64) (jr_aput ja3 20:i64 0:i64) (jr_aput ja3 21:i64 0:i64) (jr_aput ja3 22:i64 0:i64) (jr_aput ja3 23:i64 11:i64) (jr_aput ja3 24:i64 2:i64) (jr_aput ja3 25:i64 3:i64) (jr_aput ja3 26:i64 0:i64) (jr_aput ja3 27:i64 0:i64) (jr_aput ja3 28:i64 0:i64) (jr_aput ja3 29:i64 (jr_i8 -44:i64)) (jr_aput ja3 30:i64 (jr_i8 -62:i64)) (jr_aput ja3 31:i64 (jr_i8 -97:i64)) (jr_aput ja3 32:i64 (jr_i8 -75:i64)) (jr_aput ja3 33:i64 0:i64) (jr_aput ja3 34:i64 0:i64) (jr_aput ja3 35:i64 0:i64) (jr_aput ja3 36:i64 9:i64) (jr_aput ja3 37:i64 80:i64) (jr_aput ja3 38:i64 76:i64) (jr_aput ja3 39:i64 84:i64) (jr_aput ja3 40:i64 69:i64) (jr_aput ja3 41:i64 (jr_i8 -1:i64)) (jr_aput ja3 42:i64 (jr_i8 -1:i64)) (jr_aput ja3 43:i64 (jr_i8 -1:i64)) (jr_aput ja3 44:i64 (jr_i8 -69:i64)) (jr_aput ja3 45:i64 (jr_i8 -69:i64)) (jr_aput ja3 46:i64 (jr_i8 -69:i64)) (jr_aput ja3 47:i64 106:i64) (jr_aput ja3 48:i64 106:i64) (jr_aput ja3 49:i64 106:i64) (jr_aput ja3 50:i64 (jr_i8 -44:i64)) (jr_aput ja3 51:i64 13:i64) (jr_aput ja3 52:i64 (jr_i8 -1:i64)) (jr_aput ja3 53:i64 (jr_i8 -24:i64)) (jr_aput ja3 54:i64 0:i64) (jr_aput ja3 55:i64 0:i64) (jr_aput ja3 56:i64 0:i64) (jr_aput ja3 57:i64 42:i64) (jr_aput ja3 58:i64 73:i64) (jr_aput ja3 59:i64 68:i64) (jr_aput ja3 60:i64 65:i64) (jr_aput ja3 61:i64 84:i64) (jr_aput ja3 62:i64 120:i64) (jr_aput ja3 63:i64 (jr_i8 -38:i64)) (jr_aput ja3 64:i64 99:i64) (jr_aput ja3 65:i64 96:i64) (jr_aput ja3 66:i64 90:i64) (jr_aput ja3 67:i64 (jr_i8 -59:i64)) (jr_aput ja3 68:i64 (jr_i8 -64:i64)) (jr_aput ja3 69:i64 32:i64) (jr_aput ja3 70:i64 (jr_i8 -63:i64)) (jr_aput ja3 71:i64 48:i64) (jr_aput ja3 72:i64 (jr_i8 -127:i64)) (jr_aput ja3 73:i64 65:i64) (jr_aput ja3 74:i64 (jr_i8 -127:i64)) (jr_aput ja3 75:i64 65:i64) (jr_aput ja3 76:i64 (jr_i8 -127:i64)) (jr_aput ja3 77:i64 41:i64) (jr_aput ja3 78:i64 (jr_i8 -127:i64)) (jr_aput ja3 79:i64 (jr_i8 -31:i64)) (jr_aput ja3 80:i64 5:i64) (jr_aput ja3 81:i64 19:i64) (jr_aput ja3 82:i64 3:i64) (jr_aput ja3 83:i64 3:i64) (jr_aput ja3 84:i64 3:i64) (jr_aput ja3 85:i64 50:i64) (jr_aput ja3 86:i64 102:i64) (jr_aput ja3 87:i64 80:i64) (jr_aput ja3 88:i64 96:i64) (jr_aput ja3 89:i64 80:i64) (jr_aput ja3 90:i64 96:i64) (jr_aput ja3 91:i64 (jr_i8 -6:i64)) (jr_aput ja3 92:i64 (jr_i8 -63:i64)) (jr_aput ja3 93:i64 80:i64) (jr_aput ja3 94:i64 (jr_i8 -64:i64)) (jr_aput ja3 95:i64 (jr_i8 -64:i64)) (jr_aput ja3 96:i64 (jr_i8 -76:i64)) (jr_aput ja3 97:i64 (jr_i8 -118:i64)) (jr_aput ja3 98:i64 1:i64) (jr_aput ja3 99:i64 0:i64) (jr_aput ja3 100:i64 113:i64) (jr_aput ja3 101:i64 24:i64) (jr_aput ja3 102:i64 5:i64) (jr_aput ja3 103:i64 61:i64) (jr_aput ja3 104:i64 73:i64) (jr_aput ja3 105:i64 (jr_i8 -68:i64)) (jr_aput ja3 106:i64 (jr_i8 -100:i64)) (jr_aput ja3 107:i64 98:i64) (jr_aput ja3 108:i64 0:i64) (jr_aput ja3 109:i64 0:i64) (jr_aput ja3 110:i64 0:i64) (jr_aput ja3 111:i64 0:i64) (jr_aput ja3 112:i64 73:i64) (jr_aput ja3 113:i64 69:i64) (jr_aput ja3 114:i64 78:i64) (jr_aput ja3 115:i64 68:i64) (jr_aput ja3 116:i64 (jr_i8 -82:i64)) (jr_aput ja3 117:i64 66:i64) (jr_aput ja3 118:i64 96:i64) (jr_aput ja3 119:i64 (jr_i8 -126:i64)) ja3))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_radioOn this (do (let ja4 = (jr_newArray 131:i64)) (jr_aput ja4 0:i64 (jr_i8 -119:i64)) (jr_aput ja4 1:i64 80:i64) (jr_aput ja4 2:i64 78:i64) (jr_aput ja4 3:i64 71:i64) (jr_aput ja4 4:i64 13:i64) (jr_aput ja4 5:i64 10:i64) (jr_aput ja4 6:i64 26:i64) (jr_aput ja4 7:i64 10:i64) (jr_aput ja4 8:i64 0:i64) (jr_aput ja4 9:i64 0:i64) (jr_aput ja4 10:i64 0:i64) (jr_aput ja4 11:i64 13:i64) (jr_aput ja4 12:i64 73:i64) (jr_aput ja4 13:i64 72:i64) (jr_aput ja4 14:i64 68:i64) (jr_aput ja4 15:i64 82:i64) (jr_aput ja4 16:i64 0:i64) (jr_aput ja4 17:i64 0:i64) (jr_aput ja4 18:i64 0:i64) (jr_aput ja4 19:i64 11:i64) (jr_aput ja4 20:i64 0:i64) (jr_aput ja4 21:i64 0:i64) (jr_aput ja4 22:i64 0:i64) (jr_aput ja4 23:i64 11:i64) (jr_aput ja4 24:i64 2:i64) (jr_aput ja4 25:i64 3:i64) (jr_aput ja4 26:i64 0:i64) (jr_aput ja4 27:i64 0:i64) (jr_aput ja4 28:i64 0:i64) (jr_aput ja4 29:i64 (jr_i8 -44:i64)) (jr_aput ja4 30:i64 (jr_i8 -62:i64)) (jr_aput ja4 31:i64 (jr_i8 -97:i64)) (jr_aput ja4 32:i64 (jr_i8 -75:i64)) (jr_aput ja4 33:i64 0:i64) (jr_aput ja4 34:i64 0:i64) (jr_aput ja4 35:i64 0:i64) (jr_aput ja4 36:i64 12:i64) (jr_aput ja4 37:i64 80:i64) (jr_aput ja4 38:i64 76:i64) (jr_aput ja4 39:i64 84:i64) (jr_aput ja4 40:i64 69:i64) (jr_aput ja4 41:i64 (jr_i8 -1:i64)) (jr_aput ja4 42:i64 (jr_i8 -1:i64)) (jr_aput ja4 43:i64 (jr_i8 -1:i64)) (jr_aput ja4 44:i64 (jr_i8 -69:i64)) (jr_aput ja4 45:i64 (jr_i8 -69:i64)) (jr_aput ja4 46:i64 (jr_i8 -69:i64)) (jr_aput ja4 47:i64 106:i64) (jr_aput ja4 48:i64 106:i64) (jr_aput ja4 49:i64 106:i64) (jr_aput ja4 50:i64 2:i64) (jr_aput ja4 51:i64 2:i64) (jr_aput ja4 52:i64 2:i64) (jr_aput ja4 53:i64 106:i64) (jr_aput ja4 54:i64 (jr_i8 -103:i64)) (jr_aput ja4 55:i64 14:i64) (jr_aput ja4 56:i64 (jr_i8 -47:i64)) (jr_aput ja4 57:i64 0:i64) (jr_aput ja4 58:i64 0:i64) (jr_aput ja4 59:i64 0:i64) (jr_aput ja4 60:i64 50:i64) (jr_aput ja4 61:i64 73:i64) (jr_aput ja4 62:i64 68:i64) (jr_aput ja4 63:i64 65:i64) (jr_aput ja4 64:i64 84:i64) (jr_aput ja4 65:i64 120:i64) (jr_aput ja4 66:i64 (jr_i8 -38:i64)) (jr_aput ja4 67:i64 5:i64) (jr_aput ja4 68:i64 (jr_i8 -63:i64)) (jr_aput ja4 69:i64 65:i64) (jr_aput ja4 70:i64 13:i64) (jr_aput ja4 71:i64 0:i64) (jr_aput ja4 72:i64 32:i64) (jr_aput ja4 73:i64 12:i64) (jr_aput ja4 74:i64 4:i64) (jr_aput ja4 75:i64 (jr_i8 -63:i64)) (jr_aput ja4 76:i64 (jr_i8 -19:i64)) (jr_aput ja4 77:i64 (jr_i8 -11:i64)) (jr_aput ja4 78:i64 (jr_i8 -117:i64)) (jr_aput ja4 79:i64 1:i64) (jr_aput ja4 80:i64 18:i64) (jr_aput ja4 81:i64 68:i64) (jr_aput ja4 82:i64 (jr_i8 -100:i64)) (jr_aput ja4 83:i64 10:i64) (jr_aput ja4 84:i64 52:i64) (jr_aput ja4 85:i64 19:i64) (jr_aput ja4 86:i64 94:i64) (jr_aput ja4 87:i64 72:i64) (jr_aput ja4 88:i64 64:i64) (jr_aput ja4 89:i64 17:i64) (jr_aput ja4 90:i64 101:i64) (jr_aput ja4 91:i64 (jr_i8 -122:i64)) (jr_aput ja4 92:i64 44:i64) (jr_aput ja4 93:i64 (jr_i8 -44:i64)) (jr_aput ja4 94:i64 (jr_i8 -29:i64)) (jr_aput ja4 95:i64 98:i64) (jr_aput ja4 96:i64 (jr_i8 -52:i64)) (jr_aput ja4 97:i64 89:i64) (jr_aput ja4 98:i64 77:i64) (jr_aput ja4 99:i64 (jr_i8 -102:i64)) (jr_aput ja4 100:i64 40:i64) (jr_aput ja4 101:i64 2:i64) (jr_aput ja4 102:i64 85:i64) (jr_aput ja4 103:i64 (jr_i8 -95:i64)) (jr_aput ja4 104:i64 (jr_i8 -73:i64)) (jr_aput ja4 105:i64 (jr_i8 -63:i64)) (jr_aput ja4 106:i64 (jr_i8 -104:i64)) (jr_aput ja4 107:i64 (jr_i8 -63:i64)) (jr_aput ja4 108:i64 37:i64) (jr_aput ja4 109:i64 (jr_i8 -117:i64)) (jr_aput ja4 110:i64 15:i64) (jr_aput ja4 111:i64 (jr_i8 -40:i64)) (jr_aput ja4 112:i64 119:i64) (jr_aput ja4 113:i64 10:i64) (jr_aput ja4 114:i64 41:i64) (jr_aput ja4 115:i64 78:i64) (jr_aput ja4 116:i64 26:i64) (jr_aput ja4 117:i64 (jr_i8 -79:i64)) (jr_aput ja4 118:i64 59:i64) (jr_aput ja4 119:i64 0:i64) (jr_aput ja4 120:i64 0:i64) (jr_aput ja4 121:i64 0:i64) (jr_aput ja4 122:i64 0:i64) (jr_aput ja4 123:i64 73:i64) (jr_aput ja4 124:i64 69:i64) (jr_aput ja4 125:i64 78:i64) (jr_aput ja4 126:i64 68:i64) (jr_aput ja4 127:i64 (jr_i8 -82:i64)) (jr_aput ja4 128:i64 66:i64) (jr_aput ja4 129:i64 96:i64) (jr_aput ja4 130:i64 (jr_i8 -126:i64)) ja4))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_midpUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgMultiOffO this (jm_createImageFromByteArray_3__hAII (ChoiceGroupImageFactory__uget_midpUtil this) (ChoiceGroupImageFactory__uget_multiOff this) 0:i64 (jr_alen (ChoiceGroupImageFactory__uget_multiOff this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgMultiOnO this (jm_createImageFromByteArray_3__hAII (ChoiceGroupImageFactory__uget_midpUtil this) (ChoiceGroupImageFactory__uget_multiOn this) 0:i64 (jr_alen (ChoiceGroupImageFactory__uget_multiOn this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOffO this (jm_createImageFromByteArray_3__hAII (ChoiceGroupImageFactory__uget_midpUtil this) (ChoiceGroupImageFactory__uget_radioOff this) 0:i64 (jr_alen (ChoiceGroupImageFactory__uget_radioOff this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOnO this (jm_createImageFromByteArray_3__hAII (ChoiceGroupImageFactory__uget_midpUtil this) (ChoiceGroupImageFactory__uget_radioOn this) 0:i64 (jr_alen (ChoiceGroupImageFactory__uget_radioOn this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgMultiOff this (ChoiceGroupImageFactory__uget_imgMultiOffO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgMultiOn this (ChoiceGroupImageFactory__uget_imgMultiOnO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOff this (ChoiceGroupImageFactory__uget_imgRadioOffO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOn this (ChoiceGroupImageFactory__uget_imgRadioOnO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imageArray this (do (let ja5 = (jr_newArray 4:i64)) (jr_aput ja5 0:i64 (ChoiceGroupImageFactory__uget_imgMultiOff this)) (jr_aput ja5 1:i64 (ChoiceGroupImageFactory__uget_imgMultiOn this)) (jr_aput ja5 2:i64 (ChoiceGroupImageFactory__uget_imgRadioOff this)) (jr_aput ja5 3:i64 (ChoiceGroupImageFactory__uget_imgRadioOn this)) ja5))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ChoiceGroupImageFactory__init_0 i64 -> i64
fn ChoiceGroupImageFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ChoiceGroupImageFactory__initFields this)
# jsig ChoiceGroupImageFactory__new_0 -> i64
fn ChoiceGroupImageFactory__new_0 ()
    returning i64
    (ChoiceGroupImageFactory__clinit)
    local this : i64 = (jnew (deref jcid_ChoiceGroupImageFactory) (deref jsize_ChoiceGroupImageFactory))
    (ChoiceGroupImageFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ChoiceGroupImageFactory__s_getInstance_0 -> i64
fn ChoiceGroupImageFactory__s_getInstance_0 ()
    returning i64
    (ChoiceGroupImageFactory__clinit)
    return (ChoiceGroupImageFactory__sget_instance)
# jsig ChoiceGroupImageFactory__m_getImageArray_0 i64 -> i64
fn ChoiceGroupImageFactory__m_getImageArray_0 (this)
    returning i64
    let this = (jI this)
    return (ChoiceGroupImageFactory__uget_imageArray this)
# jsig ChoiceGroupImageFactory__m_init_1__pA__xImageA i64 i64 -> i64
fn ChoiceGroupImageFactory__m_init_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (ChoiceGroupImageFactory__uset_imgMultiOff this (jr_aget (deref l_imageArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ChoiceGroupImageFactory__uget_imageArray this) 0:i64 (ChoiceGroupImageFactory__uget_imgMultiOff this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgMultiOn this (jr_aget (deref l_imageArray) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ChoiceGroupImageFactory__uget_imageArray this) 1:i64 (ChoiceGroupImageFactory__uget_imgMultiOn this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOff this (jr_aget (deref l_imageArray) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ChoiceGroupImageFactory__uget_imageArray this) 2:i64 (ChoiceGroupImageFactory__uget_imgRadioOff this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChoiceGroupImageFactory__uset_imgRadioOn this (jr_aget (deref l_imageArray) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ChoiceGroupImageFactory__uget_imageArray this) 3:i64 (ChoiceGroupImageFactory__uget_imgRadioOn this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64


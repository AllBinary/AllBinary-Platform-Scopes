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
# jpackage org.allbinary.logic.system.os
# jinterface OperatingSystemInterface
# jabstract OperatingSystemInterface getName_0
# jabstract OperatingSystemInterface getVersion_0
# jabstract OperatingSystemInterface getArch_0
# jabstract OperatingSystemInterface getCharacterSet_0
# jabstract OperatingSystemInterface isOverScan_0
# jabstract OperatingSystemInterface getOverScanXPercent_0
# jabstract OperatingSystemInterface getOverScanYPercent_0
# jabstract OperatingSystemInterface isScalable_0
# jabstract OperatingSystemInterface isAutoHide_0
# jabstract OperatingSystemInterface toString_0
global OperatingSystemInterface__sinit = 0:i64
# jsig OperatingSystemInterface__clinit -> i64
fn OperatingSystemInterface__clinit ()
    returning i64
    if ((deref OperatingSystemInterface__sinit) != 0:i64)
        return 0:i64
    OperatingSystemInterface__sinit = 1:i64
    return 0:i64


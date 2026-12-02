# Generated Code Do Not Modify
# jpackage org.osgi.framework
# jinterface ServiceFactory
global ServiceFactory__sinit = 0:i64
# jsig ServiceFactory__clinit -> i64
fn ServiceFactory__clinit ()
    returning i64
    if ((deref ServiceFactory__sinit) != 0:i64)
        return 0:i64
    ServiceFactory__sinit = 1:i64
    return 0:i64


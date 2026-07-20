package JUnit;
import org.junit.platform.suite.api.ExcludeTags;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeTags("fast")
public class IncludeExclude {
}

@Suite
@ExcludeTags("slow")
class Exclude {


    @Suite
    @IncludeTags("Demo")
    class Testta{

    }
}


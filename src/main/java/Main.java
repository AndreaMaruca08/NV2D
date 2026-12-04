import nv.core.ContextBuilder;
import nv.core.NvContext;

import java.awt.*;

void main() {
    // builds the game
    NvContext context = new ContextBuilder("START", true , new Dimension(120, 21)) // <- app/game name
            .setVsync(true)
//          .setInternalResolution(ScreenSize._1920x1080) for specific uses
//          .setFpsLimit(30)
            .setIdleWhenUnfocused(true)
//          .configurePostProcess((settings) -> { for post processing
//             settings.presetVHS();
//          })
            .build();
    // first page
    var page = context.newPage();
    page.setBackgroundColor(0,0,0);

    context.run();
}

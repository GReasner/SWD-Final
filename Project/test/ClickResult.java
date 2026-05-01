//public class ClickResult {
//
//    private final String resultType;
//    private final ActiveSprite activeSprite;
//
//    private ClickResult(String resultType, ActiveSprite activeSprite) {
//        this.resultType = resultType;
//        this.activeSprite = activeSprite;
//    }
//
//    public boolean isCorrect() {
//        return resultType.equals("CORRECT");
//    }
//
//    public static ClickResult correct(ActiveSprite activeSprite) {
//        return new ClickResult("CORRECT", activeSprite);
//    }
//
//    public static ClickResult miss() {
//        return new ClickResult("MISS", null);
//    }
//
//    public static ClickResult notDifferent(ActiveSprite activeSprite) {
//        return new ClickResult("NOT_DIFFERENT", activeSprite);
//    }
//
//    public static ClickResult alreadyClaimed(ActiveSprite activeSprite) {
//        return new ClickResult("ALREADY_CLAIMED", activeSprite);
//    }
//
//    public String getResultType() {
//        return resultType;
//    }
//
//    public ActiveSprite getActiveSprite() {
//        return activeSprite;
//    }
//}

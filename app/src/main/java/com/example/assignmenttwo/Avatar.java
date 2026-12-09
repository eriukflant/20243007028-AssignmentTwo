package com.example.assignmenttwo;

enum Avatar {
    GREY(R.id.avatar_grey, R.drawable.img_grey_mole),
    BLUE(R.id.avatar_blue, R.drawable.img_blue_mole),
    ORANGE(R.id.avatar_orange, R.drawable.img_orange_mole),
    GREEN(R.id.avatar_green, R.drawable.img_green_mole),
    PURPLE(R.id.avatar_purple, R.drawable.img_purple_mole),
    PINK(R.id.avatar_pink, R.drawable.img_pink_mole);

    final int buttonId;
    final int drawableId;

    Avatar(int buttonId, int drawableId) {
        this.buttonId = buttonId;
        this.drawableId = drawableId;
    }

    static Avatar fromButton(int checkedId) {
        for (Avatar avatar : values()) {
            if (avatar.buttonId == checkedId) {
                return avatar;
            }
        }
        return GREY;
    }
}

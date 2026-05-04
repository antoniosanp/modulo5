package com.riwi.talent;

import com.riwi.talent.controller.TalentController;
import com.riwi.talent.view.TalentView;

public class Main {
    public static void main(String[] args) {
        TalentController controller = new TalentController();
        TalentView view = new TalentView(controller);
        view.run();
    }
}

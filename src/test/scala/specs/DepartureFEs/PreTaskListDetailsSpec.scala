/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package specs.DepartureFEs

/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import specpage.Departures.DeclarationSummary.DeclarationSummaryPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.Departures.PreTaskList.AdditionalDeclarationTypePage
import specpage.Departures.PreTaskList.DeclarationTypePage
import specpage.Departures.PreTaskList.LocalReferenceNumberPage
import specpage.Departures.PreTaskList.OfficeOfDeparturePage
import specpage.Departures.PreTaskList.ProcedureTypePage
import specpage.Departures.PreTaskList.SecurityDetailsPage
import specpage.Departures.PreTaskList.TIRCarnetPage
import specpage.ManageTransitMovementsPage
import specpage.CommonPages.CommonPage
import specpage.Departures.PreTaskList.GenericCYAPage
import org.scalatest.GivenWhenThen
import specs.BaseSpec

class PreTaskListDetailsSpec extends BaseSpec with GivenWhenThen {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()

    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")

    When("I click on the Make a departure declaration link on the Manage your transit movements page")
    ManageTransitMovementsPage.followLink("Make a departure declaration")

    And("I input a random LRN on the What is the Local Reference Number page")
    LocalReferenceNumberPage.enterRandomReference()
  }

  Feature("Pre task list journey") {

    Scenario("01 Great Britain office of departure (simplified)") {

      And("I choose radio option A on the Is this a standard or pre-lodged declaration page")
      AdditionalDeclarationTypePage.selectAndContinue("A")

      And("I select GB on the Where is the office of departure page")
      OfficeOfDeparturePage.selectAndContinue("GB")

      And("I choose radio option Simplified on the Which type of procedure are you using? page")
      ProcedureTypePage.selectAndContinue("Simplified")

      And("I choose radio option T2 on the Which type of declaration do you want to create? page")
      DeclarationTypePage.selectAndContinue("T2")

      And(
        "I choose radio option Exit summary declaration (EXS) on the Which type of safety and security details do you want to add? page"
      )
      SecurityDetailsPage.selectAndContinue("Exit summary declaration (EXS)")

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 Great Britain office of departure (normal)") {
      And("I choose radio option A on the Is this a standard or pre-lodged declaration page")
      AdditionalDeclarationTypePage.selectAndContinue("A")

      And("I select GB on the Where is the office of departure page")
      OfficeOfDeparturePage.selectAndContinue("GB")

      And("I choose radio option Normal on the Which type of procedure are you using? page")
      ProcedureTypePage.selectAndContinue("Normal")

      And("I choose radio option T1 on the Which type of declaration do you want to create? page")
      DeclarationTypePage.selectAndContinue("T1")

      And("I choose radio option No security on the Which type of safety and security details do you want to add? page")
      SecurityDetailsPage.selectAndContinue("No security")

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("03 Northern Ireland office of departure") {
      And("I choose radio option D on the Is this a standard or pre-lodged declaration page")
      AdditionalDeclarationTypePage.selectAndContinue("D")

      And("I select XI on the Where is the office of departure page")
      OfficeOfDeparturePage.selectAndContinue("XI")

      And("I choose radio option Normal on the Which type of procedure are you using? page")
      ProcedureTypePage.selectAndContinue("Normal")

      And("I choose radio option TIR on the Which type of declaration do you want to create? page")
      DeclarationTypePage.selectAndContinue("TIR")

      And("I enter 1234567 on the What is the TIR carnet reference? page")
      TIRCarnetPage.enterAndContinue("1234567")

      And(
        "I choose radio option Exit summary declaration (EXS) on the Which type of safety and security details do you want to add? page"
      )
      SecurityDetailsPage.selectAndContinue("Exit summary declaration (EXS)")

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

  }

}

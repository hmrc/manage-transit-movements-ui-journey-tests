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

package specs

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

import specpage.CommonPages.AuthorityWizardPage
import specpage.Departures.PreTaskList.AdditionalDeclarationTypePage
import specpage.Departures.PreTaskList.DeclarationTypePage
import specpage.Departures.PreTaskList.LocalReferenceNumberPage
import specpage.Departures.PreTaskList.NewLocalReferenceNumberPage
import specpage.Departures.PreTaskList.OfficeOfDeparturePage
import specpage.Departures.PreTaskList.ProcedureTypePage
import specpage.Departures.PreTaskList.SecurityDetailsPage
import specpage.Departures.PreTaskList.TIRCarnetPage
import specpage.ManageTransitMovementsPage
import specpage.ManagedFEGoodsUnderControlDocumentsRequestedPage
import specpage.ManagedFEGoodsUnderControlPage
import specpage.ManagedFEPreLodgedGoodsUnderControlPage
import specpage.PresentationNotificationConfirmationNeededPage
import specpage.PresentationNotificationMoreInformationPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import uk.gov.hmrc.test.ui.utils.CacheHelper
import specpage.ManageFEDeleteDraftDeclarationsPage
import specpage.ManagedFEAmendDeclarationErrorsPage
import specpage.ManagedFEConfirmationNeededToCompleteDeclarationPage
import specpage.ManagedFEDeclarationErrorsPage
import specpage.ManagedFEDepartureDeclarationsPage
import specpage.ManagedFEDraftDepartureDelcarationsPage
import specpage.ManagedFEGoodsInRecoveryDetailsPage
import specpage.ManagedFEGoodsNotReleasedDetailsPage
import specpage.ManagedFEPreLodgeCYAPage
import specpage.ManagedFEPrelodgedDeclarationErrorsPage
import specpage.ManagedFEReviewCancellationErrorsPage
import specpage.ManagedFEReviewDeclarationErrorsPage
import specpage.ManagedFEReviewPrelodgedDeclarationErrorsPage
import specpage.CommonPages.CommonPage
import specpage.ConfirmCancellationPage
import specpage.Departures.Guarantee.GuaranteeBForTIRDeclarationPage
import specpage.Departures.PreTaskList.GenericCYAPage
import org.scalatest.GivenWhenThen
import specsteps.TaskListStepDefSteps.*

class ManageTransitMovementsDeparturesP6Spec extends BaseSpec with GivenWhenThen {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()

    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")
  }

  Feature("Manage transit movements frontend tests for Departures") {

    Scenario("01 - Trader is able to make a departure declaration from home page") {

      Given("I click on the Make a departure declaration link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("Make a departure declaration")

      Then("Then I should be on the 'What is the Local Reference Number?' page")
      LocalReferenceNumberPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 - Trader is able to view a draft departure declaration and delete it") {

      Given("I click on the Make a departure declaration link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("Make a departure declaration")

      And("I input a random LRN on the What is the Local Reference Number page")
      LocalReferenceNumberPage.enterRandomReference()

      And("I choose radio option A on the Is this a standard or pre-lodged declaration page")
      AdditionalDeclarationTypePage.selectAndContinue("A")

      And("And I select XI on the 'Where is the office of departure?' page")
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

      // -------------------------Guarantee details-------------------------
      When("I click the Add guarantee details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add guarantee details")

      Then("I click the Continue button on the 'Guarantee added for TIR declaration' page")
      GuaranteeBForTIRDeclarationPage.continueToNextPage()

      And("I click on the Back to transit movements link on the 'Declaration summary' page")
      thenIclickOnTheLinkOnTheDeclarationSummaryPage("Back to transit movements")

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the Delete link on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("Delete")

      And("I click radio option Yes on the 'Are you sure you want to delete this declaration?' page")
      ManageFEDeleteDraftDeclarationsPage.confirmDeletion("Yes")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("03 - Trader is able to see a control decision notification IE060 with documents") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      Then("I submit an IE060 Control Decision Notification With Documents")
      ApiHelper.insertXML("IE060 Control Decision Notification With Documents")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View details link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View details", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Goods under control - document requested' page")
      ManagedFEGoodsUnderControlDocumentsRequestedPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("04 - Trader is able to see a control decision notification IE060 with no documents") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      Then("I submit an IE060 Control Decision Notification With Documents")
      ApiHelper.insertXML("IE060 Control Decision Notification With No Documents")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View details link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View details", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Goods under control' page")
      ManagedFEGoodsUnderControlPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("05 - Trader is able to review declaration errors for a departure declaration") {
      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      Then("I submit anIE056 Rejection With No Amendable Errors")
      ApiHelper.insertXML("IE056 Rejection With No Amendable Errors")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View errors link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View errors", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Review declaration errors' page")
      ManagedFEReviewDeclarationErrorsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("06 - Trader is able to amend a declaration error for a departure declaration before MRN allocation") {
      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      Then("I submit an IE056 Rejection With Amendable Errors")
      ApiHelper.insertXML("IE056 Rejection With Amendable Errors")

      And("the user has submitted departureDeclaration.json for LRN 25GB000246TK0E6WJ1 and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("departureDeclaration.json", "25GB000246TK0E6WJ1", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the Amend declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page")
      ManagedFEDepartureDeclarationsPage.openDeparture("Amend declaration", "25GB000246TK0E6WJ1")

      And("I click on the Amend errors button on the Amend declaration errors page")
      ManagedFEAmendDeclarationErrorsPage.amendErrors()

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("07 - Trader is able to amend a declaration error for a departure declaration after MRN allocation") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE028 MRN Allocated")
      ApiHelper.insertXML("IE028 MRN Allocated")

      And("I submit an IE056 Rejection With Amendable Errors")
      ApiHelper.insertXML("IE056 Rejection With Amendable Errors")

      And("the user has submitted departureDeclaration.json for LRN 25GB000246TK0E6WJ1 and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("departureDeclaration.json", "25GB000246TK0E6WJ1", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the Amend declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page")
      ManagedFEDepartureDeclarationsPage.openDeparture("Amend declaration", "25GB000246TK0E6WJ1")

      And("I click on the Amend errors button on the Amend declaration errors page")
      ManagedFEAmendDeclarationErrorsPage.amendErrors()

      Then("I should be on the 'What is the new Local Reference Number?' page")
      NewLocalReferenceNumberPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("08 - Trader is able to review errors for a amended departure declaration with no functional errors") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE013 Declaration Amendment")
      ApiHelper.insertXML("IE013 Declaration Amendment")

      And("I submit an IE056 Amendment Rejection With NO Amendable Errors")
      ApiHelper.insertXML("IE056 Amendment Rejection With NO Amendable Errors")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View errors link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View errors", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Declaration errors' page")
      ManagedFEDeclarationErrorsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("09 - Trader is able to review cancellation errors for a departure declaration") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE014 Declaration Cancellation")
      ApiHelper.insertXML("IE014 Declaration Cancellation")

      And("I submit an IE056 Cancellation Rejection With No Amendable Errors")
      ApiHelper.insertXML("IE056 Cancellation Rejection With No Amendable Errors")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View errors link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View errors", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Review cancellation errors' page")
      ManagedFEReviewCancellationErrorsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("10 Trader is able to cancel a departure declaration") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE028 MRN Allocated")
      ApiHelper.insertXML("IE028 MRN Allocated")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the Cancel declaration link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("Cancel declaration", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Are you sure you want to cancel this declaration?' page")
      ConfirmCancellationPage
        .loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("11 Trader is able to review IE035 message details for Goods being recovered") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE035 Recovery Notification")
      ApiHelper.insertXML("IE035 Recovery Notification")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View details link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View details", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Goods being recovered' page")
      ManagedFEGoodsInRecoveryDetailsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("12 Trader is able to review IE051 message details for Goods not released") {

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      And("I submit an IE051 No Release For Transit")
      ApiHelper.insertXML("IE051 No Release For Transit")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View details link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View details", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Goods not released' page")
      ManagedFEGoodsNotReleasedDetailsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("14 Trader completes a departure declaration that was previously pre-lodged") {

      When("I submit an IE015 Prelodged Departure Declaration")
      ApiHelper.insertXML("IE015 Prelodged Departure Declaration")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      Then("I should be on the 'More information needed to complete pre-lodged declaration' page")
      PresentationNotificationMoreInformationPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("15 Trader completes a pre-lodge departure followed by an amendment and is able to complete a pre-lodge") {

      When("I submit an IE015 Simplified Prelodged Departure Declaration Full")
      ApiHelper.insertXML("IE015 Simplified Prelodged Departure Declaration Full")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I submit an IE013 Simplified Prelodged Departure Declaration Full")
      ApiHelper.insertXML("IE013 Simplified Prelodged Departure Declaration Full")

      And("I submit an IE004 Amendment Acceptance")
      ApiHelper.insertXML("IE004 Amendment Acceptance")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      Then("I should be on the 'More information needed to complete pre-lodged declaration' page")
      PresentationNotificationMoreInformationPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario(
      "16 Trader is sent to declaration completed page for a pre-lodge declaration where all details were completed initially"
    ) {

      When("I submit an IE015 Normal Prelodged Departure Declaration Complete")
      ApiHelper.insertXML("IE015 Normal Prelodged Departure Declaration Complete")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      And(
        "I click the Continue button on the presentation 'Confirmation needed to complete pre-lodged declaration' page"
      )
      PresentationNotificationConfirmationNeededPage.continueToNextPage()

      Then("Then I should be on the Presentation Notification 'Check your answers' page")
      ManagedFEPreLodgeCYAPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("17 Trader is able to see a control decision notification IE060 for a pre-lodged declaration") {

      When("I submit an IE015 Normal Prelodged Departure Declaration Complete")
      ApiHelper.insertXML("IE015 Normal Prelodged Departure Declaration Complete")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I submit an IE060 Control Decision Type 2")
      ApiHelper.insertXML("IE060 Control Decision Type 2")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View details link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View details", "25GB000246TK0E6WJ1")

      Then("I should be on the 'Intention to control - complete pre-lodged declaration' page")
      ManagedFEPreLodgedGoodsUnderControlPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("18 Trader is able to see a departure rejection WITH NO functional errors for a pre-lodged declaration") {

      When("I submit an IE015 Normal Prelodged Departure Declaration Complete")
      ApiHelper.insertXML("IE015 Normal Prelodged Departure Declaration Complete")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I submit an IE170 Presentation Notification PreLodge")
      ApiHelper.insertXML("IE170 Presentation Notification PreLodge")

      And("I submit an IE056 Rejection Of IE170 No Errors")
      ApiHelper.insertXML("IE056 Rejection Of IE170 No Errors")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View errors link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View errors", "25GB000246TK0E6WJ1")

      And("I click on the Complete pre-lodged declaration link on the 'Prelodged declaration errors' page")
      ManagedFEPrelodgedDeclarationErrorsPage.followDepartureLink("Complete pre-lodged declaration")

      Then("I should be on the 'Confirmation needed to complete pre-lodged declaration' page")
      ManagedFEConfirmationNeededToCompleteDeclarationPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("19 Trader is able to see a departure rejection WITH functional errors for a pre-lodged declaration") {

      When("I submit an IE015 Normal Prelodged Departure Declaration Complete")
      ApiHelper.insertXML("IE015 Normal Prelodged Departure Declaration Complete")

      And("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I submit an IE170 Presentation Notification PreLodge")
      ApiHelper.insertXML("IE170 Presentation Notification PreLodge")

      And("I submit an IE056 Rejection Of IE170 With Errors")
      ApiHelper.insertXML("IE056 Rejection Of IE170 With Errors")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the 'Manage your transit movements' page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the View errors link for LRN 25GB000246TK0E6WJ1 on the 'Departure declarations' page")
      ManagedFEDepartureDeclarationsPage.openDeparture("View errors", "25GB000246TK0E6WJ1")

      And("And I click on the Complete pre-lodged declaration link on the 'Review pre-lodged declaration errors' page")
      ManagedFEReviewPrelodgedDeclarationErrorsPage.followDepartureLink("Complete pre-lodged declaration")

      Then("I should be on the 'Confirmation needed to complete pre-lodged declaration' page")
      ManagedFEConfirmationNeededToCompleteDeclarationPage.loadPage()

      And("I sign out")
      CommonPage.signOut()
    }
  }
}

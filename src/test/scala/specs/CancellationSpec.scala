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
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import specpage.ManagedFEDepartureDeclarationsPage
import specpage.CancellationReasonPage
import specpage.CancellationRequestSentPage
import specpage.CommonPages.CommonPage
import specpage.ConfirmCancellationPage
import org.scalatest.GivenWhenThen

class CancellationSpec extends BaseSpec with GivenWhenThen {

  Feature("Cancellation frontend journey test") {

    Scenario("01 Trader is able to cancel a standard departure declaration") {

      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an IE015 Departure Declaration")
      ApiHelper.insertXML("IE015 Departure Declaration")

      Then("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      Then("I submit an IE028 MRN Allocated")
      ApiHelper.insertXML("IE028 MRN Allocated")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the Cancel declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page")
      ManagedFEDepartureDeclarationsPage.openDeparture("Cancel declaration", "25GB000246TK0E6WJ1")

      And("I choose radio option Yes on the Are you sure you want to cancel this declaration? page")
      ConfirmCancellationPage.confirmCancellation("Yes")

      And("I enter a cancellation reason, with a comma on the Why do you want to cancel this declaration? page")
      CancellationReasonPage.enterCancellationReason("a cancellation reason,")

      And("I click on the Check the status of departure declarations link on the Cancellation request sent page")
      CancellationRequestSentPage.viewDepartureDeclarations("Check the status of departure declarations")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 Trader is able to cancel a pre-lodged departure declaration") {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an IE015 Prelodged Departure Declaration")
      ApiHelper.insertXML("IE015 Prelodged Departure Declaration")

      Then("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And("I click on the Cancel declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page")
      ManagedFEDepartureDeclarationsPage.openDeparture("Cancel declaration", "25GB000246TK0E6WJ1")

      And("I choose radio option Yes on the Are you sure you want to cancel this declaration? page")
      ConfirmCancellationPage.confirmCancellation("Yes")

      And("I enter a cancellation reason, with a comma on the Why do you want to cancel this declaration? page")
      CancellationReasonPage.enterCancellationReason("a cancellation reason, with a comma")

      And("I click on the Check the status of departure declarations link on the Cancellation request sent page")
      CancellationRequestSentPage.viewDepartureDeclarations("Check the status of departure declarations")

      And("I sign out")
      CommonPage.signOut()

    }
  }

}

/*
 * Copyright 2023 HM Revenue & Customs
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

package specpage.Departures.PreTaskList

import specpage.CommonPages.*

object NewLocalReferenceNumberPage extends StringPage {

  override def title(args: String*): String = "What is the new Local Reference Number (LRN)?"

  def fillInput(): this.type = {
    val randomLRN = randomAlphaNumericString(15)
    fillInputById("value", randomLRN)
    println("LRN:::::::::::::::::::::::::::::::" + randomLRN)
    this
  }

  def fillLRN(): this.type = {
    val randomLRN = randomAlphaNumericString(15)
    fillInputById("value", randomLRN)
    println("LRN:::::::::::::::::::::::::::::::" + randomLRN)
    this
  }

  def enterRandomReference(): Unit =
    loadPage()
      .fillInput()
      .submitPage()

}

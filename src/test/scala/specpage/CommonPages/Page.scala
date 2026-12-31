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

package specpage.CommonPages

trait Page extends BasePage {

  def title(args: String*): String

  def loadPage(args: String*): this.type = {
    onPage(title(args: _*))
    this
  }

  def followLink(link: String, titleArgs: String*): Unit =
    loadPage(titleArgs*)
      .clickByPartialLinkText(link)

  def continueToNextPage(titleArgs: String*): Unit =
    loadPage(titleArgs*)
      .submitPage()

  private def onPage(expectedTitle: String): Unit =
    fluentWait.until(_.getTitle.contains(expectedTitle))

}

trait SelectablePage extends Page {

  def selectAndContinue(answer: String, titleArgs: String*): Unit =
    loadPage(titleArgs*)
      .select(answer)
      .submitPage()

  def select(answer: String): this.type

}

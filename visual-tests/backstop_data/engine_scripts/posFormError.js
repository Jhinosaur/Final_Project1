module.exports = async (page, scenario) => {

  await page.goto("https://tbcbank.ge/ka/pos-terminals/order/pos/1/1");

  await page.waitForLoadState("networkidle");

  const firstInput = page.locator("form input, form textarea").first();
  await firstInput.fill("spilo");
  await firstInput.press("Tab");

  await page.waitForTimeout(2000);
};
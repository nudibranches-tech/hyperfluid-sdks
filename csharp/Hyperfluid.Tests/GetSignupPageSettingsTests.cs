// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class GetSignupPageSettingsTests
{
    [Fact]
    public async Task ListSignupPageSettings()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"background_intensity\":-2147483648,\"intended_use_mode\":\"optional\",\"intended_use_options\":[{\"key\":\"sample\",\"label\":\"sample\"}],\"partner_logo_urls\":[\"sample\"],\"requester_kind_mode\":\"required\",\"requester_kind_options\":[{\"asks_org_name\":true,\"key\":\"sample\",\"label\":\"sample\"}],\"size_options\":[{\"description\":\"sample\",\"key\":\"sample\",\"title\":\"sample\"}],\"use_case_mode\":\"hidden\"}"
        );
        await mock.Client.GetSignupPageSettings.ListSignupPageSettingsAsync();
        Assert.Equal(new[] { "GET /api/v1/signup-page-settings" }, mock.Requests);
    }
}

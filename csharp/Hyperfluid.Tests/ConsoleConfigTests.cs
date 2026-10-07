// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ConsoleConfigTests
{
    [Fact]
    public async Task RetrieveConfig()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"app_version\":\"sample\",\"bifrost_api_url\":\"sample\",\"bifrost_sql_endpoint\":\"sample\",\"ceph_zones\":[{\"id\":\"sample\",\"name\":\"sample\"}],\"console_base_domain\":\"sample\",\"console_public_url\":\"sample\",\"console_service_account_client_id\":\"sample\",\"feature_flags\":[\"sapience_resources_enabled\"],\"llm_gateway_public_url\":\"sample\",\"managed_mail\":{\"enabled\":true},\"oidc_base_url\":\"sample\",\"oidc_expected_audiences\":[\"sample\"],\"sapience_api_url\":\"sample\"}"
        );
        await mock.Client.ConsoleConfig.RetrieveConfigAsync();
        Assert.Equal(new[] { "GET /api/v1/config" }, mock.Requests);
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccountTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"identity_providers\":[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enforced_by_platform\":true,\"linked\":true,\"suspended_by_platform\":false}],\"mfa_required\":true,\"otp_authenticators\":[{\"id\":\"sample\"}],\"username\":\"sample\"}"
        );
        await mock.Client.Account.RetrieveAsync();
        Assert.Equal(new[] { "GET /api/v1/users/me/account" }, mock.Requests);
    }

    [Fact]
    public async Task ListUsersConnectedApps()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"hfctl\",\"sessions\":[{\"current\":true,\"id\":\"sample\",\"last_access_at\":\"2023-12-31T23:59:59.999-05:30\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\"}]}]"
        );
        await mock.Client.Account.ListUsersConnectedAppsAsync();
        Assert.Equal(new[] { "GET /api/v1/users/me/connected-apps" }, mock.Requests);
    }

    [Fact]
    public async Task DisconnectMyApp()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Account.DisconnectMyAppAsync("app_id");
        Assert.Equal(new[] { "DELETE /api/v1/users/me/connected-apps/app_id" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteUserConnectedAppSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Account.DeleteUserConnectedAppSessionAsync("app_id", "session_id");
        Assert.Equal(new[] { "DELETE /api/v1/users/me/connected-apps/app_id/sessions/session_id" }, mock.Requests);
    }

    [Fact]
    public async Task UnlinkMyIdentityProvider()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Account.UnlinkMyIdentityProviderAsync("alias");
        Assert.Equal(new[] { "DELETE /api/v1/users/me/identity-providers/alias" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateUsersProfile()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Account.UpdateUsersProfileAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateAccountProfile>(
                "{\"first_name\":\"sample\",\"last_name\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "PUT /api/v1/users/me/profile" }, mock.Requests);
    }

    [Fact]
    public async Task ListUsersSessions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"clients\":[\"sample\"],\"current\":true,\"id\":\"sample\",\"last_access_at\":\"2023-12-31T23:59:59.999-05:30\",\"started_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Account.ListUsersSessionsAsync();
        Assert.Equal(new[] { "GET /api/v1/users/me/sessions" }, mock.Requests);
    }

    [Fact]
    public async Task RevokeMyOtherSessions()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"revoked\":-9007199254740993}");
        await mock.Client.Account.RevokeMyOtherSessionsAsync();
        Assert.Equal(new[] { "DELETE /api/v1/users/me/sessions" }, mock.Requests);
    }

    [Fact]
    public async Task RevokeMySession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Account.RevokeMySessionAsync("session_id");
        Assert.Equal(new[] { "DELETE /api/v1/users/me/sessions/session_id" }, mock.Requests);
    }
}

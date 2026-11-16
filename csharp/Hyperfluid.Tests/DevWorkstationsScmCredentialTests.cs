// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsScmCredentialTests
{
    [Fact]
    public async Task UpdateDevWorkstationScmCredential()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}"
        );
        await mock.Client.DevWorkstationsScmCredential.UpdateDevWorkstationScmCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ReplaceWorkstationScmCredentialRequest>(
                "{\"scm_secret_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CheckHealth()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"can_rotate_in_place\":false,\"checked_at\":\"2024-03-15T10:30:45.123+02:00\",\"provider\":\"sample\",\"refresh_observed\":true,\"remint_observed\":false,\"restart_observed\":false,\"source\":\"minted\",\"state\":\"expired\"}"
        );
        await mock.Client.DevWorkstationsScmCredential.CheckHealthAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/health" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RefreshScmCredential()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"requested_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.DevWorkstationsScmCredential.RefreshScmCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RefreshWorkstationScmCredentialRequest>("{}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/refresh" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ScmCredentialRestartDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"requested_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.DevWorkstationsScmCredential.ScmCredentialRestartDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/restart" },
            mock.Requests
        );
    }

    [Fact]
    public async Task VerifyScmToken()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"login_changed\":false,\"missing_scopes\":[\"sample\"],\"state\":\"valid\"}"
        );
        await mock.Client.DevWorkstationsScmCredential.VerifyScmTokenAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.VerifyScmTokenRequest>("{\"token\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/verify" },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertingMatrixBotsTests
{
    [Fact]
    public async Task ListOrganizationAlertingMatrixBots()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}]"
        );
        await mock.Client.AlertingMatrixBots.ListOrganizationAlertingMatrixBotsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationAlertingMatrixBot()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}"
        );
        await mock.Client.AlertingMatrixBots.CreateOrganizationAlertingMatrixBotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.MatrixBotBody>(
                "{\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"user_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationAlertingMatrixBot()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}"
        );
        await mock.Client.AlertingMatrixBots.RetrieveOrganizationAlertingMatrixBotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationAlertingMatrixBot()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}"
        );
        await mock.Client.AlertingMatrixBots.UpdateOrganizationAlertingMatrixBotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.MatrixBotBody>(
                "{\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"user_id\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationAlertingMatrixBot()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertingMatrixBots.DeleteOrganizationAlertingMatrixBotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ReloginOrganizationAlertingMatrixBot()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}"
        );
        await mock.Client.AlertingMatrixBots.ReloginOrganizationAlertingMatrixBotAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6/relogin",
            },
            mock.Requests
        );
    }
}

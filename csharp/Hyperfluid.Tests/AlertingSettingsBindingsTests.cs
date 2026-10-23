// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertingSettingsBindingsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"signal\":\"sample\"}]"
        );
        await mock.Client.AlertingSettings.Bindings.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertingSettings.Bindings.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
            PerseidMock.Decode<global::Hyperfluid.Models.SetBindingsBody>(
                "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal" },
            mock.Requests
        );
    }
}

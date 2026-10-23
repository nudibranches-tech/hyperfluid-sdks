// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertingSettingsThresholdsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}]"
        );
        await mock.Client.AlertingSettings.Thresholds.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}"
        );
        await mock.Client.AlertingSettings.Thresholds.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
            PerseidMock.Decode<global::Hyperfluid.Models.SetThresholdsBody>(
                "{\"critical_pct\":-2147483648,\"warning_pct\":123456789}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}"
        );
        await mock.Client.AlertingSettings.Thresholds.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal" },
            mock.Requests
        );
    }
}

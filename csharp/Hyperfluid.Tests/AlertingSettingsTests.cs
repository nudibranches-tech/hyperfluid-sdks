// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertingSettingsTests
{
    [Fact]
    public async Task ListOrganizationAlertingBindings()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"signal\":\"sample\"}]"
        );
        await mock.Client.AlertingSettings.ListOrganizationAlertingBindingsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationAlertingBinding()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertingSettings.UpdateOrganizationAlertingBindingAsync(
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

    [Fact]
    public async Task ListOrganizationAlertingChannels()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.AlertingSettings.ListOrganizationAlertingChannelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationAlertingChannel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.AlertingSettings.CreateOrganizationAlertingChannelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ChannelBody>("{\"kind\":\"email\",\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationAlertingChannel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.AlertingSettings.UpdateOrganizationAlertingChannelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ChannelBody>("{\"kind\":\"email\",\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationAlertingChannel()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertingSettings.DeleteOrganizationAlertingChannelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task TestOrganizationAlertingChannel()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertingSettings.TestOrganizationAlertingChannelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationAlertingEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"fired_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resource_id\":\"sample\",\"resource_name\":\"sample\",\"severity\":\"sample\",\"signal\":\"sample\",\"status\":\"sample\",\"value_pct\":0.1}]"
        );
        await mock.Client.AlertingSettings.ListOrganizationAlertingEventsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationAlertingThresholds()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}]"
        );
        await mock.Client.AlertingSettings.ListOrganizationAlertingThresholdsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationAlertingThreshold()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}"
        );
        await mock.Client.AlertingSettings.UpdateOrganizationAlertingThresholdAsync(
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
    public async Task DeleteOrganizationAlertingThreshold()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}"
        );
        await mock.Client.AlertingSettings.DeleteOrganizationAlertingThresholdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal"
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal" },
            mock.Requests
        );
    }
}

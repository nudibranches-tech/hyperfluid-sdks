// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AlertRulesTests
{
    [Fact]
    public async Task ListOrganizationAlertingAlertablePanels()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"panel_id\":\"sample\",\"resource_kind\":\"kafka\",\"title\":\"sample\",\"unit\":\"count\"}]"
        );
        await mock.Client.AlertRules.ListOrganizationAlertingAlertablePanelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationAlertingRules()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.AlertRules.ListOrganizationAlertingRulesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationAlertingRule()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.AlertRules.CreateOrganizationAlertingRuleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AlertRuleBody>(
                "{\"comparator\":\"lt\",\"panel_id\":\"sample\",\"resource_kind\":\"container_app\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationAlertingRule()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.AlertRules.UpdateOrganizationAlertingRuleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AlertRuleBody>(
                "{\"comparator\":\"lt\",\"panel_id\":\"sample\",\"resource_kind\":\"container_app\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationAlertingRule()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AlertRules.DeleteOrganizationAlertingRuleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}

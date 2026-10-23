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
            "[{\"panel_id\":\"sample\",\"resource_kind\":\"postgres\",\"title\":\"sample\",\"unit\":\"count\"}]"
        );
        await mock.Client.AlertRules.ListOrganizationAlertingAlertablePanelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels" },
            mock.Requests
        );
    }
}

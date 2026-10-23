// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SecuritySettingsTests
{
    [Fact]
    public async Task GetDataDockSecuritySettingsHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"read_only_mode\":false,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":true,\"table_label_matching\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Security.Settings.GetDataDockSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataDockSecuritySettingsHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"read_only_mode\":false,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":true,\"table_label_matching\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Security.Settings.UpdateDataDockSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDataDockSecuritySettingsBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetOrgSecuritySettingsHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"office_hours_enabled\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"zero_trust_mode\":false}"
        );
        await mock.Client.Security.Settings.GetOrgSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrgSecuritySettingsHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"office_hours_enabled\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"zero_trust_mode\":false}"
        );
        await mock.Client.Security.Settings.UpdateOrgSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateOrgSecuritySettingsBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }
}

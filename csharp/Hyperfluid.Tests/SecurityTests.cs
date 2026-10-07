// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SecurityTests
{
    [Fact]
    public async Task RetrieveContextProvider()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Security.RetrieveContextProviderAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateContextProvider()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Security.UpdateContextProviderAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateContextProviderBody>("{}")
        );
        Assert.Equal(new[] { "PUT /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task DeleteContextProvider()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Security.DeleteContextProviderAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task SyncContextProvider()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Security.SyncContextProviderAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6/sync" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveContextualRestriction()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Security.RetrieveContextualRestrictionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateContextualRestriction()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Security.UpdateContextualRestrictionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateContextualRestrictionBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteContextualRestriction()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Security.DeleteContextualRestrictionAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "DELETE /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6" },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetDataDockSecuritySettingsHandler()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Security.GetDataDockSecuritySettingsHandlerAsync(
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
            "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Security.UpdateDataDockSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDataDockSecuritySettingsBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrgContextProviders()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"providers\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Security.ListOrgContextProvidersAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrgContextProvider()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Security.CreateOrgContextProviderAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateContextProviderBody>(
                "{\"config\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"name\":\"sample\",\"provider_type\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrgContextualRestrictions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"restrictions\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}]}"
        );
        await mock.Client.Security.ListOrgContextualRestrictionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrgContextualRestriction()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Security.CreateOrgContextualRestrictionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateContextualRestrictionBody>(
                "{\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"name\":\"sample\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveEffective()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"office_hours_enabled\":false,\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"zero_trust_mode\":false}"
        );
        await mock.Client.Security.RetrieveEffectiveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/effective",
            },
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
        await mock.Client.Security.GetOrgSecuritySettingsHandlerAsync(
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
        await mock.Client.Security.UpdateOrgSecuritySettingsHandlerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateOrgSecuritySettingsBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrgUserContext()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"attribute_sources\":{\"alpha\":\"sample\"},\"attributes\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"user_id\":\"sample\"}"
        );
        await mock.Client.Security.RetrieveOrgUserContextAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "user_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/user_id/context" },
            mock.Requests
        );
    }
}

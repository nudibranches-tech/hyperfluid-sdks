// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TrinoConnectorsTests
{
    [Fact]
    public async Task ListOrganizationTrinoConnectors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"connector_kind\":\"sample\",\"docs_url\":\"sample\",\"family\":\"sample\",\"params_schema\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"supports_managed_credentials\":true}]"
        );
        await mock.Client.TrinoConnectors.ListOrganizationTrinoConnectorsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/trino/connectors" },
            mock.Requests
        );
    }
}

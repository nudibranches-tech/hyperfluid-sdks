// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManagedPostgreSqLsManagedPostgresqlsExtensionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"engine\":\"sample\",\"extensions\":[{\"available\":false,\"category\":\"sample\",\"depends_on\":[\"sample\"],\"description\":\"sample\",\"name\":\"sample\",\"network_egress\":true,\"requires_restart\":true}],\"uncatalogued\":[{\"name\":\"sample\",\"phase\":\"absent\"}]}"
        );
        await mock.Client.ManagedPostgreSqLs.ManagedPostgresqls.Extensions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ManagedPostgreSqLs.ManagedPostgresqls.Extensions.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetManagedPostgresqlExtensionsRequestBody>(
                "{\"extensions\":[{\"name\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions",
            },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OrgsTests
{
    [Fact]
    public async Task ListDataDocks()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"host\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"name\":\"sample\",\"port\":2147483647,\"refresh_interval\":-2147483648,\"service_account_id\":\"sample\",\"service_account_secret\":\"sample\",\"slug\":\"sample\",\"status\":\"Pending\",\"token_issuer_endpoint\":\"sample\"}]"
        );
        await mock.Client.Orgs.ListDataDocksAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks" }, mock.Requests);
    }

    [Fact]
    public async Task RefreshDataDocks()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"message\":\"sample\",\"refreshed_count\":123456789,\"total_count\":-2147483648}"
        );
        await mock.Client.Orgs.RefreshDataDocksAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/refresh" },
            mock.Requests
        );
    }
}

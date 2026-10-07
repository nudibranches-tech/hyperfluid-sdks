// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DataDocksTests
{
    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"host\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"port\":-123456789,\"refresh_interval\":123456789,\"slug\":\"sample\",\"status\":\"Online\"}"
        );
        await mock.Client.DataDocks.CreateCrdAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateDataDockRequestBody>(
                "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"slug\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/data-docks/crd" }, mock.Requests);
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"host\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"port\":-123456789,\"refresh_interval\":123456789,\"slug\":\"sample\",\"status\":\"Online\"}"
        );
        await mock.Client.DataDocks.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDataDockRequest>("{}")
        );
        Assert.Equal(new[] { "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"catalogs\":[{\"catalog_name\":\"sample\",\"schemas\":[{\"schema_name\":\"sample\",\"tables\":[{\"catalog_name\":\"sample\",\"columns\":[{\"data_type\":\"Timestamp\",\"name\":\"sample\"}],\"schema_name\":\"sample\",\"table_name\":\"sample\"}]}]}]}"
        );
        await mock.Client.DataDocks.RetrieveCatalogAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog" }, mock.Requests);
    }

    [Fact]
    public async Task RefreshCatalog()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DataDocks.RefreshCatalogAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DataDocks.DeleteCrdAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd" }, mock.Requests);
    }

    [Fact]
    public async Task Sleep()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DataDocks.SleepAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/sleep" }, mock.Requests);
    }

    [Fact]
    public async Task WakeUp()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DataDocks.WakeUpAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake-up" }, mock.Requests);
    }
}

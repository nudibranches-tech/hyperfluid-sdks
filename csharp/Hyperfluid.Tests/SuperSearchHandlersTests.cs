// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperSearchHandlersTests
{
    [Fact]
    public async Task SearchDataDock()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"results\":[{\"record\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"score\":-2.25,\"sources\":[\"sample\"]}],\"took_ms\":9007199254740993,\"total\":-9007199254740993}"
        );
        await mock.Client.SuperSearchHandlers.SearchDataDockAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DataDockSearchRequest>(
                "{\"catalog\":\"sample\",\"columns\":[\"sample\"],\"query\":\"sample\",\"schema\":\"sample\",\"table\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/search" }, mock.Requests);
    }
}

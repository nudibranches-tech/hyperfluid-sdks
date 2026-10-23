// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AtlasEntriesTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expected_revision\":9007199254740993,\"kind\":\"progress\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":9007199254740993,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Atlas.Entries.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AtlasSaveEntry>(
                "{\"expected_revision\":9007199254740993,\"kind\":\"progress\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"content\":{\"expected_revision\":9007199254740993,\"kind\":\"collection\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"revision\":9007199254740993}]"
        );
        await mock.Client.Atlas.Entries.ListHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history",
            },
            mock.Requests
        );
    }
}

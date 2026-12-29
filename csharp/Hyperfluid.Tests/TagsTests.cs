// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TagsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"tags\":[{\"kinds\":[{\"count\":-9007199254740993,\"kind\":\"virtual_machine\"}],\"tag\":\"sample\",\"total\":9007199254740993}],\"truncated\":true}"
        );
        await mock.Client.Tags.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags" }, mock.Requests);
    }

    [Fact]
    public async Task ListResources()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"id\":\"sample\",\"kind\":\"saved_query\",\"name\":\"sample\",\"scheduled\":true,\"tags\":[\"sample\"]}]}"
        );
        await mock.Client.Tags.ListResourcesAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/resources" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Rewrite()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"dry_run\":false,\"skipped\":[{\"count\":-9007199254740993,\"kind\":\"airflow\"}],\"updated\":[{\"count\":9007199254740993,\"kind\":\"backup_target\"}]}"
        );
        await mock.Client.Tags.RewriteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.TagRewriteRequest>(
                "{\"action\":\"merge\",\"from\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/rewrite" },
            mock.Requests
        );
    }
}

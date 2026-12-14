// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class YggdrasilChangesDescribeTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Describe.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Assistant()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Describe.AssistantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/assistant",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Drop()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Describe.DropAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DropDescribeRequest>("{\"ids\":[\"sample\"]}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/drop",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Keep()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"assistant\":{\"state\":\"reading\"},\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"counts\":{\"dropped\":123456789,\"from_files\":-2147483648,\"kept\":123456789,\"proposed\":-123456789},\"crawl\":{\"state\":\"captured\"},\"rows\":[{\"area\":\"interfaces\",\"by_ai\":false,\"id\":\"sample\",\"origin\":{\"source\":\"assistant\"},\"proposal\":{\"type\":\"item\",\"edit\":{\"capability\":\"sample\",\"kind\":\"journey\",\"op\":\"modify\"}},\"status\":\"dropped\",\"title\":\"sample\"}]}"
        );
        await mock.Client.Yggdrasil.Changes.Describe.KeepAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.KeepDescribeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/keep",
            },
            mock.Requests
        );
    }
}

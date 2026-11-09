// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ChangelogsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"entries\":[{\"acknowledged\":false,\"announce\":false,\"body_markdown\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_at\":\"2023-12-31T23:59:59.999-05:30\",\"title\":\"sample\",\"version\":\"sample\"}]}"
        );
        await mock.Client.Changelogs.ListAsync();
        Assert.Equal(new[] { "GET /api/v1/changelogs" }, mock.Requests);
    }

    [Fact]
    public async Task CreateAcknowledgement()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Changelogs.CreateAcknowledgementAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.AcknowledgeChangelogsRequest>(
                "{\"entry_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/changelogs/acknowledgements" }, mock.Requests);
    }
}

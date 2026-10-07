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
            "{\"entries\":[{\"announce\":false,\"body_markdown\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"title\":\"sample\",\"version\":\"sample\"}]}"
        );
        await mock.Client.Changelogs.ListAsync();
        Assert.Equal(new[] { "GET /api/v1/changelogs" }, mock.Requests);
    }
}

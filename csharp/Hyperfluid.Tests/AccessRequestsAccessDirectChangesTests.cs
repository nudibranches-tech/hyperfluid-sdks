// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AccessRequestsAccessDirectChangesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"changes\":[{\"actor_unknown\":true,\"change\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"untrusted_text\":{}}],\"unacknowledged\":-2147483648}"
        );
        await mock.Client.AccessRequests.Access.DirectChanges.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Acknowledge()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"actor_unknown\":false,\"change\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"untrusted_text\":{}}"
        );
        await mock.Client.AccessRequests.Access.DirectChanges.AcknowledgeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AcknowledgeDirectAccessChangeBody>("{\"note\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/acknowledge",
            },
            mock.Requests
        );
    }
}

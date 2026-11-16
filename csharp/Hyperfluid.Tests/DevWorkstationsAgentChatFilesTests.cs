// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatFilesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"name\":\"sample\",\"path\":\"sample\"}]");
        await mock.Client.DevWorkstationsAgentChat.Files.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files" },
            mock.Requests
        );
    }
}

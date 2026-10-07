// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsPreviewProxyTests
{
    [Fact]
    public async Task AuthorizePreview()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.DevWorkstationsPreviewProxy.AuthorizePreviewAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1" },
            mock.Requests
        );
    }
}

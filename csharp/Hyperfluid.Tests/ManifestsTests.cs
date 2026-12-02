// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ManifestsTests
{
    [Fact]
    public async Task Apply()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"results\":[{\"index\":-9007199254740993,\"outcome\":\"refused\"}]}"
        );
        await mock.Client.Manifests.ApplyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ApplyManifestsRequest>("{\"documents\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/manifests/apply",
            },
            mock.Requests
        );
    }
}

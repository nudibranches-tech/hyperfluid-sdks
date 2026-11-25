// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ImageTrustTests
{
    [Fact]
    public async Task CreateDigest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"signatures\":[{\"digest\":\"sample\",\"signed\":false,\"signers\":[\"sample\"]}]}"
        );
        await mock.Client.ImageTrust.CreateDigestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DigestSignaturesRequest>("{\"digests\":[\"sample\"]}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-trust/digests" },
            mock.Requests
        );
    }
}

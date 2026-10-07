// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VerifySignupRequestTests
{
    [Fact]
    public async Task VerifySignupRequest()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VerifySignupRequest.VerifySignupRequestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.VerifySignupRequestBody>("{\"code\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/signup-requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify" },
            mock.Requests
        );
    }
}

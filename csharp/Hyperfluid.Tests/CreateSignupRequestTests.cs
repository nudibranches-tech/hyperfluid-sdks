// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CreateSignupRequestTests
{
    [Fact]
    public async Task CreateSignupRequest()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"id\":\"00000000-0000-0000-0000-000000000000\"}");
        await mock.Client.CreateSignupRequest.CreateSignupRequestAsync(
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSignupRequestBody>(
                "{\"email\":\"alice@example.com\",\"intended_use\":\"production\",\"requested_size\":\"s\",\"requester_kind\":\"company\",\"use_case\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/signup-requests" }, mock.Requests);
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class S3SessionsTests
{
    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"internal_endpoint\":\"sample\",\"region\":\"sample\",\"secret_access_key\":\"sample\",\"session_token\":\"sample\",\"tenant\":\"sample\"}"
        );
        await mock.Client.S3Sessions.CreateAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-sessions" }, mock.Requests);
    }
}

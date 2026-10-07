// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FakerDeleteSchemaTests
{
    [Fact]
    public async Task DeleteDataContainerFakerSchema()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.FakerDeleteSchema.DeleteDataContainerFakerSchemaAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}

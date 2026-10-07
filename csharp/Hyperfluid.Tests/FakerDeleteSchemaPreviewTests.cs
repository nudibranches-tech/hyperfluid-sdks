// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class FakerDeleteSchemaPreviewTests
{
    [Fact]
    public async Task DeletePreviewDataContainerFakerSchema()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"crd_present\":false,\"downstream\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"fqn\":\"sample\",\"short_name\":\"sample\",\"warnings\":[{\"message\":\"sample\",\"severity\":\"warning\"}]}"
        );
        await mock.Client.FakerDeleteSchemaPreview.DeletePreviewDataContainerFakerSchemaAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/delete-preview",
            },
            mock.Requests
        );
    }
}

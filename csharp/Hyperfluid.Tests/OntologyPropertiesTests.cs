// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyPropertiesTests
{
    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.Properties.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.Properties.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdatePropertyDefinitionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyLinkTypesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Ontology.LinkTypes.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.LinkTypes.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateLinkTypeRequest>(
                "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"display_name\":\"sample\",\"source_object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"target_object_type_id\":\"00000000-0000-0000-0000-000000000000\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.LinkTypes.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.LinkTypes.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.LinkTypes.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateLinkTypeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyActionTypesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Ontology.ActionTypes.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.ActionTypes.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateActionTypeRequest>(
                "{\"api_name\":\"sample\",\"display_name\":\"sample\",\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"operation\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.ActionTypes.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.ActionTypes.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.ActionTypes.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateActionTypeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Execute()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"action_type_id\":\"00000000-0000-0000-0000-000000000000\",\"executed\":true,\"message\":\"sample\",\"operation\":\"sample\"}"
        );
        await mock.Client.Ontology.ActionTypes.ExecuteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ExecuteActionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute",
            },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyTests
{
    [Fact]
    public async Task ListActionTypes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Ontology.ListActionTypesAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateActionType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.CreateActionTypeAsync(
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
    public async Task RetrieveActionType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.RetrieveActionTypeAsync(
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
    public async Task DeleteActionType()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.DeleteActionTypeAsync(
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
    public async Task UpdateActionType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.UpdateActionTypeAsync(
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
    public async Task ExecuteActionType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"action_type_id\":\"00000000-0000-0000-0000-000000000000\",\"executed\":true,\"message\":\"sample\",\"operation\":\"sample\"}"
        );
        await mock.Client.Ontology.ExecuteActionTypeAsync(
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

    [Fact]
    public async Task Apply()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"link_types_created\":-9007199254740993,\"link_types_skipped\":9007199254740993,\"object_types_created\":-9007199254740993,\"object_types_skipped\":9007199254740993,\"properties_created\":-9007199254740993,\"properties_skipped\":9007199254740993}"
        );
        await mock.Client.Ontology.ApplyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ApplyOntologyProposalRequest>(
                "{\"catalog\":\"sample\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"proposal\":{\"object_types\":[{\"api_name\":\"sample\",\"backing_table\":\"sample\",\"display_name\":\"sample\",\"primary_key_column\":\"sample\",\"properties\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"source_column\":\"sample\"}]}]},\"schema\":\"sample\"}"
            )
        );
        Assert.Equal(new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply" }, mock.Requests);
    }

    [Fact]
    public async Task Assistant()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"answer\":\"sample\"}");
        await mock.Client.Ontology.AssistantAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AssistantRequest>("{\"question\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Generate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"object_types\":[{\"api_name\":\"sample\",\"backing_table\":\"sample\",\"display_name\":\"sample\",\"primary_key_column\":\"sample\",\"properties\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"source_column\":\"sample\"}]}]}"
        );
        await mock.Client.Ontology.GenerateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.GenerateOntologyRequest>(
                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListLinkTypes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.Ontology.ListLinkTypesAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateLinkType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.CreateLinkTypeAsync(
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
    public async Task RetrieveLinkType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.RetrieveLinkTypeAsync(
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
    public async Task DeleteLinkType()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.DeleteLinkTypeAsync(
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
    public async Task UpdateLinkType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.Ontology.UpdateLinkTypeAsync(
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

    [Fact]
    public async Task ListObjectTypes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]"
        );
        await mock.Client.Ontology.ListObjectTypesAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateObjectType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.CreateObjectTypeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateObjectTypeRequest>(
                "{\"api_name\":\"sample\",\"display_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveObjectType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"object_type\":{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"display_name\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"},\"properties\":[{\"api_name\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":true,\"is_title\":true,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Ontology.RetrieveObjectTypeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteObjectType()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.DeleteObjectTypeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateObjectType()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.UpdateObjectTypeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateObjectTypeRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListObjectTypeInstances()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}"
        );
        await mock.Client.Ontology.ListObjectTypeInstancesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveObjectTypeInstance()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Ontology.RetrieveObjectTypeInstanceAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "primary_key"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveObjectTypeInstanceLink()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}"
        );
        await mock.Client.Ontology.RetrieveObjectTypeInstanceLinkAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "primary_key",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateObjectTypeProperty()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.CreateObjectTypePropertyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreatePropertyDefinitionRequest>(
                "{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/properties",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteProperty()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Ontology.DeletePropertyAsync(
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
    public async Task UpdateProperty()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Ontology.UpdatePropertyAsync(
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

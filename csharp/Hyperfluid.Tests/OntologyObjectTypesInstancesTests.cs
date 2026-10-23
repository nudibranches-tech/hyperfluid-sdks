// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyObjectTypesInstancesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}"
        );
        await mock.Client.Ontology.ObjectTypes.Instances.ListAsync(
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
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
        );
        await mock.Client.Ontology.ObjectTypes.Instances.RetrieveAsync(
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
    public async Task RetrieveLink()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}"
        );
        await mock.Client.Ontology.ObjectTypes.Instances.RetrieveLinkAsync(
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
}

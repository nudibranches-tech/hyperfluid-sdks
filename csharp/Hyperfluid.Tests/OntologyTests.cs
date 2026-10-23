// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class OntologyTests
{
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
}

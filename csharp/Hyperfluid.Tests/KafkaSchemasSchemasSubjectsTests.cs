// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class KafkaSchemasSchemasSubjectsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"subjects\":[{\"compatibility\":\"FULL\",\"latest_version\":-2147483648,\"schema_type\":\"json\",\"subject\":\"sample\"}]}"
        );
        await mock.Client.KafkaSchemas.Schemas.Subjects.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCompatibility()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"level\":\"FORWARD\",\"subject\":\"sample\"}");
        await mock.Client.KafkaSchemas.Schemas.Subjects.UpdateCompatibilityAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            PerseidMock.Decode<global::Hyperfluid.Models.SetKafkaSchemaCompatibilityRequest>("{\"level\":\"FORWARD\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CheckKafkaCompatibility()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"is_compatible\":false,\"messages\":[\"sample\"]}"
        );
        await mock.Client.KafkaSchemas.Schemas.Subjects.CheckKafkaCompatibilityAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            PerseidMock.Decode<global::Hyperfluid.Models.CheckKafkaSchemaCompatibilityRequest>(
                "{\"schema\":\"sample\",\"schema_type\":\"protobuf\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility-check",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListVersions()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"versions\":[-2147483648]}");
        await mock.Client.KafkaSchemas.Schemas.Subjects.ListVersionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateVersion()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"id\":-2147483648}");
        await mock.Client.KafkaSchemas.Schemas.Subjects.CreateVersionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            PerseidMock.Decode<global::Hyperfluid.Models.RegisterKafkaSchemaRequest>(
                "{\"schema\":\"sample\",\"schema_type\":\"protobuf\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveVersion()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"id\":-2147483648,\"references\":[{\"name\":\"sample\",\"subject\":\"sample\",\"version\":-123456789}],\"schema\":\"sample\",\"schema_type\":\"protobuf\",\"subject\":\"sample\",\"version\":2147483647}"
        );
        await mock.Client.KafkaSchemas.Schemas.Subjects.RetrieveVersionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "subject",
            "version"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions/version",
            },
            mock.Requests
        );
    }
}

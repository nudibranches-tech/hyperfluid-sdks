// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SecretsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"current_path\":\"sample\",\"secrets\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"oci_registry_config\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}"
        );
        await mock.Client.Secrets.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets" }, mock.Requests);
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Secrets.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSecretRequestBody>(
                "{\"name\":\"sample\",\"secret_type\":\"plaintext\",\"value\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Count()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"count\":-9007199254740993}");
        await mock.Client.Secrets.CountAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/count" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTags()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        await mock.Client.Secrets.ListTagsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/tags" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Secrets.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Secrets.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateSecretRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Secrets.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveValue()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"name\":\"sample\",\"value\":{\"type\":\"plaintext\",\"value\":\"sample\"}}"
        );
        await mock.Client.Secrets.RetrieveValueAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6/value",
            },
            mock.Requests
        );
    }
}

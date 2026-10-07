// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AtlasTests
{
    [Fact]
    public async Task RetrieveOrganizationDocArticle()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"capability_ids\":[\"sample\"],\"id\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"path\":\"sample\",\"personas\":[\"sample\"],\"reading_minutes\":123456789,\"related\":[\"sample\"],\"services\":[\"sample\"],\"source_paths\":[\"sample\"],\"summary\":\"sample\",\"title\":\"sample\",\"verification\":{\"reviewed_at\":\"sample\",\"runtime_verified\":true,\"status\":\"sample\"},\"markdown\":\"sample\"}"
        );
        await mock.Client.Atlas.RetrieveOrganizationDocArticleAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "doc_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/articles/doc_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationDocAsset()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.Atlas.RetrieveOrganizationDocAssetAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "asset_id"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assets/asset_id" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DocsAssistantOrganization()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"answer\":\"sample\",\"sources\":[{\"document_id\":\"sample\",\"excerpt\":\"sample\",\"section_id\":\"sample\",\"title\":\"sample\"}],\"status\":\"no_sources\"}"
        );
        await mock.Client.Atlas.DocsAssistantOrganizationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AtlasAssistantRequest>("{\"question\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assistant" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationDocEntry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expected_revision\":9007199254740993,\"kind\":\"progress\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":9007199254740993,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Atlas.UpdateOrganizationDocEntryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AtlasSaveEntry>(
                "{\"expected_revision\":9007199254740993,\"kind\":\"progress\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationDocEntryHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"content\":{\"expected_revision\":9007199254740993,\"kind\":\"collection\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"revision\":9007199254740993}]"
        );
        await mock.Client.Atlas.ListOrganizationDocEntryHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationDocsManifest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"articles\":[{\"capability_ids\":[\"sample\"],\"id\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"path\":\"sample\",\"personas\":[\"sample\"],\"reading_minutes\":-123456789,\"related\":[\"sample\"],\"services\":[\"sample\"],\"source_paths\":[\"sample\"],\"summary\":\"sample\",\"title\":\"sample\",\"verification\":{\"reviewed_at\":\"sample\",\"runtime_verified\":true,\"status\":\"sample\"}}],\"personas\":[{\"id\":\"sample\",\"label\":{\"en\":\"sample\",\"fr\":\"sample\"},\"summary\":{\"en\":\"sample\",\"fr\":\"sample\"}}],\"schema_version\":-2147483648,\"version\":\"sample\"}"
        );
        await mock.Client.Atlas.RetrieveOrganizationDocsManifestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/manifest" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationDocs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"caller_id\":\"00000000-0000-0000-0000-000000000000\",\"can_publish\":true,\"entries\":[{\"expected_revision\":-9007199254740993,\"kind\":\"collection\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":-9007199254740993,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.Atlas.ListOrganizationDocsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/me" }, mock.Requests);
    }

    [Fact]
    public async Task DocsSearchOrganization()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"organization_content_available\":false,\"query\":\"sample\",\"results\":[{\"doc_id\":\"sample\",\"excerpt\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"score\":2147483647,\"section_id\":\"sample\",\"summary\":\"sample\",\"title\":\"sample\"}],\"total\":9007199254740993}"
        );
        await mock.Client.Atlas.DocsSearchOrganizationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AtlasSearchRequest>("{\"query\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/search" },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class TableClassificationsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"classifications\":[{\"ai_generated\":false,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"sensitivity\":\"restricted\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}"
        );
        await mock.Client.TableClassifications.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ai_generated\":true,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.TableClassifications.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateTableClassificationBody>(
                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"restricted\",\"table_fqdn\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AiClassify()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"classified_count\":-9007199254740993,\"failed_count\":9007199254740993,\"results\":[{\"compliance_tags\":[\"sample\"],\"confidence\":-2.25,\"reasoning\":\"sample\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\"}]}"
        );
        await mock.Client.TableClassifications.AiClassifyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AiClassifyRequestBody>(
                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"table_fqdns\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/ai-classify" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ai_classified_count\":-9007199254740993,\"classified_count\":9007199254740993,\"confidential_count\":-9007199254740993,\"financial_count\":9007199254740993,\"internal_count\":-9007199254740993,\"legal_count\":9007199254740993,\"manual_classified_count\":-9007199254740993,\"pci_count\":9007199254740993,\"phi_count\":-9007199254740993,\"pii_count\":9007199254740993,\"public_count\":-9007199254740993,\"restricted_count\":9007199254740993,\"total_tables\":-9007199254740993}"
        );
        await mock.Client.TableClassifications.ListStatsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/stats" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.TableClassifications.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"ai_generated\":true,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.TableClassifications.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateTableClassificationBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}

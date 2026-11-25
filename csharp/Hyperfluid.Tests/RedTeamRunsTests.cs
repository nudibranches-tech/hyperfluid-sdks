// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RedTeamRunsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}]"
        );
        await mock.Client.RedTeam.Runs.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}"
        );
        await mock.Client.RedTeam.Runs.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.StartRedTeamRunRequest>(
                "{\"profile\":\"standard\",\"repository_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs",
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
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}"
        );
        await mock.Client.RedTeam.Runs.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Cancel()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}"
        );
        await mock.Client.RedTeam.Runs.CancelAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDocument()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"body\":\"sample\",\"bytes\":123456789,\"kind\":\"needs_validation\",\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sha256\":\"sample\"}"
        );
        await mock.Client.RedTeam.Runs.RetrieveDocumentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "kind"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/documents/kind",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ExportFindings()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"findings\":[{\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"record\":{\"verdict\":\"confirmed\",\"conditions\":[{\"description\":\"sample\",\"kind\":\"third_party_dependency\"}],\"confidence\":{\"reason\":\"sample\",\"score\":\"high\"},\"description\":\"sample\",\"evidence\":[{\"description\":\"sample\",\"file\":\"sample\",\"line\":9007199254740993}],\"execution\":{\"attacker_perspective\":\"sample\",\"instructions\":[\"sample\"],\"observed_result\":\"sample\",\"payloads\":[\"sample\"]},\"fingerprint\":\"sample\",\"intended_behavior\":\"sample\",\"remediation\":{\"strategy\":\"sample\"},\"root_cause\":\"sample\",\"severity\":{\"impact\":{\"reason\":\"sample\",\"score\":\"medium\"},\"likelihood\":{\"reason\":\"sample\",\"score\":\"critical\"},\"overall_severity\":\"informational\"},\"title\":\"sample\",\"trace\":[{\"description\":\"sample\",\"file\":\"sample\",\"kind\":\"entrypoint\",\"line\":-9007199254740993,\"scope\":\"sample\"}]},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"title\":\"sample\",\"verdict\":\"rejected\"}],\"format\":\"sample\",\"method\":\"sample\",\"run\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"git_ref\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"lineage\":\"tracked\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"repository_url\":\"sample\",\"status\":\"pending\"},\"version\":-2147483648}"
        );
        await mock.Client.RedTeam.Runs.ExportFindingsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/findings",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ExportSarif()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}"
        );
        await mock.Client.RedTeam.Runs.ExportSarifAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/sarif",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListValidationErrors()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"errors\":[{\"pointer\":\"sample\",\"rule\":\"invalid_enum\"}],\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"total\":-2147483648}"
        );
        await mock.Client.RedTeam.Runs.ListValidationErrorsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/validation-errors",
            },
            mock.Requests
        );
    }
}

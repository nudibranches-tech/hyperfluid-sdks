// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RedTeamFindingsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}]"
        );
        await mock.Client.RedTeam.Findings.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings",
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
            "{\"identity\":{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"},\"occurrences\":[{\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"record\":{\"verdict\":\"confirmed\",\"conditions\":[{\"description\":\"sample\",\"kind\":\"user_interaction\"}],\"confidence\":{\"reason\":\"sample\",\"score\":\"medium\"},\"description\":\"sample\",\"evidence\":[{\"description\":\"sample\",\"file\":\"sample\",\"line\":-9007199254740993}],\"execution\":{\"attacker_perspective\":\"sample\",\"instructions\":[\"sample\"],\"observed_result\":\"sample\",\"payloads\":[\"sample\"]},\"fingerprint\":\"sample\",\"intended_behavior\":\"sample\",\"remediation\":{\"strategy\":\"sample\"},\"root_cause\":\"sample\",\"severity\":{\"impact\":{\"reason\":\"sample\",\"score\":\"informational\"},\"likelihood\":{\"reason\":\"sample\",\"score\":\"critical\"},\"overall_severity\":\"medium\"},\"title\":\"sample\",\"trace\":[{\"description\":\"sample\",\"file\":\"sample\",\"kind\":\"sink\",\"line\":-9007199254740993,\"scope\":\"sample\"}]},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"title\":\"sample\",\"verdict\":\"needs_validation\"}]}"
        );
        await mock.Client.RedTeam.Findings.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"actor_kind\":\"system\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"identity_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"verdict_change\",\"to_state\":\"fixed\"}]"
        );
        await mock.Client.RedTeam.Findings.ListEventsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOwnerValidation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}"
        );
        await mock.Client.RedTeam.Findings.UpdateOwnerValidationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RedTeamOwnerValidationRequest>("{\"validated\":true}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/owner-validation",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}"
        );
        await mock.Client.RedTeam.Findings.RetestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/retest",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateTriage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}"
        );
        await mock.Client.RedTeam.Findings.UpdateTriageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.RedTeamTriageRequest>("{\"state\":\"false_positive\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/triage",
            },
            mock.Requests
        );
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="RedTeamFindingsApi.ListAsync"/>.</summary>
public sealed record RedTeamFindingsListOptions
{
    /// <summary>The <c>repository_id</c> query parameter.</summary>
    public Guid? RepositoryId { get; init; }

    /// <summary>The <c>verdict</c> query parameter.</summary>
    public Verdict? Verdict { get; init; }

    /// <summary>The <c>triage_state</c> query parameter.</summary>
    public RedTeamTriageState? TriageState { get; init; }
}

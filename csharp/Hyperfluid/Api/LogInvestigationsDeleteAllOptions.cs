// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="LogInvestigationsApi.DeleteAllAsync"/>.</summary>
public sealed record LogInvestigationsDeleteAllOptions
{
    /// <summary>
    /// Only the runs of this member (their OIDC subject).
    /// </summary>
    public string? OwnerId { get; init; }

    /// <summary>
    /// Only the runs created before this instant.
    /// </summary>
    public DateTimeOffset? Before { get; init; }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuditLogsSecurityDecisionsApi.RetrieveSummaryAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record AuditLogsSecurityDecisionsRetrieveSummaryOptions
{
    /// <summary>
    /// Start timestamp (ISO 8601)
    /// </summary>
    public required string From { get; init; }

    /// <summary>
    /// End timestamp (ISO 8601)
    /// </summary>
    public required string To { get; init; }
}

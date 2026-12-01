// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TokenUsageApi.ListOrganizationSapienceAiUsageTimeseriesAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions
{
    /// <summary>
    /// Start of the window, RFC 3339.
    /// </summary>
    public required DateTimeOffset From { get; init; }

    /// <summary>
    /// End of the window (exclusive), RFC 3339, after <c>from</c>. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    /// </summary>
    public required DateTimeOffset To { get; init; }

    /// <summary>
    /// Comma-separated model names, matched exactly.
    /// </summary>
    public string? Models { get; init; }

    /// <summary>
    /// With <c>principal_id</c>: restrict to one principal.
    /// </summary>
    public AiUsagePrincipalType? PrincipalType { get; init; }

    /// <summary>The <c>principal_id</c> query parameter.</summary>
    public string? PrincipalId { get; init; }

    /// <summary>The <c>group_by</c> query parameter.</summary>
    public required OrgAiUsageGroupBy GroupBy { get; init; }

    /// <summary>
    /// Series kept before the rest is summed into <c>__other__</c>: 1 to 20,
    /// default 8.
    /// </summary>
    public int? Limit { get; init; }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PipelinesApi.ListAsync"/>.</summary>
public sealed record PipelinesListOptions
{
    /// <summary>
    /// Zero-based page index. Absent or omitted defaults to the first page.
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size, clamped to <c>[1, 200]</c>. Absent defaults to 50.
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Case-insensitive substring match on the pipeline name. Absent matches
    /// every name.
    /// </summary>
    public string? Search { get; init; }

    /// <summary>
    /// Filter by suspend state. Absent behaves like <c>all</c>.
    /// </summary>
    public PipelineStatusFilter? Status { get; init; }

    /// <summary>
    /// Restrict to one harbor of this organization (exact match). Absent
    /// matches every pipeline in the org.
    /// </summary>
    public Guid? HarborId { get; init; }
}

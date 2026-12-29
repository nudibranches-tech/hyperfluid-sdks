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
    /// Exact, case-sensitive match on the pipeline name. Pipelines of two
    /// harbors may share a name: add <c>harbor_id</c> to name one of them. Absent
    /// matches every name.
    /// </summary>
    public string? Name { get; init; }

    /// <summary>
    /// Filter by suspend state. Absent behaves like <c>all</c>.
    /// </summary>
    public PipelineStatusFilter? Status { get; init; }

    /// <summary>
    /// Restrict to one harbor of this organization (exact match). Absent
    /// matches every pipeline in the org. The request is authorized against
    /// this harbor when it is given and against the whole organization when it
    /// is not, so a grant scoped to one harbor admits only a request that names
    /// that harbor.
    /// </summary>
    public Guid? HarborId { get; init; }

    /// <summary>
    /// Column to order by. Absent keeps the default, newest pipeline first
    /// (<c>created_at</c> descending).
    /// </summary>
    public PipelineSort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }
}

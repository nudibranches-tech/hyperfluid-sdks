// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.ListHarborTinyQueryQueriesAsync"/>.</summary>
public sealed record PetiteRequeteListHarborTinyQueryQueriesOptions
{
    /// <summary>
    /// Filter by Data Dock
    /// </summary>
    public Guid? DataDockId { get; init; }

    /// <summary>
    /// Filter: private or team
    /// </summary>
    public string? Visibility { get; init; }

    /// <summary>
    /// Search in title/description
    /// </summary>
    public string? Search { get; init; }

    /// <summary>
    /// Only my queries
    /// </summary>
    public bool? Mine { get; init; }

    /// <summary>
    /// true: only scheduled queries, false: only unscheduled ones
    /// </summary>
    public bool? Scheduled { get; init; }

    /// <summary>
    /// true: only queries failing 3+ runs in a row
    /// </summary>
    public bool? Failing { get; init; }

    /// <summary>
    /// true: only paused schedules, false: only live ones
    /// </summary>
    public bool? Suspended { get; init; }

    /// <summary>
    /// true: only schedules that have never attempted a run
    /// </summary>
    public bool? NeverRun { get; init; }

    /// <summary>
    /// Column to order by. Absent defaults to updated_at descending.
    /// </summary>
    public SavedQuerySort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored without <c>sort</c>. Defaults to asc.
    /// </summary>
    public SortDir? Dir { get; init; }

    /// <summary>
    /// Zero-based page index. Absent defaults to the first page.
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size, clamped to [1, 200]. Absent defaults to 50.
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (<c>?tags=a&amp;tags=b</c>). Absent, or only empty
    /// values: no tag filter.
    /// </summary>
    public List<string>? Tags { get; init; }
}

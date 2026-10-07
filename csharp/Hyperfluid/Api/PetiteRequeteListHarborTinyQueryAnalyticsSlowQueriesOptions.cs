// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.ListHarborTinyQueryAnalyticsSlowQueriesAsync"/>.</summary>
public sealed record PetiteRequeteListHarborTinyQueryAnalyticsSlowQueriesOptions
{
    /// <summary>
    /// Time range: 1h, 6h, 24h, 7d, 30d (default 24h)
    /// </summary>
    public string? TimeRange { get; init; }

    /// <summary>
    /// Filter by Data Dock
    /// </summary>
    public Guid? DataDockId { get; init; }

    /// <summary>
    /// Max results (default 10, max 50)
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Sort by: execution_time, peak_memory, bytes_scanned
    /// </summary>
    public string? SortBy { get; init; }
}

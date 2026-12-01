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
    /// Trailing window: 1h, 6h, 24h, 7d, 30d (default 24h). Not combined with <c>from</c>/<c>to</c>
    /// </summary>
    public string? TimeRange { get; init; }

    /// <summary>
    /// Start of an explicit window, RFC 3339. Given with <c>to</c>
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// End of an explicit window (exclusive), RFC 3339, after <c>from</c>, used as sent. <c>from</c> is fitted to the newest 30 days before it and to at least one step
    /// </summary>
    public DateTimeOffset? To { get; init; }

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

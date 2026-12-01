// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="TokenUsageTimeseriesApi.ListByPrincipalAsync"/>.</summary>
public sealed record TokenUsageTimeseriesListByPrincipalOptions
{
    /// <summary>
    /// Trailing window ending now. Not combined with <c>from</c>/<c>to</c>.
    /// </summary>
    public MetricsRange? Range { get; init; }

    /// <summary>
    /// Start of the window, RFC 3339. Given with <c>to</c>.
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// End of the window (exclusive), RFC 3339, after <c>from</c>. The window is fitted
    /// (read up to now, its newest 400 days) and echoed by the answer.
    /// </summary>
    public DateTimeOffset? To { get; init; }

    /// <summary>
    /// Force a store. Without it, the live one answers when it still holds the
    /// whole window, the hourly rollup otherwise.
    /// </summary>
    public UsageSource? Source { get; init; }
}

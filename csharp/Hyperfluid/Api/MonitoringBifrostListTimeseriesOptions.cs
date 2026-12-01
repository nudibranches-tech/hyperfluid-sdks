// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="MonitoringBifrostApi.ListTimeseriesAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record MonitoringBifrostListTimeseriesOptions
{
    /// <summary>
    /// Trailing window ending now (default <c>1h</c>). Not combined with <c>from</c>/<c>to</c>.
    /// </summary>
    public MetricsRange? Range { get; init; }

    /// <summary>
    /// Start of an explicit window, RFC 3339. Given with <c>to</c>.
    /// </summary>
    public DateTimeOffset? From { get; init; }

    /// <summary>
    /// End of an explicit window, RFC 3339, after <c>from</c>. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    /// </summary>
    public DateTimeOffset? To { get; init; }

    /// <summary>The <c>metric</c> query parameter.</summary>
    public required TimeseriesMetric Metric { get; init; }
}

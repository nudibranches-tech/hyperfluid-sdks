// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="MonitoringApi.ListFlinkDeploymentLogsAsync"/>.</summary>
public sealed record MonitoringListFlinkDeploymentLogsOptions
{
    /// <summary>The <c>range</c> query parameter.</summary>
    public MetricsRange? Range { get; init; }

    /// <summary>
    /// Optional free-text search term, matched against the log message. Interpreted according to <c>search_mode</c>.
    /// </summary>
    public string? Search { get; init; }

    /// <summary>
    /// How to interpret <c>search</c>: <c>text</c> (default, case-insensitive substring)
    /// or <c>regex</c> (a validated RE2 pattern). Ignored when <c>search</c> is empty.
    /// </summary>
    public SearchMode? SearchMode { get; init; }

    /// <summary>
    /// Optional exact <c>kubernetes.pod_name</c> source filter (one entry from the
    /// <c>sources</c> facet). Validated as a plausible k8s name and embedded as an
    /// exact <c>:=</c> filter.
    /// </summary>
    public string? Pod { get; init; }

    /// <summary>
    /// Optional exact <c>kubernetes.container_name</c> source filter (one entry from
    /// the <c>sources</c> facet). Validated as a plausible k8s name and embedded as
    /// an exact <c>:=</c> filter.
    /// </summary>
    public string? Container { get; init; }

    /// <summary>
    /// Optional CRI stream filter (<c>stdout</c> | <c>stderr</c>).
    /// </summary>
    public LogStream? Stream { get; init; }

    /// <summary>
    /// Optional severity filter.
    /// </summary>
    public LogLevel? Level { get; init; }

    /// <summary>
    /// Optional custom window start (unix epoch SECONDS, 1970 to the year
    /// 3000). When BOTH <c>start</c> and <c>end</c> are provided they define the query
    /// window and <c>range</c> is ignored; otherwise <c>range</c> applies. The effective
    /// (possibly org-retention-clamped) window is echoed back in the response
    /// <c>start</c>/<c>end</c> fields.
    /// </summary>
    public long? Start { get; init; }

    /// <summary>
    /// Optional custom window end (unix epoch SECONDS). See <c>start</c>. The window
    /// is fitted: read up to now, to its newest 30 days, at least a minute.
    /// </summary>
    public long? End { get; init; }

    /// <summary>
    /// Maximum number of entries to return (clamped to 1..=1000, default 500).
    /// </summary>
    public int? Limit { get; init; }

    /// <summary>
    /// Which parts of the answer to compute: <c>all</c> (default), <c>entries</c> (one
    /// query; <c>sources</c> and <c>histogram</c> are empty and <c>skipped</c>) or <c>facets</c>
    /// (the two facet queries; <c>entries</c> is empty and <c>skipped</c>). The answer's
    /// <c>parts</c> field says what each part holds.
    /// </summary>
    public LogsInclude? Include { get; init; }

    /// <summary>
    /// Only the pods of this component: <c>jobmanager</c> or <c>taskmanager</c>. Omitted: every pod
    /// of the deployment.
    /// </summary>
    public FlinkComponent? Component { get; init; }

    /// <summary>
    /// The number of newest lines to return (clamped to 1..=1000). Takes the place of the
    /// shared <c>limit</c> when both are given and is the smaller of the two.
    /// </summary>
    public int? Tail { get; init; }
}

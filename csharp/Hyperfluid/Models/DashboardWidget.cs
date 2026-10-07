// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A widget takes its data from exactly one source (text widgets, which carry
/// markdown only, from none):
/// - SQL: <c>data_dock_id</c> + <c>sql</c>, run through Bifrost as the viewer;
/// - app metrics: <c>container_app_id</c> + <c>promql</c>, run against the app's own
///   custom metrics through the tenant-scoped monitoring API (ADR-0051).
/// </summary>
/// <remarks>
/// The source is a set of optional fields rather than a tagged enum so every
/// widget already stored in <c>dashboards.widgets</c> (top-level <c>data_dock_id</c> and
/// <c>sql</c>) deserialises untouched, with no migration and no <c>#[serde(untagged)]</c>
/// fallback. [<c>DashboardWidget::source</c>] gives the typed view; <c>spec.rs</c>
/// enforces "exactly one source" on save.
/// </remarks>
public sealed partial record DashboardWidget
{
    /// <summary>The <c>chart</c> property.</summary>
    [JsonPropertyName("chart")]
    public required WidgetChart Chart { get; init; }

    /// <summary>
    /// Metrics source: the Container App whose custom metrics the widget
    /// charts. Must belong to the dashboard's organization and Harbor.
    /// </summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>
    /// SQL source: the Data Dock the widget's SQL runs against (via Bifrost,
    /// as the viewer). Absent on metrics and text widgets.
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public Guid? DataDockId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>layout</c> property.</summary>
    [JsonPropertyName("layout")]
    public required WidgetLayout Layout { get; init; }

    /// <summary>
    /// Metrics source: a PromQL expression (at most 2000 characters), confined
    /// server-side to the app's own series.
    /// </summary>
    [JsonPropertyName("promql")]
    public string? Promql { get; init; }

    /// <summary>
    /// SQL source: a single SELECT statement (Trino SQL). Validated at save AND
    /// at execution — the widget of a shared dashboard must never run writes.
    /// Empty on metrics and text widgets.
    /// </summary>
    [JsonPropertyName("sql")]
    public string? Sql { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DashboardWidget? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Chart, other.Chart)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Layout, other.Layout)
        && global::Hyperfluid.Equality.Equal(Promql, other.Promql)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Chart));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Layout));
        hash.Add(global::Hyperfluid.Equality.Hash(Promql));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One sweep of a catalog.
/// </summary>
public sealed partial record IcebergHealthScan
{
    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>data_container_id</c> property.</summary>
    [JsonPropertyName("data_container_id")]
    public required Guid DataContainerId { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public required DateTimeOffset StartedAt { get; init; }

    /// <summary>
    /// <c>running</c>, <c>Success</c>, <c>PartialFailure</c>, <c>Failed</c> or <c>Aborted</c>.
    /// </summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>tables_failed</c> property.</summary>
    [JsonPropertyName("tables_failed")]
    public required int TablesFailed { get; init; }

    /// <summary>The <c>tables_scanned</c> property.</summary>
    [JsonPropertyName("tables_scanned")]
    public required int TablesScanned { get; init; }

    /// <summary>
    /// <c>None</c> until the sweep has finished listing the catalog.
    /// </summary>
    [JsonPropertyName("tables_total")]
    public int? TablesTotal { get; init; }

    /// <summary>The <c>triggered_by</c> property.</summary>
    [JsonPropertyName("triggered_by")]
    public Guid? TriggeredBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergHealthScan? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TablesFailed, other.TablesFailed)
        && global::Hyperfluid.Equality.Equal(TablesScanned, other.TablesScanned)
        && global::Hyperfluid.Equality.Equal(TablesTotal, other.TablesTotal)
        && global::Hyperfluid.Equality.Equal(TriggeredBy, other.TriggeredBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesScanned));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggeredBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BifrostEventDto</c> object.</summary>
public sealed partial record BifrostEventDto
{
    /// <summary>The <c>bytes_scanned</c> property.</summary>
    [JsonPropertyName("bytes_scanned")]
    public long? BytesScanned { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public Guid? DataDockId { get; init; }

    /// <summary>The <c>duration_ms</c> property.</summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>The <c>error_type</c> property.</summary>
    [JsonPropertyName("error_type")]
    public string? ErrorType { get; init; }

    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public string? PrincipalId { get; init; }

    /// <summary>The <c>principal_name</c> property.</summary>
    [JsonPropertyName("principal_name")]
    public string? PrincipalName { get; init; }

    /// <summary>The <c>principal_type</c> property.</summary>
    [JsonPropertyName("principal_type")]
    public string? PrincipalType { get; init; }

    /// <summary>The <c>protocol</c> property.</summary>
    [JsonPropertyName("protocol")]
    public string? Protocol { get; init; }

    /// <summary>The <c>query_fingerprint</c> property.</summary>
    [JsonPropertyName("query_fingerprint")]
    public string? QueryFingerprint { get; init; }

    /// <summary>The <c>query_id</c> property.</summary>
    [JsonPropertyName("query_id")]
    public string? QueryId { get; init; }

    /// <summary>The <c>rows_returned</c> property.</summary>
    [JsonPropertyName("rows_returned")]
    public long? RowsReturned { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public string? Status { get; init; }

    /// <summary>The <c>table</c> property.</summary>
    [JsonPropertyName("table")]
    public string? Table { get; init; }

    /// <summary>
    /// RFC3339 timestamp.
    /// </summary>
    [JsonPropertyName("ts")]
    public required string Ts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostEventDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BytesScanned, other.BytesScanned)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(ErrorType, other.ErrorType)
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalName, other.PrincipalName)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(QueryFingerprint, other.QueryFingerprint)
        && global::Hyperfluid.Equality.Equal(QueryId, other.QueryId)
        && global::Hyperfluid.Equality.Equal(RowsReturned, other.RowsReturned)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Table, other.Table)
        && global::Hyperfluid.Equality.Equal(Ts, other.Ts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BytesScanned));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorType));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryFingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(RowsReturned));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Table));
        hash.Add(global::Hyperfluid.Equality.Hash(Ts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

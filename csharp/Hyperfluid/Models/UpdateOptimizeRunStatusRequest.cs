// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateOptimizeRunStatusRequest</c> object.</summary>
public sealed partial record UpdateOptimizeRunStatusRequest
{
    /// <summary>The <c>duration_ms</c> property.</summary>
    [JsonPropertyName("duration_ms")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<long?>))]
    public MaybeUnset<long?> DurationMs { get; init; }

    /// <summary>The <c>errors</c> property.</summary>
    [JsonPropertyName("errors")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<JsonNode>?>))]
    public MaybeUnset<IReadOnlyList<JsonNode>?> Errors { get; init; }

    /// <summary>The <c>logs</c> property.</summary>
    [JsonPropertyName("logs")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Logs { get; init; }

    /// <summary>The <c>metrics</c> property.</summary>
    [JsonPropertyName("metrics")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<OptimizeRunMetrics?>))]
    public MaybeUnset<OptimizeRunMetrics?> Metrics { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>table_results</c> property.</summary>
    [JsonPropertyName("table_results")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<OptimizeTableResult>?>))]
    public MaybeUnset<IReadOnlyList<OptimizeTableResult>?> TableResults { get; init; }

    /// <summary>The <c>tables_failed</c> property.</summary>
    [JsonPropertyName("tables_failed")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> TablesFailed { get; init; }

    /// <summary>The <c>tables_processed</c> property.</summary>
    [JsonPropertyName("tables_processed")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> TablesProcessed { get; init; }

    /// <summary>The <c>tables_succeeded</c> property.</summary>
    [JsonPropertyName("tables_succeeded")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> TablesSucceeded { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateOptimizeRunStatusRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(Errors, other.Errors)
        && global::Hyperfluid.Equality.Equal(Logs, other.Logs)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TableResults, other.TableResults)
        && global::Hyperfluid.Equality.Equal(TablesFailed, other.TablesFailed)
        && global::Hyperfluid.Equality.Equal(TablesProcessed, other.TablesProcessed)
        && global::Hyperfluid.Equality.Equal(TablesSucceeded, other.TablesSucceeded)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Errors));
        hash.Add(global::Hyperfluid.Equality.Hash(Logs));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TableResults));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesProcessed));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesSucceeded));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

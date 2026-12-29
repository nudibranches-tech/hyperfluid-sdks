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
/// The limits that apply, every field set.
/// </summary>
public sealed partial record McpEffectiveLimits
{
    /// <summary>The <c>argument_bytes</c> property.</summary>
    [JsonPropertyName("argument_bytes")]
    public required long ArgumentBytes { get; init; }

    /// <summary>The <c>call_duration_seconds</c> property.</summary>
    [JsonPropertyName("call_duration_seconds")]
    public required int CallDurationSeconds { get; init; }

    /// <summary>The <c>in_flight_per_key</c> property.</summary>
    [JsonPropertyName("in_flight_per_key")]
    public required int InFlightPerKey { get; init; }

    /// <summary>The <c>in_flight_per_organization</c> property.</summary>
    [JsonPropertyName("in_flight_per_organization")]
    public required int InFlightPerOrganization { get; init; }

    /// <summary>
    /// Calls at once on this server for one organization.
    /// </summary>
    [JsonPropertyName("in_flight_per_server")]
    public required int InFlightPerServer { get; init; }

    /// <summary>The <c>result_bytes</c> property.</summary>
    [JsonPropertyName("result_bytes")]
    public required long ResultBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpEffectiveLimits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArgumentBytes, other.ArgumentBytes)
        && global::Hyperfluid.Equality.Equal(CallDurationSeconds, other.CallDurationSeconds)
        && global::Hyperfluid.Equality.Equal(InFlightPerKey, other.InFlightPerKey)
        && global::Hyperfluid.Equality.Equal(InFlightPerOrganization, other.InFlightPerOrganization)
        && global::Hyperfluid.Equality.Equal(InFlightPerServer, other.InFlightPerServer)
        && global::Hyperfluid.Equality.Equal(ResultBytes, other.ResultBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArgumentBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(CallDurationSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlightPerKey));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlightPerOrganization));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlightPerServer));
        hash.Add(global::Hyperfluid.Equality.Hash(ResultBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

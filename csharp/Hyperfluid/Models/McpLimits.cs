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
/// Limits an entry or a server declares. An absent field is inherited.
/// </summary>
public sealed partial record McpLimits
{
    /// <summary>The <c>argumentBytes</c> property.</summary>
    [JsonPropertyName("argumentBytes")]
    public long? ArgumentBytes { get; init; }

    /// <summary>The <c>callDurationSeconds</c> property.</summary>
    [JsonPropertyName("callDurationSeconds")]
    public int? CallDurationSeconds { get; init; }

    /// <summary>The <c>inFlightPerKey</c> property.</summary>
    [JsonPropertyName("inFlightPerKey")]
    public int? InFlightPerKey { get; init; }

    /// <summary>The <c>inFlightPerOrganization</c> property.</summary>
    [JsonPropertyName("inFlightPerOrganization")]
    public int? InFlightPerOrganization { get; init; }

    /// <summary>
    /// Calls in flight on this server for one organization.
    /// </summary>
    [JsonPropertyName("inFlightPerServer")]
    public int? InFlightPerServer { get; init; }

    /// <summary>The <c>resultBytes</c> property.</summary>
    [JsonPropertyName("resultBytes")]
    public long? ResultBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpLimits? other) =>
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

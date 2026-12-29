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
/// How many flows were dropped for one reason.
/// </summary>
public sealed partial record DropReasonCount
{
    /// <summary>The <c>flows</c> property.</summary>
    [JsonPropertyName("flows")]
    public required long Flows { get; init; }

    /// <summary>
    /// The end of the last window with a drop of this reason.
    /// </summary>
    [JsonPropertyName("last_seen")]
    public DateTimeOffset? LastSeen { get; init; }

    /// <summary>
    /// The reason is a policy denial: the drop a missing link causes.
    /// </summary>
    [JsonPropertyName("policy_denied")]
    public required bool PolicyDenied { get; init; }

    /// <summary>
    /// The reason as the network layer names it. A client translates the ones it knows and shows
    /// the raw value otherwise.
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DropReasonCount? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Flows, other.Flows)
        && global::Hyperfluid.Equality.Equal(LastSeen, other.LastSeen)
        && global::Hyperfluid.Equality.Equal(PolicyDenied, other.PolicyDenied)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Flows));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeen));
        hash.Add(global::Hyperfluid.Equality.Hash(PolicyDenied));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

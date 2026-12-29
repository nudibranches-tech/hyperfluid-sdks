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
/// Calls by how they ended. Refusals are in <c>calls</c>.
/// </summary>
public sealed partial record McpCallCounts
{
    /// <summary>The <c>calls</c> property.</summary>
    [JsonPropertyName("calls")]
    public required long Calls { get; init; }

    /// <summary>
    /// The server returned an error, or could not be reached.
    /// </summary>
    [JsonPropertyName("failed")]
    public required long Failed { get; init; }

    /// <summary>
    /// Stopped by the gateway.
    /// </summary>
    [JsonPropertyName("refused")]
    public required long Refused { get; init; }

    /// <summary>The <c>succeeded</c> property.</summary>
    [JsonPropertyName("succeeded")]
    public required long Succeeded { get; init; }

    /// <summary>
    /// The tool may have run.
    /// </summary>
    [JsonPropertyName("unknown")]
    public required long Unknown { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpCallCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Calls, other.Calls)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(Refused, other.Refused)
        && global::Hyperfluid.Equality.Equal(Succeeded, other.Succeeded)
        && global::Hyperfluid.Equality.Equal(Unknown, other.Unknown)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Calls));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(Refused));
        hash.Add(global::Hyperfluid.Equality.Hash(Succeeded));
        hash.Add(global::Hyperfluid.Equality.Hash(Unknown));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

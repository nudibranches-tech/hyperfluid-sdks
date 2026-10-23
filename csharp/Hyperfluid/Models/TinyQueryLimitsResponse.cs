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
/// Timeout range the execute endpoint accepts, in seconds.
/// </summary>
public sealed partial record TinyQueryLimitsResponse
{
    /// <summary>The <c>default_timeout_seconds</c> property.</summary>
    [JsonPropertyName("default_timeout_seconds")]
    public required long DefaultTimeoutSeconds { get; init; }

    /// <summary>The <c>max_timeout_seconds</c> property.</summary>
    [JsonPropertyName("max_timeout_seconds")]
    public required long MaxTimeoutSeconds { get; init; }

    /// <summary>The <c>min_timeout_seconds</c> property.</summary>
    [JsonPropertyName("min_timeout_seconds")]
    public required long MinTimeoutSeconds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TinyQueryLimitsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultTimeoutSeconds, other.DefaultTimeoutSeconds)
        && global::Hyperfluid.Equality.Equal(MaxTimeoutSeconds, other.MaxTimeoutSeconds)
        && global::Hyperfluid.Equality.Equal(MinTimeoutSeconds, other.MinTimeoutSeconds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultTimeoutSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxTimeoutSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(MinTimeoutSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

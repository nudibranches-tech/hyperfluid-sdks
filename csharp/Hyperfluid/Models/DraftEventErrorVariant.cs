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
/// The stream stopped; what arrived stays. <c>code</c> says why in a word the console translates
/// (<c>model_auth_failed</c>, <c>model_secret_missing</c>, <c>model_timeout</c>, <c>model_unavailable</c>…), and
/// <c>reason</c> what the provider answered when it was the provider (never a key, never ours).
/// </summary>
public sealed partial record DraftEventErrorVariant
{
    /// <summary>The <c>code</c> property.</summary>
    [JsonPropertyName("code")]
    public required string Code { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "error";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftEventErrorVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

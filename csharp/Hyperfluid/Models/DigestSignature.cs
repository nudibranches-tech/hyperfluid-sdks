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
/// The status of one digest, for the registry and workload views.
/// </summary>
public sealed partial record DigestSignature
{
    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>signed</c> property.</summary>
    [JsonPropertyName("signed")]
    public required bool Signed { get; init; }

    /// <summary>The <c>signers</c> property.</summary>
    [JsonPropertyName("signers")]
    public required IReadOnlyList<string> Signers { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DigestSignature? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(Signed, other.Signed)
        && global::Hyperfluid.Equality.Equal(Signers, other.Signers)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(Signed));
        hash.Add(global::Hyperfluid.Equality.Hash(Signers));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

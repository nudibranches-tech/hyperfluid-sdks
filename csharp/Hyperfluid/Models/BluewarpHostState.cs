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
/// A Bluewarp desktop's host, from its last verified status.
/// </summary>
public sealed partial record BluewarpHostState
{
    /// <summary>The <c>codec</c> property.</summary>
    [JsonPropertyName("codec")]
    public required BluewarpCodecState Codec { get; init; }

    /// <summary>
    /// A status signed by the desktop's identity was verified within two
    /// polls.
    /// </summary>
    [JsonPropertyName("reachable")]
    public required bool Reachable { get; init; }

    /// <summary>The <c>session</c> property.</summary>
    [JsonPropertyName("session")]
    public required BluewarpSessionState Session { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BluewarpHostState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Codec, other.Codec)
        && global::Hyperfluid.Equality.Equal(Reachable, other.Reachable)
        && global::Hyperfluid.Equality.Equal(Session, other.Session)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Codec));
        hash.Add(global::Hyperfluid.Equality.Hash(Reachable));
        hash.Add(global::Hyperfluid.Equality.Hash(Session));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

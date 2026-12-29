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
/// File transfer part of the summary.
/// </summary>
public sealed partial record FileChannelSummary
{
    /// <summary>
    /// Allowed extensions; absent: any.
    /// </summary>
    [JsonPropertyName("extensions")]
    public IReadOnlyList<string>? Extensions { get; init; }

    /// <summary>The <c>from_desktop</c> property.</summary>
    [JsonPropertyName("from_desktop")]
    public required ChannelState FromDesktop { get; init; }

    /// <summary>
    /// Largest file the token allows a file transfer, bytes (with a file
    /// grant). The shared folder has no size or type limit.
    /// </summary>
    [JsonPropertyName("max_bytes")]
    public long? MaxBytes { get; init; }

    /// <summary>The <c>to_desktop</c> property.</summary>
    [JsonPropertyName("to_desktop")]
    public required ChannelState ToDesktop { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileChannelSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Extensions, other.Extensions)
        && global::Hyperfluid.Equality.Equal(FromDesktop, other.FromDesktop)
        && global::Hyperfluid.Equality.Equal(MaxBytes, other.MaxBytes)
        && global::Hyperfluid.Equality.Equal(ToDesktop, other.ToDesktop)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Extensions));
        hash.Add(global::Hyperfluid.Equality.Hash(FromDesktop));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(ToDesktop));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

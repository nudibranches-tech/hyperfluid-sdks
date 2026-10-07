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
/// An OS/architecture pair. Shared with the registry read views
/// ([<c>TagResponse</c>](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)<c>::platforms</c>)
/// — a single <c>Platform</c> DTO rather than a second one per consumer.
/// </summary>
public sealed partial record Platform
{
    /// <summary>The <c>arch</c> property.</summary>
    [JsonPropertyName("arch")]
    public required string Arch { get; init; }

    /// <summary>The <c>os</c> property.</summary>
    [JsonPropertyName("os")]
    public required string Os { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Platform? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Arch, other.Arch)
        && global::Hyperfluid.Equality.Equal(Os, other.Os)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Arch));
        hash.Add(global::Hyperfluid.Equality.Hash(Os));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

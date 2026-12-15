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
/// A deployable part: what builds it, what the Spec says of it, what it runs on.
/// </summary>
public sealed partial record ArchPart
{
    /// <summary>The <c>built_from</c> property.</summary>
    [JsonPropertyName("built_from")]
    public FactOrigin? BuiltFrom { get; init; }

    /// <summary>The <c>declared_in</c> property.</summary>
    [JsonPropertyName("declared_in")]
    public FactOrigin? DeclaredIn { get; init; }

    /// <summary>The <c>health</c> property.</summary>
    [JsonPropertyName("health")]
    public string? Health { get; init; }

    /// <summary>
    /// The base image (<c>python:3.12-slim</c>).
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public PartKind? Kind { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>
    /// "Python 3.12", read from the Dockerfile's base image.
    /// </summary>
    [JsonPropertyName("runtime")]
    public string? Runtime { get; init; }

    /// <summary>The <c>runtime_from</c> property.</summary>
    [JsonPropertyName("runtime_from")]
    public FactOrigin? RuntimeFrom { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchPart? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BuiltFrom, other.BuiltFrom)
        && global::Hyperfluid.Equality.Equal(DeclaredIn, other.DeclaredIn)
        && global::Hyperfluid.Equality.Equal(Health, other.Health)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(RuntimeFrom, other.RuntimeFrom)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BuiltFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(DeclaredIn));
        hash.Add(global::Hyperfluid.Equality.Hash(Health));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One init container, as returned to the UI.
/// </summary>
public sealed partial record InitContainerResponse
{
    /// <summary>The <c>args</c> property.</summary>
    [JsonPropertyName("args")]
    public required IReadOnlyList<string> Args { get; init; }

    /// <summary>The <c>command</c> property.</summary>
    [JsonPropertyName("command")]
    public required IReadOnlyList<string> Command { get; init; }

    /// <summary>
    /// <c>None</c> when this init container follows the app's own image.
    /// </summary>
    [JsonPropertyName("image_repository")]
    public string? ImageRepository { get; init; }

    /// <summary>The <c>image_tag</c> property.</summary>
    [JsonPropertyName("image_tag")]
    public string? ImageTag { get; init; }

    /// <summary>The <c>inherit_env</c> property.</summary>
    [JsonPropertyName("inherit_env")]
    public required bool InheritEnv { get; init; }

    /// <summary>The <c>mount_persistence</c> property.</summary>
    [JsonPropertyName("mount_persistence")]
    public required bool MountPersistence { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InitContainerResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Args, other.Args)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(InheritEnv, other.InheritEnv)
        && global::Hyperfluid.Equality.Equal(MountPersistence, other.MountPersistence)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Args));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(InheritEnv));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPersistence));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

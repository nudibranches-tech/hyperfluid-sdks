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
/// One init container: runs to completion before the app's main container
/// starts.
/// </summary>
public sealed partial record InitContainerInput
{
    /// <summary>
    /// Arguments passed to the entrypoint.
    /// </summary>
    [JsonPropertyName("args")]
    public IReadOnlyList<string>? Args { get; init; }

    /// <summary>
    /// Entrypoint. Overrides the image ENTRYPOINT when non-empty.
    /// </summary>
    [JsonPropertyName("command")]
    public IReadOnlyList<string>? Command { get; init; }

    /// <summary>
    /// Image repository. Omit along with <c>image_tag</c> to run the app's own
    /// image, the common case for a setup step that reuses the app's own
    /// binary/CLI.
    /// </summary>
    [JsonPropertyName("image_repository")]
    public string? ImageRepository { get; init; }

    /// <summary>
    /// Image tag. Must be set together with <c>image_repository</c>.
    /// </summary>
    [JsonPropertyName("image_tag")]
    public string? ImageTag { get; init; }

    /// <summary>
    /// Inherit the app's resolved environment (plain + secret-backed).
    /// Defaults to true.
    /// </summary>
    [JsonPropertyName("inherit_env")]
    public bool? InheritEnv { get; init; }

    /// <summary>
    /// Mount the app's persistent volumes at their declared paths. Defaults
    /// to true.
    /// </summary>
    [JsonPropertyName("mount_persistence")]
    public bool? MountPersistence { get; init; }

    /// <summary>
    /// Name: DNS-1123 label, unique within the app, and distinct from the
    /// app's own container name.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InitContainerInput? other) =>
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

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
/// One repo file surfaced by the read-only file finder. <c>path</c> is repo-relative
/// (the shape opencode's <c>/find/file</c> returns); <c>name</c> is the basename, derived
/// here so the frontend doesn't have to split paths.
/// </summary>
public sealed partial record WorkstationFile
{
    /// <summary>
    /// True for an EMPTY folder. The tree infers every other folder from the
    /// file paths nested under it, so only a folder with nothing inside (just
    /// created from the tree, say) needs its own entry. Always false in search
    /// results.
    /// </summary>
    [JsonPropertyName("is_dir")]
    public bool? IsDir { get; init; }

    /// <summary>
    /// Basename, e.g. <c>main.rs</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Repo-relative path, e.g. <c>src/main.rs</c>.
    /// </summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationFile? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(IsDir, other.IsDir)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(IsDir));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

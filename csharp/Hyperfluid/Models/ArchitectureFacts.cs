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
/// The architecture at one commit.
/// </summary>
public sealed partial record ArchitectureFacts
{
    /// <summary>The <c>commit_sha</c> property.</summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>The <c>databases</c> property.</summary>
    [JsonPropertyName("databases")]
    public required IReadOnlyList<ArchDatabase> Databases { get; init; }

    /// <summary>
    /// What could not be read: shown, never a reason to hide the rest.
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>The <c>links</c> property.</summary>
    [JsonPropertyName("links")]
    public required IReadOnlyList<ArchLink> Links { get; init; }

    /// <summary>
    /// Every migration file, in the order the app applies them.
    /// </summary>
    [JsonPropertyName("migrations")]
    public required IReadOnlyList<MigrationFile> Migrations { get; init; }

    /// <summary>The <c>parts</c> property.</summary>
    [JsonPropertyName("parts")]
    public required IReadOnlyList<ArchPart> Parts { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<ArchResource> Resources { get; init; }

    /// <summary>The <c>volumes</c> property.</summary>
    [JsonPropertyName("volumes")]
    public required IReadOnlyList<ArchVolume> Volumes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchitectureFacts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Databases, other.Databases)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Links, other.Links)
        && global::Hyperfluid.Equality.Equal(Migrations, other.Migrations)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Volumes, other.Volumes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Databases));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Links));
        hash.Add(global::Hyperfluid.Equality.Hash(Migrations));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Volumes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

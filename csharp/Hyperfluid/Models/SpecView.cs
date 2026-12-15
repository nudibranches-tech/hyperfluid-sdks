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
/// The Spec of a product at one commit, read from its repository.
/// </summary>
public sealed partial record SpecView
{
    /// <summary>The <c>capabilities</c> property.</summary>
    [JsonPropertyName("capabilities")]
    public required IReadOnlyList<CapabilityView> Capabilities { get; init; }

    /// <summary>
    /// The commit the Spec was read at.
    /// </summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>
    /// Where the Parts <c>yggdrasil.yaml</c> builds and the Parts <c>nodes.yaml</c> declares differ, one line
    /// each (<c>parts_drift</c>). Shown beside the Spec; it never blocks a Change.
    /// </summary>
    [JsonPropertyName("drift")]
    public required IReadOnlyList<string> Drift { get; init; }

    /// <summary>The <c>edges</c> property.</summary>
    [JsonPropertyName("edges")]
    public required IReadOnlyList<Edge> Edges { get; init; }

    /// <summary>
    /// What the runs of Preview say about each Example: only a run the console made makes one Checked.
    /// </summary>
    [JsonPropertyName("examples")]
    public required IReadOnlyList<ExampleState> Examples { get; init; }

    /// <summary>The <c>files</c> property.</summary>
    [JsonPropertyName("files")]
    public required IReadOnlyList<SpecFile> Files { get; init; }

    /// <summary>The <c>interfaces</c> property.</summary>
    [JsonPropertyName("interfaces")]
    public required IReadOnlyList<Interface> Interfaces { get; init; }

    /// <summary>
    /// Everything wrong in the files.
    /// </summary>
    [JsonPropertyName("issues")]
    public required IReadOnlyList<string> Issues { get; init; }

    /// <summary>
    /// Every item of the Spec with the file it is written in: what lets a reader group the items
    /// by capability (a capability's <c>spec_path</c> and <c>technical_path</c> are those files).
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<ItemRecord> Items { get; init; }

    /// <summary>
    /// Where each item comes from: the versions that added and changed it, and since which release.
    /// </summary>
    [JsonPropertyName("origins")]
    public required IReadOnlyList<ItemOrigin> Origins { get; init; }

    /// <summary>The <c>parts</c> property.</summary>
    [JsonPropertyName("parts")]
    public required IReadOnlyList<PartView> Parts { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<Resource> Resources { get; init; }

    /// <summary>The <c>spec</c> property.</summary>
    [JsonPropertyName("spec")]
    public required Spec Spec { get; init; }

    /// <summary>The <c>spec_hash</c> property.</summary>
    [JsonPropertyName("spec_hash")]
    public required string SpecHash { get; init; }

    /// <summary>
    /// The Spec version of <c>main</c> at that commit; absent for the head of a Change's branch.
    /// </summary>
    [JsonPropertyName("version")]
    public int? Version { get; init; }

    /// <summary>
    /// The Spec versions the product records, oldest first: the ones a reader may open.
    /// </summary>
    [JsonPropertyName("versions")]
    public required IReadOnlyList<int> Versions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SpecView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capabilities, other.Capabilities)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Drift, other.Drift)
        && global::Hyperfluid.Equality.Equal(Edges, other.Edges)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(Interfaces, other.Interfaces)
        && global::Hyperfluid.Equality.Equal(Issues, other.Issues)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Origins, other.Origins)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(SpecHash, other.SpecHash)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(Versions, other.Versions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Drift));
        hash.Add(global::Hyperfluid.Equality.Hash(Edges));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(Interfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(Issues));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Origins));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(Versions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

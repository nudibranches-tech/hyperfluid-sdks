// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ProductView</c> object.</summary>
public sealed partial record ProductView
{
    /// <summary>
    /// The live Changes (drafts and in review), then the last 20 merged.
    /// </summary>
    [JsonPropertyName("changes")]
    public required IReadOnlyList<Change> Changes { get; init; }

    /// <summary>The <c>coverage</c> property.</summary>
    [JsonPropertyName("coverage")]
    public required Coverage Coverage { get; init; }

    /// <summary>The <c>my_draft</c> property.</summary>
    [JsonPropertyName("my_draft")]
    public ChangeSummary? MyDraft { get; init; }

    /// <summary>
    /// The owner group is gone: approve, merge, release and pin refuse.
    /// </summary>
    [JsonPropertyName("needs_owner")]
    public required bool NeedsOwner { get; init; }

    /// <summary>
    /// A steward was required and its group is gone.
    /// </summary>
    [JsonPropertyName("needs_steward")]
    public required bool NeedsSteward { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public Team? Owner { get; init; }

    /// <summary>The <c>parts</c> property.</summary>
    [JsonPropertyName("parts")]
    public required IReadOnlyList<Node> Parts { get; init; }

    /// <summary>
    /// The ancestors, the root first.
    /// </summary>
    [JsonPropertyName("path")]
    public required IReadOnlyList<Node> Path { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public required Node Product { get; init; }

    /// <summary>The <c>release_in_progress</c> property.</summary>
    [JsonPropertyName("release_in_progress")]
    public ReleaseSummary? ReleaseInProgress { get; init; }

    /// <summary>
    /// The last 20 releases.
    /// </summary>
    [JsonPropertyName("releases")]
    public required IReadOnlyList<ReleaseSummary> Releases { get; init; }

    /// <summary>The <c>steward</c> property.</summary>
    [JsonPropertyName("steward")]
    public Team? Steward { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProductView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Changes, other.Changes)
        && global::Hyperfluid.Equality.Equal(Coverage, other.Coverage)
        && global::Hyperfluid.Equality.Equal(MyDraft, other.MyDraft)
        && global::Hyperfluid.Equality.Equal(NeedsOwner, other.NeedsOwner)
        && global::Hyperfluid.Equality.Equal(NeedsSteward, other.NeedsSteward)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(ReleaseInProgress, other.ReleaseInProgress)
        && global::Hyperfluid.Equality.Equal(Releases, other.Releases)
        && global::Hyperfluid.Equality.Equal(Steward, other.Steward)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Changes));
        hash.Add(global::Hyperfluid.Equality.Hash(Coverage));
        hash.Add(global::Hyperfluid.Equality.Hash(MyDraft));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsOwner));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsSteward));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(ReleaseInProgress));
        hash.Add(global::Hyperfluid.Equality.Hash(Releases));
        hash.Add(global::Hyperfluid.Equality.Hash(Steward));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

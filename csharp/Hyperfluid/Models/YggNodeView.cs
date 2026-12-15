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
/// A node with who owns it and where it sits.
/// </summary>
public sealed partial record YggNodeView
{
    /// <summary>The <c>children</c> property.</summary>
    [JsonPropertyName("children")]
    public required IReadOnlyList<Node> Children { get; init; }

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

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public required Node Node { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public Team? Owner { get; init; }

    /// <summary>
    /// The ancestors, the root first.
    /// </summary>
    [JsonPropertyName("path")]
    public required IReadOnlyList<Node> Path { get; init; }

    /// <summary>The <c>steward</c> property.</summary>
    [JsonPropertyName("steward")]
    public Team? Steward { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(YggNodeView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Children, other.Children)
        && global::Hyperfluid.Equality.Equal(NeedsOwner, other.NeedsOwner)
        && global::Hyperfluid.Equality.Equal(NeedsSteward, other.NeedsSteward)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Steward, other.Steward)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Children));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsOwner));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsSteward));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Steward));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

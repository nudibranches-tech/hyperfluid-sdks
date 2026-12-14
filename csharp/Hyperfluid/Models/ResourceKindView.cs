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
/// One kind of the registry, as a person adding a resource reads it.
/// </summary>
public sealed partial record ResourceKindView
{
    /// <summary>
    /// An existing organization resource may be attached instead of having one made.
    /// </summary>
    [JsonPropertyName("attachable")]
    public required bool Attachable { get; init; }

    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public required IReadOnlyList<ConfigKeyView> Config { get; init; }

    /// <summary>
    /// The organization feature it needs, by its name, when one does.
    /// </summary>
    [JsonPropertyName("feature")]
    public string? Feature { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required YggResourceKind Kind { get; init; }

    /// <summary>
    /// The organization has what the kind needs: a resource of it may be added.
    /// </summary>
    [JsonPropertyName("offered")]
    public required bool Offered { get; init; }

    /// <summary>The <c>removal</c> property.</summary>
    [JsonPropertyName("removal")]
    public required Removal Removal { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public required string Summary { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceKindView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attachable, other.Attachable)
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Feature, other.Feature)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Offered, other.Offered)
        && global::Hyperfluid.Equality.Equal(Removal, other.Removal)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attachable));
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Feature));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Offered));
        hash.Add(global::Hyperfluid.Equality.Hash(Removal));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

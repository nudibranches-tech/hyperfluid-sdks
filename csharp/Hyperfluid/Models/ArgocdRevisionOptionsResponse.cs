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
/// The names the revision of an application may be changed to.
/// </summary>
public sealed partial record ArgocdRevisionOptionsResponse
{
    /// <summary>The <c>branches</c> property.</summary>
    [JsonPropertyName("branches")]
    public required IReadOnlyList<string> Branches { get; init; }

    /// <summary>
    /// What the application tracks now.
    /// </summary>
    [JsonPropertyName("current")]
    public required string Current { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required ArgocdSourceKind Kind { get; init; }

    /// <summary>
    /// <c>false</c> when Argo CD refused to list: the client offers free text.
    /// </summary>
    [JsonPropertyName("listable")]
    public required bool Listable { get; init; }

    /// <summary>
    /// What it tracked before Hyperfluid changed it, while a change is open.
    /// </summary>
    [JsonPropertyName("original")]
    public string? Original { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>
    /// Chart versions or OCI tags.
    /// </summary>
    [JsonPropertyName("versions")]
    public required IReadOnlyList<string> Versions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdRevisionOptionsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branches, other.Branches)
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Listable, other.Listable)
        && global::Hyperfluid.Equality.Equal(Original, other.Original)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Versions, other.Versions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branches));
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Listable));
        hash.Add(global::Hyperfluid.Equality.Hash(Original));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Versions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One version of the app the Assistant suggests: what it is for, what it does, the capabilities
/// it adds and what it needs on top of the versions before it.
/// </summary>
public sealed partial record DraftVersion
{
    /// <summary>
    /// The slugs of the capabilities it adds.
    /// </summary>
    [JsonPropertyName("capabilities")]
    public required IReadOnlyList<string> Capabilities { get; init; }

    /// <summary>
    /// What a person can do with it: two or three short phrases.
    /// </summary>
    [JsonPropertyName("does")]
    public IReadOnlyList<string>? Does { get; init; }

    /// <summary>
    /// 1, 2 or 3.
    /// </summary>
    [JsonPropertyName("n")]
    public required int N { get; init; }

    /// <summary>
    /// What it needs that the versions before it do not have.
    /// </summary>
    [JsonPropertyName("needs")]
    public IReadOnlyList<VersionNeed>? Needs { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public string? Summary { get; init; }

    /// <summary>
    /// What it is for, in a few words.
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftVersion? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capabilities, other.Capabilities)
        && global::Hyperfluid.Equality.Equal(Does, other.Does)
        && global::Hyperfluid.Equality.Equal(N, other.N)
        && global::Hyperfluid.Equality.Equal(Needs, other.Needs)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(Does));
        hash.Add(global::Hyperfluid.Equality.Hash(N));
        hash.Add(global::Hyperfluid.Equality.Hash(Needs));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
